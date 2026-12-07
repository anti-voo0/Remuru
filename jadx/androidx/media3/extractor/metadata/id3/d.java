package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: ChapterTocFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f55640g = "CTOC";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f55644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f55645f;

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f55641b = str;
        this.f55642c = z10;
        this.f55643d = z11;
        this.f55644e = strArr;
        this.f55645f = iVarArr;
    }

    public i d(int i10) {
        return this.f55645f[i10];
    }

    public int e() {
        return this.f55645f.length;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f55642c == dVar.f55642c && this.f55643d == dVar.f55643d && Objects.equals(this.f55641b, dVar.f55641b) && Arrays.equals(this.f55644e, dVar.f55644e) && Arrays.equals(this.f55645f, dVar.f55645f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.f55642c ? 1 : 0)) * 31) + (this.f55643d ? 1 : 0)) * 31;
        String str = this.f55641b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}