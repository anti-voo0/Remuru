package androidx.profileinstaller;

import androidx.camera.camera2.internal.u;

/* JADX INFO: compiled from: FileSectionType.java */
/* JADX INFO: loaded from: classes3.dex */
enum f {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    f(long j10) {
        this.mValue = j10;
    }

    static f b(long j10) {
        for (f fVar : values()) {
            if (fVar.mValue == j10) {
                return fVar;
            }
        }
        throw new IllegalArgumentException(u.a("Unsupported FileSection Type ", j10));
    }

    public long c() {
        return this.mValue;
    }
}