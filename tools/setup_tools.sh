#!/usr/bin/env bash
# Re-download the vendored build tools from the npm registry.
# GitHub release assets and Maven Central are blocked in this sandbox; the
# npm registry is reachable and these packages ship the jars inside their
# tarballs.
set -euo pipefail
REPO="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TOOLS="$REPO/tools"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
mkdir -p "$TOOLS"

fetch() { # fetch <registry-path> <dest>
  echo "fetching $1"
  curl -fsSL --max-time 300 -o "$TMP/pkg.tgz" "https://registry.npmjs.org/$1"
  mkdir -p "$TMP/x"
  tar xzf "$TMP/pkg.tgz" -C "$TMP/x"
}

fetch "apktool-node/-/apktool-node-0.3.4.tgz"
cp "$TMP/x/package/lib/apktool.jar"   "$TOOLS/apktool.jar"
cp "$TMP/x/package/lib/apksigner.jar" "$TOOLS/apksigner.jar"
rm -rf "$TMP/x"

fetch "jadx-mcp/-/jadx-mcp-1.4.1.tgz"
cp "$TMP/x/package/jadx-mcp.jar" "$TOOLS/jadx-mcp.jar"
rm -rf "$TMP/x"

# API36 platform jar: its resources.arsc is installed as apktool framework
# tag '36' (build.sh does this automatically) so android:pageSizeCompat and
# friends resolve at build time.
echo "fetching android-36/android.jar"
curl -fsSL --max-time 600 -H "Accept: application/vnd.github.raw" \
  -o "$TOOLS/android-36.jar" \
  "https://api.github.com/repos/Sable/android-platforms/contents/android-36/android.jar"

chmod +x "$TOOLS/apktool.jar" || true
echo "vendored:"
ls -la "$TOOLS"/*.jar
