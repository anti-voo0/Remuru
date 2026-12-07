package androidx.media3.extractor.amr;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.j;
import androidx.media3.extractor.n0;
import androidx.media3.extractor.o;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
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
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import xc.d;
import xc.m;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements s {
    private static final int D = 20;
    private static final int E = 16000;
    private static final int F = 8000;
    private static final int G = 20000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f55104w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f55105x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f55106y = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f55108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a1 f55110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f55112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f55115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f55116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f55118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private u f55119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a1 f55120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a1 f55121q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s0 f55122r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f55123s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f55124t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f55125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x f55103v = new androidx.media3.extractor.amr.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f55107z = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] A = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] B = r1.Y0("#!AMR\n");
    private static final byte[] C = "#!AMR-WB\n".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: compiled from: AmrExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public b() {
        this(0);
    }

    public static s[] g() {
        return new s[]{new b(0)};
    }

    static byte[] h() {
        byte[] bArr = B;
        return Arrays.copyOf(bArr, bArr.length);
    }

    static byte[] i() {
        byte[] bArr = C;
        return Arrays.copyOf(bArr, bArr.length);
    }

    @d({"extractorOutput", "realTrackOutput"})
    private void j() {
        this.f55120p.getClass();
        r1.o(this.f55119o);
    }

    static int k(int i10) {
        return f55107z[i10];
    }

    static int l(int i10) {
        return A[i10];
    }

    private static int m(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private s0 n(long j10, boolean z10) {
        return new j(j10, this.f55115k, m(this.f55116l, 20000L), this.f55116l, z10);
    }

    private int o(int i10) throws ParserException {
        if (r(i10)) {
            return this.f55111g ? A[i10] : f55107z[i10];
        }
        StringBuilder sb2 = new StringBuilder("Illegal AMR ");
        sb2.append(this.f55111g ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw ParserException.a(sb2.toString(), null);
    }

    private boolean p(int i10) {
        if (this.f55111g) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    private boolean q(long j10, long j11) {
        return Math.abs(j11 - j10) < 20000;
    }

    private boolean r(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return s(i10) || p(i10);
    }

    private boolean s(int i10) {
        if (this.f55111g) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    @m({"realTrackOutput"})
    private void t() {
        if (this.f55125u) {
            return;
        }
        this.f55125u = true;
        boolean z10 = this.f55111g;
        String str = z10 ? "audio/amr-wb" : "audio/amr";
        String str2 = z10 ? "audio/amr-wb" : "audio/3gpp";
        int i10 = z10 ? E : 8000;
        int i11 = z10 ? A[8] : f55107z[7];
        a1 a1Var = this.f55120p;
        m0.b bVar = new m0.b();
        bVar.X(str);
        bVar.A0(str2);
        bVar.p0(i11);
        bVar.U(1);
        bVar.B0(i10);
        a1Var.e(bVar.Q());
    }

    @m({"extractorOutput", "realTrackOutput"})
    private void u(long j10, int i10) {
        int i11;
        if (this.f55122r != null) {
            return;
        }
        int i12 = this.f55109e;
        if ((i12 & 4) != 0) {
            this.f55122r = new n0(new long[]{this.f55115k}, new long[]{0}, -9223372036854775807L);
        } else if ((i12 & 1) == 0 || !((i11 = this.f55116l) == -1 || i11 == this.f55113i)) {
            this.f55122r = new s0.b(-9223372036854775807L);
        } else if (this.f55117m >= 20 || i10 == -1) {
            s0 s0VarN = n(j10, (i12 & 2) != 0);
            this.f55122r = s0VarN;
            this.f55120p.c(s0VarN.k());
        }
        s0 s0Var = this.f55122r;
        if (s0Var != null) {
            this.f55119o.t(s0Var);
        }
    }

    private static boolean v(t tVar, byte[] bArr) throws IOException {
        tVar.o();
        byte[] bArr2 = new byte[bArr.length];
        tVar.j(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int w(t tVar) throws IOException {
        tVar.o();
        tVar.j(this.f55108d, 0, 1);
        byte b10 = this.f55108d[0];
        if ((b10 & 131) <= 0) {
            return o((b10 >> 3) & 15);
        }
        throw ParserException.a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean x(t tVar) throws IOException {
        byte[] bArr = B;
        if (v(tVar, bArr)) {
            this.f55111g = false;
            tVar.r(bArr.length);
            return true;
        }
        byte[] bArr2 = C;
        if (!v(tVar, bArr2)) {
            return false;
        }
        this.f55111g = true;
        tVar.r(bArr2.length);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @m({"realTrackOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int y(t tVar) throws IOException {
        int iF;
        if (this.f55114j == 0) {
            try {
                int iW = w(tVar);
                this.f55113i = iW;
                this.f55114j = iW;
                if (this.f55116l == -1) {
                    this.f55115k = tVar.getPosition();
                    this.f55116l = this.f55113i;
                }
                if (this.f55116l == this.f55113i) {
                    this.f55117m++;
                }
                s0 s0Var = this.f55122r;
                if (s0Var instanceof n0) {
                    n0 n0Var = (n0) s0Var;
                    long j10 = this.f55118n + this.f55112h + 20000;
                    long position = tVar.getPosition() + ((long) this.f55113i);
                    if (!n0Var.l(j10, 100000L)) {
                        n0Var.c(j10, position);
                    }
                    if (this.f55123s && q(j10, this.f55124t)) {
                        this.f55123s = false;
                        this.f55121q = this.f55120p;
                    }
                }
                iF = this.f55121q.f(tVar, this.f55114j, true);
                if (iF != -1) {
                    int i10 = this.f55114j - iF;
                    this.f55114j = i10;
                    if (i10 > 0) {
                        return 0;
                    }
                    this.f55121q.g(this.f55118n + this.f55112h, 1, this.f55113i, 0, null);
                    this.f55112h += 20000;
                    return 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iF = this.f55121q.f(tVar, this.f55114j, true);
            if (iF != -1) {
            }
        }
        return -1;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55112h = 0L;
        this.f55113i = 0;
        this.f55114j = 0;
        this.f55124t = j11;
        s0 s0Var = this.f55122r;
        if (!(s0Var instanceof n0)) {
            if (j10 == 0 || !(s0Var instanceof j)) {
                this.f55118n = 0L;
                return;
            } else {
                this.f55118n = ((j) s0Var).l(j10);
                return;
            }
        }
        long jA = ((n0) s0Var).a(j10);
        this.f55118n = jA;
        if (q(jA, this.f55124t)) {
            return;
        }
        this.f55123s = true;
        this.f55121q = this.f55110f;
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        j();
        if (tVar.getPosition() == 0 && !x(tVar)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        t();
        int iY = y(tVar);
        u(tVar.getLength(), iY);
        if (iY == -1) {
            s0 s0Var = this.f55122r;
            if (s0Var instanceof n0) {
                long j10 = this.f55118n + this.f55112h;
                ((n0) s0Var).m(j10);
                this.f55119o.t(this.f55122r);
                this.f55120p.c(j10);
            }
        }
        return iY;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return x(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55119o = uVar;
        a1 a1VarB = uVar.b(0, 1);
        this.f55120p = a1VarB;
        this.f55121q = a1VarB;
        uVar.o();
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public b(int i10) {
        this.f55109e = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f55108d = new byte[1];
        this.f55116l = -1;
        o oVar = new o();
        this.f55110f = oVar;
        this.f55121q = oVar;
    }
}