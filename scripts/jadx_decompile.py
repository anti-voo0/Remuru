#!/usr/bin/env python3
"""Decompile an APK to Java sources using the jadx API in tools/jadx-mcp.jar.

Drives jadx.api.JadxDecompiler from Python through jpype1 (the jar ships no
CLI class). Classes are decompiled one at a time and unloaded immediately
after writing, so heap stays roughly flat no matter how big the app is -
the monolithic JadxDecompiler.save() path OOMs on this 8-dex / 51k-class APK
inside the sandbox's 3.8 GB of RAM.

Usage:
  python3 scripts/jadx_decompile.py [input.apk] [output-dir]

Environment:
  JADX_HEAP    max JVM heap (default 2800m)
  JADX_THREADS worker threads for the dex load stage (default 2)
  LIBJVM / JAVA_HOME   locate libjvm.so
"""
import os
import sys
import time

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
JADX_JAR = os.path.join(REPO, "tools", "jadx-mcp.jar")


def find_libjvm() -> str:
    env = os.environ.get("LIBJVM")
    if env and os.path.exists(env):
        return env
    java_home = os.environ.get("JAVA_HOME")
    candidates = []
    if java_home:
        candidates.append(os.path.join(java_home, "lib", "server", "libjvm.so"))
    candidates.append("/home/user/tools/jdk/jdk4py/java-runtime/lib/server/libjvm.so")
    for root in ("/usr/lib/jvm",):
        if os.path.isdir(root):
            for name in sorted(os.listdir(root)):
                candidates.append(os.path.join(root, name, "lib", "server", "libjvm.so"))
    for c in candidates:
        if os.path.exists(c):
            return c
    raise SystemExit("libjvm.so not found - set LIBJVM or JAVA_HOME")


def class_out_path(out_dir: str, full_name: str) -> str:
    return os.path.join(out_dir, *full_name.split(".")) + ".java"


