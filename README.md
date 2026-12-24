# Paper Notes

A complete offline notes app for **Android and desktop (Linux, Windows, macOS)** built with **Kotlin + Jetpack Compose + Material 3**, designed around a warm ivory-paper aesthetic with a sunflower-yellow accent. Tags, images, reminders, templates, six color themes, and local JSON backup round out a calm notebook that works the same on every platform. It feels a little like opening a well-kept paper notebook: serif headings, soft cards, a calm palette, curated color themes, selectable bundled fonts, and everything saved locally on the device.

No network permission is requested, and the app never sends anything on its own. If you choose to share a note, the platform share/save dialog lets you pick the destination app.

## Highlights

- **Appearance, color themes, text size & fonts** — choose **System / Light / Dark** appearance, one of six **color themes** (**Paper**, **Gruvbox**, **Dracula**, **Nord**, **Solarized**, **Everforest**), a **text size** (**Small**, **Default**, **Large**, **Extra large**), and a bundled **font** (**Default**, **Inter**, **Lora**, **Poppins**, **JetBrains Mono**) from **Settings** in the sidebar. Every choice is saved locally, applies to every screen, dialog, editor block, and system bar icon immediately, and never touches saved notes. System appearance follows the device's light/dark setting.
- **Eight languages — English, Türkçe, العربية, ئۇيغۇرچە, 日本語, Русский, Français, Español** — switch language from the same Settings grid. Navigation, settings, empty states, buttons, editor labels, dialogs, onboarding, relative dates, and snackbar messages (including Undo) update immediately without restarting the app or losing unsaved editor state. Arabic and Uyghur switch the whole interface and exported HTML to right-to-left layout.
- **Notes list, tags, search & sorting** — search across titles, bodies, checklists, bulleted/numbered lists, table cells, and tags; filter with tag chips; pinned notes float to the top; sort by date edited, date created, title, or **Manual** order. In Manual sort, drag handles and **Move up / Move down** reorder cards. Note cards show checklist progress, tags, image counts, and summary badges for bulleted lists, numbered lists, and tables.
- **Templates & duplicate** — create from **Blank**, **Meeting**, **Shopping**, **Journal**, or **Project** templates from the list header, pre-filling the current folder. Duplicate any note (with an Undo action) including its images and tags.
- **Folders, Archive & Trash** — an "All Notes" library, user-created folders (create, rename, delete), an Archive, and a Trash with restore, delete forever, and "Empty Trash". Deleting a folder moves its notes to All Notes.
- **Note editing** — title, free-form body, checklist, bulleted list, numbered list, editable table, tags, images, and reminder in the same note. Add blocks from the compact **Add a block** bar (**Checklist / Bullets / Numbered / Table / Image**). The formatting bar toggles **heading**, **bold**, **italic**, and **strikethrough** with live Markdown styling and toolbar **Undo / Redo** (plus desktop `Ctrl+Z`, `Ctrl+Shift+Z`, `Ctrl+Y`). Checklists have tappable checkboxes, per-item delete, progress bar, **Enter to add the next item**, and **Backspace on an empty item to remove it**; completed items get a strike-through. Bulleted and numbered lists support Enter/Backspace and reordering. Tables start with an editable header row and three columns; add rows or columns, remove rows and columns, reorder rows, and edit cells inline (the first row is styled as the header).
- **Inline images** — pick a PNG/JPEG/WebP/GIF/BMP from the native file picker; large images are resized to 1600 px and stored inline as compressed JPEG base64 inside the note, with an optional caption. Images render offline on Android and desktop, travel with backups, and are included in Markdown (`![caption](data:...)`), HTML (`<figure><img>`), JSON (`images` array), and captions in text/CSV exports.
- **Tags & local reminders** — add tags in the editor; tags appear on cards and in the tag filter bar, and are searchable. Set a reminder (in 1 hour, 3 hours, tomorrow at 9:00, or in 1 week) or clear it. Android schedules local `AlarmManager` notifications (requesting notification permission) and restores them after reboot/update; desktop schedules a local timer and shows a tray notification or beep while the app is open. No cloud or network service is involved.
- **Share & export in five formats** — share the current draft or any note card from its Share action. Pick **Plain text**, **Markdown**, **CSV**, **HTML** (a styled standalone page), or **JSON**, then choose an app in the share sheet or save via the desktop save dialog. Checklists, bulleted lists, numbered lists, tables, tags, and image captions/data are included as appropriate: lists render as native lists, Markdown uses `-` / `1.` items, pipe tables and embedded data-URI images, HTML renders `<ul>`, `<ol>`, `<table>`, `<figure>` and a styled page, and JSON includes structured `checklist`, `bullets`, `numbered`, `table`, `tags`, and `images` arrays. For a note with a table, CSV writes the table rows directly (first row as header) followed by tag/image rows; checklist-only and body-only notes keep the original CSV layout with title, body, folder, updated time, item, and done columns. All Android formats attach as proper cache files via `FileProvider`.
- **Whole-notebook backup & restore** — Settings has **Export backup** and **Import backup** buttons using the native Android document picker or desktop file dialog. Backups are a single JSON file of notes, folders, images, tags, reminders, archive/trash state, and appearance-independent notebook data. Importing merges notes and folders into the current notebook, matching folders by name and de-duplicating colliding note IDs so existing notes are never overwritten.
- **Local Android extras** — a home-screen widget shows the latest active note, its preview, a note count, and a **+** shortcut for a new note; a Quick Settings tile opens a blank note immediately. Reminder notifications open the relevant note when tapped.
- **Create & autosave** — new notes focus the title and open the keyboard; edits autosave ~0.5 s after typing pauses, and flush on back, note switch, and app backgrounding. A small status indicator shows *Saving… / Saved on device* (localized).
- **Archive / delete with Undo** — archive, trash, restore, delete forever, empty trash, duplicate, and folder deletion surface snackbars with an Undo action where practical. Snackbar messages are resolved from structured message IDs, so they appear in the currently selected language.
- **Onboarding & sample content** — first launch shows a short welcome dialog and a realistic starter notebook (welcome checklist, market list, journal entry, launch plan, reading list) across four folders. Sample note/folder content is user data and stays as written; all chrome around it is localized.
- **Thoughtful empty states** — hand-drawn Canvas illustration and context-specific copy for an empty library, empty folder, empty Archive/Trash, and no search results.
- **Adaptive layouts** — one pane on phones, list + editor on medium widths, and a three-pane folder rail + list + editor on expanded widths (≥ 1000 dp).
- **Paper details** — warm ivory surfaces, serif display type, hairline borders, rounded cards, edge-to-edge system bars, a matching warm dark theme, six curated light/dark palettes, four text sizes, selectable bundled OFL fonts, a home-screen widget, and a custom adaptive launcher icon. Settings use option cards, palette swatches, and live font previews that follow the same visual language; the eight language names are shown as autonyms.

