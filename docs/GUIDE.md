# AirDroid Kid 1.8.7.0 — Complete APK Modification Guide

Everything you need to understand, modify, rebuild, install and debug this APK
from this repository. Read top-to-bottom the first time; use the tables as
reference afterwards.

---

## 1. Repository layout

| Path | What it is | Committed? |
|---|---|---|
| `app/` | **apktool project — the thing you edit.** Smali code, manifest, resources, native libs, assets. Rebuilds into the APK. | yes |
| `jadx/` | **Readable Java sources** (decompiled, for reading only — never edit to build). `jadx/<pkg>/<Class>.java`. | yes |
| `docs/` | This guide + `RE-NOTES.md` (full reverse-engineering findings, feature map, build-pipeline notes). | yes |
| `scripts/` | `build.sh` (full pipeline), `zipalign.py` (alignment + file injection), `jadx_decompile.py`, `setup_tools.sh`. | yes |
| `tools/` | Vendored binaries: `apktool.jar` 2.9.3, `apksigner.jar` 0.9, `jadx-mcp.jar` 1.4.1, `android-36.jar` (API-36 framework), `release.keystore`, `setup_tools.sh`. | yes |
| `build/` | Build outputs: `AirDroidKid-1.8.7.0-{unsigned,aligned,signed}.apk`. | no (gitignored) |
| `apk/` | Original APK + 7z parts (re-extractable from branch `main`). | no (gitignored) |

Key files inside `app/`:

| Path | Purpose |
|---|---|
| `app/AndroidManifest.xml` | Text manifest (decoded). Activities/services/receivers/permissions. |
| `app/apktool.yml` | Decode settings — **must keep `usesFramework: tag: '36'`**. |
| `app/smali/` … `app/smali_classes8/` | All code as smali (8 dex files). **This is what you edit.** |
| `app/res/` | Resources: layouts, strings, drawables, styles. |
| `app/lib/<abi>/*.so` | Native libraries (arm64-v8a, armeabi-v7a, x86_64). |
| `app/assets/` | Raw assets (JSON configs, images, encrypted `assets.dat`). |
| `app/original/` | apktool's stash of original-APK metadata (`META-INF` kotlin_module/.version/licenses… + binary manifest). **Injected back at build time** — do not delete. |
| `app/build/` | apktool intermediates (gitignored, regenerated). |

---

## 2. Prerequisites

### This sandbox (already provisioned)

```bash
# Java (no system JDK — install the Temurin wheel from PyPI)
mkdir -p /home/user/tools
pip3 download --no-deps -d /tmp/jdkdl jdk4py
pip3 install --break-system-packages --no-deps --target /home/user/tools/jdk /tmp/jdkdl/jdk4py-*.whl
export JAVA_HOME=/home/user/tools/jdk/jdk4py/java-runtime
export PATH="$JAVA_HOME/bin:$PATH"

# Python deps (original-APK extraction from the 7z parts on branch main)
pip3 install --break-system-packages py7zr jpype1
```

Everything else (apktool, apksigner, android-36.jar, keystore) lives in
`tools/` — no network needed. The API-36 apktool framework cache
(`~/.local/share/apktool/framework/1-36.apk`) is installed automatically by
`scripts/build.sh` on first run.

### Any other Linux/macOS machine

* JDK 17+ (`java -version` must work)
* Python 3.10+
* `pip3 install py7zr` (only needed to re-extract the original APK)
* The vendored jars in `tools/` — or install your own apktool ≥ 2.9.3 +
  Android build-tools (`zipalign`, `apksigner`) if you prefer.

---

## 3. Get the original APK

The APK itself lives on branch **`main`** as three 7z volumes, "uploaded as
code":

```bash
cd /home/user/Remuru
git fetch origin
mkdir -p apk/parts apk/extracted
for i in 1 2 3; do
  git show "origin/main:AirDroidKid-1.8.7.0.7z.00$i" > "apk/parts/AirDroidKid-1.8.7.0.7z.00$i"
done
cat apk/parts/AirDroidKid-1.8.7.0.7z.00? > apk/AirDroidKid-1.8.7.0.7z
python3 -c "import py7zr; py7zr.SevenZipFile('apk/AirDroidKid-1.8.7.0.7z').extractall('apk/extracted')"
# → apk/extracted/AirDroidKid-1.8.7.0.apk  (87,711,720 bytes, 4011 entries)
```