def main() -> int:
    apk = (sys.argv[1] if len(sys.argv) > 1
           else os.path.join(REPO, "apk", "extracted", "AirDroidKid-1.8.7.0.apk"))
    out = (sys.argv[2] if len(sys.argv) > 2
           else os.path.join(REPO, "jadx"))
    if not os.path.exists(apk):
        raise SystemExit(f"input APK not found: {apk}")
    os.makedirs(out, exist_ok=True)

    import jpype

    heap = os.environ.get("JADX_HEAP", "2800m")
    threads = int(os.environ.get("JADX_THREADS", "2"))
    libjvm = find_libjvm()
    print(f"[jadx] libjvm={libjvm} heap={heap} threads={threads}", flush=True)
    jpype.startJVM(libjvm, f"-Xmx{heap}", classpath=[JADX_JAR], convertStrings=False)

    JFile = jpype.JClass("java.io.File")
    JArrayList = jpype.JClass("java.util.ArrayList")
    JadxDecompiler = jpype.JClass("jadx.api.JadxDecompiler")
    JadxArgs = jpype.JClass("jadx.api.JadxArgs")

    args = JadxArgs()
    files = JArrayList()
    files.add(JFile(apk))
    args.setInputFiles(files)
    args.setOutDir(JFile(out))
    args.setThreadsCount(threads)
    args.setSkipResources(True)          # res/lib/assets live in app/ (apktool)
    args.setExportAsGradleProject(False)
    try:
        args.setShowInconsistentCode(True)
    except Exception:
        pass
    try:
        args.setDeobfuscationOn(False)   # keep original names -> matches smali
    except Exception:
        pass

    def heap_mb() -> str:
        rt = jpype.java.lang.Runtime.getRuntime()
        return f"used={(rt.totalMemory() - rt.freeMemory()) >> 20}MB/" \
               f"max={rt.maxMemory() >> 20}MB"

    t0 = time.time()
    jd = JadxDecompiler(args)
    print(f"[jadx] loading {apk} ...", flush=True)
    jd.load()
    classes = jd.getClasses()
    total = classes.size()
    print(f"[jadx] loaded, {total} top-level classes, {heap_mb()} "
          f"in {time.time() - t0:.1f}s", flush=True)

    def find_smali(full: str):
        rel = full.replace(".", "/") + ".smali"
        app = os.path.join(REPO, "app")
        if not os.path.isdir(app):
            return None
        for d in sorted(os.listdir(app)):
            if d.startswith("smali"):
                p = os.path.join(app, d, rel)
                if os.path.exists(p):
                    return p
        return None

    def gen_stub(full: str) -> str:
        """Minimal .java for classes jadx emits no source for (synthetic
        package-info / empty R8 marker classes). Signature parsed from smali."""
        mods, kind, sup, ifaces, src_note = [], "class", None, [], None
        smali = find_smali(full)
        if smali:
            with open(smali, encoding="utf-8", errors="replace") as f:
                for line in f:
                    s = line.strip()
                    if s.startswith(".class"):
                        for w in s.split()[1:-1]:
                            if w in ("public", "private", "protected", "final",
                                     "abstract", "static"):
                                mods.append(w)
                            elif w in ("interface", "annotation", "enum"):
                                kind = {"annotation": "annotation"}.get(w, w)
                    elif s.startswith(".super"):
                        sup = s.split()[1]
                    elif s.startswith(".implements"):
                        ifaces.append(s.split()[1])
                    elif s.startswith(".source"):
                        src_note = s.split(".source", 1)[1].strip().strip('"')
                    elif s and not s.startswith("#"):
                        break

        def jt(t: str) -> str:
            if t.startswith("L") and t.endswith(";"):
                return t[1:-1].replace("/", ".")
            return {"I": "int", "Z": "boolean", "V": "void", "J": "long",
                    "F": "float", "D": "double"}.get(t, t)

        mods = [m for m in dict.fromkeys(mods) if m != "synthetic"]
        pkg, _, cls = full.rpartition(".")
        header = f"{' '.join(mods + [kind])} {cls}".replace("  ", " ").strip()
        ext = ""
        if kind == "interface" and ifaces:
            ext = f" extends {jt(ifaces[0])}"
        elif kind == "class":
            if sup and jt(sup) not in ("java.lang.Object",):
                ext = f" extends {jt(sup)}"
            impl = [jt(i) for i in ifaces]
            if impl:
                ext += (" implements " if not ext else ", ") + ", ".join(impl)
        provenance = (f"app/{os.path.relpath(smali, os.path.join(REPO, 'app'))}"
                      if smali else "smali not found")
        note = f' (original .source "{src_note}")' if src_note else ""
        return (
            f"// AUTO-GENERATED STUB - jadx emits no source for this class\n"
            f"// (synthetic / empty class). Ground truth: {provenance}{note}\n"
            f"{header}{ext} {{\n}}\n"
        )

    written = skipped = failed = 0
    t1 = time.time()
    for i in range(total):
        cls = classes[i]
        try:
            full = str(cls.getFullName())
            path = class_out_path(out, full)
            if os.path.exists(path) and os.path.getsize(path) > 0:
                skipped += 1
                continue
            cls.decompile()                 # void - populates the code cache
            code = cls.getCode()            # java.lang.String (or null)
            src = str(code) if code is not None else ""
            if not src or not src.strip() or src == "null":
                failed += 1
                cls.unload()
                continue
            os.makedirs(os.path.dirname(path), exist_ok=True)
            with open(path, "w", encoding="utf-8") as f:
                f.write(src)
            written += 1
            cls.unload()  # drop cached source so heap stays flat
        except Exception as e:  # noqa: BLE001 - keep going on single-class errors
            failed += 1
            print(f"[jadx] ERROR class #{i}: {e}", flush=True)
        if (i + 1) % 1000 == 0:
            rate = (i + 1) / max(time.time() - t1, 0.001)
            print(f"[jadx] progress {i + 1}/{total} ({rate:.0f} cls/s, "
                  f"{heap_mb()})", flush=True)

    # Pass 2: fill gaps (classes jadx returned empty source for) with stubs
    stubbed = still_missing = 0
    for i in range(total):
        full = str(classes[i].getFullName())
        path = class_out_path(out, full)
        if os.path.exists(path) and os.path.getsize(path) > 0:
            continue
        try:
            os.makedirs(os.path.dirname(path), exist_ok=True)
            with open(path, "w", encoding="utf-8") as f:
                f.write(gen_stub(full))
            stubbed += 1
        except Exception as e:  # noqa: BLE001
            still_missing += 1
            print(f"[jadx] STUB-ERROR {full}: {e}", flush=True)

    print(f"[jadx] DONE: written={written} skipped={skipped} failed={failed} "
          f"stubbed={stubbed} missing={still_missing} "
          f"in {time.time() - t1:.1f}s ({heap_mb()})", flush=True)
    jpype.shutdownJVM()
    return 0 if still_missing == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
