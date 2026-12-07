package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.container.d;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.b1;
import androidx.media3.extractor.k0;
import androidx.media3.extractor.o0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.w0;
import androidx.media3.extractor.z0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: Mp4Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s implements androidx.media3.extractor.s {
    public static final int J = 1;

    @Deprecated
    public static final int K = 2;
    public static final int L = 4;
    public static final int M = 8;
    public static final int N = 16;
    public static final int O = 32;
    public static final int P = 64;
    public static final int Q = 128;
    public static final int R = 256;
    private static final int S = 20;
    private static final long T = 10000000;

    @Deprecated
    public static final androidx.media3.extractor.x U = new q();
    private static final int V = 0;
    private static final int W = 1;
    private static final int X = 2;
    private static final int Y = 3;
    private static final int Z = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final int f56213a0 = 1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int f56214b0 = 2;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final long f56215c0 = 262144;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final long f56216d0 = 10485760;
    private long A;
    private boolean B;
    private boolean C;
    private long D;
    private androidx.media3.extractor.u E;
    private c[] F;

    @q0
    private long[][] G;
    private int H;

    @q0
    private androidx.media3.extractor.metadata.c I;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f56217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f56218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f56219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s0 f56220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s0 f56221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s0 f56222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s0 f56223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayDeque<d.b> f56224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f56225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<g1.a> f56226m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k6<w0> f56227n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f56230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f56231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private s0 f56232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f56233t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f56234u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f56235v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f56236w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f56237x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f56238y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f56239z;

    /* JADX INFO: compiled from: Mp4Extractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Mp4Extractor.java */
    private static final class b implements z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c[] f56241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f56242c;

        public b(long j10, c[] cVarArr, int i10) {
            this.f56240a = j10;
            this.f56241b = cVarArr;
            this.f56242c = i10;
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            return i(j10, -1);
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return true;
        }

        @Override // androidx.media3.extractor.z0
        public boolean e(int i10) {
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
        @Override // androidx.media3.extractor.z0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public s0.a i(long j10, int i10) {
            long j11;
            long j12;
            long jZ;
            long j13;
            int iB;
            c[] cVarArr = this.f56241b;
            if (cVarArr.length == 0) {
                t0 t0Var = t0.f56490c;
                return new s0.a(t0Var, t0Var);
            }
            int i11 = i10 != -1 ? i10 : this.f56242c;
            if (i11 != -1) {
                b0 b0Var = cVarArr[i11].f56244b;
                int iX = s.x(b0Var, j10);
                if (iX == -1) {
                    t0 t0Var2 = t0.f56490c;
                    return new s0.a(t0Var2, t0Var2);
                }
                j12 = b0Var.f56110f[iX];
                j11 = b0Var.f56107c[iX];
                if (j12 < j10 && iX < b0Var.f56106b - 1 && (iB = b0Var.b(j10)) != -1 && iB != iX) {
                    j13 = b0Var.f56110f[iB];
                    jZ = b0Var.f56107c[iB];
                }
                if (i10 == -1) {
                    int i12 = 0;
                    while (true) {
                        c[] cVarArr2 = this.f56241b;
                        if (i12 >= cVarArr2.length) {
                            break;
                        }
                        if (i12 != this.f56242c) {
                            b0 b0Var2 = cVarArr2[i12].f56244b;
                            long jZ2 = s.z(b0Var2, j12, j11);
                            if (j13 != -9223372036854775807L) {
                                jZ = s.z(b0Var2, j13, jZ);
                            }
                            j11 = jZ2;
                        }
                        i12++;
                    }
                }
                t0 t0Var3 = new t0(j12, j11);
                return j13 != -9223372036854775807L ? new s0.a(t0Var3, t0Var3) : new s0.a(t0Var3, new t0(j13, jZ));
            }
            j11 = Long.MAX_VALUE;
            j12 = j10;
            jZ = -1;
            j13 = -9223372036854775807L;
            if (i10 == -1) {
            }
            t0 t0Var32 = new t0(j12, j11);
            if (j13 != -9223372036854775807L) {
            }
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return this.f56240a;
        }
    }

    /* JADX INFO: compiled from: Mp4Extractor.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f56243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b0 f56244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a1 f56245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final b1 f56246d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56247e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        public m0 f56248f;

        public c(y yVar, b0 b0Var, a1 a1Var) {
            this.f56243a = yVar;
            this.f56244b = b0Var;
            this.f56245c = a1Var;
            this.f56246d = "audio/true-hd".equals(yVar.f56298g.f48328p) ? new b1() : null;
        }
    }

    @Deprecated
    public s() {
        this(q.a.f56755a, 16);
    }

    private void A(g1 g1Var) {
        androidx.media3.container.b bVar = (androidx.media3.container.b) g1Var.h(androidx.media3.container.b.class, new n());
        if (bVar == null || bVar.f49509b[0] != 0) {
            return;
        }
        this.D = this.A + 16;
    }

    private void B(androidx.media3.extractor.t tVar) throws IOException {
        this.f56222i.f0(8);
        tVar.j(this.f56222i.f(), 0, 8);
        androidx.media3.extractor.mp4.b.g(this.f56222i);
        tVar.r(this.f56222i.g());
        tVar.o();
    }

    public static androidx.media3.extractor.x C(final q.a aVar) {
        return new androidx.media3.extractor.x() { // from class: androidx.media3.extractor.mp4.m
            @Override // androidx.media3.extractor.x
            public final androidx.media3.extractor.s[] e() {
                return s.i(aVar);
            }
        };
    }

    private void D(long j10) throws ParserException {
        while (!this.f56224k.isEmpty() && this.f56224k.peek().f49592b2 == j10) {
            d.b bVarPop = this.f56224k.pop();
            if (bVarPop.f49591a == 1836019574) {
                G(bVarPop);
                this.f56224k.clear();
                this.C = true;
                if (!this.f56239z && !this.f56219f) {
                    this.f56228o = 2;
                }
            } else if (!this.f56224k.isEmpty()) {
                this.f56224k.peek().b(bVarPop);
            }
        }
        if (this.f56228o != 2) {
            s();
        }
    }

    private void E() {
        if (this.H != 2 || (this.f56218e & 2) == 0) {
            return;
        }
        a1 a1VarB = this.E.b(0, 4);
        androidx.media3.extractor.metadata.c cVar = this.I;
        g1 g1Var = cVar == null ? null : new g1(cVar);
        m0.b bVar = new m0.b();
        bVar.s0(g1Var);
        a1VarB.e(bVar.Q());
        this.E.o();
        this.E.t(new s0.b(-9223372036854775807L));
    }

    private static int F(androidx.media3.common.util.s0 s0Var) {
        s0Var.j0(8);
        int iO = o(s0Var.B());
        if (iO != 0) {
            return iO;
        }
        s0Var.l0(4);
        while (s0Var.a() > 0) {
            int iO2 = o(s0Var.B());
            if (iO2 != 0) {
                return iO2;
            }
        }
        return 0;
    }

    private void G(d.b bVar) throws ParserException {
        List<Integer> list;
        g1 g1Var;
        g1 g1VarI;
        List<b0> list2;
        int i10;
        g1 g1Var2;
        g1 g1Var3;
        g1 g1Var4;
        String str;
        ArrayList arrayList;
        d.b bVarD = bVar.d(1835365473);
        List<Integer> arrayList2 = new ArrayList<>();
        if (bVarD != null) {
            g1 g1VarU = androidx.media3.extractor.mp4.b.u(bVarD);
            if (this.B) {
                g1VarU.getClass();
                A(g1VarU);
                arrayList2 = u(g1VarU);
            } else if (O(g1VarU)) {
                this.f56239z = true;
                return;
            }
            g1Var = g1VarU;
            list = arrayList2;
        } else {
            list = arrayList2;
            g1Var = null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z10 = this.H == 1;
        k0 k0Var = new k0();
        d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            g1VarI = androidx.media3.extractor.mp4.b.I(cVarE);
            k0Var.e(g1VarI);
        } else {
            g1VarI = null;
        }
        d.c cVarE2 = bVar.e(1836476516);
        cVarE2.getClass();
        g1 g1Var5 = new g1(androidx.media3.extractor.mp4.b.w(cVarE2.f49595b2));
        g1 g1Var6 = g1VarI;
        List<b0> listH = androidx.media3.extractor.mp4.b.H(bVar, k0Var, -9223372036854775807L, null, (this.f56218e & 1) != 0, z10, new o(), this.f56219f);
        if (this.B) {
            ArrayList arrayList4 = (ArrayList) listH;
            j0.h0(list.size() == arrayList4.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(arrayList4.size())));
        }
        String strB = l.b(listH);
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        long j10 = -9223372036854775807L;
        int size = -1;
        while (true) {
            ArrayList arrayList5 = (ArrayList) listH;
            if (i12 >= arrayList5.size()) {
                break;
            }
            b0 b0Var = (b0) arrayList5.get(i12);
            if (b0Var.f56106b == 0) {
                list2 = listH;
                str = strB;
                i10 = i13;
                arrayList = arrayList3;
                g1Var2 = g1Var6;
                g1Var4 = g1Var;
            } else {
                y yVar = b0Var.f56105a;
                list2 = listH;
                ArrayList arrayList6 = arrayList3;
                i10 = i13 + 1;
                String str2 = strB;
                a1 a1VarB = this.E.b(i13, yVar.f56293b);
                c cVar = new c(yVar, b0Var, a1VarB);
                g1Var2 = g1Var6;
                g1 g1Var7 = g1Var;
                long j11 = yVar.f56296e;
                if (j11 == -9223372036854775807L) {
                    j11 = b0Var.f56113i;
                }
                a1VarB.c(j11);
                long jMax = Math.max(j10, j11);
                int i14 = "audio/true-hd".equals(yVar.f56298g.f48328p) ? b0Var.f56109e * 16 : b0Var.f56109e + 30;
                m0.b bVarB = yVar.f56298g.b();
                bVarB.p0(i14);
                if (yVar.f56293b == 2) {
                    int i15 = yVar.f56298g.f48318f;
                    if ((this.f56218e & 8) != 0) {
                        i15 |= size == -1 ? i11 : 2;
                    }
                    if (this.B) {
                        i15 |= 32768;
                        bVarB.S(list.get(i12).intValue());
                    }
                    bVarB.y0(i15);
                }
                long jT = t(b0Var, j11);
                if (jT != -9223372036854775807L) {
                    androidx.media3.extractor.metadata.e eVar = new androidx.media3.extractor.metadata.e(jT);
                    g1.a[] aVarArr = new g1.a[i11];
                    aVarArr[0] = eVar;
                    g1Var3 = new g1(aVarArr);
                } else {
                    g1Var3 = null;
                }
                k.l(yVar.f56293b, k0Var, bVarB);
                g1Var4 = g1Var7;
                k.m(yVar.f56293b, g1Var4, bVarB, yVar.f56298g.f48324l, this.f56226m.isEmpty() ? null : new g1(this.f56226m), g1Var2, g1Var5, g1Var3);
                str = str2;
                bVarB.X(str);
                if (Objects.equals(yVar.f56298g.f48328p, "audio/mpeg")) {
                    cVar.f56248f = bVarB.Q();
                } else {
                    a1VarB.e(bVarB.Q());
                }
                if (yVar.f56293b == 2 && size == -1) {
                    size = arrayList6.size();
                }
                arrayList = arrayList6;
                arrayList.add(cVar);
                j10 = jMax;
                i11 = 1;
            }
            i12++;
            g1Var = g1Var4;
            g1Var6 = g1Var2;
            listH = list2;
            i13 = i10;
            arrayList3 = arrayList;
            strB = str;
        }
        c[] cVarArr = (c[]) arrayList3.toArray(new c[0]);
        this.F = cVarArr;
        this.G = !this.f56219f ? p(cVarArr) : null;
        this.E.o();
        this.E.t(new b(j10, this.F, size));
    }

    private void H(long j10) {
        if (this.f56229p == 1836086884) {
            int i10 = this.f56231r;
            this.I = new androidx.media3.extractor.metadata.c(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f56230q - ((long) i10));
        }
    }

    private boolean I(androidx.media3.extractor.t tVar) throws IOException {
        d.b bVarPeek;
        if (this.f56231r == 0) {
            if (!tVar.e(this.f56223j.f(), 0, 8, true)) {
                E();
                return false;
            }
            this.f56231r = 8;
            this.f56223j.j0(0);
            this.f56230q = this.f56223j.W();
            this.f56229p = this.f56223j.B();
        }
        long j10 = this.f56230q;
        if (j10 == 1) {
            tVar.readFully(this.f56223j.f(), 8, 8);
            this.f56231r += 8;
            this.f56230q = this.f56223j.b0();
        } else if (j10 == 0) {
            long length = tVar.getLength();
            if (length == -1 && (bVarPeek = this.f56224k.peek()) != null) {
                length = bVarPeek.f49592b2;
            }
            if (length != -1) {
                this.f56230q = (length - tVar.getPosition()) + ((long) this.f56231r);
            }
        }
        long j11 = this.f56230q;
        int i10 = this.f56231r;
        if (j11 < i10) {
            if (this.f56229p != 1718773093 || i10 != 8) {
                throw ParserException.f("Atom size less than header length (unsupported).");
            }
            this.f56230q = i10;
        }
        if (M(this.f56229p)) {
            long position = tVar.getPosition();
            long j12 = this.f56230q;
            int i11 = this.f56231r;
            long j13 = (position + j12) - ((long) i11);
            if (j12 != i11 && this.f56229p == 1835365473) {
                B(tVar);
            }
            this.f56224k.push(new d.b(this.f56229p, j13));
            if (this.f56230q == this.f56231r) {
                D(j13);
            } else {
                s();
            }
        } else if (N(this.f56229p)) {
            j0.g0(this.f56231r == 8);
            j0.g0(this.f56230q <= 2147483647L);
            androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0((int) this.f56230q);
            System.arraycopy(this.f56223j.f(), 0, s0Var.f(), 0, 8);
            this.f56232s = s0Var;
            this.f56228o = 1;
        } else {
            H(tVar.getPosition() - ((long) this.f56231r));
            this.f56232s = null;
            this.f56228o = 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean J(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        boolean z10;
        long j10 = this.f56230q - ((long) this.f56231r);
        long position = tVar.getPosition() + j10;
        androidx.media3.common.util.s0 s0Var = this.f56232s;
        if (s0Var != null) {
            tVar.readFully(s0Var.f(), this.f56231r, (int) j10);
            if (this.f56229p == 1718909296) {
                this.f56238y = true;
                this.H = F(s0Var);
            } else if (!this.f56224k.isEmpty()) {
                this.f56224k.peek().c(new d.c(this.f56229p, s0Var));
            }
        } else {
            if (!this.f56238y && this.f56229p == 1835295092) {
                this.H = 1;
            }
            if (j10 >= f56215c0) {
                q0Var.f56481a = tVar.getPosition() + j10;
                z10 = true;
                D(position);
                if (this.f56239z) {
                    this.B = true;
                    q0Var.f56481a = this.A;
                    this.f56239z = false;
                    z10 = true;
                }
                return (z10 || this.f56228o == 2) ? false : true;
            }
            tVar.r((int) j10);
        }
        z10 = false;
        D(position);
        if (this.f56239z) {
        }
        if (z10) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    private int K(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        a1.a aVar;
        ?? r12;
        int iS;
        long position = tVar.getPosition();
        if (this.f56233t == -1) {
            int iY = y(position);
            this.f56233t = iY;
            if (iY == -1) {
                return -1;
            }
        }
        c cVar = this.F[this.f56233t];
        a1 a1Var = cVar.f56245c;
        int i10 = cVar.f56247e;
        b0 b0Var = cVar.f56244b;
        long j10 = b0Var.f56107c[i10] + this.D;
        int i11 = b0Var.f56108d[i10];
        b1 b1Var = cVar.f56246d;
        long j11 = (j10 - position) + ((long) this.f56234u);
        if (j11 < 0 || j11 >= f56215c0) {
            q0Var.f56481a = j10;
            return 1;
        }
        if (cVar.f56243a.f56299h == 1) {
            j11 += 8;
            i11 -= 8;
        }
        tVar.r((int) j11);
        if (!q(cVar.f56243a.f56298g)) {
            this.f56237x = true;
        }
        y yVar = cVar.f56243a;
        if (yVar.f56302k == 0) {
            if ("audio/ac4".equals(yVar.f56298g.f48328p)) {
                if (this.f56235v == 0) {
                    androidx.media3.extractor.c.b(i11, this.f56222i);
                    a1Var.b(this.f56222i, 7);
                    this.f56235v += 7;
                }
                i11 += 7;
                aVar = null;
            } else if (cVar.f56248f == null || !Objects.equals(cVar.f56243a.f56298g.f48328p, "audio/mpeg")) {
                aVar = null;
                if (b1Var != null) {
                    b1Var.d(tVar);
                }
            } else {
                m0 m0VarQ = cVar.f56248f;
                this.f56222i.f0(4);
                tVar.j(this.f56222i.f(), 0, 4);
                tVar.o();
                o0.a aVar2 = new o0.a();
                a1 a1Var2 = cVar.f56245c;
                if (aVar2.a(this.f56222i.B()) && !Objects.equals(m0VarQ.f48328p, aVar2.f56352b)) {
                    m0.b bVarB = m0VarQ.b();
                    String str = aVar2.f56352b;
                    str.getClass();
                    bVarB.A0(str);
                    m0VarQ = bVarB.Q();
                }
                a1Var2.e(m0VarQ);
                aVar = null;
                cVar.f56248f = null;
            }
            while (true) {
                int i12 = this.f56235v;
                if (i12 >= i11) {
                    break;
                }
                int iF = a1Var.f(tVar, i11 - i12, false);
                this.f56234u += iF;
                this.f56235v += iF;
                this.f56236w -= iF;
            }
        } else {
            byte[] bArrF = this.f56221h.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i13 = 4 - cVar.f56243a.f56302k;
            i11 += i13;
            while (this.f56235v < i11) {
                int i14 = this.f56236w;
                if (i14 == 0) {
                    y yVar2 = cVar.f56243a;
                    int i15 = yVar2.f56302k;
                    if (this.f56237x || androidx.media3.container.h.s(yVar2.f56298g) + i15 > cVar.f56244b.f56108d[i10] - this.f56234u) {
                        iS = 0;
                    } else {
                        iS = androidx.media3.container.h.s(cVar.f56243a.f56298g);
                        i15 = cVar.f56243a.f56302k + iS;
                    }
                    tVar.readFully(bArrF, i13, i15);
                    this.f56234u += i15;
                    this.f56221h.j0(0);
                    int iB = this.f56221h.B();
                    if (iB < 0) {
                        throw ParserException.a("Invalid NAL length", null);
                    }
                    this.f56236w = iB - iS;
                    this.f56220g.j0(0);
                    a1Var.b(this.f56220g, 4);
                    this.f56235v += 4;
                    if (iS > 0) {
                        a1Var.b(this.f56221h, iS);
                        this.f56235v += iS;
                        if (androidx.media3.container.h.m(bArrF, 4, iS, cVar.f56243a.f56298g)) {
                            this.f56237x = true;
                        }
                    }
                } else {
                    int iF2 = a1Var.f(tVar, i14, false);
                    this.f56234u += iF2;
                    this.f56235v += iF2;
                    this.f56236w -= iF2;
                }
            }
            aVar = null;
        }
        int i16 = i11;
        b0 b0Var2 = cVar.f56244b;
        long j12 = b0Var2.f56110f[i10];
        int i17 = b0Var2.f56111g[i10];
        if (!this.f56237x) {
            i17 |= 67108864;
        }
        int i18 = i17;
        if (b1Var != null) {
            boolean z10 = false;
            b1Var.c(a1Var, j12, i18, i16, 0, null);
            r12 = z10;
            if (i10 + 1 == cVar.f56244b.f56106b) {
                b1Var.a(a1Var, aVar);
                r12 = z10;
            }
        } else {
            r12 = 0;
            a1Var.g(j12, i18, i16, 0, null);
        }
        cVar.f56247e++;
        this.f56233t = -1;
        this.f56234u = r12;
        this.f56235v = r12;
        this.f56236w = r12;
        this.f56237x = r12;
        return r12;
    }

    private int L(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        this.f56225l.c(tVar, q0Var, this.f56226m);
        if (q0Var.f56481a == 0) {
            s();
        }
        return 1;
    }

    private static boolean M(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069;
    }

    private static boolean N(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private boolean O(@q0 g1 g1Var) {
        androidx.media3.container.b bVar;
        if (g1Var == null || (this.f56218e & 64) == 0 || (bVar = (androidx.media3.container.b) g1Var.h(androidx.media3.container.b.class, new p())) == null) {
            return false;
        }
        long jB0 = new androidx.media3.common.util.s0(bVar.f49509b).b0();
        if (jB0 <= 0) {
            return false;
        }
        this.A = jB0;
        return true;
    }

    private void P(c cVar, long j10) {
        b0 b0Var = cVar.f56244b;
        int iA = b0Var.a(j10);
        if (iA == -1) {
            iA = b0Var.b(j10);
        }
        cVar.f56247e = iA;
    }

    public static /* synthetic */ y g(y yVar) {
        return yVar;
    }

    public static androidx.media3.extractor.s[] i(q.a aVar) {
        return new androidx.media3.extractor.s[]{new s(aVar, 0)};
    }

    public static /* synthetic */ androidx.media3.extractor.s[] j() {
        return new androidx.media3.extractor.s[]{new s(q.a.f56755a, 16)};
    }

    private static int o(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] p(c[] cVarArr) {
        long[][] jArr = new long[cVarArr.length][];
        int[] iArr = new int[cVarArr.length];
        long[] jArr2 = new long[cVarArr.length];
        boolean[] zArr = new boolean[cVarArr.length];
        for (int i10 = 0; i10 < cVarArr.length; i10++) {
            jArr[i10] = new long[cVarArr[i10].f56244b.f56106b];
            jArr2[i10] = cVarArr[i10].f56244b.f56110f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < cVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < cVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            b0 b0Var = cVarArr[i12].f56244b;
            j10 += (long) b0Var.f56108d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = b0Var.f56110f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private boolean q(m0 m0Var) {
        return Objects.equals(m0Var.f48328p, "video/avc") ? (this.f56218e & 32) != 0 : Objects.equals(m0Var.f48328p, "video/hevc") && (this.f56218e & 128) != 0;
    }

    public static int r(int i10) {
        int i11 = (i10 & 1) != 0 ? 32 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    private void s() {
        this.f56228o = 0;
        this.f56231r = 0;
    }

    private static long t(b0 b0Var, long j10) {
        int i10;
        if (!androidx.media3.common.h1.w(b0Var.f56105a.f56298g.f48328p) || !b0Var.c()) {
            return -9223372036854775807L;
        }
        int iMin = Math.min(b0Var.f56114j ? b0Var.f56106b : b0Var.f56112h.length, 20);
        j0.g0(j10 != -9223372036854775807L);
        long jMin = Math.min(j10, T);
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < iMin; i13++) {
            int i14 = b0Var.f56114j ? i13 : b0Var.f56112h[i13];
            long j11 = b0Var.f56110f[i14];
            if (j11 > jMin) {
                break;
            }
            if (j11 >= 0 && (i10 = b0Var.f56108d[i14]) > i12) {
                i11 = i14;
                i12 = i10;
            }
        }
        if (i11 == -1) {
            return -9223372036854775807L;
        }
        return b0Var.f56110f[i11];
    }

    private List<Integer> u(g1 g1Var) {
        androidx.media3.container.b bVar = (androidx.media3.container.b) g1Var.h(androidx.media3.container.b.class, new r());
        bVar.getClass();
        ArrayList arrayList = (ArrayList) bVar.d();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            int i11 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i11 = 3;
                    if (iIntValue != 2) {
                        i11 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i11 = 2;
                }
            }
            arrayList2.add(Integer.valueOf(i11));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int x(b0 b0Var, long j10) {
        int iA = b0Var.a(j10);
        return iA == -1 ? b0Var.b(j10) : iA;
    }

    private int y(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            c[] cVarArr = this.F;
            if (i12 >= cVarArr.length) {
                break;
            }
            c cVar = cVarArr[i12];
            int i13 = cVar.f56247e;
            b0 b0Var = cVar.f56244b;
            if (i13 != b0Var.f56106b) {
                long j14 = b0Var.f56107c[i13];
                long[][] jArr = this.G;
                jArr.getClass();
                long j15 = jArr[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= f56215c0;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j12 = j15;
                    i11 = i12;
                    j13 = j16;
                }
                if (j15 < j11) {
                    z10 = z12;
                    j11 = j15;
                    i10 = i12;
                }
            }
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + f56216d0) ? i11 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long z(b0 b0Var, long j10, long j11) {
        int iX = x(b0Var, j10);
        return iX == -1 ? j11 : Math.min(b0Var.f56107c[iX], j11);
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f56224k.clear();
        this.f56231r = 0;
        this.f56233t = -1;
        this.f56234u = 0;
        this.f56235v = 0;
        this.f56236w = 0;
        this.f56237x = false;
        this.C = false;
        if (j10 == 0) {
            if (this.f56228o != 3) {
                s();
                return;
            } else {
                this.f56225l.g();
                this.f56226m.clear();
                return;
            }
        }
        for (c cVar : this.F) {
            P(cVar, j11);
            b1 b1Var = cVar.f56246d;
            if (b1Var != null) {
                b1Var.b();
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public List c() {
        return this.f56227n;
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        if (this.f56219f && this.C) {
            return -1;
        }
        while (true) {
            int i10 = this.f56228o;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return K(tVar, q0Var);
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    L(tVar, q0Var);
                    return 1;
                }
                if (J(tVar, q0Var)) {
                    return 1;
                }
            } else if (!I(tVar)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        w0 w0VarD = x.d(tVar, (this.f56218e & 2) != 0);
        this.f56227n = w0VarD != null ? k6.J(w0VarD) : k6.I();
        return w0VarD == null;
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        if ((this.f56218e & 16) == 0) {
            uVar = new androidx.media3.extractor.text.s(uVar, this.f56217d);
        }
        this.E = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public long[] v(int i10) {
        c[] cVarArr = this.F;
        return cVarArr.length <= i10 ? new long[0] : cVarArr[i10].f56244b.f56110f;
    }

    public k6<w0> w() {
        return this.f56227n;
    }

    public s(q.a aVar) {
        this(aVar, 0);
    }

    @Deprecated
    public s(int i10) {
        this(q.a.f56755a, i10);
    }

    public s(q.a aVar, int i10) {
        this.f56217d = aVar;
        this.f56218e = i10;
        this.f56219f = (i10 & 256) != 0;
        this.f56227n = k6.I();
        this.f56228o = (i10 & 4) != 0 ? 3 : 0;
        this.f56225l = new v();
        this.f56226m = new ArrayList();
        this.f56223j = new androidx.media3.common.util.s0(16);
        this.f56224k = new ArrayDeque<>();
        this.f56220g = new androidx.media3.common.util.s0(androidx.media3.container.h.F);
        this.f56221h = new androidx.media3.common.util.s0(6);
        this.f56222i = new androidx.media3.common.util.s0();
        this.f56233t = -1;
        this.E = androidx.media3.extractor.u.f57744d1;
        this.F = new c[0];
    }
}