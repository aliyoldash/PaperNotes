# Paper Notes

A complete native Android notes app built with **Kotlin + Jetpack Compose + Material 3**, designed around a warm ivory-paper aesthetic with a sunflower-yellow accent. It feels a little like opening a well-kept paper notebook: serif headings, soft cards, a calm palette, and everything saved locally on the device.

No network permission is requested, and the app never sends anything on its own. If you choose to share a note, Android’s share sheet lets you pick the destination app.

## Highlights

- **Appearance modes — System / Light / Dark** — choose how the app looks from **Settings** in the sidebar. The choice is saved locally, applies to every screen, dialog, and system bar icon immediately, and never touches saved notes. System follows the device's light/dark setting.
- **Eight languages — English, Türkçe, العربية, ئۇيغۇرچە, 日本語, Русский, Français, Español** — switch language from the same Settings grid. Navigation, settings, empty states, buttons, editor labels, dialogs, onboarding, relative dates, and snackbar messages (including Undo) update immediately without restarting the app or losing unsaved editor state. Arabic and Uyghur switch the whole interface and exported HTML to right-to-left layout.
- **Notes list & search** — search across titles, bodies, and checklist items; pinned notes float to the top; sort by date edited, date created, or title.
- **Folders, Archive & Trash** — an "All Notes" library, user-created folders (create, rename, delete), an Archive, and a Trash with restore, delete forever, and "Empty Trash". Deleting a folder moves its notes to All Notes.
- **Note editing** — title, free-form body, and a checklist block in the same note. Checklists have tappable checkboxes, per-item delete, progress bar, **Enter to add the next item**, and **Backspace on an empty item to remove it**. Completed items get a strike-through.
- **Share & export in five formats** — share the current draft or any note card from its Share action. Pick **Plain text**, **Markdown**, **CSV** (one spreadsheet row per checklist item, ready for Google Sheets or Excel), **HTML** (a styled standalone page), or **JSON**, then choose an app in the Android share sheet. CSV and the other formats are also attached as proper cache files via `FileProvider`, so spreadsheet and document apps open them directly.
- **Create & autosave** — new notes focus the title and open the keyboard; edits autosave ~0.5 s after typing pauses, and flush on back, note switch, and app backgrounding. A small status indicator shows *Saving… / Saved on device* (localized).
- **Archive / delete with Undo** — archive, trash, restore, delete forever, empty trash, and folder deletion surface snackbars with an Undo action where practical. Snackbar messages are resolved from structured message IDs, so they appear in the currently selected language.
- **Onboarding & sample content** — first launch shows a short welcome dialog and a realistic starter notebook (welcome checklist, market list, journal entry, launch plan, reading list) across four folders. Sample note/folder content is user data and stays as written; all chrome around it is localized.
- **Thoughtful empty states** — hand-drawn Canvas illustration and context-specific copy for an empty library, empty folder, empty Archive/Trash, and no search results.
- **Adaptive layouts** — one pane on phones, list + editor on medium widths, and a three-pane folder rail + list + editor on expanded widths (≥ 1000 dp).
- **Paper details** — warm ivory surfaces, serif display type, hairline borders, rounded cards, edge-to-edge system bars, a matching warm dark theme, and a custom adaptive launcher icon. Settings use option cards that follow the same visual language; the eight language names are shown as autonyms.

## Screenshots

Captured from the debug build on an Android 15 (API 35) emulator at 1080×2400, plus a 1600×1000 dp tablet override for the three-pane layout. The 1.1.0 captures show light/dark appearance and English/Turkish; the 1.2.0 captures show the eight-language Settings grid, the share-format dialog, and the right-to-left Arabic interface.