## Screenshots

Captured from the debug build on an Android 15 (API 35) emulator at 1080×2400, plus a 1600×1000 dp tablet override for the three-pane layout. The 1.1.0 captures show light/dark appearance and English/Turkish; the 1.2.0 captures show the eight-language Settings grid, the share-format dialog, and the right-to-left Arabic interface; the 1.3.0 captures show the rich editor blocks, color themes and bundled fonts, and the right-to-left Arabic editor.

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
  <tr>
    <td><img src="docs/screenshots/editor-blocks.png" alt="Note editor with bulleted list, numbered list and table"><br><sub>Rich editor blocks: bullets, numbered items, table</sub></td>
    <td><img src="docs/screenshots/settings-themes-fonts.png" alt="Settings with color themes and bundled fonts"><br><sub>Color themes and bundled fonts</sub></td>
    <td><img src="docs/screenshots/editor-arabic.png" alt="Arabic right-to-left editor with rich blocks"><br><sub>العربية: RTL rich editor</sub></td>
  </tr>
</table>

## Screens & behaviour

| Area | What you can do |
| --- | --- |
| Sidebar | Switch between All Notes, folders, Archive, Trash. Create a folder with the folder-plus button. Rename or delete a folder from its ••• menu. Open **Settings** from the row above the "Saved on this device" footer. |
| Settings | Pick **Appearance** (System, Light, Dark), a **Color theme** (Paper, Gruvbox, Dracula, Nord, Solarized, Everforest), a **Text size** (Small, Default, Large, Extra large), a **Font** (Default, Inter, Lora, Poppins, JetBrains Mono), one of **eight languages**, or use **Export backup / Import backup** for the whole notebook JSON. Changes apply immediately, including text scaling and RTL layout for Arabic and Uyghur, and are persisted locally; the app's own copy, dates, and exported HTML re-render in the selected language. |
| Note list | Tap a card to open it. Cards show checklist progress, tags, image counts, and summary badges for bulleted lists, numbered lists, and tables. Use the header icon to create from a template, tag chips to filter, and the sort menu for Edited / Created / Title / Manual. In Manual order drag the handle or use **Move up / Move down**; the card ••• menu also offers share, duplicate, pin/unpin, archive/unarchive, move to Trash, restore, or delete forever. Search filters titles, bodies, checklists, lists, tables, and tags. |
| Editor | Edit title, body, checklist, bulleted/numbered lists, table, tags, images, and reminders. The formatting bar adds heading/bold/italic/strike and undo/redo; **Add a block** adds checklist, bullets, numbered, table, or image blocks. Enter/Backspace flows work in list items; tables support adding/removing columns and rows plus row reordering; images can be added, captioned, or removed. Share the current draft (including unsaved edits) from the Share icon or ••• menu, duplicate from •••, pin from the top bar, move to a folder via the folder chip, archive or trash from •••. Trashed notes open read-only with Restore / Delete forever. |
| Share dialog | Pick **Plain text**, **Markdown** (with pipe tables and embedded images), **CSV** (table rows directly when a table is present; otherwise spreadsheet rows with title, body, folder, updated time, item and done columns; tags and image captions appended), **HTML** (styled page with escaped content, lists/tables, images, tags, and language direction), or **JSON** (including lists, tables, tags, and base64 images), then share or save. Empty notes are not shared; if sharing fails, a localized error is shown. |
| Backup | In Settings, **Export backup** writes a JSON snapshot through the native document picker/file dialog; **Import backup** reads a backup and merges its notes/folders into the local notebook. |
| Android extras | Pin the Paper Notes widget to see the latest active note and add a new one with **+**; add the Quick Settings tile to jump straight to a blank note. Reminder notifications open the referenced note. |
| Trash | The header trash icon empties the trash after a confirmation dialog. |
| Back | On phones, Back closes the note, then clears an active search, then exits. The folder drawer closes on Back. Settings/dialogs dismiss on Back. |

