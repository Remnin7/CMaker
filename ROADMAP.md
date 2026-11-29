# Development roadmap

Use Planned, In development, Implemented, Tested or Blocked for each feature. Tested describes the specific verification named here. The owner must test the initial app before work begins on Phase 2.

| Phase | Feature | Status | Acceptance evidence or next gate |
| --- | --- | --- | --- |
| 0 Foundation | Native project, Gradle wrapper and development documentation | Implemented | Two modules and Android-only build guide |
| 0 | APK compilation | Tested | Local Gradle produced release and debug packages |
| 0 | Build, verification and tag-release workflows | Implemented | Release publication requires a version tag |
| 0 | Stable signing and APK distribution | Implemented | Owner provisions and backs up the distribution key |
| 1 Minimum viable app | Home, calculator navigation and draft retention | Implemented | Pixel test pending |
| 1 | English Ordinal engine, per-letter and per-word values | Tested | JVM unit suite |
| 1 | Live input, clear, rules, copy actions, system themes and adaptive layout | Implemented | Pixel clipboard, rotation, font-scale and appearance checks pending |
| 1 | Unit tests and required reference examples | Tested | See DEVELOPMENT_STATUS.md |
| 1 | Owner-signed APK installation and update on Pixel 9 Pro | Blocked | Requires owner's signing setup and device |
| 2 Numerical tools | Additional numerical systems, custom systems, reverse word search and Number Converter | Planned | Initial user test first |
| 3 Linguistic tools | Anagram Checker, bounded Anagram Generator, Word Blender and letter manipulation | Planned | Test dictionary and normalization rules |
| 4 Encoding/decoding | Individual classical ciphers, configurable systems and text encodings listed in SPECIFICATION.md | Planned | Test and document one method at a time |
| 5 Data management | Saved entries, versioned import/export and custom dictionary management | Planned | Validate local formats and migrations |
| 5 | Proposed Symbolism Reference Library | Planned | Separate owner approval required |
| 6 Refinement | Performance, accessibility, UI, compatibility, fixes and regression testing | Planned | Device and regression results |
