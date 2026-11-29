# Development status

**CURRENT PHASE** — Phases 0 and 1, first Pixel acceptance test pending. Phase 2 awaits owner feedback.

**COMPLETED** — Native Kotlin/Compose app, pure JVM calculator, system theme and orientation handling, clipboard actions, development documentation and Android-only build/sign/update workflow. Production ID is `dev.cmaker.toolkit`. The CI release and manual paths share the same owner-controlled certificate.

**TEST RESULTS** — Local JDK 17 Gradle run built debug and unsigned release APKs, ran the ten JUnit tests and passed release lint. Eight tests exercise the implemented calculator, including malformed UTF-16, case, word boundaries, full breakdown and a sum of 2,158,000,000. Two verify the supplied later-phase anagram and hexadecimal reference data using standard-library operations. Future tool implementations still need their own tests.

Using a temporary test key, the one-time key setup and distribution script produced a signed release APK, verified the certificate, target SDK, launch activity, alignment and zero requested permissions, and rejected a mismatched certificate fingerprint. Release lint reported zero errors and five warnings (dependency updates and the adaptive icon resource directory qualifier).

**KNOWN ISSUES / BLOCKERS** — Distribution needs the owner's signing secrets and registered certificate fingerprint. ADB reported no connected device. Installation, update, visual accessibility and clipboard interactions on the owner's Pixel remain unverified. The draft lives in memory and Android may discard it after process death. Extremely large full-breakdown copies can exceed Android's clipboard capacity.

**NEXT TASK** — Follow BUILD.md to provision the signing identity, install and update a main-branch APK and record the Pixel acceptance results.

**RECOMMENDED MODEL** — GPT-6.2 Sol.

**RECOMMENDED REASONING EFFORT** — Medium.

**REASON FOR MODEL OR EFFORT CHANGE** — The next engineering task is routine verification and bounded fixes. Architecture-level reasoning is unnecessary. The physical test itself requires only the owner and the phone.

**NEXT PROMPT** — “Review my Pixel 9 Pro results for CMaker build [number], Android [version]: [results]. Reproduce and fix any Phase 0 or 1 issues, update the status and changelog, and wait for my approval before Phase 2.”
