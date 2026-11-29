# CMaker specification

## Confirmed product requirements

CMaker is the project name. Cipher Toolkit is the temporary installed title. The app supports concealed references and fictional names, terms, dates, machine identifiers and prose for Angel Gears, with equal usability in other settings. The stable distribution application ID is `dev.cmaker.toolkit`. The reference device is the Google Pixel 9 Pro on its current OS.

The native app operates entirely offline. All user-created data stays local unless explicitly copied or exported. Exclude internet permission in production, unnecessary permissions, ads, subscriptions, authentication, analytics, telemetry and external AI services. Development, testing, installation and updates must be possible from an Android phone using GitHub and Codex Cloud. A desktop IDE or local compilation cannot be a prerequisite.

Each major tool has its own screen accessible from a simple home screen. Support system-selected light/dark appearance, portrait and landscape, edge-to-edge insets, font scaling and accessible labeled controls. Provide readable results, clear input actions, individual copy actions and immediate feedback where appropriate. Preserve unfinished inputs across navigation where practical. Avoid blocking onboarding, gratuitous animations, unrelated calculations on the same screen and elaborate branding.

## Confirmed Phase 0 and Phase 1 behavior

Use stable compatible Gradle and Android dependencies. Separate presentation, state, calculation, tests and build/distribution. Kotlin, Compose and Material 3 are preferred. Keep core algorithms Android-independent. Keep future dictionary, encoding, local data and import/export responsibilities separate as they arrive.

The Letter Value Calculator accepts a word, name or multiline passage. English Ordinal (A1Z26) maps the ASCII alphabet A through Z to 1 through 26. Uppercase and lowercase are equivalent. Display the combined sum, count of supported letters, each letter's value in input order, each word's value in input order and accessible rules. Refresh on edit. Clear resets the input and results. Copy total writes the decimal number. Copy full breakdown writes the system, each word with its subtotal and ordered letter values, count and total.

Phase 1 word boundaries are maximal runs of ASCII letters. Spaces, punctuation, numbers and unsupported characters contribute zero and separate runs. There is no Unicode normalization or transliteration. Thus `A-B2C` has three words, `é` contributes zero, and `e` followed by a combining accent contributes five. Empty or entirely unsupported input yields zero letters and zero total. Repeated words and letters count every time. Totals use 64-bit integers. Drafts survive returning to the home screen and rotation during the same process. Explicit saved entries belong to Phase 5.

Examples: FINCH = 6 + 9 + 14 + 3 + 8 = 40, ABC = 6, XYZ = 75. Modern English letter-value systems must be described distinctly from traditional Hebrew Gematria.

Pull requests run tests, static checks and release compilation. Main and manual builds produce downloadable signed APKs. Version tags support direct APK downloads from GitHub Releases. Distributed builds share one signing identity and application ID and use increasing version codes. Repository secrets hold signing material. Provide phone-only setup, recovery, install and update instructions. Report APK generation and physical installation separately.

## Confirmed later functionality and acceptance criteria

Development of the following starts after the owner's initial device test, according to the roadmap.

| Feature | Requirements |
| --- | --- |
| Additional numerical systems | Reverse English Ordinal, English Reduction, Reverse English Reduction, traditional Hebrew Gematria and Greek Isopsephy. Give accessible rules for every system, including normalization and historical variants. |
| Custom systems | Create, name, edit, duplicate, delete, locally save, select in compatible tools, import and export. Assign individual letter values. Validate both edits and imports. Allow for non-English alphabets in the design. |
| Reverse value search | Search a local, legally redistributable dictionary with documented source and license for words matching a target in the selected system. Support user-created words. Return actual dictionary entries. Use 153 as an example target. Evaluate caching or indexing for responsiveness. |
| Number Converter | Convert in both directions among decimal, binary, octal, hexadecimal and Roman numerals where applicable. Validate unsupported input and explain Roman limits. 666 = 29A hex = 1010011010 binary = DCLXVI. 777 = 309 hex and 888 = 378 hex. |
| Anagram Checker | Compare arbitrary input regardless of dictionary membership. Report exact equality of letter multisets, shared/missing/additional letters, count differences and minimum substitutions when applicable. SILENT and LISTEN are exact anagrams. |
| Anagram Generator | Clearly distinguish exact anagrams, dictionary matches, arbitrary rearrangements and modified forms. Exact results preserve multiplicities. Allow control over permitted modifications. Bound searches, support cancellation and avoid factorial enumeration of long inputs. |
| Word Blender | Manually and automatically combine words into editable fictional terms. Keep user-created names under user control. Where practical transfer results directly to the calculator. Creative examples include Indomitus + Gnosis → Idnosin and Chiffrement + Virus → Chiffrevus. |
| Encoding and decoding | Implement Caesar, ROT13, Atbash, Vigenère, Affine, arbitrary substitution, A1Z26, Morse, Bacon's cipher, Polybius square, Bifid, Trifid, Rail Fence, columnar transposition, Base64, binary text, hexadecimal text and ASCII values. Provide labeled input/output, relevant configuration, modes, copy, validation, explanation and at least one example for each. Document alphabets, keys, punctuation and normalization. Describe classical ciphers as historical methods. Test each independently. |
| Saved Entries | Save words, names, calculations, encoded messages and personal references locally. Support search, editing, deletion, sorting, tagging, import/export and transfer of text into compatible tools. Version all export formats for compatibility. |
| Quality | Cover empty/mixed-case input, whitespace, punctuation, unsupported characters, repetitions, invalid configurations, large values, known examples and applicable encode/decode round trips. Malformed input must be handled gracefully. Later tools must test the listed examples against their own implementations. |

## Proposals and design options

These options are recorded for review before implementation.

- Reverse search filters may include minimum/maximum length, required/excluded letters, starts/ends with, exact targets and numeric ranges.
- Modified anagrams may add, remove, substitute or rearrange letters. Blender operations may join prefixes/suffixes, select segments, merge multiple sources, remove, reverse, rearrange or substitute selected letters.
- Saved entry fields may include title, text, numeric value/system, original source words, encoding method, explanation, notes, tags and creation/modification dates.
- The editable offline Symbolism Reference Library requires explicit approval. Candidate subjects include Biblical number symbolism, Christianity, Hermeticism, Hermetic Qabalah, alchemy, Gnosticism, Greek philosophy, historical cryptography, religious and philosophical terminology, symbols and literature. Each entry would support a name, optional number, category, description, historical context, sources, personal notes, tags and related entries. Allow manual creation/editing. Clearly label documented history, modern interpretation and speculation. Never invent sources or prepopulate unverified claims.
