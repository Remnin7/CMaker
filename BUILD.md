# Build, sign and install CMaker from Android

The phone needs a browser, Files and your GitHub account. The installed app runs offline. GitHub Actions compiles the app. The one-time key setup below runs in a private browser-based Codespace. No Android Studio, Java setup or compilation on the phone is required.

## 1. Create your signing backup once

If this repository already distributes CMaker, use the original backup. Android uses the signing certificate and application ID to recognize updates. Keep the encrypted keystore and its password recoverable for the lifetime of the app. [Android app signing](https://developer.android.com/studio/publish/app-signing)

1. On your Pixel, sign in to GitHub in Chrome and open **Remnin7/CMaker**. If controls are hidden, use Chrome's **Desktop site**. Select the branch containing this project. For the initial pull request, select **feature/offline-calculator**.
2. Tap **Code → Codespaces → Create codespace** on the selected branch. Open **Terminal → New Terminal** in the web editor. Run the following command in the repository terminal.

   ```sh
   bash scripts/create-signing-key.sh
   ```

3. Choose and confirm a unique password of at least 12 characters. It is invisible while typing. Save it in a password manager. The script prints the private output directory, normally `/home/codespace/cmaker-signing`. It creates the key outside the repository and refuses to overwrite an existing backup.
4. In the editor menu choose **File → Open Folder**, enter that printed directory and confirm. In Explorer, long-press `cmaker.p12` or open its context menu, choose **Download**, and save an encrypted backup somewhere you control. The backup and password are both needed for recovery.
5. In another GitHub browser tab open **Settings → Secrets and variables → Actions** in this repository. Under **Secrets**, use **New repository secret** twice. Under **Variables**, use **New repository variable** once. Open the text files in the private Codespace editor and copy their full contents for the values below. [GitHub Actions secrets](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/use-secrets)

   | Kind | Name | Value |
   | --- | --- | --- |
   | Secret | `CMAKER_KEYSTORE_BASE64` | Entire single line from `keystore.b64` |
   | Secret | `CMAKER_KEYSTORE_PASSWORD` | Password entered at the prompt |
   | Variable | `CMAKER_CERT_SHA256` | 64 hexadecimal characters from `fingerprint.txt`, without colons or surrounding whitespace |

6. Confirm the backup is accessible and both secrets and the variable are listed. Close or delete the setup Codespace when done. Keep signing materials out of Git, issues, chat and build artifacts. To restore secrets later, reuse the backup. In a private Linux terminal, `base64 -w0 cmaker.p12 > keystore.b64` recreates the encoded value. The password and signing certificate stay the same.

## 2. Build and install

1. Open the initial pull request. Check **Test, lint and build APK**. After a successful check and signing setup, merge the pull request into **main**. Every push to main starts a distribution build.
2. Open **Actions → Android**, tap the run for **main**, and wait for **Test, lint and build APK** to turn green. For a fresh build, use **Actions → Android → Run workflow**, select **main**, and confirm. The workflow must already exist on the default branch for this button to appear.
3. In the run summary, scroll to **Artifacts** and tap **CMaker-APK-N** (N is the run number). Open the downloaded ZIP in Files, tap **Extract**, then tap **CMaker-N.apk**. The separate verification artifact contains reports. [GitHub artifact downloads](https://docs.github.com/en/actions/how-tos/manage-workflow-runs/download-workflow-artifacts)
4. If Android asks, tap **Settings → Allow from this source** for the app opening the APK, return to the installer and tap **Install → Open**. You can switch that permission off again in **Settings → Apps → Special app access → Install unknown apps**. [Pixel installation instructions](https://support.google.com/pixelphone/answer/7391672)
5. For updates, download a newer signed APK and tap **Update** over the existing install. Preserve the original signing key and app ID. Each new run of the same Android workflow increases the version code. Re-running an old attempt retains its old number. Use **Run workflow** for a newer build.

## 3. Test the first build on your Pixel

1. Turn on airplane mode and open **Cipher Toolkit → Letter Value Calculator**. Enter `FINCH`. Expect **40**, **5 letters**, and F = 6, I = 9, N = 14, C = 3, H = 8.
2. Enter `Finch, abc! 23 Ω`. Expect **46** and **8 letters**. Tap **Words** and check **Finch = 40**, **abc = 6**. Copy the total and full breakdown separately and paste into a local note to check each.
3. Rotate the phone, tap **Back to tools**, then reopen the calculator. The draft should survive. Try the system dark theme, larger font and TalkBack if available. Open the rules and use **Clear input**. Expect zero.
4. Install a later signed build over this one. Android should offer **Update**. Drafts live in memory and may end when Android restarts the app. Record the build number, Pixel model, Android version, results and any unexpected behavior. Return these to Codex before authorizing Phase 2.

## Ongoing development and tagged releases

From the phone, open Codex Cloud with this repository selected. Give a scoped task referring to AGENTS.md and the current phase. Review its pull request and test results on GitHub. Merge the approved change, then repeat the download and update steps above.

For a public or private tagged build, set the intended `versionName` in `app/build.gradle.kts`, merge the tested revision, then create and push a new `v*` tag on that commit. On a phone, open a Codespace on main and run the following for the first release after the owner approves it.

```sh
git pull --ff-only origin main
git tag v0.1.0
git push origin v0.1.0
```

The tag uses the same workflow run-number sequence, signer and package name as main. After the build and **Publish APK to tagged release** jobs succeed, open **Releases → version → Assets** and tap the APK directly. Repository visibility controls access. Preserve the workflow file and counter when changing CI. If migrating repositories/workflows, deliberately offset version codes above the largest distributed value before signing more updates.

## Build configuration

| Component | Pinned configuration |
| --- | --- |
| Gradle / Android Gradle Plugin | Wrapper 9.4.1 with distribution SHA-256 / AGP 9.2.0 |
| Java / Kotlin | CI Temurin 17, JVM target 17 / built-in Android Kotlin and Compose compiler 2.2.10 |
| Android SDK | Minimum 26, compile and target 37 (Android 17), package `platforms;android-37.0`, Build Tools 36.0.0 |
| UI / tests | Compose BOM 2025.10.01, Material 3, Activity Compose 1.11.0, Lifecycle 2.9.4, JUnit 4.13.2 |

The hosted Ubuntu runner installs Java and Android SDK components, uses the checked-in wrapper, runs JVM tests and release lint, and assembles the release. It verifies package identity, target SDK, launch activity, APK alignment and zero requested permissions. PRs use no signing secrets. Distribution builds decode the keystore into a temporary directory, sign with alias `cmaker`, verify the signature and compare its SHA-256 certificate fingerprint to the registered value before uploading. The tag publication job alone has release-writing permission. [Android build compatibility](https://developer.android.com/build/releases/agp-9-2-0-release-notes)

For an environment that already has a JDK and SDK, the equivalent checkout commands are below. Debug APKs use a developer-only application ID suffix. All phone distribution uses the signed release path above.

```sh
./gradlew :core:test :app:lintRelease :app:assembleRelease
bash scripts/check-apk.sh app/build/outputs/apk/release/app-release-unsigned.apk
./gradlew :app:assembleDebug
```

Release assembly initially generates an unsigned file. The signing step produces the distribution APK. APK creation, signature verification and installation on the owner's Pixel are separate milestones.

## Troubleshooting

| Symptom | What to do |
| --- | --- |
| Workflow missing | Enable Actions in repository settings and check that the workflow was merged into the default branch. |
| Build fails | Open the failed job and expand its first failed step. Download the verification artifact for unit-test or lint details. Supply the run URL to Codex. |
| Signing secret missing, password rejected, fingerprint mismatch | Check the two secret names, PKCS12 contents, alias and fingerprint against the same backup. Fix the settings and re-run the job. Generating a replacement key breaks updates to existing installs. |
| No APK artifact | Check a green main/manual run. PRs publish verification reports. Expired artifacts can be regenerated by a new manual run on main. |
| App cannot update | Verify the download is the extracted APK from this repository, the build number is newer, and the signing fingerprint matches the previous build. Preserve the existing installation and its local data while diagnosing. |
| APK install blocked | Check the installer source permission and the exact Android message. Managed-device policy, device region or developer-verification requirements can affect sideloading. Follow the Pixel's displayed guidance. |
| Long copy exceeds Android clipboard capacity | Shorten the passage before copying the breakdown. The calculator shows a message and preserves the complete input. |
