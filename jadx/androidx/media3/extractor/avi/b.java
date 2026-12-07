package androidx.media3.extractor.avi;

import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.p0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.u;
import com.google.common.collect.mb;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: compiled from: AviExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements s {
    public static final int A = 1769369453;
    public static final int B = 829973609;
    public static final int C = 1263424842;
    public static final int D = 1718776947;
    public static final int E = 1852994675;
    public static final int F = 1752331379;
    public static final int G = 1935963489;
    public static final int H = 1937012852;
    public static final int I = 1935960438;
    private static final int J = 0;
    private static final int K = 1;
    private static final int L = 2;
    private static final int M = 3;
    private static final int N = 4;
    private static final int O = 5;
    private static final int P = 6;
    private static final int Q = 16;
    public static final int R = 1;
    private static final long S = 262144;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f55126t = "AviExtractor";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f55127u = 1179011410;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f55128v = 541677121;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f55129w = 1414744396;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f55130x = 1751742049;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f55131y = 1819436136;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f55132z = 1819440243;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f55133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f55134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f55135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q.a f55136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u f55138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.media3.extractor.avi.c f55139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f55140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e[] f55141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f55142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private e f55143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f55144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f55147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f55148s;

    /* JADX INFO: renamed from: androidx.media3.extractor.avi.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AviExtractor.java */
    private class C0458b implements androidx.media3.extractor.s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f55149a;

        public C0458b(long j10) {
            this.f55149a = j10;
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            s0.a aVarI = b.this.f55141l[0].i(j10);
            for (int i10 = 1; i10 < b.this.f55141l.length; i10++) {
                s0.a aVarI2 = b.this.f55141l[i10].i(j10);
                if (aVarI2.f56486a.f56492b < aVarI.f56486a.f56492b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return true;
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return this.f55149a;
        }
    }

    /* JADX INFO: compiled from: AviExtractor.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55153c;

        private c() {
        }

        public void a(androidx.media3.common.util.s0 s0Var) {
            this.f55151a = s0Var.F();
            this.f55152b = s0Var.F();
            this.f55153c = 0;
        }

        public void b(androidx.media3.common.util.s0 s0Var) throws ParserException {
            a(s0Var);
            if (this.f55151a == 1414744396) {
                this.f55153c = s0Var.F();
            } else {
                throw ParserException.a("LIST expected, found: " + this.f55151a, null);
            }
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AviExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Deprecated
    public b() {
        this(1, q.a.f56755a);
    }

    private static void h(t tVar) throws IOException {
        if ((tVar.getPosition() & 1) == 1) {
            tVar.r(1);
        }
    }

    @q0
    private e i(int i10) {
        for (e eVar : this.f55141l) {
            if (eVar.j(i10)) {
                return eVar;
            }
        }
        return null;
    }

    private void j(androidx.media3.common.util.s0 s0Var) throws IOException {
        f fVarC = f.c(f55131y, s0Var);
        if (fVarC.getType() != 1819436136) {
            throw ParserException.a("Unexpected header list type " + fVarC.getType(), null);
        }
        androidx.media3.extractor.avi.c cVar = (androidx.media3.extractor.avi.c) fVarC.b(androidx.media3.extractor.avi.c.class);
        if (cVar == null) {
            throw ParserException.a("AviHeader not found", null);
        }
        this.f55139j = cVar;
        this.f55140k = ((long) cVar.f55157c) * ((long) cVar.f55155a);
        ArrayList arrayList = new ArrayList();
        mb<androidx.media3.extractor.avi.a> it = fVarC.f55185a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            androidx.media3.extractor.avi.a next = it.next();
            if (next.getType() == 1819440243) {
                int i11 = i10 + 1;
                e eVarM = m((f) next, i10);
                if (eVarM != null) {
                    arrayList.add(eVarM);
                }
                i10 = i11;
            }
        }
        this.f55141l = (e[]) arrayList.toArray(new e[0]);
        this.f55138i.o();
    }

    private void k(androidx.media3.common.util.s0 s0Var) {
        int i10;
        long jL = l(s0Var);
        while (true) {
            if (s0Var.a() < 16) {
                break;
            }
            int iF = s0Var.F();
            int iF2 = s0Var.F();
            long jF = ((long) s0Var.F()) + jL;
            s0Var.l0(4);
            e eVarI = i(iF);
            if (eVarI != null) {
                eVarI.b(jF, (iF2 & 16) == 16);
            }
        }
        for (e eVar : this.f55141l) {
            eVar.c();
        }
        this.f55148s = true;
        if (this.f55141l.length == 0) {
            this.f55138i.t(new s0.b(this.f55140k));
        } else {
            this.f55138i.t(new C0458b(this.f55140k));
        }
    }

    private long l(androidx.media3.common.util.s0 s0Var) {
        if (s0Var.a() < 16) {
            return 0L;
        }
        int iG = s0Var.g();
        s0Var.l0(8);
        long jF = s0Var.F();
        long j10 = this.f55145p;
        long j11 = jF <= j10 ? j10 + 8 : 0L;
        s0Var.j0(iG);
        return j11;
    }

    @q0
    private e m(f fVar, int i10) {
        androidx.media3.extractor.avi.d dVar = (androidx.media3.extractor.avi.d) fVar.b(androidx.media3.extractor.avi.d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            c0.n("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            c0.n("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        m0 m0Var = gVar.f55188a;
        m0.b bVarB = m0Var.b();
        bVarB.j0(i10);
        int i11 = dVar.f55165f;
        if (i11 != 0) {
            bVarB.p0(i11);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarB.m0(hVar.f55189a);
        }
        int iN = androidx.media3.common.h1.n(m0Var.f48328p);
        if (iN != 1 && iN != 2) {
            return null;
        }
        a1 a1VarB = this.f55138i.b(i10, iN);
        a1VarB.e(bVarB.Q());
        a1VarB.c(jA);
        this.f55140k = Math.max(this.f55140k, jA);
        return new e(i10, dVar, a1VarB);
    }

    private int n(t tVar) throws IOException {
        if (tVar.getPosition() >= this.f55146q) {
            return -1;
        }
        e eVar = this.f55143n;
        if (eVar == null) {
            h(tVar);
            tVar.j(this.f55133d.f(), 0, 12);
            this.f55133d.j0(0);
            int iF = this.f55133d.F();
            if (iF == 1414744396) {
                this.f55133d.j0(8);
                tVar.r(this.f55133d.F() != 1769369453 ? 8 : 12);
                tVar.o();
                return 0;
            }
            int iF2 = this.f55133d.F();
            if (iF == 1263424842) {
                this.f55142m = tVar.getPosition() + ((long) iF2) + 8;
                return 0;
            }
            tVar.r(8);
            tVar.o();
            e eVarI = i(iF);
            if (eVarI == null) {
                this.f55142m = tVar.getPosition() + ((long) iF2);
                return 0;
            }
            eVarI.o(iF2);
            this.f55143n = eVarI;
        } else if (eVar.n(tVar)) {
            this.f55143n = null;
        }
        return 0;
    }

    private boolean o(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        boolean z10;
        if (this.f55142m != -1) {
            long position = tVar.getPosition();
            long j10 = this.f55142m;
            if (j10 < position || j10 > S + position) {
                q0Var.f56481a = j10;
                z10 = true;
            } else {
                tVar.r((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f55142m = -1L;
        return z10;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55142m = -1L;
        this.f55143n = null;
        for (e eVar : this.f55141l) {
            eVar.p(j10);
        }
        if (j10 != 0) {
            this.f55137h = 6;
        } else if (this.f55141l.length == 0) {
            this.f55137h = 0;
        } else {
            this.f55137h = 3;
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        if (o(tVar, q0Var)) {
            return 1;
        }
        switch (this.f55137h) {
            case 0:
                if (!e(tVar)) {
                    throw ParserException.a("AVI Header List not found", null);
                }
                tVar.r(12);
                this.f55137h = 1;
                return 0;
            case 1:
                tVar.readFully(this.f55133d.f(), 0, 12);
                this.f55133d.j0(0);
                this.f55134e.b(this.f55133d);
                c cVar = this.f55134e;
                if (cVar.f55153c == 1819436136) {
                    this.f55144o = cVar.f55152b;
                    this.f55137h = 2;
                    return 0;
                }
                throw ParserException.a("hdrl expected, found: " + this.f55134e.f55153c, null);
            case 2:
                int i10 = this.f55144o - 4;
                androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(i10);
                tVar.readFully(s0Var.f(), 0, i10);
                j(s0Var);
                this.f55137h = 3;
                return 0;
            case 3:
                if (this.f55145p != -1) {
                    long position = tVar.getPosition();
                    long j10 = this.f55145p;
                    if (position != j10) {
                        this.f55142m = j10;
                        return 0;
                    }
                }
                tVar.j(this.f55133d.f(), 0, 12);
                tVar.o();
                this.f55133d.j0(0);
                this.f55134e.a(this.f55133d);
                int iF = this.f55133d.F();
                int i11 = this.f55134e.f55151a;
                if (i11 == 1179011410) {
                    tVar.r(12);
                    return 0;
                }
                if (i11 != 1414744396 || iF != 1769369453) {
                    this.f55142m = tVar.getPosition() + ((long) this.f55134e.f55152b) + 8;
                    return 0;
                }
                long position2 = tVar.getPosition();
                this.f55145p = position2;
                this.f55146q = position2 + ((long) this.f55134e.f55152b) + 8;
                if (!this.f55148s) {
                    androidx.media3.extractor.avi.c cVar2 = this.f55139j;
                    cVar2.getClass();
                    if (cVar2.a()) {
                        this.f55137h = 4;
                        this.f55142m = this.f55146q;
                        return 0;
                    }
                    this.f55138i.t(new s0.b(this.f55140k));
                    this.f55148s = true;
                }
                this.f55142m = tVar.getPosition() + 12;
                this.f55137h = 6;
                return 0;
            case 4:
                tVar.readFully(this.f55133d.f(), 0, 8);
                this.f55133d.j0(0);
                int iF2 = this.f55133d.F();
                int iF3 = this.f55133d.F();
                if (iF2 != 829973609) {
                    this.f55142m = tVar.getPosition() + ((long) iF3);
                    return 0;
                }
                this.f55137h = 5;
                this.f55147r = iF3;
                return 0;
            case 5:
                androidx.media3.common.util.s0 s0Var2 = new androidx.media3.common.util.s0(this.f55147r);
                tVar.readFully(s0Var2.f(), 0, this.f55147r);
                k(s0Var2);
                this.f55137h = 6;
                this.f55142m = this.f55145p;
                return 0;
            case 6:
                return n(tVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        tVar.j(this.f55133d.f(), 0, 12);
        this.f55133d.j0(0);
        if (this.f55133d.F() != 1179011410) {
            return false;
        }
        this.f55133d.l0(4);
        return this.f55133d.F() == 541677121;
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55137h = 0;
        if (this.f55135f) {
            uVar = new androidx.media3.extractor.text.s(uVar, this.f55136g);
        }
        this.f55138i = uVar;
        this.f55142m = -1L;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public b(int i10, q.a aVar) {
        this.f55136g = aVar;
        this.f55135f = (i10 & 1) == 0;
        this.f55133d = new androidx.media3.common.util.s0(12);
        this.f55134e = new c();
        this.f55138i = new p0();
        this.f55141l = new e[0];
        this.f55145p = -1L;
        this.f55146q = -1L;
        this.f55144o = -1;
        this.f55140k = -9223372036854775807L;
    }
}