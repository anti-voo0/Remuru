# RE notes — AirDroid Kid 1.8.7.0

Session log / engineering facts from the decompile. Update as you explore.

## Target

* **APK**: `AirDroidKid-1.8.7.0.apk` (87 711 720 bytes, 4011 zip entries)
* **Package**: `com.sand.airdroidkids` (some legacy classes under `com.sand.airdroidkid`)
* **versionCode / versionName**: `10807000` / `1.8.7.0`
* **minSdk / targetSdk**: 26 / 36 (`compileSdkVersion 36`)
* **Launcher**: `com.sand.airdroidkids.KidSplashActivity` (exported, with `_alias`)
* **Interesting application flags**: `extractNativeLibs="false"`,
  `pageSizeCompat="32"`, `largeHeap="true"`, `allowBackup="false"`,
  `networkSecurityConfig=@xml/network_security_config`

## DEX layout (8 dex, 51 727 classes / 348 764 methods)

| file | size | contents (smali tree) |
|---|---|---|
| `classes.dex` | 13.0 MB | `com.sand.*` app code (root `smali/`, 9877 files) |
| `classes2.dex` | 11.0 MB | androidx + compose (`smali_classes2`) |
| `classes3.dex` | 9.7 MB | mostly obfuscated single-letter pkgs (`smali_classes3`) |
| `classes4.dex` | 7.9 MB | obfuscated (`smali_classes4`) |
| `classes5.dex` | 7.8 MB | obfuscated (`smali_classes5`) |
| `classes6.dex` | 0.57 MB | small (`smali_classes6`) |
| `classes7.dex` | 9.8 MB | kotlinx-coroutines/kotlin runtime (`smali_classes7`) |
| `classes8.dex` | 0.79 MB | small (`smali_classes8`) |

Top-level (non-inner) classes: **27 244** — matches `jadx/` file count.

## Protections / obfuscation

* **DexProtector** (Integrity Shield): `lib/*/libdexprotector.so`,
  `assets/dexopt/baseline.prof*`, encrypted payload assets. String/crypto
  calls go through native wrappers — static strings in smali may be blobs;
  runtime values decrypt in `libdexprotector.so`.
* Entry point class is `com.sand.airdroidkids.ProtectedSandApp`
  (application name in manifest) — typical DexProtector bootstrap.
* **Launch gate (CONFIRMED root cause of "app won't open" on re-signed
  builds) — fixed:** `ProtectedSandApp.attachBaseContext()` called private
  `b()`, which fetched `PackageInfo.signatures` (flag 0x40), SHA-256'd
  signature[0] and required hex
  `5f718936b3e83b442dbe4b50ee6e0b0c8e7fea851fb14ce644614f1ba070ce63`
  (the vendor cert), else threw
  `RuntimeException("Certificate mismatch. Expecting sha256[…]")` —
  killing the process before any activity could show. `b()` had exactly one
  caller and no side effects; body replaced with `return-void`
  (commit `d3aa365bc`, original body in history). The rest of the boot chain
  is untouched: `System.loadLibrary("dexprotector")` in `attachBaseContext`
  and `onCreate → native c()` (string-decryption init) still run.
  No other self-signature pin exists in app code (only GMS/amap/OAID/AndroidX
  signature usage, unrelated). `libdexprotector.so` is packed — no readable
  pin strings; if a *later* gate exists it would be native `c()` (test via
  logcat after launch works).
* `classes3–5` are package-renamed to `a/a0/b/c/…` (R8-style) — third-party
  or late-shaded code.
* No obvious anti-debug flags found in the manifest; keep an eye on
  `KidDrivingDebugActivity` (debug panel) and `KidUploadLogToJiraActivity`.

## Key feature areas (where to mod)

| feature | start here |
|---|---|
| app limits / screen time | `com.sand.airdroidkids.ui.main.KidLimitAppActivity`, `KidLimitPhoneActivity`, `KidLimitSettingActivity` |
| PIN gate | `KidVerifyPinCodeActivity`, `KidAllowUseTimeVerifyPinCodeActivity` |
| accessibility-based limiting | `services.AccessibilityLimitService` (exported!) |
| location / geofence / driving | `services.KidGeofenceService`, `CurrentLocationService`, `DrivingTripService` |
| remote camera / screen (WebRTC) | `webrtc.SandWebRTCService`, `InitWebRTC*Activity`, `CameraPreviewService` |
| VNC-ish surface | `vnc.RotationListenerService` |
| SOS | `ui.sos.KidSosActivity`, `services.SosService` |
| icon hiding / setup guide | `ui.guide.KidHideIconActivity`, `KidHideNotifyActivity` |
| device admin (prevent uninstall) | `components.dm.KidDeviceAdminReceiver` |
| push (FCM + Umeng + custom) | `services.KidFCMService`, `KidUmengPushMessageService`, `common.push.*` |
| chat / VoIP | `common.ui.chatroom.*`, `common.ui.voip.CallActivity` |

## Original APK packaging facts (rebuild must respect)

* `.so` (18 native libs, **STORED/uncompressed**) are page-aligned to **4096**
  in the original; local-header *extra fields* carry the padding (up to ~16 KB
  of zeros per entry).
* `resources.arsc` is STORED and only 4-byte aligned (matches stock
  `zipalign -f -p 4` output — page-aligning only `.so`).
