package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: PrivateCommand.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f55708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f55709c;

    private a(long j10, byte[] bArr, long j11) {
        this.f55707a = j11;
        this.f55708b = j10;
        this.f55709c = bArr;
    }

    static a d(s0 s0Var, int i10, long j10) {
        long jW = s0Var.W();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        s0Var.w(bArr, 0, i11);
        return new a(jW, bArr, j10);
    }

    @Override // androidx.media3.extractor.metadata.scte35.b
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb2.append(this.f55707a);
        sb2.append(", identifier= ");
        return android.support.v4.media.session.b.a(sb2, this.f55708b, " }");
    }
}