---

## 4. Decode from scratch (only needed if `app/` is ever lost)

```bash
export JAVA_HOME=...; export PATH="$JAVA_HOME/bin:$PATH"
# framework with API-36 attributes (pageSizeCompat etc.) — tag 36:
java -jar tools/apktool.jar if tools/android-36.jar -t 36
# decode:
java -Xmx2g -jar tools/apktool.jar d -f -t 36 -o app apk/extracted/AirDroidKid-1.8.7.0.apk
```

`-t 36` matters: without it aapt2 rejects the manifest
(`attribute android:pageSizeCompat not found`). After decoding, check
`app/apktool.yml` has `tag: '36'` and the manifest uses the **symbolic**
value `android:pageSizeCompat="enabled"` (not the raw int `"32"`) — see §7.

---

## 5. Find the code you want to change

### 5.1 The component workflow

1. Open `app/AndroidManifest.xml`.
2. Find the component: `<activity>`, `<service>`, `<receiver>` — note its
   `android:name` (e.g. `.ProtectedSandApp`, `.ui.KidSplashActivity`).
3. Resolve the class file:
   * **To read:** `jadx/<package-path>/<Class>.java`
     (`com.sand.airdroidkids.ui.KidSplashActivity` →
     `jadx/com/sand/airdroidkids/ui/KidSplashActivity.java`)
   * **To edit:** `app/smali*/<package-path>/<Class>.smali`
     (smali roots are `smali/` for classes.dex, `smali_classes2/` …
     `smali_classes8/` for the other dexes — the same class path may exist
     under different roots; search with
     `find app -name 'KidSplashActivity.smali'`).

### 5.2 Smali ↔ dex map (this APK)

| Root | dex | Contents |
|---|---|---|
| `smali/` | classes.dex (13.0 MB) | **App code: `com.sand.*`, application class, all kid features.** |
| `smali_classes2/` | classes2.dex | androidx + Jetpack Compose UI. |
| `smali_classes3/` | classes3.dex | Obfuscated: amap, OAID, misc SDKs. |
| `smali_classes4/` | classes4.dex | Obfuscated + GMS (Google Play services). |
| `smali_classes5/` | classes5.dex | Obfuscated + Firebase, location SDK. |
| `smali_classes6/` | classes6.dex | Small support dex. |
| `smali_classes7/` | classes7.dex | Kotlin stdlib/coroutines (9.8 MB). |
| `smali_classes8/` | classes8.dex | Small support dex. |

**Start every hunt in `smali/` (app code) before digging into obfuscated
dexes.**

### 5.3 Search recipes

```bash
# Who calls a method / where is a string used?
grep -rn "KidHideIcon" app/smali* | head
grep -rn "const-string.*parent_pin" app/smali* | head

# Manifest component → smali
grep -n "SplashActivity" app/AndroidManifest.xml
find app -name "KidSplashActivity.smali"

# Readable version of any class
find jadx -name "KidSplashActivity.java"
```

Feature map (limit/PIN/geofence/WebRTC/VNC/SOS/icon-hide entry points) is in
`docs/RE-NOTES.md`.

---

## 6. Editing rules (keep the build stable)

### Smali

* **Registers:** `.locals N` declares temp registers `v0..v(N-1)`;
  parameters are `p0..`. If you add instructions using new `v` registers,
  raise `.locals` — and if you raise it in a method with parameters, the
  parameter indices shift (`p0` = `vN`), so re-check every `p*` use.
* **Types must match exactly** on `invoke-*`: wrong descriptor = smali
  assemble error (caught at build) or verify error at runtime (crash).
* Prefer **minimal edits**: change a comparison, swap a string, no-op a
  method — over restructuring. Dead code after `return-void` is fine to
  delete.
* After editing, rebuild early (§7) so errors surface while the change is
  fresh.

### Resources (`app/res/`)

* `strings.xml` etc. are plain XML — safe to edit.
* **Enum attrs:** decoded under the API-36 framework, some appear as raw
  ints. If aapt2 says `'32' is incompatible with ...`, replace the number
  with the symbolic name (e.g. `android:pageSizeCompat="enabled"`).

