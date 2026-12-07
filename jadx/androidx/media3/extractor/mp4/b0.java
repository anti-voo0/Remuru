package androidx.media3.extractor.mp4;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f56105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f56107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f56108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f56110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f56111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f56112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f56113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f56114j;

    public b0(y yVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, int[] iArr3, boolean z10, long j10, int i11) {
        j0.d(iArr.length == jArr2.length);
        j0.d(jArr.length == jArr2.length);
        j0.d(iArr2.length == jArr2.length);
        this.f56105a = yVar;
        this.f56107c = jArr;
        this.f56108d = iArr;
        this.f56109e = i10;
        this.f56110f = jArr2;
        this.f56111g = iArr2;
        this.f56112h = iArr3;
        this.f56114j = z10;
        this.f56113i = j10;
        this.f56106b = i11;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j10) {
        if (!c()) {
            return -1;
        }
        int i10 = 0;
        if (this.f56114j) {
            return r1.n(this.f56110f, j10, true, false);
        }
        int length = this.f56112h.length - 1;
        int i11 = -1;
        while (i10 <= length) {
            int iA = androidx.appcompat.widget.a.a(length, i10, 2, i10);
            if (this.f56110f[this.f56112h[iA]] <= j10) {
                i10 = iA + 1;
                i11 = iA;
            } else {
                length = iA - 1;
            }
        }
        if (i11 == -1) {
            return -1;
        }
        long j11 = this.f56110f[this.f56112h[i11]];
        if (j11 == j10) {
            while (i11 > 0 && this.f56110f[this.f56112h[i11 - 1]] == j11) {
                i11--;
            }
        }
        return this.f56112h[i11];
    }

    public int b(long j10) {
        if (!c()) {
            return -1;
        }
        int i10 = 0;
        if (this.f56114j) {
            return r1.j(this.f56110f, j10, true, false);
        }
        int length = this.f56112h.length - 1;
        int i11 = -1;
        while (i10 <= length) {
            int iA = androidx.appcompat.widget.a.a(length, i10, 2, i10);
            if (this.f56110f[this.f56112h[iA]] >= j10) {
                length = iA - 1;
                i11 = iA;
            } else {
                i10 = iA + 1;
            }
        }
        if (i11 == -1) {
            return -1;
        }
        long j11 = this.f56110f[this.f56112h[i11]];
        if (j11 == j10) {
            while (true) {
                int[] iArr = this.f56112h;
                if (i11 >= iArr.length - 1) {
                    break;
                }
                int i12 = i11 + 1;
                if (this.f56110f[iArr[i12]] != j11) {
                    break;
                }
                i11 = i12;
            }
        }
        return this.f56112h[i11];
    }

    public boolean c() {
        return this.f56110f.length > 0;
    }
}