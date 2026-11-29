#!/usr/bin/env bash
set -euo pipefail
: "${CMAKER_KEYSTORE_BASE64:?Configure the signing secrets as described in BUILD.md}"
: "${CMAKER_KEYSTORE_PASSWORD:?Missing signing password}"
: "${CMAKER_CERT_SHA256:?Configure the certificate fingerprint repository variable}"
umask 077
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT
printf '%s' "$CMAKER_KEYSTORE_BASE64" | base64 -d > "$work/owner.p12"
tools_dir="$ANDROID_HOME/build-tools/36.0.0"
java -jar "$tools_dir/lib/apksigner.jar" sign --ks "$work/owner.p12" --ks-type PKCS12 --ks-key-alias cmaker \
  --ks-pass env:CMAKER_KEYSTORE_PASSWORD --key-pass env:CMAKER_KEYSTORE_PASSWORD \
  --out "$work/CMaker.apk" app/build/outputs/apk/release/app-release-unsigned.apk
report=$(java -jar "$tools_dir/lib/apksigner.jar" verify --verbose --print-certs "$work/CMaker.apk" | tr -d '\r')
digest=$(sed -n 's/^Signer #1 certificate SHA-256 digest: //p' <<< "$report")
if [[ -z "$digest" || "${digest,,}" != "${CMAKER_CERT_SHA256,,}" ]]; then
  echo 'Signing certificate differs from the registered fingerprint.' >&2
  exit 1
fi
bash scripts/check-apk.sh "$work/CMaker.apk"
mkdir -p dist
cp "$work/CMaker.apk" "dist/CMaker-${GITHUB_RUN_NUMBER}.apk"
echo "Verified signing certificate SHA-256: $digest"
