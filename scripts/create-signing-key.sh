#!/usr/bin/env bash
# One-time owner operation in a private Codespaces terminal.
set -euo pipefail
umask 077
destination=${1:-"$HOME/cmaker-signing"}
mkdir "$destination" || { echo "Choose your existing signing backup. This folder already exists." >&2; exit 1; }
scratch=$(mktemp -d)
trap 'rm -rf -- "$scratch"' EXIT
read -rsp 'Choose a signing password (12 or more characters): ' CMAKER_KEYSTORE_PASSWORD
echo
[[ ${#CMAKER_KEYSTORE_PASSWORD} -ge 12 ]] || { echo 'Password too short.' >&2; rmdir "$destination"; exit 1; }
read -rsp 'Repeat the password: ' confirmation
echo
[[ "$confirmation" == "$CMAKER_KEYSTORE_PASSWORD" ]] || { echo 'Passwords differ.' >&2; rmdir "$destination"; exit 1; }
export CMAKER_KEYSTORE_PASSWORD
openssl req -new -x509 -newkey rsa:3072 -sha256 -days 15000 -subj '/CN=CMaker Android Release/' \
  -passout env:CMAKER_KEYSTORE_PASSWORD -keyout "$scratch/key.pem" -out "$scratch/cert.pem"
openssl pkcs12 -export -name cmaker -inkey "$scratch/key.pem" -in "$scratch/cert.pem" \
  -passin env:CMAKER_KEYSTORE_PASSWORD -passout env:CMAKER_KEYSTORE_PASSWORD -out "$destination/cmaker.p12"
base64 -w0 "$destination/cmaker.p12" > "$destination/keystore.b64"
openssl x509 -in "$scratch/cert.pem" -noout -fingerprint -sha256 | cut -d= -f2 | tr -d ':' > "$destination/fingerprint.txt"
echo "Signing backup, GitHub secret value and public fingerprint are in $destination."
