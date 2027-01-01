<p align="center">
  <img src="docs/logo.png" alt="Zirek logo" width="120">
</p>

# Zirek

**Zirek** is a calm, fully offline notes app for **Android and desktop (Linux, Windows, macOS)**, built with **Kotlin + Jetpack Compose + Material 3**. It keeps the focused writing flow of a simple editor and adds the useful extras of a modern notes app: images, files and voice notes kept inside the note, checklists with progress, bulleted/numbered lists, editable tables, folders, tags, reminders, templates, six color themes, bundled fonts and local backup. It works the same on every screen size and saves everything on your device.

No network permission is requested and the app never sends anything on its own. If you choose to share a note, the platform share/save dialog lets you pick the destination app.

> The Android package id (`com.papernotes`) and signing key are unchanged, so existing installs keep receiving updates.

## Installation

**Download: [latest release](https://github.com/aliyoldash/zireknote/releases/latest) · [all releases](https://github.com/aliyoldash/zireknote/releases)**

> En güncel sürüm ve tüm kurulum dosyaları doğrudan **[Releases](https://github.com/aliyoldash/zireknote/releases/latest)** sayfasında. Aşağıda hangi dosyayı seçeceğiniz yazıyor.

Every installer for every platform is a file on the Releases page. File names follow `zireknote-<version>-<platform>` (shown below for 1.0; later releases use the same names with the new version).

| Platform | File on the Releases page | What to do |
| --- | --- | --- |
| **Android** | `zireknote-1.0-release.apk` | Download, open it, and allow *Install unknown apps* when Android asks. Installing over an existing Zirek updates it. |
| **Linux** | `.AppImage` · `.deb` · `.rpm` · `.tar.gz` · `.flatpak` · `.pkg.tar.zst` | AppImage: `chmod +x zireknote-1.0-linux-x64.AppImage && ./zireknote-1.0-linux-x64.AppImage`. DEB/RPM: open with your software centre or `sudo apt install ./…deb` / `sudo dnf install ./….rpm`. Flatpak: `flatpak install --user zireknote-1.0-linux-x64.flatpak`. Arch: `sudo pacman -U zireknote-1.0-linux-x64.pkg.tar.zst`. tar.gz: extract, then run `Zirek/bin/Zirek`. |
| **Windows** | `.msi` · `.zip` | Run the MSI (per-user install, no administrator needed), or unzip the portable build and start `Zirek\Zirek.exe`. |
| **macOS** | `.dmg` · `.zip` (arm64 and x64) | Open the DMG and drag **Zirek** to Applications. Pick `arm64` for Apple Silicon, `x64` for Intel. |

`SHA256SUMS.txt` on the same page lists the checksum of every file.

Desktop builds are not code-signed, so the first launch asks for approval:

- **Windows SmartScreen:** click *More info → Run anyway*.
- **macOS Gatekeeper:** right-click the app → *Open*, or run `xattr -dr com.apple.quarantine /Applications/Zirek.app`.

### Android via F-Droid

In F-Droid open *Settings → Repositories → + → Add repository by URL* and add:

```
https://aliyoldash.github.io/fdroid-repo/repo/
```

Fingerprint (SHA-256): `35:30:88:F5:94:F6:B7:F3:63:4A:BD:66:85:23:38:A0:F2:EE:97:6D:B4:D3:51:D3:3D:9A:EF:1B:43:A9:26:2A`

If Zirek is already installed from this repository, the new release shows up under *Updates* — there is no need to add the repository again. The one exception is a repository added before 1 January 2027 (older index key): remove it once and add it again with the URL above.

## Highlights

- **Attachments — images, files and voice notes** — inside a note, tap the **paperclip button** in the bottom-right corner and choose **Image / File / Voice note**. Images are resized and stored locally; any file (PDF, document, text…) is copied into the app's private `attachments/` folder; voice notes are recorded in-app (Android requests microphone permission only when you record) and saved as `.m4a` on Android / `.wav` on desktop. File cards show name and size, open with the system app, and can be removed; image cards support a caption.
- **One clear New note button** — the amber **New note** button in the note list opens an animated menu where you choose the note type: blank note, shopping list, meeting notes, journal or project plan. The same flow is used on phone, tablet and desktop. The editor's paperclip button sits in the same bottom-right corner and uses the same bottom-to-top animation.
- **Minimal writing screen** — the editor shows only title, body and the blocks you use. Top bar keeps undo, redo, **Aa** and **⋮**; pinning, tags, duplicating, moving to a folder, sharing, archiving and trashing live in **⋮**. The **Aa** formatting bar contains heading, bold, italic, strikethrough, bulleted and numbered lists. The **paperclip button** in the bottom-right corner opens an animated menu that slides up from the bottom (same motion as the New note menu) and inserts images, files, tables, checklists, voice notes and reminders.
- **Open straight into writing** — the app starts on a blank page on every screen size (unless opened from a reminder/widget or an existing note is requested). Blank drafts left behind by an interrupted session are cleaned up; a note holding a reminder, pin or folder is never treated as an empty draft.
- **Notes list, tags, search & sorting** — search across titles, bodies, checklists, lists and tables; filter with tag chips; pinned notes float to the top; sort by edited, created, title or manual order with drag handles and Move up / Move down. Cards show checklist progress, tags, folder and attachment/block summaries.
- **Folders, Archive & Trash** — All Notes, user folders (create, rename, delete), Archive and Trash with restore, delete forever and Empty Trash. Undo snackbars cover archive, trash, restore and duplicate.
- **Checklists, lists & tables** — tappable checkboxes with progress bar, Enter to add next item, Backspace on an empty item to remove it; bulleted and numbered lists with Enter/Backspace and reordering; tables with editable header row and cells, add/remove/reorder rows and columns.
- **Tags, reminders & dialogs** — tags and reminders appear as small badges under the note and are edited in clean dialogs; reminders schedule local Android `AlarmManager` notifications or a desktop tray notice while the app is open.
- **Eight languages** — English, Türkçe, العربية, ئۇيغۇرچە, 日本語, Русский, Français, Español, with full RTL layout for Arabic and Uyghur and localized template names.
- **Appearance** — System/Light/Dark appearance, six color themes (Paper, Gruvbox, Dracula, Nord, Solarized, Everforest), four text sizes and five bundled OFL fonts (Default, Inter, Lora, Poppins, JetBrains Mono).
- **Share, export & backup** — share or save a note as Plain text, Markdown, CSV, HTML or JSON; export/import the whole notebook as a JSON backup from Settings.
- **Share & export formats** — lists, tables, tags, checklists and inline (legacy) images are included in the appropriate formats; Android exports attach as proper cache files via `FileProvider`.
- **Local Android extras** — home-screen widget with the latest note and a new-note shortcut; Quick Settings tile; reminder notifications open the referenced note.
- **Calm design** — warm paper surfaces, serif headings, rounded cards, hand-drawn Canvas illustrations, and a new adaptive launcher icon: a cream note with a golden **Z**, a folded corner, a small yellow dot and text lines on a deep indigo background.

## Screenshots

<table>
  <tr>
    <td width="25%"><img src="docs/screenshots/zirek-phone-list.png" alt="Zirek phone notes list with the New note button"><br><sub>Telefon — not listesi ve “Yeni not” düğmesi</sub></td>
    <td width="25%"><img src="docs/screenshots/zirek-phone-editor.png" alt="Zirek phone editor with checklist, image attachment and the paperclip button"><br><sub>Telefon — editör: metin, kontrol listesi, görsel ek ve sağ altta ataç düğmesi</sub></td>
    <td width="25%"><img src="docs/screenshots/zirek-phone-attach.png" alt="Zirek phone editor with the attachment menu open"><br><sub>Telefon — ataç menüsü: görsel, dosya, tablo, liste, ses, hatırlatıcı</sub></td>
    <td width="25%"><img src="docs/screenshots/zirek-phone-dark.png" alt="Zirek phone editor in dark theme with an image attachment"><br><sub>Telefon — karanlık temada ek kartı ve görsel önizleme</sub></td>
  </tr>
  <tr>
    <td width="50%" colspan="2"><img src="docs/screenshots/zirek-tablet.png" alt="Zirek tablet layout with list and editor"><br><sub>Tablet — liste + editör</sub></td>
    <td colspan="2"><img src="docs/screenshots/zirek-desktop.png" alt="Zirek desktop layout with folders, note list and editor"><br><sub>Masaüstü — klasörler, not listesi ve editör yan yana</sub></td>
  </tr>
</table>

All captures are from the current release and live in `docs/screenshots/`.

## Screens & behaviour

| Area | What you can do |
| --- | --- |
| Sidebar | Switch All Notes, folders, Archive and Trash; create a folder; rename/delete from a folder's ••• menu; open Settings. |
| Note list | Tap a card to open; search, tag filters and sort menu; **New note** button opens the animated template chooser; the card ••• menu offers share, duplicate, pin/unpin, archive/unarchive, move to Trash, restore or delete forever. |
| Editor | Title, body, checklist, bullets, numbered list, table, tags, reminder, images and attachments. **Aa** toggles formatting; the **paperclip button** (bottom-right) inserts image, file, table, checklist, voice note or reminder; **⋮** holds pin, tags, duplicate, folder, share, archive and trash. Trashed notes open read-only with Restore / Delete forever. |
| Voice note | Tap **paperclip → Voice note** to start recording; an inline recording banner offers **Stop recording**; the finished clip appears as an audio attachment card. |
| Search | `Ctrl+F` on desktop focuses search; on phones the search field sits under the list title. |
| Desktop shortcuts | `Ctrl+N` new note, `Ctrl+F` search, `Ctrl+Z` / `Ctrl+Shift+Z` / `Ctrl+Y` undo/redo, `Esc` or `Alt+Left` back. |
| Android extras | Widget shows the latest active note with a new-note shortcut; Quick Settings tile opens a blank note. |
| Backup | Settings → Export backup writes a JSON snapshot; Import backup merges notes and folders, matching folders by name and de-duplicating note ids. |

## Privacy & permissions

- No `INTERNET` permission, no ads, no trackers, no account.
- `POST_NOTIFICATIONS` and `RECEIVE_BOOT_COMPLETED` are used only for local reminders.
- `RECORD_AUDIO` is requested at runtime only when you start recording a voice note; recordings stay in app-private storage.
- Picking images or files uses the system document/photo picker (SAF) and needs no storage permission.
- Desktop uses native file dialogs and stores data in the user data directory.

## Building

Android (needs JDK 17+ and the Android SDK):

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleRelease   # needs keystore.properties with your release keystore
```

Desktop (Compose Multiplatform 1.7.3):

```bash
./gradlew :desktop:run -PdesktopOnly
./gradlew :desktop:test -PdesktopOnly
./gradlew :desktop:createDistributable -PdesktopOnly
```

`-PdesktopOnly` builds desktop targets without the Android SDK. Linux packaging (deb, rpm, AppImage, Arch, Flatpak), Windows MSI/ZIP and macOS DMG/ZIP are built by `.github/workflows/desktop.yml` on every `v*` tag; the Android release APK is attached to the same GitHub Release.

### Versions & compatibility

- App version: **1.0** (Android versionCode 13); desktop packages use the same version.
- Android package id: `com.papernotes` (kept for update compatibility), min SDK 26, target/compile SDK 36.
- Desktop data folders remain `~/.local/share/papernotes` (Linux; Flatpak `~/.var/app/com.papernotes.PaperNotes/data/papernotes`), `~/Library/Application Support/PaperNotes` (macOS) and `%APPDATA%\PaperNotes` (Windows).
- Attachments are stored in a private `attachments/` folder under the app data directory on both Android and desktop.
- Desktop builds are unsigned: Windows SmartScreen / macOS Gatekeeper will ask for approval on first launch.

## Tests

```bash
./gradlew :app:testDebugUnitTest
./gradlew :desktop:test -PdesktopOnly
```

JVM unit tests cover codec, note logic, settings persistence, localization catalogs (including the new attachment/voice strings), export renderers, templates/backups, formatting and desktop file stores.

## F-Droid

Zirek is distributed through a personal F-Droid repository hosted on GitHub Pages:

- **Repository URL:** `https://aliyoldash.github.io/fdroid-repo/repo/`
- **Repository fingerprint (SHA-256):** `35:30:88:F5:94:F6:B7:F3:63:4A:BD:66:85:23:38:A0:F2:EE:97:6D:B4:D3:51:D3:3D:9A:EF:1B:43:A9:26:2A`
- The same signed release APK is attached to every [GitHub Release](https://github.com/aliyoldash/zireknote/releases).

If you added the repository before 1 January 2027, remove it once and add it again with the URL above: the repository index was signed with an older key. The app signing key never changed, so installed apps keep receiving updates and your notes stay on the device.

## Architecture (short)

- `app/src/main/java/com/papernotes/` — shared Compose UI and pure-Kotlin data layer (notes, folders, settings, i18n in 8 languages, export, theme).
- `data/Models.kt` — serializable `Note`, `NoteImage` (legacy inline images), `NoteAttachment` (file-backed images/files/audio), lists, tables, folders and backup model.
- `ui/media/AttachmentSupport.kt` — platform hook for picking images/files, recording/stopping voice notes, opening files and loading image thumbnails.
- `AndroidPlatformHooks.kt` — Android document/photo picker, MediaRecorder voice notes, FileProvider opening, backup picker, AlarmManager reminders.
- `desktop/` — Compose Multiplatform desktop app with AWT file dialogs, `javax.sound` WAV recording, single-instance lock, tray reminders and packaging.
- `ui/components/NoteEditorPane.kt` — editor with Aa bar, paperclip insert menu, attachments section and editor dialogs.
- `ui/components/NoteListPane.kt` — list, tags, search, sort, animated **New note** button and template menu.

## License

Copyright (C) 2026 Zirek contributors. Licensed under the GNU General Public License v3.0 or later; see `LICENSE`. Bundled fonts (Inter, Lora, Poppins, JetBrains Mono) are under the SIL Open Font License 1.1 with license texts in `licenses/fonts/`.