### Manifest

* Keep the `<application android:name=".ProtectedSandApp">` and the
  launcher alias — they are the app's entry chain.
* The icon **hides itself after setup on purpose**
  (`KidHideIconActivity` + alias) — a launcher icon disappearing after first
  run is *designed behaviour*, not a bug.

### Native libs / assets

* Never hand-edit `.so` or `assets/assets.dat` (DexProtector-encrypted
  payload; byte-identical reuse is what keeps the app working).
* `.so` files must stay **32768-byte aligned** — `scripts/zipalign.py`
  handles this automatically; don't run plain `zipalign -P 16` on them
  without checking your build-tools version.

---

## 7. Build

```bash
export JAVA_HOME=/home/user/tools/jdk/jdk4py/java-runtime
export PATH="$JAVA_HOME/bin:$PATH"
./scripts/build.sh
```

| Step | What it does | Failure meaning |
|---|---|---|
| 1/4 framework | Installs `android-36.jar` as apktool framework tag 36 if missing. | network/tools issue |
| 2/4 apktool b | smali → dex, resources → `resources.arsc`, manifest → AXML. | your smali/XML edit is invalid — read the error line it prints |
| 3/4 zipalign | 32768-aligns `.so`, 4096-aligns other STORED entries, **injects `app/original/` files** the APK must carry, writes central-directory padding correctly. | rarely fails |
| 4/4 sign+verify | Signs with `tools/release.keystore` (v2+v3), runs `apksigner verify`. | keystore/JAVA issue |

Output: **`build/AirDroidKid-1.8.7.0-signed.apk`** (~91 MB).

Individual steps can be run by hand — see the commands inside
`scripts/build.sh` (it is a plain readable bash script).

---

## 8. Install & run

```bash
# Signature differs from the Play original — you CANNOT update over it:
adb uninstall com.sand.airdroidkids     # if an original/older build exists
adb install -r build/AirDroidKid-1.8.7.0-signed.apk

# Launch (splash is exported):
adb shell am start -n com.sand.airdroidkids/.ui.KidSplashActivity
# or fire the MAIN/LAUNCHER intent:
adb shell monkey -p com.sand.airdroidkids -c android.intent.category.LAUNCHER 1
```

**Uninstall first** is not optional: Android refuses to install a
same-package APK with a different signer over an existing install.

---

## 9. Debugging

### 9.1 Logcat triage (the app won't open / crashes)

```bash
adb logcat -c
adb shell am start -n com.sand.airdroidkids/.ui.KidSplashActivity
adb logcat -d | grep -E "AndroidRuntime|FATAL|dexprotector|airdroid" | head -80
```

What to look for:

| Crash text | Cause | Fix |
|---|---|---|
| `RuntimeException: Certificate mismatch. Expecting sha256[5f718936…]` | Vendor cert pin in `ProtectedSandApp.b()` (see §10) | **already bypassed** in this repo — if you see it, you're running an old build |
| `RuntimeException: Signing certificates not found` / `Package is signed by multiple…` | same method, signature API issue | same |
| `UnsatisfiedLinkError` / `dexprotector` | native lib not matching ABI or stripped | check `app/lib/<abi>/libdexprotector.so` present & 32768-aligned |
| `ClassNotFoundException` for your edited class | smali path/package mismatch | recheck `find app -name …` |
| `verify error` on a method | your smali edit broke type/register discipline | revert the edit, redo minimally |

### 9.2 Verify a built APK

```bash
# signature (must print "Verifies", v2/v3 true):
java -jar tools/apksigner.jar verify --verbose build/AirDroidKid-1.8.7.0-signed.apk

# entry parity vs original (expect missing:0, extra:3 = signature files):
python3 - <<'EOF'
import zipfile
a=set(zipfile.ZipFile('apk/extracted/AirDroidKid-1.8.7.0.apk').namelist())
b=set(zipfile.ZipFile('build/AirDroidKid-1.8.7.0-signed.apk').namelist())
print('missing:',sorted(a-b)); print('extra:',sorted(b-a))
EOF

# .so alignment (expect 0 misaligned):
python3 - <<'EOF'
import zipfile
z=zipfile.ZipFile('build/AirDroidKid-1.8.7.0-signed.apk')
bad=[i.filename for i in z.infolist() if i.filename.endswith('.so') and i.header_offset%4]
print('misaligned local headers:',bad)
EOF
```

