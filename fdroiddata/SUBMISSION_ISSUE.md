# F-Droid submission issue text

Suggested title: **New app: Paper Notes (com.papernotes)**

```markdown
### App information

- **Name:** Paper Notes (Türkçe: Kağıt Notlar)
- **Package:** `com.papernotes`
- **Version:** 1.3.2 (`versionCode` 6)
- **License:** GPL-3.0-or-later
- **Category:** Note
- **Source code:** https://github.com/aliyoldash/PaperNotes
- **Issue tracker:** https://github.com/aliyoldash/PaperNotes/issues
- **Release tag:** `v1.3.2` (commit `90a8e75ded2f47594b0366ad7ea9bd45ae6808ec`)

### Description

Paper Notes is a fully offline, local-only notes app for Android built with Kotlin and Jetpack Compose. It has notes, folders, tags and tag filters, checklists, bulleted and numbered lists, editable tables, inline captioned images, starter templates, manual ordering, duplicate, local reminders with a home-screen widget and Quick Settings tile, a light Markdown formatting bar with undo/redo, archive, trash with Undo, whole-notebook JSON backup export/import, light/dark/system appearance, six color themes, four text sizes, bundled fonts, eight interface languages, and share/export in plain text, Markdown, CSV, HTML and JSON.

### F-Droid readiness

- FOSS license: GPL-3.0-or-later (`LICENSE` in the repository)
- All dependencies are FOSS AndroidX/Kotlin libraries
- No ads, tracking, anti-features, or network permission; no `INTERNET` permission is declared
- No prebuilt binaries are required for the build
- Builds from a clean checkout of tag `v1.3.2` with `./gradlew assembleRelease`
- 76 JVM unit tests pass
- Fastlane metadata, 512x512 icon, screenshots, and changelog for versionCode 6 are in `fastlane/metadata/android/` (en-US and tr-TR)
- Build metadata is prepared at `fdroiddata/metadata/com.papernotes.yml` in the source repository and passes `fdroid lint com.papernotes`
- `fdroid checkupdates com.papernotes` detects version 1.3.2 (6)
```
