package androidx.media3.extractor.ogg;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.a0;
import androidx.media3.extractor.b0;
import androidx.media3.extractor.ogg.i;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.y;
import androidx.media3.extractor.z;
import com.google.common.base.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte f56379t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f56380u = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private b0 f56381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private a f56382s;

    /* JADX INFO: compiled from: FlacReader.java */
    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b0 f56383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b0.a f56384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f56385c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f56386d = -1;

        public a(b0 b0Var, b0.a aVar) {
            this.f56383a = b0Var;
            this.f56384b = aVar;
        }

        @Override // androidx.media3.extractor.ogg.g
        public long a(t tVar) {
            long j10 = this.f56386d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f56386d = -1L;
            return j11;
        }

        @Override // androidx.media3.extractor.ogg.g
        public s0 b() {
            j0.g0(this.f56385c != -1);
            return new a0(this.f56383a, this.f56385c);
        }

        @Override // androidx.media3.extractor.ogg.g
        public void c(long j10) {
            long[] jArr = this.f56384b.f55233a;
            this.f56386d = jArr[r1.n(jArr, j10, true, true)];
        }

        public void d(long j10) {
            this.f56385c = j10;
        }
    }

    b() {
    }

    private int n(androidx.media3.common.util.s0 s0Var) {
        int i10 = (s0Var.f()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            s0Var.l0(4);
            s0Var.d0();
        }
        int iK = y.k(s0Var, i10);
        s0Var.j0(0);
        return iK;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(androidx.media3.common.util.s0 s0Var) {
        return s0Var.a() >= 5 && s0Var.U() == 127 && s0Var.W() == 1179402563;
    }

    @Override // androidx.media3.extractor.ogg.i
    protected long f(androidx.media3.common.util.s0 s0Var) {
        if (o(s0Var.f())) {
            return n(s0Var);
        }
        return -1L;
    }

    @Override // androidx.media3.extractor.ogg.i
    @xc.e(expression = {"#3.format"}, result = false)
    protected boolean h(androidx.media3.common.util.s0 s0Var, long j10, i.b bVar) {
        byte[] bArrF = s0Var.f();
        b0 b0Var = this.f56381r;
        if (b0Var == null) {
            b0 b0Var2 = new b0(bArrF, 17);
            this.f56381r = b0Var2;
            m0.b bVarB = b0Var2.i(Arrays.copyOfRange(bArrF, 9, s0Var.j()), null).b();
            bVarB.X("audio/ogg");
            bVar.f56434a = bVarB.Q();
            return true;
        }
        byte b10 = bArrF[0];
        if ((b10 & 127) == 3) {
            b0.a aVarF = z.f(s0Var);
            b0 b0VarC = b0Var.c(aVarF);
            this.f56381r = b0VarC;
            this.f56382s = new a(b0VarC, aVarF);
            return true;
        }
        if (b10 != -1) {
            return true;
        }
        a aVar = this.f56382s;
        if (aVar != null) {
            aVar.d(j10);
            bVar.f56435b = this.f56382s;
        }
        bVar.f56434a.getClass();
        return false;
    }

    @Override // androidx.media3.extractor.ogg.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f56381r = null;
            this.f56382s = null;
        }
    }
}