package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;

/* JADX INFO: compiled from: MlltFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class l extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f55681g = "MLLT";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f55685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f55686f;

    public l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f55682b = i10;
        this.f55683c = i11;
        this.f55684d = i12;
        this.f55685e = iArr;
        this.f55686f = iArr2;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f55682b == lVar.f55682b && this.f55683c == lVar.f55683c && this.f55684d == lVar.f55684d && Arrays.equals(this.f55685e, lVar.f55685e) && Arrays.equals(this.f55686f, lVar.f55686f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f55686f) + ((Arrays.hashCode(this.f55685e) + ((((((527 + this.f55682b) * 31) + this.f55683c) * 31) + this.f55684d) * 31)) * 31);
    }
}