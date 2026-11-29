# Working on CMaker

Before significant changes, read SPECIFICATION.md, ROADMAP.md, DEVELOPMENT_STATUS.md and BUILD.md. Check the branch, working tree and recent changes. Preserve the owner's work.

Implement only the approved phase. Phases 2–6 await the owner's first device test. Record new ideas as proposals and get approval before implementation. Preserve confirmed requirements and record approved changes in the changelog.

Use Kotlin, Compose and Material 3. Keep reusable algorithms in the JVM-only core module. Keep editable screen state out of composables where its lifetime must survive navigation or rotation. Add dictionary, local persistence and versioned import/export components when their phases begin. Keep production permission-free and offline. Preserve the application ID, pinned signing fingerprint and update-compatible version codes. Never commit a private key, password or encoded keystore.

Test numerical and encoding rules independently, including normalization, boundaries, invalid configuration and round trips where applicable. Run the Gradle tests, release lint and APK assembly for significant changes. Check the packaged manifest and signature for distributed builds. Report exactly which checks ran and distinguish package generation, signed distribution and installation on the owner's Pixel.

Update the roadmap, development status, build guide as needed, and changelog. End significant tasks with CURRENT PHASE, COMPLETED, TEST RESULTS, KNOWN ISSUES, NEXT TASK, RECOMMENDED MODEL, RECOMMENDED REASONING EFFORT, REASON FOR MODEL OR EFFORT CHANGE and NEXT PROMPT. State explicitly when the current configuration remains suitable. Use the least demanding appropriate model: Sol Low for documentation or small UI changes, Sol Medium for routine implementation and debugging, Sol High for substantial features and harder algorithms, Astra High for architecture/build integration, Astra Extra High for persistent difficult blockers. Adapt to available models.
