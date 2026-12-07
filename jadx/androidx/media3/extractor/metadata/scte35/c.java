package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.g1;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c extends androidx.media3.extractor.metadata.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55710d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55711e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55712f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55713g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55714h = 255;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f55715a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r0 f55716b = new r0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1 f55717c;

    @Override // androidx.media3.extractor.metadata.d
    protected g1 b(androidx.media3.extractor.metadata.b bVar, ByteBuffer byteBuffer) {
        c1 c1Var = this.f55717c;
        if (c1Var == null || bVar.f55573m != c1Var.f()) {
            c1 c1Var2 = new c1(bVar.f50214f);
            this.f55717c = c1Var2;
            c1Var2.a(bVar.f50214f - bVar.f55573m);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f55715a.h0(bArrArray, iLimit);
        this.f55716b.p(bArrArray, iLimit);
        this.f55716b.s(39);
        long jH = (((long) this.f55716b.h(1)) << 32) | ((long) this.f55716b.h(32));
        this.f55716b.s(20);
        int iH = this.f55716b.h(12);
        int iH2 = this.f55716b.h(8);
        this.f55715a.l0(14);
        g1.a aVarD = iH2 != 0 ? iH2 != 255 ? iH2 != 4 ? iH2 != 5 ? iH2 != 6 ? null : g.d(this.f55715a, jH, this.f55717c) : d.d(this.f55715a, jH, this.f55717c) : f.d(this.f55715a) : a.d(this.f55715a, iH, jH) : new e();
        return aVarD == null ? new g1(new g1.a[0]) : new g1(aVarD);
    }
}