Closing a brand-new note that was left completely blank (no title, body, checklist, bulleted/numbered item, or table cell) discards it, while existing notes are never silently removed. Switching theme, font, or language never recreates the activity or mutates the notebook store, so the open note, search query, selection, and in-progress editor draft stay put.

## Design

- **Light palette (Paper)** — ivory background `#F7F1E5`, paper-white surfaces `#FFFCF5`, ink `#2C261C`, soft ink `#6E6453`, hairline `#E4D9C5`, sunflower `#E9B91F` with dark `#3A2C00` text on yellow for contrast.
- **Dark palette (Paper)** — warm charcoal paper `#1C1812` with the same sunflower accent.
- **Color themes** — **Paper** is the default; **Gruvbox**, **Dracula**, **Nord**, **Solarized**, and **Everforest** each define complete light and dark color schemes, so a chosen theme works with System, Light, and Dark appearance. Surfaces are derived with Material 3 tonal roles, and all palettes live in `ui/theme/Color.kt`.
- **Typography** — by default, system serif for titles and headings and system sans for body and controls. Settings can switch the whole app to bundled **Inter** (variable sans), **Lora** (variable serif), **Poppins** (static sans), or **JetBrains Mono** (variable monospace), and scale text globally with **Small / Default / Large / Extra large**. Font families are resolved in `ui/theme/Type.kt`; font files are in `app/src/main/res/font/` and their SIL Open Font License texts are in `licenses/fonts/`. Light Markdown formatting in the editor is rendered live without changing the stored text or cursor offsets.
- **Illustration** — `PaperSheetsIllustration` and `BrandMark` are drawn with Compose `Canvas`; no bitmap assets are required.

All colors, typography, and shapes are defined in `app/src/main/java/com/papernotes/ui/theme/`.

## Architecture

```
app/src/main/java/com/papernotes/
├── MainActivity.kt               Edge-to-edge host; wires settings → theme, strings, text scale, hooks, widget/tile/reminder intents
├── AndroidPlatformHooks.kt       Android image picker/resizer, JSON backup document picker, AlarmManager reminders, boot reschedule
├── NotesWidgetProvider.kt        Home-screen widget: latest note, count, quick new-note button
├── NoteQuickTileService.kt       Quick Settings tile that opens a blank note
├── PaperNotesApplication.kt      Owns the notes repository and settings repository singletons
├── data/
│   ├── Models.kt                 @Serializable Note (body, checklist, bullets, numbered, tableRows, images, tags, reminderAt, sortOrder), NoteImage, ChecklistItem, TextItem, TableRow, NoteContent, Folder, NotesData, collections
│   ├── NotesCodec.kt             kotlinx.serialization JSON encode/decode (forgiving, versioned)
│   ├── NotesStore.kt             SharedPreferences store with previous-payload backup; updates widget after save
│   ├── NotesRepository.kt        StateFlow<NotesData> + serialized writes on Dispatchers.IO
│   ├── NotesLogic.kt             Pure filtering, tag search/counts, sorting (incl. Manual), backup merge, factories, checklist toggling
│   ├── NoteTemplates.kt          Blank/Meeting/Shopping/Journal/Project templates and NotesBackup encode/decode
│   ├── SampleData.kt             First-run starter notebook
│   └── settings/
│       ├── AppSettings.kt        ThemeMode (System/Light/Dark), AppTheme (Paper/Gruvbox/Dracula/Nord/Solarized/Everforest), AppFont, AppTextScale (Small/Default/Large/Extra large), AppLanguage (8 languages), AppSettings
│       ├── SettingsStorage.kt    SettingsStorage boundary + SharedPreferences implementation
│       └── SettingsRepository.kt StateFlow<AppSettings>, tolerant loading, changed-key-only writes
└── ui/
    ├── NotesViewModel.kt         Single UI state, actions, undo events, draft-note handling
    ├── SettingsViewModel.kt      Exposes AppSettings and theme/font/language setters to Compose
    ├── PaperNotesApp.kt          Adaptive shell, drawer, snackbar host, reminder scheduling effect, backup/template dialogs, back handling
    ├── components/
    │   ├── FolderSidebar.kt      Library / folders / archive / trash navigation + Settings entry
    │   ├── NoteListPane.kt       Header, templates, search, tag chips, sort incl. Manual, cards with tags/images/rich badges, drag/up-down reorder, FAB
    │   ├── NoteEditorPane.kt     Autosaving editor: formatting bar + Markdown styling, undo/redo, lists/tables (column removal, row reorder), inline images, tags, reminders, add-block bar
    │   ├── Reorder.kt            Compact drag handle reused by cards, list rows, and table rows
    │   ├── MarkdownVisualTransformation.kt Live formatting of headings/bold/italic/strike with identity offsets
    │   ├── Dialogs.kt            Onboarding, folder prompts, template picker, confirmations
    │   ├── SettingsDialog.kt     Appearance cards, six theme swatches, font previews, text size, backup buttons, eight-language grid
    │   ├── ShareNoteDialog.kt    Format picker (text, Markdown, CSV, HTML, JSON) + share action
    │   └── PaperIllustrations.kt Canvas artwork and brand mark
    ├── export/
    │   ├── NoteExporter.kt       Pure JVM-testable renderers incl. tags/images/Markdown HTML, CSV/HTML escaping, filenames
    │   └── AndroidNoteSharing.kt Writes cache file, FileProvider URI, ACTION_SEND chooser
    ├── backup/                   BackupSupport Compose local hook (JSON export/import)
    ├── media/                    ImageSupport Compose local hook (pick/resize/decode inline images)
    ├── reminders/                ReminderScheduler Compose local hook (schedule/cancel local reminders)
    ├── util/Markdown.kt          Lightweight Markdown stripping and HTML rendering for previews/exports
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
    ├── theme/                    Color (paper + six theme presets, colorSchemeFor), Type (bundled fonts, paperTypography), Theme (resolves ThemeMode + AppTheme + AppFont + AppTextScale)
    └── util/Formatting.kt        Locale-aware relative, full and export date formatting

app/src/main/res/font/             Bundled OFL font files (Inter, Lora, Poppins, JetBrains Mono)
licenses/fonts/                    SIL Open Font License texts for the bundled fonts
```

