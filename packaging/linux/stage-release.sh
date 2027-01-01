#!/usr/bin/env bash
# Stage the Linux release tarball used by the portable archive, Arch PKGBUILD
# and Flatpak manifest. Requires a prior :desktop:createDistributable build.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
OUT_DIR="${1:-$ROOT/dist}"
APP_IMAGE="$ROOT/desktop/build/compose/binaries/main/app/Zirek"
VERSION="$(sed -n 's/.*versionName = "\([^"]*\)".*/\1/p' "$ROOT/app/build.gradle.kts" | head -1)"

if [[ ! -x "$APP_IMAGE/bin/Zirek" ]]; then
    echo "Missing $APP_IMAGE/bin/Zirek." >&2
    echo "Run: ./gradlew :desktop:createDistributable -PdesktopOnly" >&2
    exit 1
fi

STAGE="$(mktemp -d)"
trap 'rm -rf "$STAGE"' EXIT

mkdir -p "$STAGE/PaperNotes" "$STAGE/share/applications" "$STAGE/share/metainfo"
cp -a "$APP_IMAGE/." "$STAGE/PaperNotes/"
ln -s Zirek "$STAGE/PaperNotes/bin/PaperNotes"
install -m644 "$ROOT/packaging/linux/com.papernotes.PaperNotes.desktop" \
    "$STAGE/share/applications/com.papernotes.PaperNotes.desktop"
install -m644 "$ROOT/packaging/linux/com.papernotes.PaperNotes.metainfo.xml" \
    "$STAGE/share/metainfo/com.papernotes.PaperNotes.metainfo.xml"
for size in 32 48 64 128 256 512; do
    install -Dm644 "$ROOT/desktop/icons/icon_${size}.png" \
        "$STAGE/share/icons/hicolor/${size}x${size}/apps/com.papernotes.PaperNotes.png"
done
install -m644 "$ROOT/LICENSE" "$STAGE/LICENSE"

mkdir -p "$OUT_DIR"
ARCHIVE="$OUT_DIR/PaperNotes-${VERSION}-linux-x64.tar.gz"
tar --sort=name --mtime='UTC 2026-01-01' --owner=0 --group=0 --numeric-owner \
    -czf "$ARCHIVE" -C "$STAGE" .
echo "$ARCHIVE"
sha256sum "$ARCHIVE"