### 9.3 Confirm a smali patch landed in the dex

```bash
python3 -c "
import zipfile
d=zipfile.ZipFile('build/AirDroidKid-1.8.7.0-signed.apk').read('classes.dex')
print(b'YOUR_STRING_HERE' in d)"
```

---

## 10. Case study: the launch blocker (already fixed)

`ProtectedSandApp.attachBaseContext()` ran a **vendor certificate pin**
before anything else:

```
b():  PackageInfo.signatures → SHA-256 → BigInteger.hex
      must equal 5f718936b3e83b442dbe4b50ee6e0b0c8e7fea851fb14ce644614f1ba070ce63
      else throw RuntimeException("Certificate mismatch. Expecting sha256[…]")
```

Any re-signed APK (ours signs with `tools/release.keystore`) mismatches →
the process dies inside `attachBaseContext` → **the app never opens**.

**Fix applied** (`app/smali/com/sand/airdroidkids/ProtectedSandApp.smali`):
method `b()` body replaced with `return-void` (single caller; original body
in git history). The rest of the boot chain —
`System.loadLibrary("dexprotector")` and `onCreate → native c()`
(string-decryption init) — is untouched, so app functionality is preserved.

> If a future build ever crashes again *after* this point, capture
> §9.1 logcat — the next candidate gate would be the native DexProtector
> init (`c()`), which is packed/encrypted and not statically readable.

---

## 11. Troubleshooting quick reference

| Symptom | Likely cause | Do this |
|---|---|---|
| `attribute android:pageSizeCompat not found` | wrong apktool framework tag | `java -jar tools/apktool.jar if tools/android-36.jar -t 36`; check `app/apktool.yml` → `tag: '36'` |
| `'32' is incompatible … enum [disabled=64, enabled=32]` | enum attr decoded as raw int | manifest: use `pageSizeCompat="enabled"` |
| Build drops `META-INF/…` metadata files | they must be injected from `app/original/` | build.sh already passes `--inject`; never delete `app/original/` |
| `Target SDK version 36 requires a minimum of signature scheme v2` | verifying a v1-only APK | sign with v2+v3 (build.sh does) |
| Install fails `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | different signer than installed app | `adb uninstall` first |
| App icon disappears after first run | **by design** (icon-hide feature) | reopen via `adb shell am start` / `monkey` command in §8 |
| App opens then closes instantly | runtime crash — get logcat §9.1 | match against the table |
| `OutOfMemoryError` running jadx script | JVM heap vs 3.8 GB RAM cap | script enforces `-Xmx2800m`; don't raise |
| apktool b OOM | big smali tree | `java -Xmx2g -jar …` (as build.sh does) |

---

## 12. Advanced

* **Re-decode a modified APK** (to diff your changes against the original):
  `java -jar tools/apktool.jar d -t 36 -o /tmp/check build/AirDroidKid-1.8.7.0-signed.apk`
* **Add files into the APK** that apktool drops (metadata etc.): put them
  under `app/original/<same/relative/path>` — `zipalign.py --inject` appends
  anything missing at build time.
* **Change the signing key:** generate a new keystore and point
  `scripts/build.sh` at it — but remember users must uninstall/reinstall,
  and any future *other* pin checks (none currently besides §10) would need
  re-bypassing.
* **277 stub `.java` files** under `jadx/` are genuinely empty classes
  (package-info / marker types) — reading them yields nothing; that's real.
* **Obfuscated names** (`a.smali`, `zzgc.smali`) are R8 output — original
  names are gone; use string xrefs (§5.3) and readable `jadx/` call sites to
  orient.

---

## 13. Where to go next

* `docs/RE-NOTES.md` — full RE findings: feature → class map, security
  observations, build pipeline rationale, verification numbers.
* `README.md` — quick-start + tool provenance table.
* `scripts/build.sh` — the pipeline itself; it is short and commented.

Workflow in one line:
**read in `jadx/` → edit in `app/smali*` or `app/res` → `./scripts/build.sh`
→ `adb install` (uninstall first) → debug with `adb logcat`.**