### Settings & persistence

Settings are stored separately from the notebook so appearance/language changes can never corrupt or overwrite notes:

- **`SettingsRepository`** loads `theme_mode` (`system` / `light` / `dark`), `theme_palette` (`paper` / `gruvbox` / `dracula` / `nord` / `solarized` / `everforest`), `font_family` (`default` / `inter` / `lora` / `poppins` / `jetbrains_mono`), `text_scale` (`small` / `default` / `large` / `extra_large`), and `language` (`en` / `tr` / `ar` / `ug` / `ja` / `ru` / `fr` / `es`) from a `SettingsStorage`. Missing, unknown, or corrupted values fall back to defaults (`System`, `Paper`, `Default` font, `Default` text size, `English`) instead of throwing. It exposes `StateFlow<AppSettings>`; each setter writes only the key that actually changed.
- **`SharedPreferencesSettingsStorage`** uses its own preferences file, `paper_notes_settings.xml`, with `commit()`. Notes remain in `paper_notes_store.xml` via `NotesStore`.
- **`SettingsViewModel`** exposes the flow to Compose. `MainActivity` collects it and provides the resolved color scheme (`ThemeMode.isDark()` → System uses `isSystemInDarkTheme()`, Light forces light, Dark forces dark, then `colorSchemeFor(settings.theme, darkTheme)`), the typography (`paperTypography(settings.font)`), the text scale (`AppTextScale.scale` applied through `LocalDensity`), the matching strings catalog, the matching layout direction (`Rtl` for Arabic and Uyghur, `Ltr` otherwise), and matching light/dark system-bar icon colors.
- **Restart persistence** — the next launch reads the same preferences before composing, so the chosen appearance, color theme, font, text size, and language are applied from the first frame.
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
- Export labels (title, body, folder, updated, item, done, list headings, table), dates, format names, and share dialog copy come from the active catalog too, so a CSV shared in Turkish or an HTML page shared in Arabic matches the interface. Editor block labels, table controls, summary badges, and Settings copy for color themes and fonts are also part of `Strings` in all eight catalogs, and `LocalizationTest` checks key parity and untranslated strings. The default language is **English** (preserving the original app's behavior); the launch sample notebook is user content and is not machine-translated. No new third-party dependencies are required beyond AndroidX/Material Icons already used; bundled fonts are local resources.

### Sharing and export

- `NoteExporter` is a pure Kotlin/JVM object with no Android imports. It renders plain text, Markdown, CSV, HTML, and JSON from a `Note`, folder name, active `Strings`, and time zone, covering body text, checklists, bulleted lists, numbered lists, and tables. Plain text and Markdown section headings are localized; Markdown renders bullet/numbered items and pipe tables; HTML escapes user content and emits `<ul>`, `<ol>`, and a styled `<table>` in a self-contained document with the selected language direction; JSON uses `kotlinx.serialization` and includes `bullets`, `numbered`, and `table` alongside checklist/timestamps. CSV quotes fields containing commas, quotes, or line breaks per RFC 4180 and writes `TRUE`/`FALSE` for checklist state. When a note contains table rows, CSV for that note is the table itself (first row as header, blank trailing cells trimmed for rendering as blanks); notes without a table keep the `Title,Body,Folder,Updated,Item,Done` layout.
- `AndroidNoteSharing` writes the rendered file under `cache/shared_notes/`, exposes it with a non-exported `FileProvider` (`com.papernotes.fileprovider`, `res/xml/file_paths.xml`), and starts `ACTION_SEND` through the system chooser with the content as both `EXTRA_TEXT` and a read-granted `EXTRA_STREAM`. This lets spreadsheet apps receive a real `.csv` file while messaging apps can still read the text.
- Sharing is always user-initiated from the editor’s current draft (after flushing autosave) or a note card’s menu. The app has no `INTERNET` permission and no background network code.

### Persistence

Notes, folders, and the onboarding flag are stored locally as a single versioned JSON document via `kotlinx.serialization`. Notes include optional structured block, image, tag, reminder, and manual-order fields (`bullets`, `numbered`, `tableRows`, `images`, `tags`, `reminderAt`, `sortOrder`); documents written by earlier versions load without migration because missing fields default to empty lists, empty tags, no reminder, and order `0`.

- **`NotesStore`** writes to `SharedPreferences` (`paper_notes_store.xml`) using `commit()`. Before overwriting, the previous payload is copied to a backup key; loading falls back to the backup if the primary payload is missing or malformed.
- **`NotesRepository`** exposes `StateFlow<NotesData>` and serializes all mutations through a `Mutex`, writing on `Dispatchers.IO`. Disk I/O is never performed on the main thread after startup.
- **`NotesCodec`** ignores unknown keys and fills defaults for missing fields, so adding fields in a future version stays backward friendly.
- **Android backup** includes the notebook and settings preferences files (`backup_rules.xml`, `data_extraction_rules.xml`) so both can be restored by the OS without including anything unrelated.
- Room was intentionally not used: the dataset is small, and a serialized JSON document avoids annotation processing while still giving atomic snapshots, a backup copy, and easy testability.

Undo is implemented by capturing the affected note(s) before a mutation and re-applying them if the snackbar action is pressed.

## Building

Requirements:

- JDK 17 or newer (JDK 21 was used for the reference build)
- Android SDK Platform 36 and Build-Tools 36.0.0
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
dist/PaperNotes-1.3.2-debug.apk
```

Install it on a connected device or emulator with:

```bash
adb install -r dist/PaperNotes-1.3.2-debug.apk
```

### Updating an existing install

This build is **version 1.3.2 (versionCode 6)**, package `com.papernotes`. Android does not auto-update apps that were installed from a local APK; only store-distributed apps receive automatic updates. To update an existing sideloaded copy, install the new APK over the old one (tap the APK on the device, or use `adb install -r` above). Because the package name and signing key match, Android treats it as an update and keeps all notes.

If the previously installed copy was signed with a different key (another computer's debug keystore, or a release key), Android will reject the update with `INSTALL_FAILED_UPDATE_INCOMPATIBLE`. In that case the old app must be uninstalled first, which removes its local data; export/back up anything important beforehand. The debug APK here is signed with the standard Android debug key from this machine (`~/.android/debug.keystore`).

On this machine the toolchain lives outside the repository: JDK 21 at `~/.local/opt/jdk-21.0.13.1+2`, the Android SDK at `~/Android/Sdk`, and `local.properties` points Gradle at that SDK. `local.properties` is machine-specific and ignored by git. If `java` is not on your `PATH`, set `JAVA_HOME` as shown above.

## Desktop builds (Windows, macOS, Linux)

The same shared Compose UI also runs as a desktop JVM app through Compose Multiplatform 1.7.3. The `desktop` module reuses the pure-Kotlin data layer and Compose screens from `app/src/main/java` and supplies only the platform edges:

- **Storage:** `NotesStore` writes `notes.json` with a `notes.backup.json` fallback in the user data directory; `DesktopSettingsStorage` writes `settings.properties` in the same directory (kept separate from notes). Linux uses `~/.local/share/papernotes` (Flatpak sandbox: `~/.var/app/com.papernotes.PaperNotes/data/papernotes`), macOS `~/Library/Application Support/PaperNotes`, Windows `%APPDATA%\PaperNotes`.
- **Export/share:** the share dialog offers Plain text, Markdown, CSV, HTML, and JSON, then writes the selected format through the native save dialog; clipboard copy still works.
- **Images & backup:** native AWT file dialogs pick images (resized to 1600 px JPEG via ImageIO, rendered through Skia) and export/import the whole-notebook JSON backup.
- **Reminders:** `DesktopReminderScheduler` uses a local scheduled executor timer and shows a system-tray notification (or beep fallback) while the desktop app is open.
- **Shortcuts & navigation:** `Ctrl+N` creates a blank note, `Ctrl+F` focuses search, narrow windows support back navigation with `Esc` or `Alt+Left`.
- **Fonts and theme:** Inter, Lora, Poppins, and JetBrains Mono are bundled as static desktop font files; all six palettes, four text sizes, light/dark/system mode, all eight languages, RTL, lists, checklists, numbered lists, tables, images, tags, reminders, and backups work offline with no network permissions.

Run the desktop app locally on Linux/macOS/Windows:

```bash
export JAVA_HOME=/home/bars/.local/opt/jdk-21.0.13.1+2   # JDK 17+ works too
./gradlew :desktop:run -PdesktopOnly
```

`-PdesktopOnly` skips configuring the Android app, so a machine without the Android SDK can build desktop targets. Packaging commands (run on the matching host OS):

| Host | Command | Output |
| --- | --- | --- |
| Linux | `./gradlew :desktop:packageDeb :desktop:packageRpm :desktop:createDistributable -PdesktopOnly` | `desktop/build/compose/binaries/main/{deb,rpm,app}/` |
| Linux extra | `./packaging/linux/stage-release.sh` | `dist/PaperNotes-1.3.2-linux-x64.tar.gz` |
| Linux AppImage | `./packaging/appimage/build-appimage.sh` | `dist/PaperNotes-1.3.2-linux-x64.AppImage` |
| Arch Linux | `(cd packaging/arch && makepkg -si)` | `papernotes-bin-1.3.2-1-x86_64.pkg.tar.zst` |
| Windows | `./gradlew :desktop:createDistributable :desktop:packageMsi -PdesktopOnly` | `app/`, `msi/` |
| macOS | `./gradlew :desktop:packageDmg :desktop:createDistributable -PdesktopOnly` | `dmg/`, `app/` |

Linux package formats:

- **AppImage** (`PaperNotes-1.3.2-linux-x64.AppImage`): single portable file with the bundled runtime; `chmod +x` and run. `packaging/appimage/build-appimage.sh` assembles the AppDir and downloads `appimagetool` on first use.
- **Arch Linux** (`PaperNotes-1.3.2-linux-x64.pkg.tar.zst`): built from `packaging/arch/PKGBUILD` as the `papernotes-bin` package; install with `sudo pacman -U PaperNotes-1.3.2-linux-x64.pkg.tar.zst`. It installs the app image under `/opt/papernotes`, symlinks `/usr/bin/papernotes`, and adds the `.desktop` entry, AppStream metainfo, hicolor icons, and license. `makepkg -si` in `packaging/arch` downloads the exact release tarball named in the PKGBUILD and verifies its SHA-256.
- **Flatpak** (`PaperNotes-1.3.2-linux-x64.flatpak`): app ID `com.papernotes.PaperNotes`, runtime `org.gnome.Platform//51` from Flathub. Install with `flatpak install --user flathub org.gnome.Platform//51`, then `flatpak install --user ./PaperNotes-1.3.2-linux-x64.flatpak`; run with `flatpak run com.papernotes.PaperNotes`. Sandbox permissions: X11 + Wayland, shared IPC, DRI device, and `home` filesystem access for the GTK save dialog — no network permission. Notes stay in `~/.var/app/com.papernotes.PaperNotes/data/papernotes`. Manifest: `packaging/flatpak/com.papernotes.PaperNotes.yml`.
- **Portable tarball** (`PaperNotes-1.3.2-linux-x64.tar.gz`): contains `PaperNotes/` (bin + bundled runtime), `share/` desktop metadata/icons/AppStream data, and `LICENSE`; it is also the input archive for the Arch and Flatpak packages.

Packaged desktop downloads (`.deb`, `.pkg.tar.zst`, `.rpm`, `.tar.gz`, `.AppImage`, `.flatpak`, `.msi`, `.zip`, `.dmg`, and architecture-specific macOS archives) are attached to the [GitHub Release for v1.3.2](https://github.com/aliyoldash/PaperNotes/releases/tag/v1.3.2). The `.github/workflows/desktop.yml` workflow builds them on Ubuntu, Arch Linux (Docker), Flatpak, Windows, and macOS runners (arm64 and Intel) and uploads them plus `SHA256SUMS.txt` whenever a `v*` tag is pushed, or on manual dispatch with a release tag.

The desktop packages are built without commercial code-signing or Apple notarization certificates: Windows SmartScreen and macOS Gatekeeper will block an unidentified developer until the maintainer adds their own signing credentials. On macOS, the DMG/ZIP itself is valid (arm64 app is ad-hoc signed), but a first launch requires approval:

1. Open the app once and dismiss the warning (**Bitti** / **Done**, not **Move to Trash**).
2. Open **System Settings → Privacy & Security**, scroll to **Security**, click **Open Anyway** next to PaperNotes, and confirm with Touch ID/password. (On macOS 15 and newer, right-click → Open is no longer offered for quarantined unsigned apps.)
3. Alternatively run `xattr -dr com.apple.quarantine /Applications/PaperNotes.app` in Terminal and then open the app.

For a normal double-click launch with no warning, macOS builds must be signed with an Apple Developer ID and notarized via `notarytool`; this requires a paid Apple Developer account. Desktop builds use the same GPL-3.0-or-later license as Android; iOS is not built yet and would need a Mac with Xcode, a paid Apple Developer account, and a licensing decision because GPLv3 is incompatible with the App Store terms.

## Tests

JVM unit tests cover the codec, note logic, settings persistence, localization catalogs, export renderers, templates/backups, and localized formatting:

```bash
export JAVA_HOME=/home/bars/.local/opt/jdk-21.0.13.1+2
./gradlew :app:testDebugUnitTest
```

- `NotesCodecTest` (4 tests) — round-trip serialization (including bullets, numbered items, tables, inline images, tags, reminders, and sort order), unknown-field tolerance, default filling, and graceful handling of corrupt payloads.
- `NotesLogicTest` (20 tests) — collection scoping, pinned ordering, sort modes including Manual, subset manual reindexing with globally unique orders, case-insensitive search across title/body/checklist/bulleted lists/numbered lists/table cells/tags, tag counts skipping archived/trashed notes, backup merge with folder mapping and ID de-duplication, blank queries, checklist toggling, `NoteContent.cleaned()`/`hasContent`, preview/title fallbacks including lists/tables/Markdown, draft emptiness, and sample-data integrity.
- `SettingsRepositoryTest` (15 tests) — defaults including `AppTextScale.Default`, tolerant parsing/round-tripping of all eight language tags, appearance modes, six color themes (including Everforest), five fonts, four text scales, fallback for unknown/corrupt persisted values, changed-key-only writes including `text_scale`, persistence across a new repository, and proof that note payload keys are untouched.
- `LocalizationTest` (12 tests) — `stringsFor()` mapping for all eight catalogs, no blank entries in any catalog including new tags/templates/formatting/images/reminders/text-size/backup keys, Turkish translation coverage, core translated keys, local pluralization, parameterized copy, localized collection titles/subtitles, `NotesMessage` resolution for new duplicate/reminder/backup messages, RTL flags, and locale tags.
- `NoteExporterTest` (17 tests) — plain text metadata and checklist state, Markdown headings/tasks, RFC-style CSV quoting and spreadsheet rows (including notes without checklists), HTML escaping and checklist tables, tags and image captions/base64 data in text/Markdown/CSV/HTML/JSON, structured bullets/numbered lists/tables, Arabic RTL HTML, valid JSON booleans, localized labels/dates in Turkish, every language exporting every format with matching HTML direction, and filename sanitization.
- `NoteTemplatesTest` (3 tests) — blank template folder/sort/timestamp behavior, starter template structures and uniqueness, and full notebook JSON backup encode/decode round-trip including images/tags/reminders/folders.
- `NotesUiStateTest` (2 tests) — case-insensitive tag filtering of visible notes, derived selection/onboarding/search state.
- `FormattingTest` (3 tests) — English and Turkish relative times/date lines with fixed UTC zone.
- `DesktopNotesStoreTest` (3 tests), `DesktopSettingsStorageTest` (2 tests), and `DesktopPlatformHooksTest` (3 tests) — desktop file-store round-tripping, backup recovery, settings persistence and corrupt-file fallback, image decode rejection for invalid data, JPEG resize/conversion for picked PNGs, and WebP/unknown-byte passthrough.

Desktop tests run the shared suite plus the desktop-specific tests on the JVM:

```bash
./gradlew :desktop:test -PdesktopOnly
```

Result on Linux with JDK 21: **84 tests**, 0 failures, 0 errors (76 shared + 8 desktop tests); the desktop distributable and Linux packaging artifacts are built locally for verification.

### Verification for this change

Run on this machine with JDK 21:

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug :app:lintDebug
```

Result: `BUILD SUCCESSFUL`. All **76 unit tests** passed (0 failures, 0 errors, 0 skipped), Android lint completed, and `app/build/outputs/apk/debug/app-debug.apk` was produced and copied to `dist/PaperNotes-1.3.2-debug.apk`.

The desktop suite (`./gradlew :desktop:test -PdesktopOnly`) passes all **84 tests** (shared + desktop), and `:desktop:createDistributable` builds the bundled desktop app. The 1.3.0 visual pass verified rich blocks, themes, fonts, and RTL; 1.3.2 additions are covered by the JVM/desktop suites plus the Android assemble/lint build.

## F-Droid

Paper Notes is distributed through a personal F-Droid repository hosted on GitHub Pages:

- **Repository URL:** `https://aliyoldash.github.io/fdroid-repo/repo/`
- **Repository fingerprint (SHA-256):** `67:3C:DC:7D:08:38:95:0F:95:48:7F:D4:DB:7C:25:67:BF:07:3A:9F:C8:26:1D:DA:59:C8:0E:B7:1C:4F:06:AF`
- The same signed release APK is also attached to every [GitHub Release](https://github.com/aliyoldash/PaperNotes/releases).

### Installing via F-Droid

1. Install the [F-Droid client](https://f-droid.org/) if you don't have it yet.
2. In the F-Droid client, go to **Settings → Repositories**, tap **+**, and paste the repository URL above. Enter it **with the full `/repo/` path** — the client only auto-completes paths that end in `/fdroid/repo`, and this repo is served under `/repo/`.
3. When prompted, check that the shown fingerprint matches the one above.
4. Search for **Paper Notes** and install it. Future updates are delivered automatically through the repository.

### Submission status for the main F-Droid repository

A merge request to `fdroid/fdroiddata` (!63802) was closed without merging: the app is not yet ready per the [Inclusion Policy](https://f-droid.org/docs/Inclusion_Policy) quality requirements — most notably, apps must be actively developed in public for at least 6 months before inclusion. The inclusion MR can be reopened once that requirement is met; the metadata draft is kept at `fdroiddata/metadata/com.papernotes.yml` for reuse.

This project is prepared for submission:

- `LICENSE` — GNU General Public License v3.0 or later (`GPL-3.0-or-later`).
- `fastlane/metadata/android/` — localized store metadata:
  - `en-US/` and `tr-TR/`: title, short description, full description, the `1.3.2` (`6.txt`) changelog, store icon, feature graphic, and screenshots
  - `en-US/images/icon.png` — 512×512 store icon
  - `en-US/images/phoneScreenshots/` and `tenInchScreenshots/` — screenshots
- `fdroiddata/metadata/com.papernotes.yml` — ready-to-use F-Droid build metadata draft for the `fdroiddata` repository.
- The release source commit is tagged `v1.3.2` and includes `fastlane/` metadata so F-Droid can read it directly from the tagged revision.

F-Droid builds the app from source with `gradle assembleRelease` (the Gradle task for `gradle: [yes]`), signs it with the F-Droid signing key, and publishes it. On a clean checkout without `keystore.properties` that task produces the unsigned `app/build/outputs/apk/release/app-release-unsigned.apk` and does not need any local key for submission. On this machine `keystore.properties` is present, so `./gradlew :app:assembleRelease` produces the signed `app/build/outputs/apk/release/app-release.apk` (same key as 1.3.1), copied to `dist/PaperNotes-1.3.2-release.apk` for the GitHub Release.

F-Droid only builds from a public, unauthenticated source repository. The project is published at:

- Source code: https://github.com/aliyoldash/PaperNotes
- Releases/tags: https://github.com/aliyoldash/PaperNotes/tags (current release: `v1.3.2`)

To submit:

1. Fork `https://gitlab.com/fdroid/fdroiddata`.
2. Copy `fdroiddata/metadata/com.papernotes.yml` to `metadata/com.papernotes.yml` in the fork.
3. Open a merge request titled `New App: com.papernotes`. Alternatively, open a submission issue at `https://gitlab.com/fdroid/rfp/issues` with the public repository URL.

No anti-features apply: the app has no ads, tracking, network access, non-free dependencies, or non-free assets. The bundled fonts are third-party Free Software under the SIL Open Font License 1.1; their license texts are included under `licenses/fonts/` and do not restrict the app's GPL-3.0-or-later licensing.

## License

Copyright (C) 2026 Paper Notes contributors.

Paper Notes is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.

Paper Notes is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the `LICENSE` file for the full text of the GNU General Public License.

Bundled fonts: **Inter** (© The Inter Project Authors), **Lora** (© The Lora Project Authors), **Poppins** (© The Poppins Project Authors), and **JetBrains Mono** (© The JetBrains Mono Project Authors), each licensed under the SIL Open Font License, Version 1.1. License texts are included in `licenses/fonts/`.

## Technical details

- Package: `com.papernotes`
- Version: 1.3.2 (versionCode 6); desktop packages use the same version
- Android: min SDK 26 (Android 8.0), target/compile SDK 36 (Android 16)
- Desktop: Compose Multiplatform 1.7.3 on JVM 17+, shared UI/data sources, Linux/Windows/macOS packaging via the Compose Gradle plugin
- Kotlin 2.0.21, Android Gradle Plugin 8.9.1, Gradle 8.11.1
- Jetpack Compose BOM 2024.10.01, Material 3, Material Icons Extended
- `kotlinx.serialization-json` 1.7.3, Kotlin Coroutines 1.9.0
- Bundled local fonts: Inter, Lora, Poppins, JetBrains Mono (SIL OFL 1.1); no downloadable fonts or runtime network access
- AndroidX Core `FileProvider` for read-granted cache exports; `POST_NOTIFICATIONS` and `RECEIVE_BOOT_COMPLETED` are used only for local reminders; no runtime network APIs and no `INTERNET` permission in the manifest
- Platform hooks (`LocalImageSupport`, `LocalBackupSupport`, `LocalReminderScheduler`) keep shared Compose UI pure and Android/desktop implementations separate

## Possible next steps

- Swipe actions on list cards
- Background desktop reminder scheduling that survives closing the app
- Instrumented Compose UI tests on an emulator (including pixel-level checks for all eight languages, both text directions, all six themes, text sizes, and image rendering)
- Export/share files to a user-chosen folder on Android via the document picker
- Additional language catalogs implementing the `Strings` interface
- iOS build (requires a Mac with Xcode, an Apple Developer account, and a license decision)
- Code-signed Windows and macOS desktop installers
