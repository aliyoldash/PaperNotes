#!/usr/bin/env bash
# Build a portable AppImage wrapping the jpackage application image.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
OUT_DIR="${1:-$ROOT/dist}"
APP_IMAGE="${2:-$ROOT/desktop/build/compose/binaries/main/app/PaperNotes}"
VERSION="$(sed -n 's/.*versionName = "\([^"]*\)".*/\1/p' "$ROOT/app/build.gradle.kts" | head -1)"

if [[ ! -x "$APP_IMAGE/bin/PaperNotes" ]]; then
    echo "Missing $APP_IMAGE/bin/PaperNotes." >&2
    echo "Run: ./gradlew :desktop:createDistributable -PdesktopOnly" >&2
    exit 1
fi

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT

APPDIR="$WORK/PaperNotes.AppDir"
mkdir -p "$APPDIR/usr/lib/papernotes" "$APPDIR/usr/share/applications" \
    "$APPDIR/usr/share/metainfo" "$APPDIR/usr/share/icons/hicolor"

cp -a "$APP_IMAGE/." "$APPDIR/usr/lib/papernotes/"
install -Dm644 "$ROOT/packaging/linux/com.papernotes.PaperNotes.desktop" \
    "$APPDIR/com.papernotes.PaperNotes.desktop"
install -Dm644 "$ROOT/packaging/linux/com.papernotes.PaperNotes.desktop" \
    "$APPDIR/usr/share/applications/com.papernotes.PaperNotes.desktop"
install -Dm644 "$ROOT/packaging/linux/com.papernotes.PaperNotes.metainfo.xml" \
    "$APPDIR/usr/share/metainfo/com.papernotes.PaperNotes.metainfo.xml"
install -Dm644 "$ROOT/desktop/icons/icon_512.png" \
    "$APPDIR/com.papernotes.PaperNotes.png"
install -Dm644 "$ROOT/desktop/icons/icon_512.png" "$APPDIR/.DirIcon"
for size in 32 48 64 128 256 512; do
    install -Dm644 "$ROOT/desktop/icons/icon_${size}.png" \
        "$APPDIR/usr/share/icons/hicolor/${size}x${size}/apps/com.papernotes.PaperNotes.png"
done
install -Dm644 "$ROOT/LICENSE" "$APPDIR/usr/share/doc/papernotes/LICENSE"

cat > "$APPDIR/AppRun" <<'EOF'
#!/bin/sh
HERE="$(dirname "$(readlink -f "$0")")"
exec "$HERE/usr/lib/papernotes/bin/PaperNotes" "$@"
EOF
chmod +x "$APPDIR/AppRun"

TOOL="${APPIMAGETOOL:-$WORK/appimagetool-x86_64.AppImage}"
if [[ ! -x "$TOOL" ]]; then
    curl -fsSL -o "$TOOL" \
        "https://github.com/AppImage/appimagetool/releases/download/continuous/appimagetool-x86_64.AppImage"
    chmod +x "$TOOL"
fi

mkdir -p "$OUT_DIR"
OUTPUT="$OUT_DIR/PaperNotes-${VERSION}-linux-x64.AppImage"
ARCH=x86_64 APPIMAGE_EXTRACT_AND_RUN=1 "$TOOL" --no-appstream "$APPDIR" "$OUTPUT"
echo "$OUTPUT"
sha256sum "$OUTPUT"
