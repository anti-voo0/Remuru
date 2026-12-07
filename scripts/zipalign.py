#!/usr/bin/env python3
"""Pure-python zipalign for APKs (replacement for Android build-tools `zipalign`).

Why this exists: `extractNativeLibs="false"` means the dynamic libraries must be
mmap()able straight out of the APK, so the start of each uncompressed .so has to
be aligned to a page boundary inside the zip. Android checks this at install
time. The original AirDroidKid APK page-aligns its .so entries by growing the
local-header *extra field* with padding - this script does the same.

Alignment policy (mirrors `zipalign -f -p 4` plus a 32 KB upgrade for .so):
  - lib/**/*.so (STORED)      -> 32768 bytes (multiple of 4K/16K/32K pages)
  - any other STORED entry    -> 4096 bytes  (resources.arsc is mmap friendly)
  - deflated entries          -> no padding (same as stock zipalign)

Usage:
  python3 scripts/zipalign.py input.apk output.apk [--inject DIR]

--inject DIR: append every file under DIR that is missing from the archive
(apktool drops original/META-INF metadata - .kotlin_module, .version, licenses
- during rebuild, so build.sh re-injects them here, before signing).
"""
import os
import struct
import sys
import zipfile

# Extra-field header used for padding (id 0x0000 is ignored by every parser).
PAD_FIELD_ID = 0x0000
DEFAULT_ALIGN = 4096
DEFAULT_SO_ALIGN = 32768


def _pad_extra(extra: bytes, base_len: int, target: int) -> bytes:
    """Return extra grown so that (base_len + len(extra)) % target == 0."""
    cur = base_len + len(extra)
    need = (target - (cur % target)) % target
    if need == 0:
        return extra
    if need < 4:
        # too small for a field header - take a whole extra block
        need += target
    # one well-formed padding field: <id:u16><size:u16><zeros>
    field = struct.pack("<HH", PAD_FIELD_ID, need - 4) + b"\x00" * (need - 4)
    return extra + field


def zipalign(src: str, dst: str, align: int = DEFAULT_ALIGN,
             so_align: int = DEFAULT_SO_ALIGN,
             inject_dir: str = None) -> None:
    zin = zipfile.ZipFile(src, "r")
    zout = zipfile.ZipFile(dst, "w", allowZip64=True, compresslevel=9)
    # (zinfo, padded_extra, original_extra): zipalign must pad the LOCAL
    # header only - the central directory keeps the original small extra,
    # otherwise every pad byte is stored twice.
    padded = []
    try:
        present = {i.filename for i in zin.infolist()}
        for info in zin.infolist():
            ni = zipfile.ZipInfo(info.filename, date_time=info.date_time)
            ni.compress_type = info.compress_type
            ni.external_attr = info.external_attr
            ni.internal_attr = info.internal_attr
            ni.create_system = info.create_system
            ni.comment = info.comment
            ni.create_version = info.create_version
            ni.extract_version = info.extract_version

            if info.filename.endswith(".so") and info.compress_type == zipfile.ZIP_STORED:
                target = so_align
            elif info.compress_type == zipfile.ZIP_STORED:
                target = align
            else:
                target = 0  # deflated - no alignment required

            name_bytes = info.filename.encode("utf-8")
            if target:
                # header_offset == current output position (zipfile records it
                # from fp.tell() the moment the entry is opened for writing)
                pos = zout.fp.tell()
                base = pos + 30 + len(name_bytes)
                ni.extra = _pad_extra(info.extra or b"", base, target)
                ni._compresslevel = 9
                padded.append((ni, ni.extra, info.extra or b""))
            elif ni.compress_type == zipfile.ZIP_DEFLATED:
                ni._compresslevel = 9

            with zout.open(ni, "w") as dst_f, zin.open(info, "r") as src_f:
                while True:
                    chunk = src_f.read(1 << 20)
                    if not chunk:
                        break
                    dst_f.write(chunk)

        # inject missing metadata (e.g. original/META-INF) before signing
        if inject_dir and os.path.isdir(inject_dir):
            for root, _dirs, files in os.walk(inject_dir):
                for name in sorted(files):
                    full = os.path.join(root, name)
                    rel = os.path.relpath(full, inject_dir).replace(os.sep, "/")
                    if rel in present:
                        continue
                    ni = zipfile.ZipInfo(rel)
                    ni.compress_type = zipfile.ZIP_DEFLATED
                    ni.external_attr = 0o644 << 16
                    ni.create_system = 3
                    with open(full, "rb") as f:
                        zout.writestr(ni, f.read())
                    present.add(rel)
        # strip padding from the central directory copies before closing
        for ni, _padded, original in padded:
            ni.extra = original
    finally:
        zout.close()
        zin.close()


def verify(path: str, align: int = DEFAULT_ALIGN,
           so_align: int = DEFAULT_SO_ALIGN) -> bool:
    """Check alignment the same way installd does (via local headers)."""
    ok = True
    with zipfile.ZipFile(path) as z:
        for info in z.infolist():
            with open(path, "rb") as f:
                f.seek(info.header_offset)
                hdr = f.read(30)
                if hdr[:4] != b"PK\x03\x04":
                    print(f"BAD local header: {info.filename}")
                    ok = False
                    continue
                nlen, elen = struct.unpack("<HH", hdr[26:30])
                data_off = info.header_offset + 30 + nlen + elen
            if info.filename.endswith(".so") and info.compress_type == zipfile.ZIP_STORED:
                target = so_align
            elif info.compress_type == zipfile.ZIP_STORED:
                target = align
            else:
                continue
            if data_off % target != 0:
                print(f"MISALIGNED ({data_off} % {target} = {data_off % target}): "
                      f"{info.filename}")
                ok = False
    return ok


def main() -> int:
    args = [a for a in sys.argv[1:]]
    inject = None
    if "--inject" in args:
        i = args.index("--inject")
        inject = args[i + 1]
        del args[i:i + 2]
    if len(args) < 2:
        print(__doc__)
        return 2
    src, dst = args[0], args[1]
    zipalign(src, dst, inject_dir=inject)
    if verify(dst):
        print(f"zipalign OK: {dst}")
        return 0
    print("zipalign FAILED verification")
    return 1


if __name__ == "__main__":
    sys.exit(main())
