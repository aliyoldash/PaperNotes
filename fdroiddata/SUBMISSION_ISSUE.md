# F-Droid submission issue text

Before posting, replace `YOUR_HOST/YOUR_USER` with the public repository path.

Suggested title: **New app: Paper Notes (com.papernotes)**

```markdown
### App information

- **Name:** Paper Notes (Türkçe: Kağıt Notlar)
- **Package:** `com.papernotes`
- **Version:** 1.3.0 (`versionCode` 4)
- **License:** GPL-3.0-or-later
- **Category:** Note
- **Source code:** https://YOUR_HOST/YOUR_USER/PaperNotes
- **Issue tracker:** https://YOUR_HOST/YOUR_USER/PaperNotes/issues
- **Release tag:** `v1.3.0` (commit `980741e4f17446bdafa2122b848f73a04f9af39e`)

### Description

Paper Notes is a fully offline, local-only notes app built with Kotlin and Jetpack Compose. It has notes, folders, checklists, bulleted and numbered lists, editable tables, archive, trash with Undo, light/dark/system appearance, five color themes, bundled fonts, eight interface languages, and share/export in plain text, Markdown, CSV, HTML and JSON.

### F-Droid readiness

- FOSS license: GPL-3.0-or-later (`LICENSE` in the repository)
- All dependencies are FOSS AndroidX/Kotlin libraries
- No ads, tracking, anti-features, or network permission; no `INTERNET` permission is declared
- No prebuilt binaries are required for the build
- Builds from a clean checkout of tag `v1.3.0` with `./gradlew assembleRelease`
- 62 JVM unit tests pass
- Fastlane metadata, 512x512 icon, screenshots, and changelog for versionCode 4 are in `fastlane/metadata/android/` (en-US and tr-TR)
- Build metadata is prepared at `fdroiddata/metadata/com.papernotes.yml` in the source repository and passes `fdroid lint com.papernotes`
- `fdroid checkupdates com.papernotes` detects version 1.3.0 (4)
```
