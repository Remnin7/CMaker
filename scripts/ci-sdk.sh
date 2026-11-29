#!/usr/bin/env bash
set -euo pipefail
if [[ -f "$ANDROID_HOME/platforms/android-37.0/android.jar" && -x "$ANDROID_HOME/build-tools/36.0.0/apksigner" ]]; then
  exit 0
fi
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT
curl --fail --location --retry 3 https://dl.google.com/android/repository/commandlinetools-linux-15859902_latest.zip -o "$work/sdk.zip"
echo "4e4c464f145a7512b57d088ac6c278c03c9eea610886b35a5e0804e74eedf583  $work/sdk.zip" | sha256sum -c -
unzip -q "$work/sdk.zip" -d "$work"
# Hosted Android runners include the accepted SDK licenses.
"$work/cmdline-tools/bin/sdkmanager" --sdk_root="$ANDROID_HOME" 'platforms;android-37.0' 'build-tools;36.0.0'
