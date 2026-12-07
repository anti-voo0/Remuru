#!/usr/bin/env bash
# Rebuild the APK from the apktool project in app/, align it and sign it.
#
#   ./scripts/build.sh [project-dir] [output-name]
#
# Defaults: project=app  output=build/AirDroidKid-1.8.7.0-signed.apk
# Keystore: tools/release.keystore (auto-generated on first run, pass/remuru).
set -euo pipefail

REPO="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$REPO"

# --- locate java -----------------------------------------------------------
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  JAVA="$JAVA_HOME/bin/java"
elif command -v java >/dev/null 2>&1; then
  JAVA="$(command -v java)"
elif [[ -x /home/user/tools/jdk/jdk4py/java-runtime/bin/java ]]; then
  JAVA=/home/user/tools/jdk/jdk4py/java-runtime/bin/java
else
  echo "error: java not found (set JAVA_HOME)" >&2
  exit 1
fi
KEYTOOL="${JAVA%java}keytool"

PROJECT="${1:-app}"
NAME="${2:-AirDroidKid-1.8.7.0}"
OUT="$REPO/build"
mkdir -p "$OUT"

# --- framework (API36 attrs such as android:pageSizeCompat) ---------------
FRAME_DIR="${XDG_DATA_HOME:-$HOME/.local/share}/apktool/framework"
if [[ ! -f "$FRAME_DIR/1-36.apk" ]]; then
  echo "== installing API36 framework =="
  "$JAVA" -jar "$REPO/tools/apktool.jar" if "$REPO/tools/android-36.jar" -t 36
fi

echo "== [1/4] apktool build ($PROJECT) =="
"$JAVA" -Xmx2g -jar "$REPO/tools/apktool.jar" b "$PROJECT" -o "$OUT/$NAME-unsigned.apk"

echo "== [2/4] zipalign + restore META-INF metadata =="
python3 "$REPO/scripts/zipalign.py" "$OUT/$NAME-unsigned.apk" "$OUT/$NAME-aligned.apk" \
  --inject "$REPO/$PROJECT/original"

echo "== [3/4] sign =="
KS="$REPO/tools/release.keystore"
if [[ ! -f "$KS" ]]; then
  echo "   generating $KS (storepass/keypass: remuru)"
  "$KEYTOOL" -genkeypair -keystore "$KS" -alias remuru \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass remuru -keypass remuru \
    -dname "CN=Remuru RE, O=Remuru, L=Patna, ST=Bihar, C=IN"
fi
"$JAVA" -jar "$REPO/tools/apksigner.jar" sign \
  --v1-signing-enabled true --v2-signing-enabled true --v3-signing-enabled true \
  --ks "$KS" --ks-pass pass:remuru --key-pass pass:remuru \
  --out "$OUT/$NAME-signed.apk" "$OUT/$NAME-aligned.apk"

echo "== [4/4] verify =="
"$JAVA" -jar "$REPO/tools/apksigner.jar" verify --verbose --print-certs \
  "$OUT/$NAME-signed.apk" | sed -n '1,14p'

echo
echo "OK -> $OUT/$NAME-signed.apk"
echo "NOTE: re-signed with the project keystore - the original vendor"
echo "signature is gone, so uninstall any existing install first."
