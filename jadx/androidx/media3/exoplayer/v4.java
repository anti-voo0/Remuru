package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.s1;
import androidx.media3.exoplayer.v4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MediaSourceList.java */
/* JADX INFO: loaded from: classes3.dex */
final class v4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f54572m = "MediaSourceList";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.j4 f54573a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f54577e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.a f54580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.media3.common.util.x f54581i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.datasource.m1 f54584l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.media3.exoplayer.source.s1 f54582j = new s1.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<androidx.media3.exoplayer.source.r0, c> f54575c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, c> f54576d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f54574b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<c, b> f54578f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<c> f54579g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSourceList.java */
    final class a implements androidx.media3.exoplayer.source.a1, androidx.media3.exoplayer.drm.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f54585a;

        public a(c cVar) {
            this.f54585a = cVar;
        }

        @androidx.annotation.q0
        private Pair<Integer, s0.b> J(int i10, @androidx.annotation.q0 s0.b bVar) {
            s0.b bVar2 = null;
            if (bVar != null) {
                s0.b bVarO = v4.o(this.f54585a, bVar);
                if (bVarO == null) {
                    return null;
                }
                bVar2 = bVarO;
            }
            return Pair.create(Integer.valueOf(i10 + this.f54585a.f54593d), bVar2);
        }

        public static void s(a aVar, Pair pair, androidx.media3.exoplayer.source.g0 g0Var) {
            androidx.media3.exoplayer.analytics.a aVar2 = v4.this.f54580h;
            int iIntValue = ((Integer) pair.first).intValue();
            s0.b bVar = (s0.b) pair.second;
            bVar.getClass();
            aVar2.Z(iIntValue, bVar, g0Var);
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void H(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var, final IOException iOException, final boolean z10) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.k4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52105a;
                        Pair pair = pairJ;
                        v4.this.f54580h.H(((Integer) pair.first).intValue(), (s0.b) pair.second, c0Var, g0Var, iOException, z10);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void K(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.m4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52164a;
                        Pair pair = pairJ;
                        v4.this.f54580h.K(((Integer) pair.first).intValue(), (s0.b) pair.second, c0Var, g0Var);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void N(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.g0 g0Var) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.p4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52697a;
                        Pair pair = pairJ;
                        v4.this.f54580h.N(((Integer) pair.first).intValue(), (s0.b) pair.second, g0Var);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void V(int i10, @androidx.annotation.q0 s0.b bVar) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.r4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52812a;
                        Pair pair = pairJ;
                        v4.this.f54580h.V(((Integer) pair.first).intValue(), (s0.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void Z(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.g0 g0Var) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.j4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a.s(this.f52098a, pairJ, g0Var);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void h0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var, final int i11) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.u4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f54067a;
                        Pair pair = pairJ;
                        v4.this.f54580h.h0(((Integer) pair.first).intValue(), (s0.b) pair.second, c0Var, g0Var, i11);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void i0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.drm.n0 n0Var) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.l4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52120a;
                        Pair pair = pairJ;
                        v4.this.f54580h.i0(((Integer) pair.first).intValue(), (s0.b) pair.second, n0Var);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void k0(int i10, @androidx.annotation.q0 s0.b bVar, final int i11) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.t4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f53864a;
                        Pair pair = pairJ;
                        v4.this.f54580h.k0(((Integer) pair.first).intValue(), (s0.b) pair.second, i11);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void m0(int i10, @androidx.annotation.q0 s0.b bVar) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.n4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52379a;
                        Pair pair = pairJ;
                        v4.this.f54580h.m0(((Integer) pair.first).intValue(), (s0.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void n0(int i10, @androidx.annotation.q0 s0.b bVar, final Exception exc) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.o4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52405a;
                        Pair pair = pairJ;
                        v4.this.f54580h.n0(((Integer) pair.first).intValue(), (s0.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.a1
        public void s0(int i10, @androidx.annotation.q0 s0.b bVar, final androidx.media3.exoplayer.source.c0 c0Var, final androidx.media3.exoplayer.source.g0 g0Var) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.s4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52821a;
                        Pair pair = pairJ;
                        v4.this.f54580h.s0(((Integer) pair.first).intValue(), (s0.b) pair.second, c0Var, g0Var);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void t0(int i10, @androidx.annotation.q0 s0.b bVar) {
            final Pair<Integer, s0.b> pairJ = J(i10, bVar);
            if (pairJ != null) {
                v4.this.f54581i.l(new Runnable() { // from class: androidx.media3.exoplayer.q4
                    @Override // java.lang.Runnable
                    public final void run() {
                        v4.a aVar = this.f52712a;
                        Pair pair = pairJ;
                        v4.this.f54580h.t0(((Integer) pair.first).intValue(), (s0.b) pair.second);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.s0 f54587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s0.c f54588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f54589c;

        public b(androidx.media3.exoplayer.source.s0 s0Var, s0.c cVar, a aVar) {
            this.f54587a = s0Var;
            this.f54588b = cVar;
            this.f54589c = aVar;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    static final class c implements h4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.f0 f54590a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f54593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f54594e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<s0.b> f54592c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f54591b = new Object();

        public c(androidx.media3.exoplayer.source.s0 s0Var, boolean z10) {
            this.f54590a = new androidx.media3.exoplayer.source.f0(s0Var, z10);
        }

        @Override // androidx.media3.exoplayer.h4
        public Object a() {
            return this.f54591b;
        }

        @Override // androidx.media3.exoplayer.h4
        public androidx.media3.common.o4 b() {
            return this.f54590a.U0();
        }

        public void c(int i10) {
            this.f54593d = i10;
            this.f54594e = false;
            this.f54592c.clear();
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    public interface d {
        void c();
    }

    public v4(d dVar, androidx.media3.exoplayer.analytics.a aVar, androidx.media3.common.util.x xVar, androidx.media3.exoplayer.analytics.j4 j4Var) {
        this.f54573a = j4Var;
        this.f54577e = dVar;
        this.f54580h = aVar;
        this.f54581i = xVar;
    }

    private void D(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f54574b.remove(i12);
            this.f54576d.remove(cVarRemove.f54591b);
            h(i12, -cVarRemove.f54590a.U0().y());
            cVarRemove.f54594e = true;
            if (this.f54583k) {
                v(cVarRemove);
            }
        }
    }

    static int d(c cVar, int i10) {
        return i10 + cVar.f54593d;
    }

    private void h(int i10, int i11) {
        while (i10 < this.f54574b.size()) {
            this.f54574b.get(i10).f54593d += i11;
            i10++;
        }
    }

    private void k(c cVar) {
        b bVar = this.f54578f.get(cVar);
        if (bVar != null) {
            bVar.f54587a.P(bVar.f54588b);
        }
    }

    private void l() {
        Iterator<c> it = this.f54579g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f54592c.isEmpty()) {
                k(next);
                it.remove();
            }
        }
    }

    private void m(c cVar) {
        this.f54579g.add(cVar);
        b bVar = this.f54578f.get(cVar);
        if (bVar != null) {
            bVar.f54587a.L(bVar.f54588b);
        }
    }

    private static Object n(Object obj) {
        return androidx.media3.exoplayer.a.G(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.q0
    public static s0.b o(c cVar, s0.b bVar) {
        for (int i10 = 0; i10 < cVar.f54592c.size(); i10++) {
            if (cVar.f54592c.get(i10).f53725d == bVar.f53725d) {
                return bVar.a(androidx.media3.exoplayer.a.J(cVar.f54591b, bVar.f53722a));
            }
        }
        return null;
    }

    private static Object p(Object obj) {
        return androidx.media3.exoplayer.a.H(obj);
    }

    private static Object q(c cVar, Object obj) {
        return androidx.media3.exoplayer.a.J(cVar.f54591b, obj);
    }

    private static int t(c cVar, int i10) {
        return i10 + cVar.f54593d;
    }

    private void v(c cVar) {
        if (cVar.f54594e && cVar.f54592c.isEmpty()) {
            b bVarRemove = this.f54578f.remove(cVar);
            bVarRemove.getClass();
            bVarRemove.f54587a.s(bVarRemove.f54588b);
            bVarRemove.f54587a.z(bVarRemove.f54589c);
            bVarRemove.f54587a.F(bVarRemove.f54589c);
            this.f54579g.remove(cVar);
        }
    }

    private void z(c cVar) {
        androidx.media3.exoplayer.source.f0 f0Var = cVar.f54590a;
        s0.c cVar2 = new s0.c() { // from class: androidx.media3.exoplayer.i4
            @Override // androidx.media3.exoplayer.source.s0.c
            public final void G(androidx.media3.exoplayer.source.s0 s0Var, androidx.media3.common.o4 o4Var) {
                this.f52056a.f54577e.c();
            }
        };
        a aVar = new a(cVar);
        this.f54578f.put(cVar, new b(f0Var, cVar2, aVar));
        f0Var.a(androidx.media3.common.util.r1.L(), aVar);
        f0Var.e(androidx.media3.common.util.r1.M(null), aVar);
        f0Var.I(cVar2, this.f54584l, this.f54573a);
    }

    public void A() {
        for (b bVar : this.f54578f.values()) {
            try {
                bVar.f54587a.s(bVar.f54588b);
            } catch (RuntimeException e10) {
                androidx.media3.common.util.c0.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f54587a.z(bVar.f54589c);
            bVar.f54587a.F(bVar.f54589c);
        }
        this.f54578f.clear();
        this.f54579g.clear();
        this.f54583k = false;
    }

    public void B(androidx.media3.exoplayer.source.r0 r0Var) {
        c cVarRemove = this.f54575c.remove(r0Var);
        cVarRemove.getClass();
        cVarRemove.f54590a.r(r0Var);
        cVarRemove.f54592c.remove(((androidx.media3.exoplayer.source.e0) r0Var).f53164a);
        if (!this.f54575c.isEmpty()) {
            l();
        }
        v(cVarRemove);
    }

    public androidx.media3.common.o4 C(int i10, int i11, androidx.media3.exoplayer.source.s1 s1Var) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= i11 && i11 <= this.f54574b.size());
        this.f54582j = s1Var;
        D(i10, i11);
        return j();
    }

    public androidx.media3.common.o4 E(List<c> list, androidx.media3.exoplayer.source.s1 s1Var) {
        D(0, this.f54574b.size());
        return f(this.f54574b.size(), list, s1Var);
    }

    public androidx.media3.common.o4 F(androidx.media3.exoplayer.source.s1 s1Var) {
        int size = this.f54574b.size();
        if (s1Var.getLength() != size) {
            s1Var = s1Var.d().i(0, size);
        }
        this.f54582j = s1Var;
        return j();
    }

    public androidx.media3.common.o4 G(int i10, int i11, List<androidx.media3.common.z0> list) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= i11 && i11 <= this.f54574b.size());
        com.google.common.base.j0.d(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            this.f54574b.get(i12).f54590a.M(list.get(i12 - i10));
        }
        return j();
    }

    public androidx.media3.common.o4 f(int i10, List<c> list, androidx.media3.exoplayer.source.s1 s1Var) {
        if (!list.isEmpty()) {
            this.f54582j = s1Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f54574b.get(i11 - 1);
                    cVar.c(cVar2.f54590a.U0().y() + cVar2.f54593d);
                } else {
                    cVar.c(0);
                }
                h(i11, cVar.f54590a.U0().y());
                this.f54574b.add(i11, cVar);
                this.f54576d.put(cVar.f54591b, cVar);
                if (this.f54583k) {
                    z(cVar);
                    if (this.f54575c.isEmpty()) {
                        this.f54579g.add(cVar);
                    } else {
                        k(cVar);
                    }
                }
            }
        }
        return j();
    }

    public androidx.media3.common.o4 g(@androidx.annotation.q0 androidx.media3.exoplayer.source.s1 s1Var) {
        if (s1Var == null) {
            s1Var = this.f54582j.d();
        }
        this.f54582j = s1Var;
        D(0, this.f54574b.size());
        return j();
    }

    public androidx.media3.exoplayer.source.r0 i(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        Object objH = androidx.media3.exoplayer.a.H(bVar.f53722a);
        s0.b bVarA = bVar.a(androidx.media3.exoplayer.a.G(bVar.f53722a));
        c cVar = this.f54576d.get(objH);
        cVar.getClass();
        m(cVar);
        cVar.f54592c.add(bVarA);
        androidx.media3.exoplayer.source.e0 e0VarR0 = cVar.f54590a.D(bVarA, bVar2, j10);
        this.f54575c.put(e0VarR0, cVar);
        l();
        return e0VarR0;
    }

    public androidx.media3.common.o4 j() {
        if (this.f54574b.isEmpty()) {
            return androidx.media3.common.o4.f48490a;
        }
        int iY = 0;
        for (int i10 = 0; i10 < this.f54574b.size(); i10++) {
            c cVar = this.f54574b.get(i10);
            cVar.f54593d = iY;
            iY += cVar.f54590a.U0().y();
        }
        return new f5(this.f54574b, this.f54582j);
    }

    public androidx.media3.exoplayer.source.s1 r() {
        return this.f54582j;
    }

    public int s() {
        return this.f54574b.size();
    }

    public boolean u() {
        return this.f54583k;
    }

    public androidx.media3.common.o4 w(int i10, int i11, androidx.media3.exoplayer.source.s1 s1Var) {
        return x(i10, i10 + 1, i11, s1Var);
    }

    public androidx.media3.common.o4 x(int i10, int i11, int i12, androidx.media3.exoplayer.source.s1 s1Var) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= i11 && i11 <= this.f54574b.size() && i12 >= 0);
        this.f54582j = s1Var;
        if (i10 == i11 || i10 == i12) {
            return j();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iY = this.f54574b.get(iMin).f54593d;
        androidx.media3.common.util.r1.M1(this.f54574b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f54574b.get(iMin);
            cVar.f54593d = iY;
            iY += cVar.f54590a.U0().y();
            iMin++;
        }
        return j();
    }

    public void y(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        com.google.common.base.j0.g0(!this.f54583k);
        this.f54584l = m1Var;
        for (int i10 = 0; i10 < this.f54574b.size(); i10++) {
            c cVar = this.f54574b.get(i10);
            z(cVar);
            this.f54579g.add(cVar);
        }
        this.f54583k = true;
    }
}