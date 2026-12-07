package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.ts.m0;
import java.io.IOException;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c0 implements androidx.media3.extractor.s {
    public static final int A = 240;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final androidx.media3.extractor.x f57198o = new b0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f57199p = 442;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f57200q = 443;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f57201r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f57202s = 441;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57203t = 256;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f57204u = 1048576;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f57205v = 8192;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f57206w = 189;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f57207x = 192;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f57208y = 224;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f57209z = 224;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c1 f57210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<a> f57211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0 f57212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a0 f57213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f57215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f57217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private z f57218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.media3.extractor.u f57219m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57220n;

    /* JADX INFO: compiled from: PsExtractor.java */
    private static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f57221i = 64;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f57222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c1 f57223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final r0 f57224c = new r0(new byte[64], 64);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f57225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f57226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f57227f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57228g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f57229h;

        public a(m mVar, c1 c1Var) {
            this.f57222a = mVar;
            this.f57223b = c1Var;
        }

        private void b() {
            this.f57224c.s(8);
            this.f57225d = this.f57224c.g();
            this.f57226e = this.f57224c.g();
            this.f57224c.s(6);
            this.f57228g = this.f57224c.h(8);
        }

        private void c() {
            this.f57229h = 0L;
            if (this.f57225d) {
                this.f57224c.s(4);
                long jH = ((long) this.f57224c.h(3)) << 30;
                this.f57224c.s(1);
                long jH2 = jH | ((long) (this.f57224c.h(15) << 15));
                this.f57224c.s(1);
                long jH3 = jH2 | ((long) this.f57224c.h(15));
                this.f57224c.s(1);
                if (!this.f57227f && this.f57226e) {
                    this.f57224c.s(4);
                    long jH4 = ((long) this.f57224c.h(3)) << 30;
                    this.f57224c.s(1);
                    long jH5 = jH4 | ((long) (this.f57224c.h(15) << 15));
                    this.f57224c.s(1);
                    long jH6 = jH5 | ((long) this.f57224c.h(15));
                    this.f57224c.s(1);
                    this.f57223b.b(jH6);
                    this.f57227f = true;
                }
                this.f57229h = this.f57223b.b(jH3);
            }
        }

        public void a(s0 s0Var) throws ParserException {
            s0Var.w(this.f57224c.f48979a, 0, 3);
            this.f57224c.q(0);
            b();
            s0Var.w(this.f57224c.f48979a, 0, this.f57228g);
            this.f57224c.q(0);
            c();
            this.f57222a.d(this.f57229h, 4);
            this.f57222a.a(s0Var);
            this.f57222a.e(false);
        }

        public void d() {
            this.f57227f = false;
            this.f57222a.b();
        }
    }

    public c0() {
        this(new c1(0L));
    }

    public static /* synthetic */ androidx.media3.extractor.s[] g() {
        return new androidx.media3.extractor.s[]{new c0()};
    }

    @xc.m({"output"})
    private void h(long j10) {
        if (this.f57220n) {
            return;
        }
        this.f57220n = true;
        if (this.f57213g.c() == -9223372036854775807L) {
            this.f57219m.t(new s0.b(this.f57213g.c()));
            return;
        }
        z zVar = new z(this.f57213g.d(), this.f57213g.c(), j10);
        this.f57218l = zVar;
        this.f57219m.t(zVar.b());
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        boolean z10 = this.f57210d.f() == -9223372036854775807L;
        if (!z10) {
            long jD = this.f57210d.d();
            z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            this.f57210d.i(j11);
        }
        z zVar = this.f57218l;
        if (zVar != null) {
            zVar.h(j11);
        }
        for (int i10 = 0; i10 < this.f57211e.size(); i10++) {
            this.f57211e.valueAt(i10).d();
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        m nVar;
        this.f57219m.getClass();
        long length = tVar.getLength();
        if (length != -1 && !this.f57213g.e()) {
            return this.f57213g.g(tVar, q0Var);
        }
        h(length);
        z zVar = this.f57218l;
        if (zVar != null && zVar.d()) {
            return this.f57218l.c(tVar, q0Var);
        }
        tVar.o();
        long jP = length != -1 ? length - tVar.p() : -1L;
        if ((jP != -1 && jP < 4) || !tVar.n(this.f57212f.f(), 0, 4, true)) {
            return -1;
        }
        this.f57212f.j0(0);
        int iB = this.f57212f.B();
        if (iB == f57202s) {
            return -1;
        }
        if (iB == f57199p) {
            tVar.j(this.f57212f.f(), 0, 10);
            this.f57212f.j0(9);
            tVar.r((this.f57212f.U() & 7) + 14);
            return 0;
        }
        if (iB == 443) {
            tVar.j(this.f57212f.f(), 0, 2);
            this.f57212f.j0(0);
            tVar.r(this.f57212f.c0() + 6);
            return 0;
        }
        if (((iB & (-256)) >> 8) != 1) {
            tVar.r(1);
            return 0;
        }
        int i10 = iB & 255;
        a aVar = this.f57211e.get(i10);
        if (!this.f57214h) {
            if (aVar == null) {
                if (i10 == 189) {
                    nVar = new c("video/mp2p");
                    this.f57215i = true;
                    this.f57217k = tVar.getPosition();
                } else if ((iB & 224) == 192) {
                    nVar = new t("video/mp2p");
                    this.f57215i = true;
                    this.f57217k = tVar.getPosition();
                } else if ((iB & A) == 224) {
                    nVar = new n(null, "video/mp2p");
                    this.f57216j = true;
                    this.f57217k = tVar.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.c(this.f57219m, new m0.e(i10, 256));
                    aVar = new a(nVar, this.f57210d);
                    this.f57211e.put(i10, aVar);
                }
            }
            if (tVar.getPosition() > ((this.f57215i && this.f57216j) ? this.f57217k + f57205v : 1048576L)) {
                this.f57214h = true;
                this.f57219m.o();
            }
        }
        tVar.j(this.f57212f.f(), 0, 2);
        this.f57212f.j0(0);
        int iC0 = this.f57212f.c0() + 6;
        if (aVar == null) {
            tVar.r(iC0);
            return 0;
        }
        this.f57212f.f0(iC0);
        tVar.readFully(this.f57212f.f(), 0, iC0);
        this.f57212f.j0(6);
        aVar.a(this.f57212f);
        androidx.media3.common.util.s0 s0Var = this.f57212f;
        s0Var.i0(s0Var.b());
        return 0;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        byte[] bArr = new byte[14];
        tVar.j(bArr, 0, 14);
        if (f57199p != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        tVar.q(bArr[13] & 7);
        tVar.j(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        this.f57219m = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public c0(c1 c1Var) {
        this.f57210d = c1Var;
        this.f57212f = new androidx.media3.common.util.s0(4096);
        this.f57211e = new SparseArray<>();
        this.f57213g = new a0();
    }
}