<table>
  <tr>
    <td width="33%"><img src="docs/screenshots/onboarding.png" alt="Welcome onboarding dialog"><br><sub>First-run welcome</sub></td>
    <td width="33%"><img src="docs/screenshots/notes-list.png" alt="Notes list with pinned and recent notes"><br><sub>Notes list, pinned first</sub></td>
    <td width="33%"><img src="docs/screenshots/folders-drawer.png" alt="Folder drawer"><br><sub>Folders, archive and trash</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/checklist-editor.png" alt="Checklist editor"><br><sub>Checklist with progress</sub></td>
    <td><img src="docs/screenshots/three-pane-tablet.png" alt="Expanded three-pane layout"><br><sub>Expanded: folders + list + editor</sub></td>
    <td><img src="docs/screenshots/dark-theme.png" alt="Dark theme notes list"><br><sub>Warm dark theme</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/settings.png" alt="Settings dialog in English"><br><sub>Settings: appearance and language</sub></td>
    <td><img src="docs/screenshots/settings-turkish.png" alt="Settings dialog in Turkish"><br><sub>Türkçe arayüz: Ayarlar</sub></td>
    <td><img src="docs/screenshots/notes-turkish.png" alt="Turkish notes list"><br><sub>Türkçe not listesi</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/settings-8-languages.png" alt="Settings dialog showing eight languages"><br><sub>Eight languages, switched instantly</sub></td>
    <td><img src="docs/screenshots/share-dialog.png" alt="Share note dialog with five formats"><br><sub>Share as text, Markdown, CSV, HTML or JSON</sub></td>
    <td><img src="docs/screenshots/notes-arabic.png" alt="Arabic right-to-left notes list"><br><sub>العربية: right-to-left layout</sub></td>
  </tr>
</table>

## Screens & behaviour

| Area | What you can do |
| --- | --- |
| Sidebar | Switch between All Notes, folders, Archive, Trash. Create a folder with the folder-plus button. Rename or delete a folder from its ••• menu. Open **Settings** from the row above the "Saved on this device" footer. |
| Settings | Pick **Appearance**: System, Light, or Dark. Pick one of **eight languages** from the 2×4 grid: English, Türkçe, العربية, ئۇيغۇرچە, 日本語, Русский, Français, or Español. Changes apply immediately, including RTL layout for Arabic and Uyghur, and are persisted locally; the app's own copy, dates, and exported HTML re-render in the selected language. |
| Note list | Tap a card to open it. Use the card's ••• menu to share, pin/unpin, archive/unarchive, move to Trash, restore, or delete forever. Search filters the current collection. |
| Editor | Edit title and body; add a checklist from the "Turn this page into a checklist" button or the editor ••• / folder chip. Share the current draft (including unsaved edits) from the Share icon or ••• menu, pin from the top bar, move to a folder via the folder chip, archive or trash from •••. Trashed notes open read-only with Restore / Delete forever. |
| Share dialog | Pick **Plain text**, **Markdown**, **CSV** (spreadsheet rows with title, body, folder, updated time, item and done columns), **HTML** (styled page with escaped content and language direction), or **JSON**, then open the Android share sheet. Empty notes are not shared; if the share sheet cannot open, a localized error is shown. |
| Trash | The header trash icon empties the trash after a confirmation dialog. |
| Back | On phones, Back closes the note, then clears an active search, then exits. The folder drawer closes on Back. Settings/dialogs dismiss on Back. |

Closing a brand-new note that was left completely blank discards it, while existing notes are never silently removed. Switching theme or language never recreates the activity or mutates the notebook store, so the open note, search query, selection, and in-progress editor draft stay put.

## Design

- **Light palette** — ivory background `#F7F1E5`, paper-white surfaces `#FFFCF5`, ink `#2C261C`, soft ink `#6E6453`, hairline `#E4D9C5`, sunflower `#E9B91F` with dark `#3A2C00` text on yellow for contrast.
- **Dark palette** — warm charcoal paper `#1C1812` with the same sunflower accent.
- **Typography** — system serif for titles and headings, system sans for body and controls (`ui/theme/Type.kt`).
- **Illustration** — `PaperSheetsIllustration` and `BrandMark` are drawn with Compose `Canvas`; no bitmap assets are required.

All colors, typography, and shapes are defined in `app/src/main/java/com/papernotes/ui/theme/`.

## Architecture

