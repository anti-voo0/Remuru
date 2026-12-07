package androidx.media3.exoplayer.source;

import androidx.media3.common.q4;
import androidx.media3.datasource.o;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class v1 implements r0, Loader.b<c> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f53775o = "SingleSampleMediaPeriod";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f53776p = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.datasource.v f53777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.a f53778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.datasource.m1 f53779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f53780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a1.a f53781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f2 f53782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f53783g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f53784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Loader f53785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final androidx.media3.common.m0 f53786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f53787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f53788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    byte[] f53789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f53790n;

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    private final class b implements q1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f53791d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f53792e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f53793f = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53795b;

        private b() {
        }

        private void a() {
            if (this.f53795b) {
                return;
            }
            v1.this.f53781e.j(androidx.media3.common.h1.n(v1.this.f53786j.f48328p), v1.this.f53786j, 0, null, 0L);
            this.f53795b = true;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            v1 v1Var = v1.this;
            if (v1Var.f53787k) {
                return;
            }
            v1Var.f53785i.b();
        }

        public void c() {
            if (this.f53794a == 2) {
                this.f53794a = 1;
            }
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return v1.this.f53788l;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            a();
            v1 v1Var = v1.this;
            boolean z10 = v1Var.f53788l;
            if (z10 && v1Var.f53789m == null) {
                this.f53794a = 2;
            }
            int i11 = this.f53794a;
            if (i11 == 2) {
                decoderInputBuffer.e(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                s3Var.f52820b = v1Var.f53786j;
                this.f53794a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            v1Var.f53789m.getClass();
            decoderInputBuffer.e(1);
            decoderInputBuffer.f50214f = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.q(v1.this.f53790n);
                ByteBuffer byteBuffer = decoderInputBuffer.f50212d;
                v1 v1Var2 = v1.this;
                byteBuffer.put(v1Var2.f53789m, 0, v1Var2.f53790n);
            }
            if ((i10 & 1) == 0) {
                this.f53794a = 2;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            a();
            if (j10 <= 0 || this.f53794a == 2) {
                return 0;
            }
            this.f53794a = 2;
            return 1;
        }
    }

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f53797a = c0.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.datasource.v f53798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.datasource.k1 f53799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private byte[] f53800d;

        public c(androidx.media3.datasource.v vVar, androidx.media3.datasource.o oVar) {
            this.f53798b = vVar;
            this.f53799c = new androidx.media3.datasource.k1(oVar);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void a() throws IOException {
            this.f53799c.x();
            try {
                this.f53799c.a(this.f53798b);
                int i10 = 0;
                while (i10 != -1) {
                    int iU = (int) this.f53799c.u();
                    byte[] bArr = this.f53800d;
                    if (bArr == null) {
                        this.f53800d = new byte[1024];
                    } else if (iU == bArr.length) {
                        this.f53800d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    androidx.media3.datasource.k1 k1Var = this.f53799c;
                    byte[] bArr2 = this.f53800d;
                    i10 = k1Var.read(bArr2, iU, bArr2.length - iU);
                }
                androidx.media3.datasource.u.a(this.f53799c);
            } catch (Throwable th) {
                androidx.media3.datasource.u.a(this.f53799c);
                throw th;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void c() {
        }
    }

    public v1(androidx.media3.datasource.v vVar, o.a aVar, @androidx.annotation.q0 androidx.media3.datasource.m1 m1Var, androidx.media3.common.m0 m0Var, long j10, androidx.media3.exoplayer.upstream.m mVar, a1.a aVar2, boolean z10, @androidx.annotation.q0 androidx.media3.exoplayer.util.c cVar) {
        this.f53777a = vVar;
        this.f53778b = aVar;
        this.f53779c = m1Var;
        this.f53786j = m0Var;
        this.f53784h = j10;
        this.f53780d = mVar;
        this.f53781e = aVar2;
        this.f53787k = z10;
        this.f53782f = new f2(new q4("", m0Var));
        this.f53785i = cVar != null ? new Loader(cVar) : new Loader("SingleSampleMediaPeriod");
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f53785i.k();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        return this.f53788l ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        if (this.f53788l || this.f53785i.k() || this.f53785i.j()) {
            return false;
        }
        androidx.media3.datasource.o oVarA = this.f53778b.a();
        androidx.media3.datasource.m1 m1Var = this.f53779c;
        if (m1Var != null) {
            oVarA.k(m1Var);
        }
        this.f53785i.n(new c(this.f53777a, oVarA), this, this.f53780d.d(1));
        return true;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return (this.f53788l || this.f53785i.k()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        for (int i10 = 0; i10 < this.f53783g.size(); i10++) {
            this.f53783g.get(i10).c();
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void q(c cVar, long j10, long j11, boolean z10) {
        androidx.media3.datasource.k1 k1Var = cVar.f53799c;
        c0 c0Var = new c0(cVar.f53797a, cVar.f53798b, k1Var.v(), k1Var.w(), j10, j11, k1Var.u());
        this.f53780d.getClass();
        this.f53781e.m(c0Var, 1, -1, null, 0, null, 0L, this.f53784h);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void w(c cVar, long j10, long j11) {
        this.f53790n = (int) cVar.f53799c.u();
        byte[] bArr = cVar.f53800d;
        bArr.getClass();
        this.f53789m = bArr;
        this.f53788l = true;
        androidx.media3.datasource.k1 k1Var = cVar.f53799c;
        c0 c0Var = new c0(cVar.f53797a, cVar.f53798b, k1Var.v(), k1Var.w(), j10, j11, this.f53790n);
        this.f53780d.getClass();
        this.f53781e.p(c0Var, 1, -1, this.f53786j, 0, null, 0L, this.f53784h);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f53782f;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Loader.c h(c cVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarI;
        androidx.media3.datasource.k1 k1Var = cVar.f53799c;
        c0 c0Var = new c0(cVar.f53797a, cVar.f53798b, k1Var.v(), k1Var.w(), j10, j11, k1Var.u());
        long jC = this.f53780d.c(new m.d(c0Var, new g0(1, -1, this.f53786j, 0, null, 0L, androidx.media3.common.util.r1.Q2(this.f53784h)), iOException, i10));
        boolean z10 = jC == -9223372036854775807L || i10 >= this.f53780d.d(1);
        if (this.f53787k && z10) {
            androidx.media3.common.util.c0.o("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f53788l = true;
            cVarI = Loader.f54079k;
        } else {
            cVarI = jC != -9223372036854775807L ? Loader.i(false, jC) : Loader.f54080l;
        }
        Loader.c cVar2 = cVarI;
        boolean zC = cVar2.c();
        this.f53781e.r(c0Var, 1, -1, this.f53786j, 0, null, 0L, this.f53784h, iOException, !zC);
        if (!zC) {
            this.f53780d.getClass();
        }
        return cVar2;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            q1 q1Var = q1VarArr[i10];
            if (q1Var != null && (vVarArr[i10] == null || !zArr[i10])) {
                this.f53783g.remove(q1Var);
                q1VarArr[i10] = null;
            }
            if (q1VarArr[i10] == null && vVarArr[i10] != null) {
                b bVar = new b();
                this.f53783g.add(bVar);
                q1VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void n(c cVar, long j10, long j11, int i10) {
        androidx.media3.datasource.k1 k1Var = cVar.f53799c;
        this.f53781e.x(i10 == 0 ? new c0(cVar.f53797a, cVar.f53798b, j10) : new c0(cVar.f53797a, cVar.f53798b, k1Var.v(), k1Var.w(), j10, j11, k1Var.u()), 1, -1, this.f53786j, 0, null, 0L, this.f53784h, i10);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() {
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        aVar.h(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
    }

    public void y() {
        this.f53785i.m(null);
    }
}