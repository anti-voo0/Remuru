package androidx.media3.extractor.mp4;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.w0;

/* JADX INFO: compiled from: AtomSizeTooSmallSniffFailure.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56027c;

    public a(int i10, long j10, int i11) {
        this.f56025a = i10;
        this.f56026b = j10;
        this.f56027c = i11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AtomSizeTooSmall{type=");
        sb2.append(r1.K2(this.f56025a));
        sb2.append(", size=");
        sb2.append(this.f56026b);
        sb2.append(", minHeaderSize=");
        return android.support.v4.media.b.a(sb2, this.f56027c, "}");
    }
}