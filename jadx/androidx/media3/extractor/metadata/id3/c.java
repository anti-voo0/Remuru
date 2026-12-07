package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: ChapterFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f55633h = "CHAP";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f55637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f55638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f55639g;

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f55634b = str;
        this.f55635c = i10;
        this.f55636d = i11;
        this.f55637e = j10;
        this.f55638f = j11;
        this.f55639g = iVarArr;
    }

    public i d(int i10) {
        return this.f55639g[i10];
    }

    public int e() {
        return this.f55639g.length;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f55635c == cVar.f55635c && this.f55636d == cVar.f55636d && this.f55637e == cVar.f55637e && this.f55638f == cVar.f55638f && Objects.equals(this.f55634b, cVar.f55634b) && Arrays.equals(this.f55639g, cVar.f55639g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f55635c) * 31) + this.f55636d) * 31) + ((int) this.f55637e)) * 31) + ((int) this.f55638f)) * 31;
        String str = this.f55634b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}