# F-Droid submission issue text

Suggested title: **New app: Paper Notes (com.papernotes)**

```markdown
### App information

- **Name:** Paper Notes (Türkçe: Kağıt Notlar)
- **Package:** `com.papernotes`
- **Version:** 1.3.1 (`versionCode` 5)
- **License:** GPL-3.0-or-later
- **Category:** Note
- **Source code:** https://github.com/aliyoldash/PaperNotes
- **Issue tracker:** https://github.com/aliyoldash/PaperNotes/issues
- **Release tag:** `v1.3.1` (commit `faccbb0855ba459a4e6bb024b30cf0fb4de590c0`)

### Description

Paper Notes is a fully offline, local-only notes app built with Kotlin and Jetpack Compose. It has notes, folders, checklists, bulleted and numbered lists, editable tables, archive, trash with Undo, light/dark/system appearance, five color themes, bundled fonts, eight interface languages, and share/export in plain text, Markdown, CSV, HTML and JSON.

### F-Droid readiness

- FOSS license: GPL-3.0-or-later (`LICENSE` in the repository)
- All dependencies are FOSS AndroidX/Kotlin libraries
- No ads, tracking, anti-features, or network permission; no `INTERNET` permission is declared
- No prebuilt binaries are required for the build
- Builds from a clean checkout of tag `v1.3.1` with `./gradlew assembleRelease`
- 62 JVM unit tests pass
- Fastlane metadata, 512x512 icon, screenshots, and changelog for versionCode 5 are in `fastlane/metadata/android/` (en-US and tr-TR)
- Build metadata is prepared at `fdroiddata/metadata/com.papernotes.yml` in the source repository and passes `fdroid lint com.papernotes`
- `fdroid checkupdates com.papernotes` detects version 1.3.1 (5)
```
