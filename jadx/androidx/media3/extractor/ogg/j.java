package androidx.media3.extractor.ogg;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.d1;
import androidx.media3.extractor.ogg.i;
import com.google.common.collect.k6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class j extends i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private a f56436r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f56437s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f56438t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private d1.c f56439u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private d1.a f56440v;

    /* JADX INFO: compiled from: VorbisReader.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1.c f56441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d1.a f56442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f56443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d1.b[] f56444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f56445e;

        public a(d1.c cVar, d1.a aVar, byte[] bArr, d1.b[] bVarArr, int i10) {
            this.f56441a = cVar;
            this.f56442b = aVar;
            this.f56443c = bArr;
            this.f56444d = bVarArr;
            this.f56445e = i10;
        }
    }

    j() {
    }

    @m1
    static void n(s0 s0Var, long j10) {
        if (s0Var.b() < s0Var.j() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(s0Var.f(), s0Var.j() + 4);
            s0Var.h0(bArrCopyOf, bArrCopyOf.length);
        } else {
            s0Var.i0(s0Var.j() + 4);
        }
        byte[] bArrF = s0Var.f();
        bArrF[s0Var.j() - 4] = (byte) (j10 & 255);
        bArrF[s0Var.j() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrF[s0Var.j() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrF[s0Var.j() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f56444d[p(b10, aVar.f56445e, 1)].f55304a ? aVar.f56441a.f55314g : aVar.f56441a.f55315h;
    }

    @m1
    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean r(s0 s0Var) {
        try {
            return d1.o(1, s0Var, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.ogg.i
    protected void e(long j10) {
        super.e(j10);
        this.f56438t = j10 != 0;
        d1.c cVar = this.f56439u;
        this.f56437s = cVar != null ? cVar.f55314g : 0;
    }

    @Override // androidx.media3.extractor.ogg.i
    protected long f(s0 s0Var) {
        if ((s0Var.f()[0] & 1) == 1) {
            return -1L;
        }
        byte b10 = s0Var.f()[0];
        a aVar = this.f56436r;
        aVar.getClass();
        int iO = o(b10, aVar);
        long j10 = this.f56438t ? (this.f56437s + iO) / 4 : 0;
        n(s0Var, j10);
        this.f56438t = true;
        this.f56437s = iO;
        return j10;
    }

    @Override // androidx.media3.extractor.ogg.i
    @xc.e(expression = {"#3.format"}, result = false)
    protected boolean h(s0 s0Var, long j10, i.b bVar) throws IOException {
        if (this.f56436r != null) {
            bVar.f56434a.getClass();
            return false;
        }
        a aVarQ = q(s0Var);
        this.f56436r = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        d1.c cVar = aVarQ.f56441a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f55317j);
        arrayList.add(aVarQ.f56443c);
        g1 g1VarD = d1.d(k6.E(aVarQ.f56442b.f55302b));
        m0.b bVar2 = new m0.b();
        bVar2.X("audio/ogg");
        bVar2.A0("audio/vorbis");
        bVar2.T(cVar.f55312e);
        bVar2.u0(cVar.f55311d);
        bVar2.U(cVar.f55309b);
        bVar2.B0(cVar.f55310c);
        bVar2.l0(arrayList);
        bVar2.s0(g1VarD);
        bVar.f56434a = bVar2.Q();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f56436r = null;
            this.f56439u = null;
            this.f56440v = null;
        }
        this.f56437s = 0;
        this.f56438t = false;
    }

    @q0
    @m1
    a q(s0 s0Var) throws IOException {
        d1.c cVar = this.f56439u;
        if (cVar == null) {
            this.f56439u = d1.l(s0Var);
            return null;
        }
        d1.a aVar = this.f56440v;
        if (aVar == null) {
            this.f56440v = d1.k(s0Var, true, true);
            return null;
        }
        byte[] bArr = new byte[s0Var.j()];
        System.arraycopy(s0Var.f(), 0, bArr, 0, s0Var.j());
        d1.b[] bVarArrM = d1.m(s0Var, cVar.f55309b);
        return new a(cVar, aVar, bArr, bVarArrM, d1.b(bVarArrM.length - 1));
    }
}