* `doNotCompress`: `resources.arsc`, `assets/assets.dat`, `assets/dexopt/*`,
  `png`, `jpg`, `gif`, `mp3`, selected `.so` — apktool preserves this list in
  `app/apktool.yml`.
* Rebuilt APKs are aligned to **32768** for `.so` (superset of 4 K/16 K/32 K
  pages, declared `pageSizeCompat="32"`), 4096 for other STORED entries,
  4-byte for deflated — see `scripts/zipalign.py`.

## Sandbox tooling quirks (this environment)

* Outbound net limited to github.com / api.github.com / codeload.github.com /
  registry.npmjs.org / pypi.org / files.pythonhosted.org → all tools vendored
  from npm (`tools/setup_tools.sh`).
* No system Java: `jdk4py` PyPI wheel provides Temurin 25 at
  `/home/user/tools/jdk/jdk4py/java-runtime` (no `javac` — hence the jpype
  driver instead of a Java wrapper).
* `jadx-mcp.jar` ships no `jadx.cli.JadxCLI` class → `scripts/jadx_decompile.py`
  drives `jadx.api.JadxDecompiler` through `jpype1`, decompiling class-by-class
  and calling `unload()` so the heap stays flat (monolithic `save()` OOMs at
  2.8 GB on this 51k-class APK).
* apktool framework cache: `~/.local/share/apktool/framework/1.apk` (created
  automatically during decode).

## Build pipeline — what was needed and why

* **apktool 2.9.3 bundled framework is pre-API36** → `aapt2 link` failed with
  `attribute android:pageSizeCompat not found`. Fixed by vendoring
  `tools/android-36.jar` (Sable/android-platforms mirror) and installing it as
  apktool framework tag **36** (`app/apktool.yml` → `usesFramework.tag: '36'`).
  `scripts/build.sh` auto-installs it.
* **`android:pageSizeCompat` is an enum** (`enabled=32`, `disabled=64`).
  Decode under the old framework left the raw int `"32"` in the text manifest,
  which aapt2 rejects — the manifest now says `android:pageSizeCompat="enabled"`
  (semantically identical; binary AXML stores the same `32` either way).
* **apktool strips `META-INF/*.kotlin_module|.version|licenses` on rebuild**
  (they are stashed in `app/original/META-INF/`, only restored with
  `--copy-original`, which would also clobber the manifest). Fix: the zipalign
  step re-injects `app/original/**` entries that are missing
  (`scripts/zipalign.py --inject`), before signing.
* **zip alignment**: original APK page-aligns `.so` to 4096 by padding local
  header extra fields; rebuilt APKs use **32768** (covers 4K/16K/32K pages,
  matches `pageSizeCompat`). Padding is written to the *local* header only —
  mirroring it into the central directory doubles the APK growth.
* **apksigner quirk**: `verify --verbose` prints `v1: false` for targetSdk≥30
  APKs; a v1-only build fails with *"Target SDK version 36 requires a minimum
  of signature scheme v2"*. v1+v2+v3 signing → `Verifies`, v2/v3 true — that
  is what Android needs (minSdk 26).

## Verification results (final)

* `scripts/build.sh` exit 0 → `build/AirDroidKid-1.8.7.0-signed.apk`
  (91 181 143 bytes after the cert-pin patch — vs original 87 711 720;
  growth is alignment padding).
* **Entry parity: 4011/4011 original entries present** (0 missing), plus the
  3 new v1 signature files (`MANIFEST.MF`, `REMURU.SF`, `REMURU.RSA`).
  (Watch the `.gitignore` `build/` trap: a bare `build/` rule also matches
  `app/original/META-INF/com/android/**build**/…` and silently drops that
  injected file from git — rules are now `/build/` + `app/build/`.)
* All 18 `.so` STORED entries **32768-aligned**; `resources.arsc` STORED;
  `assets/assets.dat` and `libdexprotector.so` byte-identical to original;
  zip integrity OK (`testzip()` → None).
* `apksigner verify` → **Verifies**, v2=true, v3=true, signer
  `CN=Remuru RE` (SHA-256 `f9b830dc…aae160`).
* Manifest parsed from rebuilt APK: package `com.sand.airdroidkids`,
  versionCode `10807000`, versionName `1.8.7.0`, minSdk 26, targetSdk 36 —
  identical to original; `pageSizeCompat` present in the binary AXML pool.
* jadx sources: **27 244 / 27 244** top-level classes (26 967 real decompiles
  + 277 generated stubs for synthetic/empty classes — every one has smali).
* smali: **51 706** files across `smali` … `smali_classes8`, rebuilds clean.

## Remaining test ideas

* install on device/emulator (`adb install -r` — **uninstall first**, the
  signer changed), exercise launch + PIN + accessibility flows. The Java
  cert pin is bypassed; the remaining unknown is DexProtector's native
  `c()` init in `onCreate` — if the app still dies right after launch,
  capture `adb logcat -d | grep -E "AndroidRuntime|dexprotector"` and treat
  `libdexprotector.so` as the next suspect.
* compare `apktool b` output dex vs original dex (expect semantic, not byte,
  equality — smali re-assembly is deterministic but aapt2/dex layout order
  can differ).
