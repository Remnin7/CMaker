#!/usr/bin/env bash
set -euo pipefail
apk=$1
build_tools="$ANDROID_HOME/build-tools/36.0.0"
badging=$("$build_tools/aapt2" dump badging "$apk")
grep -Fq "package: name='dev.cmaker.toolkit'" <<< "$badging"
grep -Fq "targetSdkVersion:'37'" <<< "$badging"
grep -Fq "launchable-activity: name='dev.cmaker.toolkit.MainActivity'" <<< "$badging"
if grep -Eq '^(uses-permission|application-debuggable)' <<< "$badging"; then
  echo "Release APK declares a permission or is debuggable." >&2
  exit 1
fi
"$build_tools/zipalign" -c -P 16 4 "$apk"
echo "Release package, launcher, target SDK, alignment and zero requested permissions verified."
