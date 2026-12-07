package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.m0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.drm.r;
import androidx.media3.exoplayer.s3;
import androidx.media3.extractor.a1;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class p1 implements androidx.media3.extractor.a1 {

    @androidx.annotation.m1
    static final int M = 1000;
    private static final String N = "SampleQueue";
    private boolean B;
    private boolean E;

    @androidx.annotation.q0
    private androidx.media3.common.m0 F;

    @androidx.annotation.q0
    private androidx.media3.common.m0 G;
    private long H;
    private boolean J;
    private long K;
    private boolean L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n1 f53455d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.exoplayer.drm.r f53458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final q.a f53459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private d f53460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f53461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private DrmSession f53462k;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f53470s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f53471t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f53472u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f53473v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f53456e = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f53463l = 1000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f53464m = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f53465n = new long[1000];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long[] f53468q = new long[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f53467p = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f53466o = new int[1000];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a1.a[] f53469r = new a1.a[1000];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z1<c> f53457f = new z1<>(new o1());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f53474w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53476y = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53477z = Long.MIN_VALUE;
    private boolean D = true;
    private boolean C = true;
    private boolean I = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53475x = Long.MIN_VALUE;
    private int A = -1;

    /* JADX INFO: compiled from: SampleQueue.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f53479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public a1.a f53480c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SampleQueue.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.m0 f53481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f53482b;

        private c(androidx.media3.common.m0 m0Var, r.b bVar) {
            this.f53481a = m0Var;
            this.f53482b = bVar;
        }
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface d {
        void r(androidx.media3.common.m0 m0Var);
    }

    protected p1(androidx.media3.exoplayer.upstream.b bVar, @androidx.annotation.q0 androidx.media3.exoplayer.drm.r rVar, @androidx.annotation.q0 q.a aVar) {
        this.f53458g = rVar;
        this.f53459h = aVar;
        this.f53455d = new n1(bVar);
    }

    private int A(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f53468q[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f53467p[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f53463l) {
                i10 = 0;
            }
        }
        return i12;
    }

    private long G(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int I = I(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f53468q[I]);
            if ((this.f53467p[I] & 1) != 0) {
                return jMax;
            }
            I--;
            if (I == -1) {
                I = this.f53463l - 1;
            }
        }
        return jMax;
    }

    private int I(int i10) {
        int i11 = this.f53472u + i10;
        int i12 = this.f53463l;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean M() {
        return this.f53473v != this.f53470s;
    }

    private boolean R(int i10) {
        DrmSession drmSession = this.f53462k;
        if (drmSession == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.f53467p[i10] & 1073741824) == 0 && this.f53462k.a();
    }

    private void T(androidx.media3.common.m0 m0Var, s3 s3Var) {
        androidx.media3.common.m0 m0Var2 = this.f53461j;
        boolean z10 = m0Var2 == null;
        DrmInitData drmInitData = m0Var2 == null ? null : m0Var2.f48332t;
        this.f53461j = m0Var;
        DrmInitData drmInitData2 = m0Var.f48332t;
        androidx.media3.exoplayer.drm.r rVar = this.f53458g;
        s3Var.f52820b = rVar != null ? m0Var.c(rVar.a(m0Var)) : m0Var;
        s3Var.f52819a = this.f53462k;
        if (this.f53458g == null) {
            return;
        }
        if (z10 || !Objects.equals(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f53462k;
            DrmSession drmSessionC = this.f53458g.c(this.f53459h, m0Var);
            this.f53462k = drmSessionC;
            s3Var.f52819a = drmSessionC;
            if (drmSession != null) {
                drmSession.e(this.f53459h);
            }
        }
    }

    private synchronized int U(s3 s3Var, DecoderInputBuffer decoderInputBuffer, boolean z10, boolean z11, b bVar) {
        boolean z12 = false;
        decoderInputBuffer.f50213e = false;
        int iH = H();
        int i10 = this.A;
        if (i10 != -1 && iH >= i10) {
            z12 = true;
        }
        if (M() && !z12) {
            androidx.media3.common.m0 m0Var = this.f53457f.f(iH).f53481a;
            if (!z10 && m0Var == this.f53461j) {
                int I = I(this.f53473v);
                if (!R(I)) {
                    decoderInputBuffer.f50213e = true;
                    return -3;
                }
                decoderInputBuffer.o(this.f53467p[I]);
                if (this.f53473v == this.f53470s - 1 && (z11 || this.B)) {
                    decoderInputBuffer.e(536870912);
                }
                decoderInputBuffer.f50214f = this.f53468q[I];
                bVar.f53478a = this.f53466o[I];
                bVar.f53479b = this.f53465n[I];
                bVar.f53480c = this.f53469r[I];
                return -4;
            }
            T(m0Var, s3Var);
            return -5;
        }
        if (!z11 && !this.B && !z12) {
            androidx.media3.common.m0 m0Var2 = this.G;
            if (m0Var2 == null || (!z10 && m0Var2 == this.f53461j)) {
                return -3;
            }
            m0Var2.getClass();
            T(m0Var2, s3Var);
            return -5;
        }
        decoderInputBuffer.o(4);
        decoderInputBuffer.f50214f = Long.MIN_VALUE;
        return -4;
    }

    private void Z() {
        DrmSession drmSession = this.f53462k;
        if (drmSession != null) {
            drmSession.e(this.f53459h);
            this.f53462k = null;
            this.f53461j = null;
        }
    }

    private synchronized void c0() {
        this.f53473v = 0;
        this.f53455d.o();
    }

    private synchronized boolean i(long j10) {
        if (this.f53470s == 0) {
            return j10 > this.f53476y;
        }
        if (F() >= j10) {
            return false;
        }
        x(this.f53471t + l(j10));
        return true;
    }

    private synchronized boolean i0(androidx.media3.common.m0 m0Var) {
        try {
            this.D = false;
            if (Objects.equals(m0Var, this.G)) {
                return false;
            }
            if (this.f53457f.h() || !this.f53457f.g().f53481a.equals(m0Var)) {
                this.G = m0Var;
            } else {
                this.G = this.f53457f.g().f53481a;
            }
            boolean z10 = this.I;
            androidx.media3.common.m0 m0Var2 = this.G;
            this.I = z10 & j(m0Var2.f48328p, m0Var2.f48323k);
            this.J = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean j(@androidx.annotation.q0 String str, @androidx.annotation.q0 String str2) {
        return androidx.media3.common.h1.n(str) == 1 && androidx.media3.common.h1.a(str, str2);
    }

    private synchronized void k(long j10, int i10, long j11, int i11, @androidx.annotation.q0 a1.a aVar) {
        try {
            int i12 = this.f53470s;
            if (i12 > 0) {
                int I = I(i12 - 1);
                com.google.common.base.j0.d(this.f53465n[I] + ((long) this.f53466o[I]) <= j11);
            }
            this.B = (536870912 & i10) != 0;
            this.f53477z = Math.max(this.f53477z, j10);
            long j12 = this.f53475x;
            if (j12 != Long.MIN_VALUE && this.A == -1 && j10 >= j12) {
                this.A = this.f53471t + this.f53470s;
            }
            int I2 = I(this.f53470s);
            this.f53468q[I2] = j10;
            this.f53465n[I2] = j11;
            this.f53466o[I2] = i11;
            this.f53467p[I2] = i10;
            this.f53469r[I2] = aVar;
            this.f53464m[I2] = this.H;
            if (this.f53457f.h() || !this.f53457f.g().f53481a.equals(this.G)) {
                androidx.media3.common.m0 m0Var = this.G;
                m0Var.getClass();
                androidx.media3.exoplayer.drm.r rVar = this.f53458g;
                this.f53457f.b(L(), new c(m0Var, rVar != null ? rVar.d(this.f53459h, m0Var) : r.b.f51756a));
            }
            int i13 = this.f53470s + 1;
            this.f53470s = i13;
            int i14 = this.f53463l;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                a1.a[] aVarArr = new a1.a[i15];
                int i16 = this.f53472u;
                int i17 = i14 - i16;
                System.arraycopy(this.f53465n, i16, jArr2, 0, i17);
                System.arraycopy(this.f53468q, this.f53472u, jArr3, 0, i17);
                System.arraycopy(this.f53467p, this.f53472u, iArr, 0, i17);
                System.arraycopy(this.f53466o, this.f53472u, iArr2, 0, i17);
                System.arraycopy(this.f53469r, this.f53472u, aVarArr, 0, i17);
                System.arraycopy(this.f53464m, this.f53472u, jArr, 0, i17);
                int i18 = this.f53472u;
                System.arraycopy(this.f53465n, 0, jArr2, i17, i18);
                System.arraycopy(this.f53468q, 0, jArr3, i17, i18);
                System.arraycopy(this.f53467p, 0, iArr, i17, i18);
                System.arraycopy(this.f53466o, 0, iArr2, i17, i18);
                System.arraycopy(this.f53469r, 0, aVarArr, i17, i18);
                System.arraycopy(this.f53464m, 0, jArr, i17, i18);
                this.f53465n = jArr2;
                this.f53468q = jArr3;
                this.f53467p = iArr;
                this.f53466o = iArr2;
                this.f53469r = aVarArr;
                this.f53464m = jArr;
                this.f53472u = 0;
                this.f53463l = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int l(long j10) {
        int i10 = this.f53470s;
        int I = I(i10 - 1);
        while (i10 > this.f53473v && this.f53468q[I] >= j10) {
            i10--;
            I--;
            if (I == -1) {
                I = this.f53463l - 1;
            }
        }
        return i10;
    }

    @Deprecated
    public static p1 m(androidx.media3.exoplayer.upstream.b bVar, Looper looper, androidx.media3.exoplayer.drm.r rVar, q.a aVar) {
        rVar.b(looper, j4.f50578c);
        aVar.getClass();
        return new p1(bVar, rVar, aVar);
    }

    public static p1 n(androidx.media3.exoplayer.upstream.b bVar, androidx.media3.exoplayer.drm.r rVar, q.a aVar) {
        rVar.getClass();
        aVar.getClass();
        return new p1(bVar, rVar, aVar);
    }

    public static p1 o(androidx.media3.exoplayer.upstream.b bVar) {
        return new p1(bVar, null, null);
    }

    private synchronized long p(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        try {
            try {
                int i10 = this.f53470s;
                if (i10 != 0) {
                    long[] jArr = this.f53468q;
                    int i11 = this.f53472u;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f53473v;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iA = A(i11, i10, j10, z10);
                        if (iA == -1) {
                            return -1L;
                        }
                        return s(iA);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private synchronized long q() {
        int i10 = this.f53470s;
        if (i10 == 0) {
            return -1L;
        }
        return s(i10);
    }

    @androidx.annotation.b0("this")
    private long s(int i10) {
        this.f53476y = Math.max(this.f53476y, G(i10));
        this.f53470s -= i10;
        int i11 = this.f53471t + i10;
        this.f53471t = i11;
        int i12 = this.f53472u + i10;
        this.f53472u = i12;
        int i13 = this.f53463l;
        if (i12 >= i13) {
            this.f53472u = i12 - i13;
        }
        int i14 = this.f53473v - i10;
        this.f53473v = i14;
        if (i14 < 0) {
            this.f53473v = 0;
        }
        this.f53457f.e(i11);
        if (this.f53470s != 0) {
            return this.f53465n[this.f53472u];
        }
        int i15 = this.f53472u;
        if (i15 == 0) {
            i15 = this.f53463l;
        }
        int i16 = i15 - 1;
        return this.f53465n[i16] + ((long) this.f53466o[i16]);
    }

    private long x(int i10) {
        int iL = L() - i10;
        boolean z10 = false;
        com.google.common.base.j0.d(iL >= 0 && iL <= this.f53470s - this.f53473v);
        int i11 = this.f53470s - iL;
        this.f53470s = i11;
        this.f53477z = Math.max(this.f53476y, G(i11));
        if (iL == 0 && this.B) {
            z10 = true;
        }
        this.B = z10;
        int i12 = this.A;
        if (i12 != -1 && i10 < i12) {
            this.A = -1;
        }
        this.f53457f.d(i10);
        int i13 = this.f53470s;
        if (i13 == 0) {
            return 0L;
        }
        int I = I(i13 - 1);
        return this.f53465n[I] + ((long) this.f53466o[I]);
    }

    private int z(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f53468q[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f53463l) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    @androidx.annotation.i
    protected androidx.media3.common.m0 B(androidx.media3.common.m0 m0Var) {
        if (this.K == 0 || m0Var.f48333u == Long.MAX_VALUE) {
            return m0Var;
        }
        m0.b bVarB = m0Var.b();
        bVarB.E0(m0Var.f48333u + this.K);
        return bVarB.Q();
    }

    public final int C() {
        return this.f53471t;
    }

    public final synchronized long D() {
        return this.f53470s == 0 ? Long.MIN_VALUE : this.f53468q[this.f53472u];
    }

    public final synchronized long E() {
        return this.f53477z;
    }

    public final synchronized long F() {
        return Math.max(this.f53476y, G(this.f53473v));
    }

    public final int H() {
        return this.f53471t + this.f53473v;
    }

    public final synchronized int J(long j10, boolean z10) throws Throwable {
        Throwable th;
        try {
            try {
                int I = I(this.f53473v);
                if (!M() || j10 < this.f53468q[I]) {
                    return 0;
                }
                if (j10 <= this.f53477z || !z10) {
                    int iA = A(I, this.f53470s - this.f53473v, j10, true);
                    if (iA == -1) {
                        return 0;
                    }
                    return iA;
                }
                try {
                    return this.f53470s - this.f53473v;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    @androidx.annotation.q0
    public final synchronized androidx.media3.common.m0 K() {
        return this.D ? null : this.G;
    }

    public final int L() {
        return this.f53471t + this.f53470s;
    }

    public final synchronized boolean N() {
        return this.A != -1;
    }

    protected final void O() {
        this.E = true;
    }

    public final synchronized boolean P() {
        return this.B;
    }

    @androidx.annotation.i
    public synchronized boolean Q(boolean z10) {
        androidx.media3.common.m0 m0Var;
        int iH = H();
        int i10 = this.A;
        boolean z11 = true;
        if (i10 != -1 && iH >= i10) {
            return true;
        }
        if (M()) {
            if (this.f53457f.f(iH).f53481a != this.f53461j) {
                return true;
            }
            return R(I(this.f53473v));
        }
        if (!z10 && !this.B && ((m0Var = this.G) == null || m0Var == this.f53461j)) {
            z11 = false;
        }
        return z11;
    }

    @androidx.annotation.i
    public void S() throws IOException {
        DrmSession drmSession = this.f53462k;
        if (drmSession == null || drmSession.getState() != 1) {
            return;
        }
        DrmSession.DrmSessionException error = this.f53462k.getError();
        error.getClass();
        throw error;
    }

    public final synchronized long V() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return M() ? this.f53464m[I(this.f53473v)] : this.H;
    }

    @androidx.annotation.i
    public void W() {
        u();
        Z();
    }

    @androidx.annotation.i
    public int X(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        int iU = U(s3Var, decoderInputBuffer, (i10 & 2) != 0, z10, this.f53456e);
        if (iU == -4 && !decoderInputBuffer.j()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f53455d.f(decoderInputBuffer, this.f53456e);
                } else {
                    this.f53455d.m(decoderInputBuffer, this.f53456e);
                }
            }
            if (!z11) {
                this.f53473v++;
            }
        }
        return iU;
    }

    @androidx.annotation.i
    public void Y() {
        b0(true);
        Z();
    }

    @Override // androidx.media3.extractor.a1
    public final void a(androidx.media3.common.util.s0 s0Var, int i10, int i11) {
        this.f53455d.q(s0Var, i10);
    }

    public final void a0() {
        b0(false);
    }

    @androidx.annotation.i
    public void b0(boolean z10) {
        this.f53455d.n();
        this.f53470s = 0;
        this.f53471t = 0;
        this.f53472u = 0;
        this.f53473v = 0;
        this.A = -1;
        this.C = true;
        this.f53474w = Long.MIN_VALUE;
        this.f53476y = Long.MIN_VALUE;
        this.f53477z = Long.MIN_VALUE;
        this.B = false;
        this.f53457f.c();
        if (z10) {
            this.F = null;
            this.G = null;
            this.D = true;
            this.I = true;
        }
    }

    @Override // androidx.media3.extractor.a1
    public final int d(androidx.media3.common.b0 b0Var, int i10, boolean z10, int i11) throws IOException {
        return this.f53455d.p(b0Var, i10, z10);
    }

    public final synchronized boolean d0(int i10) {
        c0();
        int i11 = this.f53471t;
        if (i10 >= i11 && i10 <= this.f53470s + i11) {
            int i12 = this.A;
            if (i12 != -1 && i10 >= i12) {
                return false;
            }
            this.f53474w = Long.MIN_VALUE;
            this.f53473v = i10 - i11;
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.a1
    public final void e(androidx.media3.common.m0 m0Var) {
        androidx.media3.common.m0 m0VarB = B(m0Var);
        this.E = false;
        this.F = m0Var;
        boolean zI0 = i0(m0VarB);
        d dVar = this.f53460i;
        if (dVar == null || !zI0) {
            return;
        }
        dVar.r(m0VarB);
    }

    public final synchronized boolean e0(long j10, boolean z10) throws Throwable {
        Throwable th;
        long jMin;
        p1 p1Var;
        long j11;
        int iA;
        try {
            try {
                c0();
                int I = I(this.f53473v);
                long j12 = this.f53475x;
                if (j12 != Long.MIN_VALUE) {
                    try {
                        jMin = Math.min(this.f53477z, j12);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    jMin = this.f53477z;
                }
                if (!M() || j10 < this.f53468q[I] || (j10 > jMin && !z10)) {
                    return false;
                }
                if (this.I) {
                    p1Var = this;
                    j11 = j10;
                    iA = p1Var.z(I, this.f53470s - this.f53473v, j11, z10);
                } else {
                    p1Var = this;
                    j11 = j10;
                    iA = p1Var.A(I, p1Var.f53470s - p1Var.f53473v, j11, true);
                }
                if (iA == -1) {
                    return false;
                }
                p1Var.f53474w = j11;
                p1Var.f53473v += iA;
                return true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public final synchronized void f0(long j10) throws Throwable {
        Throwable th;
        p1 p1Var;
        long j11;
        int iZ;
        try {
            try {
                if (j10 == this.f53475x) {
                    return;
                }
                int i10 = -1;
                if (j10 != Long.MIN_VALUE) {
                    if (j10 <= this.f53477z) {
                        p1Var = this;
                        j11 = j10;
                        iZ = p1Var.z(this.f53472u, this.f53470s, j11, false);
                    } else {
                        p1Var = this;
                        j11 = j10;
                        iZ = -1;
                    }
                    if (iZ != -1) {
                        i10 = p1Var.f53471t + iZ;
                    }
                    p1Var.A = i10;
                    p1Var.f53475x = j11;
                    return;
                }
                try {
                    this.A = -1;
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // androidx.media3.extractor.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
        int i13;
        if (this.E) {
            androidx.media3.common.m0 m0Var = this.F;
            m0Var.getClass();
            e(m0Var);
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.C) {
            if (!z10) {
                return;
            } else {
                this.C = false;
            }
        }
        long j11 = this.K + j10;
        if (!this.I) {
            i13 = i10;
        } else {
            if (j11 < this.f53474w) {
                return;
            }
            if (i14 == 0) {
                if (!this.J) {
                    androidx.media3.common.util.c0.n("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.G);
                    this.J = true;
                }
                i13 = i10 | 1;
            }
        }
        if (this.L) {
            if (!z10 || !i(j11)) {
                return;
            } else {
                this.L = false;
            }
        }
        k(j11, i13, (this.f53455d.e() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    public final void g0(long j10) {
        if (this.K != j10) {
            this.K = j10;
            this.E = true;
        }
    }

    public final void h0(long j10) {
        this.f53474w = j10;
    }

    public final void j0(@androidx.annotation.q0 d dVar) {
        this.f53460i = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void k0(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                z10 = this.f53473v + i10 <= this.f53470s;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.common.base.j0.d(z10);
        this.f53473v += i10;
    }

    public final void l0(long j10) {
        this.H = j10;
    }

    public final void m0() {
        this.L = true;
    }

    public synchronized long r() {
        int i10 = this.f53473v;
        if (i10 == 0) {
            return -1L;
        }
        return s(i10);
    }

    public final void t(long j10, boolean z10, boolean z11) {
        this.f53455d.b(p(j10, z10, z11));
    }

    public final void u() {
        this.f53455d.b(q());
    }

    public final void v() {
        this.f53455d.b(r());
    }

    public final void w(long j10) {
        if (this.f53470s == 0) {
            return;
        }
        com.google.common.base.j0.d(j10 > F());
        y(this.f53471t + l(j10));
    }

    public final void y(int i10) {
        this.f53455d.c(x(i10));
    }
}