```
app/src/main/java/com/papernotes/
├── MainActivity.kt               Edge-to-edge host; wires settings → theme, strings, layout direction, system bars
├── PaperNotesApplication.kt      Owns the notes repository and settings repository singletons
├── data/
│   ├── Models.kt                 @Serializable Note, ChecklistItem, Folder, NotesData, collections
│   ├── NotesCodec.kt             kotlinx.serialization JSON encode/decode (forgiving, versioned)
│   ├── NotesStore.kt             SharedPreferences store for notes with a previous-payload backup
│   ├── NotesRepository.kt        StateFlow<NotesData> + serialized writes on Dispatchers.IO
│   ├── NotesLogic.kt             Pure filtering, search, sorting, factories, checklist toggling
│   ├── SampleData.kt             First-run starter notebook
│   └── settings/
│       ├── AppSettings.kt        ThemeMode (System/Light/Dark), AppLanguage (8 languages), AppSettings
│       ├── SettingsStorage.kt    SettingsStorage boundary + SharedPreferences implementation
│       └── SettingsRepository.kt StateFlow<AppSettings>, tolerant loading, changed-key-only writes
└── ui/
    ├── NotesViewModel.kt         Single UI state, actions, undo events, draft-note handling
    ├── SettingsViewModel.kt      Exposes AppSettings and theme/language setters to Compose
    ├── PaperNotesApp.kt          Adaptive shell, drawer, snackbar host, dialogs, back handling
    ├── components/
    │   ├── FolderSidebar.kt      Library / folders / archive / trash navigation + Settings entry
    │   ├── NoteListPane.kt       Header, search, sort, note cards, empty states, FAB
    │   ├── NoteEditorPane.kt     Autosaving editor, checklist rows, top bar, placeholder
    │   ├── Dialogs.kt            Onboarding, folder name prompt, confirmation dialog
    │   ├── SettingsDialog.kt     Appearance cards and eight-language grid
    │   ├── ShareNoteDialog.kt    Format picker (text, Markdown, CSV, HTML, JSON) + share action
    │   └── PaperIllustrations.kt Canvas artwork and brand mark
    ├── export/
    │   ├── NoteExporter.kt       Pure JVM-testable renderers, CSV/HTML escaping, filenames
    │   └── AndroidNoteSharing.kt Writes cache file, FileProvider URI, ACTION_SEND chooser
    ├── i18n/
    │   ├── Strings.kt            Typed UI copy contract + LocalStrings CompositionLocal + stringsFor()
    │   ├── EnglishStrings.kt     English catalog
    │   ├── TurkishStrings.kt     Turkish catalog
    │   ├── ArabicStrings.kt      Arabic catalog (RTL)
    │   ├── UyghurStrings.kt      Uyghur catalog (RTL)
    │   ├── JapaneseStrings.kt    Japanese catalog
    │   ├── RussianStrings.kt     Russian catalog
    │   ├── FrenchStrings.kt      French catalog
    │   ├── SpanishStrings.kt     Spanish catalog
    │   ├── NotesMessage.kt       Structured snackbar messages resolved through the active Strings
    │   └── UiStrings.kt          Localized collection headers and theme labels
    ├── theme/                    Color, Type, Theme (resolves ThemeMode)
    └── util/Formatting.kt        Locale-aware relative, full and export date formatting
```

### Settings & persistence

Settings are stored separately from the notebook so appearance/language changes can never corrupt or overwrite notes:

- **`SettingsRepository`** loads `theme_mode` (`system` / `light` / `dark`) and `language` (`en` / `tr` / `ar` / `ug` / `ja` / `ru` / `fr` / `es`) from a `SettingsStorage`. Missing, unknown, or corrupted values fall back to defaults (`System`, `English`) instead of throwing. It exposes `StateFlow<AppSettings>`; each setter writes only the key that actually changed.
- **`SharedPreferencesSettingsStorage`** uses its own preferences file, `paper_notes_settings.xml`, with `commit()`. Notes remain in `paper_notes_store.xml` via `NotesStore`.
- **`SettingsViewModel`** exposes the flow to Compose. `MainActivity` collects it and provides the resolved theme (`ThemeMode.isDark()` → System uses `isSystemInDarkTheme()`, Light forces light, Dark forces dark), the matching strings catalog, the matching layout direction (`Rtl` for Arabic and Uyghur, `Ltr` otherwise), and matching light/dark system-bar icon colors.
- **Restart persistence** — the next launch reads the same preferences before composing, so the chosen theme and language are applied from the first frame.
- **Backup rules** include both `paper_notes_store.xml` and `paper_notes_settings.xml`.

