package androidx.media3.extractor.flac;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.b0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import androidx.media3.extractor.y;
import androidx.media3.extractor.z;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e implements s {
    private static final int A = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f55384r = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f55385s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f55386t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f55387u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f55388v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f55389w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f55390x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f55391y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f55392z = 32768;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f55393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f55394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f55395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y.a f55396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u f55397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a1 f55398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private g1 f55400k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b0 f55401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f55403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f55404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f55405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55406q;

    /* JADX INFO: compiled from: FlacExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public e() {
        this(0);
    }

    public static s[] g() {
        return new s[]{new e(0)};
    }

    private long h(s0 s0Var, boolean z10) {
        boolean zD;
        this.f55401l.getClass();
        int iG = s0Var.g();
        while (iG <= s0Var.j() - 16) {
            s0Var.j0(iG);
            if (y.d(s0Var, this.f55401l, this.f55403n, this.f55396g)) {
                s0Var.j0(iG);
                return this.f55396g.f57821a;
            }
            iG++;
        }
        if (!z10) {
            s0Var.j0(iG);
            return -1L;
        }
        while (iG <= s0Var.j() - this.f55402m) {
            s0Var.j0(iG);
            try {
                zD = y.d(s0Var, this.f55401l, this.f55403n, this.f55396g);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (s0Var.g() <= s0Var.j() ? zD : false) {
                s0Var.j0(iG);
                return this.f55396g.f57821a;
            }
            iG++;
        }
        s0Var.j0(s0Var.j());
        return -1L;
    }

    private void i(t tVar) throws IOException {
        this.f55403n = z.b(tVar);
        u uVar = this.f55397h;
        r1.o(uVar);
        uVar.t(j(tVar.getPosition(), tVar.getLength()));
        this.f55399j = 5;
    }

    private androidx.media3.extractor.s0 j(long j10, long j11) {
        this.f55401l.getClass();
        b0 b0Var = this.f55401l;
        b0.a aVar = b0Var.f55231k;
        if (aVar != null && aVar.f55233a.length > 0) {
            return new a0(b0Var, j10);
        }
        if (j11 == -1 || b0Var.f55230j <= 0) {
            return new s0.b(b0Var.h());
        }
        b bVar = new b(b0Var, this.f55403n, j10, j11);
        this.f55404o = bVar;
        return bVar.b();
    }

    private void k(t tVar) throws IOException {
        byte[] bArr = this.f55393d;
        tVar.j(bArr, 0, bArr.length);
        tVar.o();
        this.f55399j = 2;
    }

    private void l() {
        long j10 = this.f55406q * 1000000;
        b0 b0Var = this.f55401l;
        r1.o(b0Var);
        this.f55398i.g(j10 / ((long) b0Var.f55225e), 1, this.f55405p, 0, null);
    }

    private int m(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        boolean z10;
        this.f55398i.getClass();
        this.f55401l.getClass();
        b bVar = this.f55404o;
        if (bVar != null && bVar.d()) {
            return this.f55404o.c(tVar, q0Var);
        }
        if (this.f55406q == -1) {
            this.f55406q = y.j(tVar, this.f55401l);
            return 0;
        }
        int iJ = this.f55394e.j();
        if (iJ < 32768) {
            int i10 = tVar.read(this.f55394e.f(), iJ, 32768 - iJ);
            z10 = i10 == -1;
            if (!z10) {
                this.f55394e.i0(iJ + i10);
            } else if (this.f55394e.a() == 0) {
                l();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iG = this.f55394e.g();
        int i11 = this.f55405p;
        int i12 = this.f55402m;
        if (i11 < i12) {
            androidx.media3.common.util.s0 s0Var = this.f55394e;
            s0Var.l0(Math.min(i12 - i11, s0Var.a()));
        }
        long jH = h(this.f55394e, z10);
        int iG2 = this.f55394e.g() - iG;
        this.f55394e.j0(iG);
        this.f55398i.b(this.f55394e, iG2);
        this.f55405p += iG2;
        if (jH != -1) {
            l();
            this.f55405p = 0;
            this.f55406q = jH;
        }
        int length = this.f55394e.f().length - this.f55394e.j();
        if (this.f55394e.a() < 16 && length < 16) {
            int iA = this.f55394e.a();
            System.arraycopy(this.f55394e.f(), this.f55394e.g(), this.f55394e.f(), 0, iA);
            this.f55394e.j0(0);
            this.f55394e.i0(iA);
        }
        return 0;
    }

    private void n(t tVar) throws IOException {
        this.f55400k = z.d(tVar, !this.f55395f);
        this.f55399j = 1;
    }

    private void o(t tVar) throws IOException {
        z.a aVar = new z.a(this.f55401l);
        boolean zE = false;
        while (!zE) {
            zE = z.e(tVar, aVar);
            b0 b0Var = aVar.f57829a;
            r1.o(b0Var);
            this.f55401l = b0Var;
        }
        this.f55401l.getClass();
        this.f55402m = Math.max(this.f55401l.f55223c, 6);
        m0 m0VarI = this.f55401l.i(this.f55393d, this.f55400k);
        a1 a1Var = this.f55398i;
        m0.b bVarB = m0VarI.b();
        bVarB.X("audio/flac");
        a1Var.e(bVarB.Q());
        this.f55398i.c(this.f55401l.h());
        this.f55399j = 4;
    }

    private void p(t tVar) throws IOException {
        z.i(tVar);
        this.f55399j = 3;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f55399j = 0;
        } else {
            b bVar = this.f55404o;
            if (bVar != null) {
                bVar.h(j11);
            }
        }
        this.f55406q = j11 != 0 ? -1L : 0L;
        this.f55405p = 0;
        this.f55394e.f0(0);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10 = this.f55399j;
        if (i10 == 0) {
            n(tVar);
            return 0;
        }
        if (i10 == 1) {
            k(tVar);
            return 0;
        }
        if (i10 == 2) {
            p(tVar);
            return 0;
        }
        if (i10 == 3) {
            o(tVar);
            return 0;
        }
        if (i10 == 4) {
            i(tVar);
            return 0;
        }
        if (i10 == 5) {
            return m(tVar, q0Var);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        z.c(tVar, false);
        return z.a(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55397h = uVar;
        this.f55398i = uVar.b(0, 1);
        uVar.o();
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public e(int i10) {
        this.f55393d = new byte[42];
        this.f55394e = new androidx.media3.common.util.s0(new byte[32768], 0);
        this.f55395f = (i10 & 1) != 0;
        this.f55396g = new y.a();
        this.f55399j = 0;
    }
}