package androidx.media3.extractor.mp3;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.k0;
import androidx.media3.extractor.m0;
import androidx.media3.extractor.metadata.id3.h;
import androidx.media3.extractor.metadata.id3.n;
import androidx.media3.extractor.mp3.i;
import androidx.media3.extractor.o;
import androidx.media3.extractor.o0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements s {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 4;
    public static final int D = 8;
    private static final int G = 131072;
    private static final int H = 10;
    private static final int I = -128000;
    private static final int J = 1483304551;
    private static final int K = 1231971951;
    private static final int L = 1447187017;
    private static final int M = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f55968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f55969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0 f55970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o0.a f55971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k0 f55972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m0 f55973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a1 f55974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u f55975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a1 f55976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a1 f55977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f55978n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private g1 f55979o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private g1 f55980p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f55982r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f55983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f55984t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f55985u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f55986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f55987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f55988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f55989y;
    private static final String E = "Mp3Extractor";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final x f55967z = new d();
    private static final h.a F = new e();

    /* JADX INFO: compiled from: Mp3Extractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public g() {
        this(0);
    }

    public static /* synthetic */ s[] h() {
        return new s[]{new g()};
    }

    public static /* synthetic */ boolean i(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @xc.d({"extractorOutput", "realTrackOutput"})
    private void j() {
        this.f55976l.getClass();
        r1.o(this.f55975k);
    }

    @xc.m({"realTrackOutput"})
    private i k(t tVar) throws IOException {
        i iVarT = t(tVar);
        c cVarS = s(this.f55979o, tVar.getPosition());
        if (this.f55987w) {
            return new i.a();
        }
        if (cVarS != null) {
            iVarT = cVarS;
        } else if (iVarT == null) {
            iVarT = null;
        }
        if (iVarT == null) {
            iVarT = o(tVar, (this.f55968d & 2) != 0);
        }
        if ((this.f55968d & 4) != 0 && !iVarT.d()) {
            iVarT = new b(iVarT.k(), tVar.getPosition(), iVarT.h());
        }
        if (y(iVarT) && iVarT.k() != -9223372036854775807L && (iVarT.h() != -1 || tVar.getLength() != -1)) {
            long jF = iVarT.f() != -1 ? iVarT.f() : 0L;
            long jH = iVarT.h() != -1 ? iVarT.h() : tVar.getLength();
            iVarT = new androidx.media3.extractor.mp3.a(jH, jF, com.google.common.primitives.l.A(r1.o2(jH - jF, 8000000L, iVarT.k(), RoundingMode.HALF_UP)), -1, false);
        } else if (y(iVarT)) {
            iVarT = o(tVar, (this.f55968d & 2) != 0);
        }
        this.f55976l.c(iVarT.k());
        return iVarT;
    }

    private long l(long j10) {
        return ((j10 * 1000000) / ((long) this.f55971g.f56354d)) + this.f55981q;
    }

    @q0
    private i n(long j10, k kVar, long j11) {
        long j12;
        long j13;
        long jA = kVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j14 = kVar.f56012c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) kVar.f56010a.f56353c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) kVar.f56010a.f56353c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new androidx.media3.extractor.mp3.a(j13, j10 + ((long) kVar.f56010a.f56353c), com.google.common.primitives.l.e(r1.o2(j16, 8000000L, jA, roundingMode)), com.google.common.primitives.l.e(com.google.common.math.h.g(j16, kVar.f56011b, roundingMode)), false);
    }

    private i o(t tVar, boolean z10) throws IOException {
        tVar.j(this.f55970f.f(), 0, 4);
        this.f55970f.j0(0);
        this.f55971g.a(this.f55970f.B());
        return new androidx.media3.extractor.mp3.a(tVar.getLength(), tVar.getPosition(), this.f55971g, z10);
    }

    private static long p(@q0 g1 g1Var) {
        n nVar;
        if (g1Var == null || (nVar = (n) g1Var.h(n.class, new f())) == null) {
            return -9223372036854775807L;
        }
        return r1.N1(Long.parseLong(nVar.f55692d.get(0)));
    }

    private static int q(s0 s0Var, int i10) {
        if (s0Var.j() >= i10 + 4) {
            s0Var.j0(i10);
            int iB = s0Var.B();
            if (iB == J || iB == K) {
                return iB;
            }
        }
        if (s0Var.j() < 40) {
            return 0;
        }
        s0Var.j0(36);
        if (s0Var.B() == L) {
            return L;
        }
        return 0;
    }

    private static boolean r(int i10, long j10) {
        return ((long) (i10 & I)) == (j10 & (-128000));
    }

    @q0
    private static c s(@q0 g1 g1Var, long j10) {
        androidx.media3.extractor.metadata.id3.l lVar;
        if (g1Var == null || (lVar = (androidx.media3.extractor.metadata.id3.l) g1Var.g(androidx.media3.extractor.metadata.id3.l.class)) == null) {
            return null;
        }
        return c.c(j10, lVar, p(g1Var));
    }

    @q0
    private i t(t tVar) throws IOException {
        int i10;
        int i11;
        s0 s0Var = new s0(this.f55971g.f56353c);
        tVar.j(s0Var.f(), 0, this.f55971g.f56353c);
        o0.a aVar = this.f55971g;
        int i12 = 21;
        if ((aVar.f56351a & 1) != 0) {
            if (aVar.f56355e != 1) {
                i12 = 36;
            }
        } else if (aVar.f56355e == 1) {
            i12 = 13;
        }
        int iQ = q(s0Var, i12);
        if (iQ != K) {
            if (iQ == L) {
                j jVarC = j.c(tVar.getLength(), tVar.getPosition(), this.f55971g, s0Var);
                tVar.r(this.f55971g.f56353c);
                return jVarC;
            }
            if (iQ != J) {
                tVar.o();
                return null;
            }
        }
        k kVarC = k.c(this.f55971g, s0Var);
        if (!this.f55972h.c() && (i10 = kVarC.f56014e) != -1 && (i11 = kVarC.f56015f) != -1) {
            k0 k0Var = this.f55972h;
            k0Var.f55553a = i10;
            k0Var.f55554b = i11;
        }
        this.f55980p = kVarC.b();
        long position = tVar.getPosition();
        tVar.r(this.f55971g.f56353c);
        return iQ == J ? l.c(kVarC, position, tVar.getLength()) : n(position, kVarC, tVar.getLength());
    }

    private void u() {
        androidx.media3.extractor.s0 s0Var = this.f55986v;
        if ((s0Var instanceof androidx.media3.extractor.mp3.a) && ((androidx.media3.extractor.j) s0Var).d()) {
            long j10 = this.f55984t;
            if (j10 == -1 || j10 == this.f55986v.h()) {
                return;
            }
            this.f55986v = ((androidx.media3.extractor.mp3.a) this.f55986v).n(this.f55984t);
            u uVar = this.f55975k;
            uVar.getClass();
            uVar.t(this.f55986v);
            a1 a1Var = this.f55976l;
            a1Var.getClass();
            a1Var.c(this.f55986v.k());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean v(t tVar) throws IOException {
        i iVar = this.f55986v;
        if (iVar != null) {
            long jH = iVar.h();
            if (jH == -1 || tVar.p() <= jH - 4) {
                try {
                    return !tVar.n(this.f55970f.f(), 0, 4, true);
                } catch (EOFException unused) {
                }
            }
        }
        return true;
    }

    @xc.m({"extractorOutput", "realTrackOutput"})
    private int w(t tVar) throws IOException {
        if (this.f55978n == 0) {
            try {
                z(tVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f55986v == null) {
            i iVarK = k(tVar);
            this.f55986v = iVarK;
            this.f55975k.t(iVarK);
            g1 g1VarB = this.f55979o;
            if (g1VarB == null || (this.f55968d & 8) != 0) {
                g1VarB = this.f55980p;
            } else {
                g1 g1Var = this.f55980p;
                if (g1Var != null) {
                    g1VarB = g1VarB.b(g1Var);
                }
            }
            m0.b bVar = new m0.b();
            bVar.X("audio/mpeg");
            bVar.A0(this.f55971g.f56352b);
            bVar.p0(4096);
            bVar.U(this.f55971g.f56355e);
            bVar.B0(this.f55971g.f56354d);
            bVar.e0(this.f55972h.f55553a);
            bVar.f0(this.f55972h.f55554b);
            bVar.s0(g1VarB);
            if (this.f55986v.j() != -2147483647) {
                bVar.T(this.f55986v.j());
            }
            this.f55977m.e(bVar.Q());
            this.f55983s = tVar.getPosition();
        } else if (this.f55983s != 0) {
            long position = tVar.getPosition();
            long j10 = this.f55983s;
            if (position < j10) {
                tVar.r((int) (j10 - position));
            }
        }
        return x(tVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    @xc.m({"realTrackOutput", "seeker"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int x(t tVar) throws IOException {
        int iF;
        if (this.f55985u == 0) {
            tVar.o();
            if (!v(tVar)) {
                this.f55970f.j0(0);
                int iB = this.f55970f.B();
                if (!r(iB, this.f55978n) || o0.j(iB) == -1) {
                    tVar.r(1);
                    this.f55978n = 0;
                    return 0;
                }
                this.f55971g.a(iB);
                if (this.f55981q == -9223372036854775807L) {
                    this.f55981q = this.f55986v.a(tVar.getPosition());
                    if (this.f55969e != -9223372036854775807L) {
                        this.f55981q = (this.f55969e - this.f55986v.a(0L)) + this.f55981q;
                    }
                }
                this.f55985u = this.f55971g.f56353c;
                long position = tVar.getPosition();
                o0.a aVar = this.f55971g;
                this.f55984t = position + ((long) aVar.f56353c);
                i iVar = this.f55986v;
                if (iVar instanceof b) {
                    b bVar = (b) iVar;
                    bVar.l(l(this.f55982r + ((long) aVar.f56357g)), this.f55984t);
                    if (this.f55988x && bVar.c(this.f55989y)) {
                        this.f55988x = false;
                        this.f55977m = this.f55976l;
                    }
                }
                iF = this.f55977m.f(tVar, this.f55985u, true);
                if (iF != -1) {
                    int i10 = this.f55985u - iF;
                    this.f55985u = i10;
                    if (i10 > 0) {
                        return 0;
                    }
                    this.f55977m.g(l(this.f55982r), 1, this.f55971g.f56353c, 0, null);
                    this.f55982r += (long) this.f55971g.f56357g;
                    this.f55985u = 0;
                    return 0;
                }
            }
        } else {
            iF = this.f55977m.f(tVar, this.f55985u, true);
            if (iF != -1) {
            }
        }
        return -1;
    }

    private boolean y(i iVar) {
        return (iVar.d() || (iVar instanceof androidx.media3.extractor.mp3.a) || (this.f55968d & 1) == 0) ? false : true;
    }

    private boolean z(t tVar, boolean z10) throws IOException {
        int iP;
        int i10;
        int iJ;
        tVar.o();
        if (tVar.getPosition() == 0) {
            g1 g1VarB = this.f55973i.b(tVar, (this.f55968d & 8) == 0 ? null : F, 131072);
            this.f55979o = g1VarB;
            if (g1VarB != null) {
                this.f55972h.e(g1VarB);
            }
            iP = (int) tVar.p();
            if (!z10) {
                tVar.r(iP);
            }
            i10 = 0;
        } else {
            iP = 0;
            i10 = 0;
        }
        int i11 = i10;
        int i12 = i11;
        while (true) {
            if (!v(tVar)) {
                this.f55970f.j0(0);
                int iB = this.f55970f.B();
                if ((i10 == 0 || r(iB, i10)) && (iJ = o0.j(iB)) != -1) {
                    i11++;
                    if (i11 != 1) {
                        if (i11 == 4) {
                            break;
                        }
                    } else {
                        this.f55971g.a(iB);
                        i10 = iB;
                    }
                    tVar.q(iJ - 4);
                } else {
                    int i13 = i12 + 1;
                    if (i12 == 131072) {
                        if (z10) {
                            return false;
                        }
                        u();
                        throw new EOFException();
                    }
                    if (z10) {
                        tVar.o();
                        tVar.q(iP + i13);
                    } else {
                        tVar.r(1);
                    }
                    i11 = 0;
                    i12 = i13;
                    i10 = 0;
                }
            } else if (i11 <= 0) {
                u();
                throw new EOFException();
            }
        }
        if (z10) {
            tVar.r(iP + i12);
        } else {
            tVar.o();
        }
        this.f55978n = i10;
        return true;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55978n = 0;
        this.f55981q = -9223372036854775807L;
        this.f55982r = 0L;
        this.f55985u = 0;
        this.f55984t = -1L;
        this.f55989y = j11;
        i iVar = this.f55986v;
        if (!(iVar instanceof b) || ((b) iVar).c(j11)) {
            return;
        }
        this.f55988x = true;
        this.f55977m = this.f55974j;
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        j();
        int iW = w(tVar);
        if (iW == -1 && (this.f55986v instanceof b)) {
            long jL = l(this.f55982r);
            if (this.f55986v.k() != jL) {
                ((b) this.f55986v).m(jL);
                this.f55975k.t(this.f55986v);
                this.f55976l.c(this.f55986v.k());
            }
        }
        return iW;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return z(tVar, true);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55975k = uVar;
        a1 a1VarB = uVar.b(0, 1);
        this.f55976l = a1VarB;
        this.f55977m = a1VarB;
        this.f55975k.o();
    }

    public void m() {
        this.f55987w = true;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public g(int i10) {
        this(i10, -9223372036854775807L);
    }

    public g(int i10, long j10) {
        this.f55968d = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f55969e = j10;
        this.f55970f = new s0(10);
        this.f55971g = new o0.a();
        this.f55972h = new k0();
        this.f55981q = -9223372036854775807L;
        this.f55973i = new androidx.media3.extractor.m0();
        o oVar = new o();
        this.f55974j = oVar;
        this.f55977m = oVar;
        this.f55984t = -1L;
    }
}