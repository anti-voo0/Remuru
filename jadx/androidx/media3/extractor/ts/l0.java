package androidx.media3.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.ts.m0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class l0 implements androidx.media3.extractor.s {
    public static final int A = 2;
    public static final int B = 1;

    @Deprecated
    public static final androidx.media3.extractor.x C = new k0();
    public static final int D = 188;
    public static final int E = 112800;
    public static final int F = 3;
    public static final int G = 4;
    public static final int H = 15;
    public static final int I = 17;
    public static final int J = 129;
    public static final int K = 138;
    public static final int L = 130;
    public static final int M = 135;
    public static final int N = 172;
    public static final int O = 2;
    public static final int P = 16;
    public static final int Q = 27;
    public static final int R = 36;
    public static final int S = 45;
    public static final int T = 21;
    public static final int U = 134;
    public static final int V = 89;
    public static final int W = 136;
    public static final int X = 139;
    public static final int Y = 128;
    public static final int Z = 257;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f57373a0 = 71;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int f57374b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int f57375c0 = 8192;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final long f57376d0 = 1094921523;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final long f57377e0 = 1161904947;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final long f57378f0 = 1094921524;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final long f57379g0 = 1212503619;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f57380h0 = 9400;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f57381i0 = 5;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f57382y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f57383z = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f57386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<c1> f57387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s0 f57388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseIntArray f57389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m0.c f57390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q.a f57391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SparseArray<m0> f57392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SparseBooleanArray f57393m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final SparseBooleanArray f57394n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i0 f57395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h0 f57396p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.media3.extractor.u f57397q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57398r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f57399s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f57400t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f57401u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private m0 f57402v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f57403w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f57404x;

    /* JADX INFO: compiled from: TsExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class c implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0 f57405a = new r0(new byte[4], 4);

        public c() {
        }

        @Override // androidx.media3.extractor.ts.d0
        public void a(s0 s0Var) {
            if (s0Var.U() == 0 && (s0Var.U() & 128) != 0) {
                s0Var.l0(6);
                int iA = s0Var.a() / 4;
                for (int i10 = 0; i10 < iA; i10++) {
                    s0Var.u(this.f57405a, 4);
                    int iH = this.f57405a.h(16);
                    this.f57405a.s(3);
                    if (iH == 0) {
                        this.f57405a.s(13);
                    } else {
                        int iH2 = this.f57405a.h(13);
                        if (l0.this.f57392l.get(iH2) == null) {
                            l0.this.f57392l.put(iH2, new e0(l0.this.new d(iH2)));
                            l0.n(l0.this);
                        }
                    }
                }
                if (l0.this.f57384d != 2) {
                    l0.this.f57392l.remove(0);
                }
            }
        }

        @Override // androidx.media3.extractor.ts.d0
        public void c(c1 c1Var, androidx.media3.extractor.u uVar, m0.e eVar) {
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class d implements d0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f57407f = 5;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f57408g = 10;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f57409h = 106;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f57410i = 111;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f57411j = 122;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f57412k = 123;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f57413l = 127;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f57414m = 89;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f57415n = 21;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f57416o = 14;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f57417p = 33;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0 f57418a = new r0(new byte[5], 5);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<m0> f57419b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f57420c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f57421d;

        public d(int i10) {
            this.f57421d = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private m0.b b(s0 s0Var, int i10) {
            int i11;
            int iG = s0Var.g();
            int i12 = iG + i10;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iU = 0;
            while (s0Var.g() < i12) {
                int iU2 = s0Var.U();
                int iG2 = s0Var.g() + s0Var.U();
                if (iG2 > i12) {
                    break;
                }
                if (iU2 == 5) {
                    long jW = s0Var.W();
                    if (jW == l0.f57376d0) {
                        i13 = 129;
                    } else if (jW == l0.f57377e0) {
                        i13 = 135;
                    } else if (jW == l0.f57378f0) {
                        i13 = 172;
                    } else if (jW == l0.f57379g0) {
                        i13 = 36;
                    }
                } else if (iU2 != 106) {
                    if (iU2 != 122) {
                        if (iU2 == 127) {
                            int iU3 = s0Var.U();
                            if (iU3 != 21) {
                                if (iU3 == 14) {
                                    i13 = 136;
                                } else if (iU3 == 33) {
                                    i13 = 139;
                                }
                            }
                        } else {
                            if (iU2 == 123) {
                                i11 = 138;
                            } else if (iU2 == 10) {
                                String strTrim = s0Var.S(3, StandardCharsets.UTF_8).trim();
                                iU = s0Var.U();
                                str = strTrim;
                            } else if (iU2 == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (s0Var.g() < iG2) {
                                    String strTrim2 = s0Var.S(3, StandardCharsets.UTF_8).trim();
                                    int iU4 = s0Var.U();
                                    byte[] bArr = new byte[4];
                                    s0Var.w(bArr, 0, 4);
                                    arrayList2.add(new m0.a(strTrim2, iU4, bArr));
                                }
                                arrayList = arrayList2;
                                i13 = 89;
                            } else if (iU2 == 111) {
                                i11 = 257;
                            }
                            i13 = i11;
                        }
                    }
                }
                s0Var.l0(iG2 - s0Var.g());
            }
            s0Var.j0(i12);
            return new m0.b(i13, str, iU, arrayList, Arrays.copyOfRange(s0Var.f(), iG, i12));
        }

        @Override // androidx.media3.extractor.ts.d0
        public void a(s0 s0Var) {
            c1 c1Var;
            if (s0Var.U() != 2) {
                return;
            }
            if (l0.this.f57384d == 1 || l0.this.f57384d == 2 || l0.this.f57398r == 1) {
                c1Var = (c1) l0.this.f57387g.get(0);
            } else {
                c1Var = new c1(((c1) l0.this.f57387g.get(0)).d());
                l0.this.f57387g.add(c1Var);
            }
            if ((s0Var.U() & 128) == 0) {
                return;
            }
            s0Var.l0(1);
            int iC0 = s0Var.c0();
            int i10 = 3;
            s0Var.l0(3);
            s0Var.u(this.f57418a, 2);
            this.f57418a.s(3);
            int i11 = 13;
            l0.this.f57404x = this.f57418a.h(13);
            s0Var.u(this.f57418a, 2);
            int i12 = 4;
            this.f57418a.s(4);
            s0Var.l0(this.f57418a.h(12));
            if (l0.this.f57384d == 2 && l0.this.f57402v == null) {
                m0.b bVar = new m0.b(21, null, 0, null, r1.f48988f);
                l0 l0Var = l0.this;
                l0Var.f57402v = l0Var.f57390j.a(21, bVar);
                if (l0.this.f57402v != null) {
                    l0.this.f57402v.c(c1Var, l0.this.f57397q, new m0.e(iC0, 21, 8192));
                }
            }
            this.f57419b.clear();
            this.f57420c.clear();
            int iA = s0Var.a();
            while (iA > 0) {
                s0Var.u(this.f57418a, 5);
                int iH = this.f57418a.h(8);
                this.f57418a.s(i10);
                int iH2 = this.f57418a.h(i11);
                this.f57418a.s(i12);
                int iH3 = this.f57418a.h(12);
                m0.b bVarB = b(s0Var, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarB.f57433a;
                }
                iA -= iH3 + 5;
                int i13 = l0.this.f57384d == 2 ? iH : iH2;
                if (!l0.this.f57393m.get(i13)) {
                    m0 m0VarA = (l0.this.f57384d == 2 && iH == 21) ? l0.this.f57402v : l0.this.f57390j.a(iH, bVarB);
                    if (l0.this.f57384d != 2 || iH2 < this.f57420c.get(i13, 8192)) {
                        this.f57420c.put(i13, iH2);
                        this.f57419b.put(i13, m0VarA);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f57420c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f57420c.keyAt(i14);
                int iValueAt = this.f57420c.valueAt(i14);
                l0.this.f57393m.put(iKeyAt, true);
                l0.this.f57394n.put(iValueAt, true);
                m0 m0VarValueAt = this.f57419b.valueAt(i14);
                if (m0VarValueAt != null) {
                    if (m0VarValueAt != l0.this.f57402v) {
                        m0VarValueAt.c(c1Var, l0.this.f57397q, new m0.e(iC0, iKeyAt, 8192));
                    }
                    l0.this.f57392l.put(iValueAt, m0VarValueAt);
                }
            }
            if (l0.this.f57384d == 2) {
                if (l0.this.f57399s) {
                    return;
                }
                l0.this.f57397q.o();
                l0.this.f57398r = 0;
                l0.this.f57399s = true;
                return;
            }
            l0.this.f57392l.remove(this.f57421d);
            l0 l0Var2 = l0.this;
            l0Var2.f57398r = l0Var2.f57384d == 1 ? 0 : l0.this.f57398r - 1;
            if (l0.this.f57398r == 0) {
                l0.this.f57397q.o();
                l0.this.f57399s = true;
            }
        }

        @Override // androidx.media3.extractor.ts.d0
        public void c(c1 c1Var, androidx.media3.extractor.u uVar, m0.e eVar) {
        }
    }

    @Deprecated
    public l0() {
        this(1, 1, q.a.f56755a, new c1(0L), new j(0), E);
    }

    public static androidx.media3.extractor.x A(final q.a aVar) {
        return new androidx.media3.extractor.x() { // from class: androidx.media3.extractor.ts.j0
            @Override // androidx.media3.extractor.x
            public final androidx.media3.extractor.s[] e() {
                return l0.h(aVar);
            }
        };
    }

    private void B() {
        this.f57393m.clear();
        this.f57392l.clear();
        SparseArray<m0> sparseArrayB = this.f57390j.b();
        int size = sparseArrayB.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f57392l.put(sparseArrayB.keyAt(i10), sparseArrayB.valueAt(i10));
        }
        this.f57392l.put(0, new e0(new c()));
        this.f57402v = null;
    }

    private boolean C(int i10) {
        return this.f57384d == 2 || this.f57399s || !this.f57394n.get(i10, false);
    }

    public static /* synthetic */ androidx.media3.extractor.s[] g() {
        return new androidx.media3.extractor.s[]{new l0(1, q.a.f56755a)};
    }

    public static /* synthetic */ androidx.media3.extractor.s[] h(q.a aVar) {
        return new androidx.media3.extractor.s[]{new l0(aVar)};
    }

    static /* synthetic */ int n(l0 l0Var) {
        int i10 = l0Var.f57398r;
        l0Var.f57398r = i10 + 1;
        return i10;
    }

    private boolean x(androidx.media3.extractor.t tVar) throws IOException {
        byte[] bArrF = this.f57388h.f();
        if (9400 - this.f57388h.g() < 188) {
            int iA = this.f57388h.a();
            if (iA > 0) {
                System.arraycopy(bArrF, this.f57388h.g(), bArrF, 0, iA);
            }
            this.f57388h.h0(bArrF, iA);
        }
        while (this.f57388h.a() < 188) {
            int iJ = this.f57388h.j();
            int i10 = tVar.read(bArrF, iJ, 9400 - iJ);
            if (i10 == -1) {
                return false;
            }
            this.f57388h.i0(iJ + i10);
        }
        return true;
    }

    private int y() throws ParserException {
        int iG = this.f57388h.g();
        int iJ = this.f57388h.j();
        int iA = n0.a(this.f57388h.f(), iG, iJ);
        this.f57388h.j0(iA);
        int i10 = iA + 188;
        if (i10 <= iJ) {
            this.f57403w = 0;
            return i10;
        }
        int i11 = (iA - iG) + this.f57403w;
        this.f57403w = i11;
        if (this.f57384d != 2 || i11 <= 376) {
            return i10;
        }
        throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void z(long j10) {
        if (this.f57400t) {
            return;
        }
        this.f57400t = true;
        if (this.f57395o.b() == -9223372036854775807L) {
            this.f57397q.t(new s0.b(this.f57395o.b()));
            return;
        }
        h0 h0Var = new h0(this.f57395o.c(), this.f57395o.b(), j10, this.f57404x, this.f57386f);
        this.f57396p = h0Var;
        this.f57397q.t(h0Var.b());
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        h0 h0Var;
        com.google.common.base.j0.g0(this.f57384d != 2);
        int size = this.f57387g.size();
        for (int i10 = 0; i10 < size; i10++) {
            c1 c1Var = this.f57387g.get(i10);
            boolean z10 = c1Var.f() == -9223372036854775807L;
            if (!z10) {
                long jD = c1Var.d();
                z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                c1Var.i(j11);
            }
        }
        if (j11 != 0 && (h0Var = this.f57396p) != null) {
            h0Var.h(j11);
        }
        this.f57388h.f0(0);
        this.f57389i.clear();
        for (int i11 = 0; i11 < this.f57392l.size(); i11++) {
            this.f57392l.valueAt(i11).b();
        }
        this.f57403w = 0;
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10;
        long length = tVar.getLength();
        boolean z10 = this.f57384d == 2;
        if (this.f57399s) {
            if (length != -1 && !z10 && !this.f57395o.d()) {
                return this.f57395o.e(tVar, q0Var, this.f57404x);
            }
            z(length);
            if (this.f57401u) {
                this.f57401u = false;
                a(0L, 0L);
                if (tVar.getPosition() != 0) {
                    q0Var.f56481a = 0L;
                    return 1;
                }
            }
            h0 h0Var = this.f57396p;
            if (h0Var != null && h0Var.d()) {
                return this.f57396p.c(tVar, q0Var);
            }
        }
        if (!x(tVar)) {
            for (int i11 = 0; i11 < this.f57392l.size(); i11++) {
                m0 m0VarValueAt = this.f57392l.valueAt(i11);
                if (m0VarValueAt instanceof y) {
                    y yVar = (y) m0VarValueAt;
                    if (yVar.d(z10)) {
                        yVar.a(new androidx.media3.common.util.s0(), 1);
                    }
                }
            }
            return -1;
        }
        int iY = y();
        int iJ = this.f57388h.j();
        if (iY > iJ) {
            return 0;
        }
        int iB = this.f57388h.B();
        if ((8388608 & iB) != 0) {
            this.f57388h.j0(iY);
            return 0;
        }
        int i12 = (4194304 & iB) != 0 ? 1 : 0;
        int i13 = (2096896 & iB) >> 8;
        boolean z11 = (iB & 32) != 0;
        m0 m0Var = (iB & 16) != 0 ? this.f57392l.get(i13) : null;
        if (m0Var == null) {
            this.f57388h.j0(iY);
            return 0;
        }
        if (this.f57384d != 2) {
            int i14 = iB & 15;
            i10 = 0;
            int i15 = this.f57389i.get(i13, i14 - 1);
            this.f57389i.put(i13, i14);
            if (i15 == i14) {
                this.f57388h.j0(iY);
                return 0;
            }
            if (i14 != ((i15 + 1) & 15)) {
                m0Var.b();
            }
        } else {
            i10 = 0;
        }
        if (z11) {
            int iU = this.f57388h.U();
            i12 |= (this.f57388h.U() & 64) != 0 ? 2 : i10;
            this.f57388h.l0(iU - 1);
        }
        boolean z12 = this.f57399s;
        if (C(i13)) {
            this.f57388h.i0(iY);
            m0Var.a(this.f57388h, i12);
            this.f57388h.i0(iJ);
        }
        if (this.f57384d != 2 && !z12 && this.f57399s && length != -1) {
            this.f57401u = true;
        }
        this.f57388h.j0(iY);
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // androidx.media3.extractor.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        byte[] bArrF = this.f57388h.f();
        tVar.j(bArrF, 0, 940);
        int i10 = 0;
        while (i10 < 188) {
            for (int i11 = 0; i11 < 5; i11++) {
                if (bArrF[(i11 * 188) + i10] != 71) {
                    break;
                }
            }
            tVar.r(i10);
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        if ((this.f57385e & 1) == 0) {
            uVar = new androidx.media3.extractor.text.s(uVar, this.f57391k);
        }
        this.f57397q = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public l0(q.a aVar) {
        this(1, 0, aVar, new c1(0L), new j(0), E);
    }

    public l0(int i10, q.a aVar) {
        this(1, i10, aVar, new c1(0L), new j(0), E);
    }

    @Deprecated
    public l0(int i10) {
        this(1, 1, q.a.f56755a, new c1(0L), new j(i10), E);
    }

    @Deprecated
    public l0(int i10, int i11, int i12) {
        this(i10, 1, q.a.f56755a, new c1(0L), new j(i11), i12);
    }

    @Deprecated
    public l0(int i10, c1 c1Var, m0.c cVar) {
        this(i10, 1, q.a.f56755a, c1Var, cVar, E);
    }

    @Deprecated
    public l0(int i10, c1 c1Var, m0.c cVar, int i11) {
        this(i10, 1, q.a.f56755a, c1Var, cVar, i11);
    }

    public l0(int i10, int i11, q.a aVar, c1 c1Var, m0.c cVar, int i12) {
        cVar.getClass();
        this.f57390j = cVar;
        this.f57386f = i12;
        this.f57384d = i10;
        this.f57385e = i11;
        this.f57391k = aVar;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f57387g = arrayList;
            arrayList.add(c1Var);
        } else {
            this.f57387g = Collections.singletonList(c1Var);
        }
        this.f57388h = new androidx.media3.common.util.s0(new byte[f57380h0], 0);
        this.f57393m = new SparseBooleanArray();
        this.f57394n = new SparseBooleanArray();
        this.f57392l = new SparseArray<>();
        this.f57389i = new SparseIntArray();
        this.f57395o = new i0(i12);
        this.f57397q = androidx.media3.extractor.u.f57744d1;
        this.f57404x = -1;
        B();
    }
}