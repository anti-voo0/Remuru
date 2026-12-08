# Remuru — AirDroid Kid 1.8.7.0 (reverse-engineering workspace)

> **New here? Read [`docs/GUIDE.md`](docs/GUIDE.md) first** — the complete
> step-by-step guide: environment setup, finding code, editing rules,
> building, installing, debugging and troubleshooting. Deep RE findings live
> in [`docs/RE-NOTES.md`](docs/RE-NOTES.md).

Full decompile of **AirDroidKid-1.8.7.0.apk** (package `com.sand.airdroidkids`,
versionCode `10807000`, targetSdk 36) into a *modifiable + rebuildable* apktool
project, plus readable Java sources from jadx.

| what | where |
|---|---|
| **apktool project** (manifest, `smali*/`, `res/`, `assets/`, `lib/`) | [`app/`](app/) |
| **jadx Java/Kotlin sources** | [`jadx/`](jadx/) |
| build tools (apktool 2.9.3, apksigner, jadx core) | [`tools/`](tools/) |
| build / decompile / zipalign scripts | [`scripts/`](scripts/) |
| engineering notes from the RE session | [`docs/RE-NOTES.md`](docs/RE-NOTES.md) |
| original APK (7z volumes, split for GitHub) | branch `main`, tag `Temp` |

## Layout details

* `app/` — produced by `apktool d`. 8 dex files → `smali/` … `smali_classes8/`
  (51 706 `.smali` files). Rebuilds bit-for-bit-compatible logic with apktool.
* `jadx/` — one `.java` file per top-level class (27 244), written by
  `scripts/jadx_decompile.py`. Obfuscated names are kept **as-is** so they line
  up with the smali tree.
* `build/` — output of `scripts/build.sh` (git-ignored).
* `apk/` — original APK + extraction staging (git-ignored; the canonical copy
  lives on `main` as `AirDroidKid-1.8.7.0.7z.001..003`).

## Requirements

* Java 11+ (`JAVA_HOME`, or the sandbox runtime at
  `/home/user/tools/jdk/jdk4py/java-runtime`)
* `python3` with `jpype1`, `py7zr` (`pip install jpype1 py7zr`)

## Build a working APK

```bash
./scripts/build.sh
# -> build/AirDroidKid-1.8.7.0-signed.apk   (zip-aligned + v2/v3 signed)
```

Pipeline:

1. **framework check** — installs `tools/android-36.jar` as apktool framework
   tag `36` if needed (API-36 attributes such as `android:pageSizeCompat`
   don't exist in apktool's bundled framework and break `aapt2 link`).
2. `apktool b` — smali → dex, resources → `resources.arsc`.
3. `scripts/zipalign.py` — pure-python zipalign: page-aligns every STORED
   `.so` to **32 KB** (local-header padding, same technique as the original),
   other STORED entries to 4 KB, and re-injects `app/original/META-INF`
   metadata (`.kotlin_module`, `.version`, licenses) that apktool strips.
4. `apksigner sign` (v1+v2+v3) + `apksigner verify`.

First run auto-generates `tools/release.keystore` (alias `remuru`, password
`remuru`) — it is committed so every rebuild keeps the same signature and can
update a previously installed build.

> The APK is re-signed with the project keystore, **not** Sand Studio's key:
> uninstall any stock install before sideloading a build.
> `apksigner` reports `v1: false` for targetSdk ≥ 30 APKs that also carry
> v2/v3 — that is its policy display, v2+v3 verify OK and that is what
> Android ≥ 7 installs with.

## Modify the app

1. Edit smali under `app/smali*/…` (ground truth), or read `jadx/…` first to
   find the right place.
2. `./scripts/build.sh`
3. Install: `adb install -r build/AirDroidKid-1.8.7.0-signed.apk`

## Re-generate the trees

```bash
# smali + resources (from the original APK on branch `main`)
# -t 36 = use the API36 framework so enum attrs decode symbolically
java -jar tools/apktool.jar if tools/android-36.jar -t 36   # once per machine
java -jar tools/apktool.jar d -f -t 36 -o app apk/AirDroidKid-1.8.7.0.apk

# java sources (resumable; safe to re-run after interruptions)
python3 scripts/jadx_decompile.py apk/AirDroidKid-1.8.7.0.apk jadx
```

## Tool provenance (offline-friendly)

GitHub release downloads and Maven Central are unreachable from this sandbox,
so all binaries come from the npm registry and are vendored in `tools/`:

| tool | version | source |
|---|---|---|
| apktool | 2.9.3 | npm `apktool-node@0.3.4` → `lib/apktool.jar` |
| apksigner | 0.9 | npm `apktool-node@0.3.4` → `lib/apksigner.jar` |
| jadx core (no CLI, driven via API) | embedded in `jadx-mcp@1.4.1` | npm `jadx-mcp` → `jadx-mcp.jar` |
| Android platform jar (framework `tag: 36`) | API 36 | `Sable/android-platforms` → `android-36/android.jar` |

`tools/setup_tools.sh` re-downloads and re-vendors them on a fresh clone
(npm registry + api.github.com are the only reachable hosts in this sandbox;
GitHub *release* assets and Maven Central are blocked).