### Localization strategy

All user-facing copy lives in a **typed Kotlin string catalog** rather than inline literals:

- `Strings` is an interface with one property/function per phrase; `EnglishStrings`, `TurkishStrings`, `ArabicStrings`, `UyghurStrings`, `JapaneseStrings`, `RussianStrings`, `FrenchStrings`, and `SpanishStrings` implement it. Because it is an interface, the Kotlin compiler enforces completeness — a language cannot silently omit a phrase or fall back to English.
- `LocalStrings` (`staticCompositionLocalOf`) supplies the active catalog. Selecting a language updates `SettingsRepository` → `AppSettings` → `CompositionLocalProvider`; the whole Compose tree recomposes with the new catalog instantly, with no activity recreation and no network access.
- `LocalLayoutDirection` follows the selected catalog’s `isRtl` flag, so Arabic and Uyghur mirror the whole UI, including dialogs and the share flow. Exported HTML also sets `lang` and `dir="rtl"` and right-aligns its styles.
- Parameterized phrases are functions (`searchResults(count, query)`, `checklistProgress(done, total)`, `activeNotesLine(count)`, …), so pluralization and grammar are handled naturally in each language (for example English *1 note / 2 notes*, Turkish *1 not / 2 not*, and Russian noun cases).
- `NotesViewModel` emits `NotesMessage` IDs instead of English text. `PaperNotesApp` resolves the message and its Undo label through the catalog when showing the snackbar.
- `Formatting.kt` formats relative times, dates, and export timestamps with the selected catalog's `Locale` and per-language patterns (for example English `h:mm a` / `MMMM d, yyyy 'at' h:mm a`, Turkish 24-hour `HH:mm` / `d MMMM yyyy HH:mm`, and Japanese `yyyy年M月d日 H:mm`).
- The launcher label uses Android string resources in all eight languages: `values/strings.xml` (*Paper Notes*), `values-tr/strings.xml` (*Kağıt Notlar*), `values-ar`, `values-ug`, `values-ja`, `values-ru`, `values-fr`, and `values-es`.
- Export labels (title, body, folder, updated, item, done), dates, format names, and share dialog copy come from the active catalog too, so a CSV shared in Turkish or an HTML page shared in Arabic matches the interface. The default language is **English** (preserving the original app's behavior); the launch sample notebook is user content and is not machine-translated. No new third-party dependencies are required.

### Sharing and export

- `NoteExporter` is a pure Kotlin/JVM object with no Android imports. It renders plain text, Markdown, CSV, HTML, and JSON from a `Note`, folder name, active `Strings`, and time zone. CSV quotes fields containing commas, quotes, or line breaks per RFC 4180 and writes `TRUE`/`FALSE` for checklist state; HTML escapes user content and emits a self-contained styled document; JSON uses `kotlinx.serialization` and keeps ISO timestamps plus millisecond values.
- `AndroidNoteSharing` writes the rendered file under `cache/shared_notes/`, exposes it with a non-exported `FileProvider` (`com.papernotes.fileprovider`, `res/xml/file_paths.xml`), and starts `ACTION_SEND` through the system chooser with the content as both `EXTRA_TEXT` and a read-granted `EXTRA_STREAM`. This lets spreadsheet apps receive a real `.csv` file while messaging apps can still read the text.
- Sharing is always user-initiated from the editor’s current draft (after flushing autosave) or a note card’s menu. The app has no `INTERNET` permission and no background network code.

### Persistence

Notes, folders, and the onboarding flag are stored locally as a single versioned JSON document via `kotlinx.serialization`:

- **`NotesStore`** writes to `SharedPreferences` (`paper_notes_store.xml`) using `commit()`. Before overwriting, the previous payload is copied to a backup key; loading falls back to the backup if the primary payload is missing or malformed.
- **`NotesRepository`** exposes `StateFlow<NotesData>` and serializes all mutations through a `Mutex`, writing on `Dispatchers.IO`. Disk I/O is never performed on the main thread after startup.
- **`NotesCodec`** ignores unknown keys and fills defaults for missing fields, so adding fields in a future version stays backward friendly.
- **Android backup** includes the notebook and settings preferences files (`backup_rules.xml`, `data_extraction_rules.xml`) so both can be restored by the OS without including anything unrelated.
- Room was intentionally not used: the dataset is small, and a serialized JSON document avoids annotation processing while still giving atomic snapshots, a backup copy, and easy testability.

Undo is implemented by capturing the affected note(s) before a mutation and re-applying them if the snackbar action is pressed.

## Building

Requirements:

- JDK 17 or newer (JDK 21 was used for the reference build)
- Android SDK Platform 35 and Build-Tools 35.0.0
- An `ANDROID_HOME` environment variable, or `sdk.dir=/path/to/sdk` in `local.properties`

```bash
# from the project root
export JAVA_HOME=/home/bars/.local/opt/jdk-21.0.13.1+2   # or your own JDK 17+ home
./gradlew :app:assembleDebug
```

The debug APK is written to:

```
app/build/outputs/apk/debug/app-debug.apk
```

A copy with a friendly, versioned name is also kept at:

```
dist/PaperNotes-1.2.0-debug.apk
```

Install it on a connected device or emulator with:

```bash
adb install -r dist/PaperNotes-1.2.0-debug.apk
```

### Updating an existing install

This build is **version 1.2.0 (versionCode 3)**, package `com.papernotes`. Android does not auto-update apps that were installed from a local APK; only store-distributed apps receive automatic updates. To update an existing sideloaded copy, install the new APK over the old one (tap the APK on the device, or use `adb install -r` above). Because the package name and signing key match, Android treats it as an update and keeps all notes.

If the previously installed copy was signed with a different key (another computer's debug keystore, or a release key), Android will reject the update with `INSTALL_FAILED_UPDATE_INCOMPATIBLE`. In that case the old app must be uninstalled first, which removes its local data; export/back up anything important beforehand. The debug APK here is signed with the standard Android debug key from this machine (`~/.android/debug.keystore`).

On this machine the toolchain lives outside the repository: JDK 21 at `~/.local/opt/jdk-21.0.13.1+2`, the Android SDK at `~/Android/Sdk`, and `local.properties` points Gradle at that SDK. `local.properties` is machine-specific and ignored by git. If `java` is not on your `PATH`, set `JAVA_HOME` as shown above.

## Tests

JVM unit tests cover the codec, note logic, settings persistence, localization catalogs, export renderers, and localized formatting:

```bash
export JAVA_HOME=/home/bars/.local/opt/jdk-21.0.13.1+2
./gradlew :app:testDebugUnitTest
```

- `NotesCodecTest` (4 tests) — round-trip serialization, unknown-field tolerance, default filling, and graceful handling of corrupt payloads.
- `NotesLogicTest` (12 tests) — collection scoping, pinned ordering, sort modes, case-insensitive search across title/body/checklist, blank queries, checklist toggling, preview/title fallbacks, draft emptiness, and sample-data integrity.
- `SettingsRepositoryTest` (11 tests) — default `System` + `English`, tolerant parsing and round-tripping of all eight language tags and theme keys, fallback for unknown/corrupt persisted values, loading persisted settings on creation, changed-key-only writes, no-op writes for identical selections, persistence across a new repository instance over the same storage, and proof that note payload keys (`notes_json`, `notes_json_backup`) are untouched by settings changes.
- `LocalizationTest` (12 tests) — `stringsFor()` mapping for all eight catalogs, no blank entries in any catalog, Turkish translation coverage, key settings/navigation labels differing per language, core translations in every non-English language, natural pluralization, parameterized copy, theme labels, localized collection titles/subtitles, `NotesMessage` resolution, RTL flags for Arabic/Uyghur, and locale tags.
- `NoteExporterTest` (10 tests) — plain text metadata and checklist state, Markdown headings/tasks, RFC-style CSV quoting and spreadsheet rows (including notes without checklists), HTML escaping and checklist table, Arabic RTL HTML, valid JSON booleans, localized labels and dates in Turkish, every language exporting every format with matching HTML direction, and filename sanitization.
- `FormattingTest` (3 tests) — English relative times and edited/deleted lines, Turkish relative times (including 24-hour clock and Turkish month names), and localized date-time lines using a fixed UTC zone.

### Verification for this change

Run on this machine with JDK 21:

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug :app:lintDebug
```

Result: `BUILD SUCCESSFUL`. All **52 unit tests** passed (0 failures, 0 errors, 0 skipped), Android lint completed, and `app/build/outputs/apk/debug/app-debug.apk` was produced and copied to `dist/PaperNotes-1.2.0-debug.apk`.

A visual and interaction pass was also performed on an Android 15 (API 35) emulator:

- Opened the share dialog from the editor, selected **Tablo (CSV)**, and opened the system share chooser. The generated `cache/shared_notes/Saturday market.csv` was verified to contain the Turkish header (`Başlık,Metin,Klasör,Güncellendi,Öğe,Tamamlandı`) and one row per checklist item with `TRUE`/`FALSE` states.
- Opened Settings and verified the 2×4 grid for all eight languages, then switched to العربية; the entire interface mirrored to right-to-left immediately, including the settings dialog, notes list, menus, and localized dates.
- The earlier 1.1.0 appearance check also confirmed instant theme/language switching and that settings persist across force-stop/relaunch in `paper_notes_settings.xml` while notes remain separate in `paper_notes_store.xml`.

## F-Droid

This project is prepared for submission to F-Droid:

- `LICENSE` — GNU General Public License v3.0 or later (`GPL-3.0-or-later`).
- `fastlane/metadata/android/` — localized store metadata:
  - `en-US/` and `tr-TR/`: title, short description, full description, and the `1.2.0` (`3.txt`) changelog
  - `en-US/images/icon.png` — 512×512 store icon
  - `en-US/images/phoneScreenshots/` and `tenInchScreenshots/` — screenshots
- `fdroiddata/metadata/com.papernotes.yml` — ready-to-use F-Droid build metadata draft for the `fdroiddata` repository.
- The release source commit is tagged `v1.2.0` and includes `fastlane/` metadata so F-Droid can read it directly from the tagged revision.

F-Droid builds the app from source with `gradle assembleRelease` (the Gradle task for `gradle: [yes]`), signs it with the F-Droid signing key, and publishes it. The locally built release APK (`app/build/outputs/apk/release/app-release-unsigned.apk`) is unsigned and is not needed for submission.

F-Droid only builds from a public, unauthenticated source repository. To submit:

1. Create a public repository on GitHub, GitLab, Codeberg, or another host and push this repository with tags:

   ```bash
   git remote add origin https://YOUR_HOST/YOUR_USER/PaperNotes.git
   git push -u origin main --tags
   ```

2. Replace `YOUR_HOST/YOUR_USER` in `fdroiddata/metadata/com.papernotes.yml` with the public repository path. If the repository is not on GitHub, also adjust the `SourceCode` and `IssueTracker` URLs.
3. Fork `https://gitlab.com/fdroid/fdroiddata`, copy the metadata file to `metadata/com.papernotes.yml`, and open a merge request titled `New App: com.papernotes`. Alternatively, open a submission issue at `https://gitlab.com/fdroid/rfp/issues` with the public repository URL.

No anti-features apply: the app has no ads, tracking, network access, non-free dependencies, or non-free assets.

## License

Copyright (C) 2026 Paper Notes contributors.

Paper Notes is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

Paper Notes is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the `LICENSE` file for the full text of the GNU General Public License.

## Technical details

- Package: `com.papernotes`
- Version: 1.2.0 (versionCode 3)
- min SDK 26 (Android 8.0), target/compile SDK 35
- Kotlin 2.0.21, Android Gradle Plugin 8.7.3, Gradle 8.9
- Jetpack Compose BOM 2024.10.01, Material 3, Material Icons Extended
- `kotlinx.serialization-json` 1.7.3, Kotlin Coroutines 1.9.0
- AndroidX Core `FileProvider` for read-granted cache exports; no runtime network APIs and no `INTERNET` permission in the manifest

## Possible next steps

- Rich text (headings, bold/italic) and inline images
- Import notes from JSON or plain text, and save exports to a user-chosen document location via the system document picker
- Drag-and-drop reordering and swipe actions on list cards
- Home-screen widget or Quick Settings tile for a new note
- Instrumented Compose UI tests on an emulator (including pixel-level checks for all eight languages, both text directions, and both themes)
- Additional language catalogs implementing the `Strings` interface
