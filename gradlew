#!/usr/bin/env sh
set -eu
BASE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
DIST="$BASE/.gradle-local/gradle-8.9"
if [ ! -x "$DIST/bin/gradle" ]; then
 mkdir -p "$BASE/.gradle-local"
 FILE="$BASE/.gradle-local/gradle-8.9-bin.zip"
 if command -v curl >/dev/null 2>&1; then curl -fL 'https://services.gradle.org/distributions/gradle-8.9-bin.zip' -o "$FILE"
 else wget -O "$FILE" 'https://services.gradle.org/distributions/gradle-8.9-bin.zip'; fi
 unzip -q -o "$FILE" -d "$BASE/.gradle-local"
fi
exec "$DIST/bin/gradle" "$@"