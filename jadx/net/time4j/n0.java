package net.time4j;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.m0;
import net.time4j.p;

/* JADX INFO: compiled from: PlainTimestamp.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public final class n0 extends net.time4j.engine.m0<z, n0> implements net.time4j.base.a, net.time4j.base.g, net.time4j.engine.i0<n0>, net.time4j.engine.f0<z>, net.time4j.format.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f114148c = 1000000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final n0 f114149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n0 f114150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<Object, net.time4j.engine.q<?>> f114151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final net.time4j.engine.j0<z, n0> f114152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final net.time4j.engine.l0<z, p<z>> f114153h;
    private static final long serialVersionUID = 7458380065762437714L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient l0 f114154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient m0 f114155b;

    /* JADX INFO: compiled from: PlainTimestamp.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114156a;

        static {
            int[] iArr = new int[j.values().length];
            f114156a = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114156a[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114156a[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114156a[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114156a[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114156a[j.NANOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: PlainTimestamp.java */
    private static class c extends d<BigDecimal> {
        c(net.time4j.engine.q<BigDecimal> qVar) {
            super(qVar, null);
        }

        @Override // net.time4j.n0.d
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public boolean l(n0 n0Var, BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                return false;
            }
            return ((BigDecimal) ((d) this).f114159a.Y0()).compareTo(bigDecimal) <= 0 && bigDecimal.compareTo((BigDecimal) ((d) this).f114159a.y0()) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.n0.d
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public n0 o(n0 n0Var, BigDecimal bigDecimal, boolean z10) {
            if (g(n0Var, bigDecimal)) {
                return n0.E0(n0Var.f114154a, (m0) n0Var.f114155b.J(((d) this).f114159a, bigDecimal));
            }
            throw new IllegalArgumentException("Out of range: " + bigDecimal);
        }
    }

    /* JADX INFO: compiled from: PlainTimestamp.java */
    private static class d<V> implements net.time4j.engine.a0<n0, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<V> f114159a;

        /* synthetic */ d(net.time4j.engine.q qVar, a aVar) {
            this(qVar);
        }

        static <V> d<V> m(net.time4j.engine.q<V> qVar) {
            return new d<>(qVar);
        }

        private long n(V v10) {
            return ((Number) Number.class.cast(v10)).longValue();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(n0 n0Var) {
            return (net.time4j.engine.q) n0.f114151f.get(this.f114159a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(n0 n0Var) {
            return (net.time4j.engine.q) n0.f114151f.get(this.f114159a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public V u(n0 n0Var) {
            if (this.f114159a.s0()) {
                return (V) n0Var.f114154a.p(this.f114159a);
            }
            if (this.f114159a.Z0()) {
                return this.f114159a.y0();
            }
            throw new ChronoException(g0.a(this.f114159a, new StringBuilder("Missing rule for: ")));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public V v(n0 n0Var) {
            if (this.f114159a.s0()) {
                return (V) n0Var.f114154a.i(this.f114159a);
            }
            if (this.f114159a.Z0()) {
                return this.f114159a.Y0();
            }
            throw new ChronoException(g0.a(this.f114159a, new StringBuilder("Missing rule for: ")));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public V p(n0 n0Var) {
            if (this.f114159a.s0()) {
                return (V) n0Var.f114154a.v(this.f114159a);
            }
            if (this.f114159a.Z0()) {
                return (V) n0Var.f114155b.v(this.f114159a);
            }
            throw new ChronoException(g0.a(this.f114159a, new StringBuilder("Missing rule for: ")));
        }

        @Override // net.time4j.engine.a0
        public boolean l(n0 n0Var, V v10) {
            if (v10 == null) {
                return false;
            }
            if (this.f114159a.s0()) {
                return n0Var.f114154a.F(this.f114159a, v10);
            }
            if (!this.f114159a.Z0()) {
                throw new ChronoException(g0.a(this.f114159a, new StringBuilder("Missing rule for: ")));
            }
            if (Number.class.isAssignableFrom(this.f114159a.getType())) {
                long jN = n(this.f114159a.Y0());
                long jN2 = n(this.f114159a.y0());
                long jN3 = n(v10);
                return jN <= jN3 && jN2 >= jN3;
            }
            if (this.f114159a.equals(m0.f114111r) && m0.f114110q.equals(v10)) {
                return false;
            }
            return n0Var.f114155b.F(this.f114159a, v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        public n0 o(n0 n0Var, V v10, boolean z10) {
            if (v10 == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            if (v10.equals(p(n0Var))) {
                return n0Var;
            }
            if (z10) {
                return n0Var.S(net.time4j.base.c.m(n(v10), n(p(n0Var))), (z) n0.f114152g.g0(this.f114159a));
            }
            if (this.f114159a.s0()) {
                return n0.E0((l0) n0Var.f114154a.J(this.f114159a, v10), n0Var.f114155b);
            }
            if (!this.f114159a.Z0()) {
                throw new ChronoException(g0.a(this.f114159a, new StringBuilder("Missing rule for: ")));
            }
            if (Number.class.isAssignableFrom(this.f114159a.getType())) {
                long jN = n(this.f114159a.Y0());
                long jN2 = n(this.f114159a.y0());
                long jN3 = n(v10);
                if (jN > jN3 || jN2 < jN3) {
                    throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Out of range: ", v10));
                }
            } else if (this.f114159a.equals(m0.f114111r) && v10.equals(m0.f114110q)) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Out of range: ", v10));
            }
            return n0.E0(n0Var.f114154a, (m0) n0Var.f114155b.J(this.f114159a, v10));
        }

        private d(net.time4j.engine.q<V> qVar) {
            this.f114159a = qVar;
        }
    }

    /* JADX INFO: compiled from: PlainTimestamp.java */
    private static class e implements net.time4j.engine.u<n0> {
        private e() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n0 k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.l lVarE0;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                lVarE0 = net.time4j.tz.l.c0((net.time4j.tz.k) dVar.a(cVar));
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                lVarE0 = net.time4j.tz.l.e0();
            }
            net.time4j.base.f fVarA = eVar.a();
            return n0.h0(fVarA, lVarE0.I(fVarA));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public n0 d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            m0 m0Var;
            net.time4j.tz.k kVar;
            if (rVar instanceof net.time4j.base.f) {
                net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
                if (dVar.c(cVar)) {
                    kVar = (net.time4j.tz.k) dVar.a(cVar);
                } else {
                    if (!z10) {
                        throw new IllegalArgumentException("Missing timezone attribute for type conversion.");
                    }
                    kVar = net.time4j.tz.p.f114398k;
                }
                return d0.B0((net.time4j.base.f) net.time4j.base.f.class.cast(rVar)).o1(kVar);
            }
            boolean z12 = z11 && rVar.s(m0.B) == 60;
            if (z12) {
                rVar.H(m0.B, 59);
            }
            net.time4j.engine.q<?> qVar = l0.f114065o;
            l0 l0Var = rVar.o(qVar) ? (l0) rVar.v(qVar) : (l0) l0.Y0().d(rVar, dVar, z10, false);
            if (l0Var == null) {
                return null;
            }
            net.time4j.engine.q<?> qVar2 = m0.f114111r;
            if (rVar.o(qVar2)) {
                m0Var = (m0) rVar.v(qVar2);
            } else {
                m0Var = (m0) m0.B0().d(rVar, dVar, z10, false);
                if (m0Var == null && z10) {
                    m0Var = m0.f114107p;
                }
            }
            if (m0Var == null) {
                return null;
            }
            net.time4j.engine.q<?> qVar3 = a0.f112547g;
            if (rVar.o(qVar3)) {
                l0Var = (l0) l0Var.S(((Long) rVar.v(qVar3)).longValue(), h.DAYS);
            }
            if (z12) {
                net.time4j.engine.c0 c0Var = net.time4j.engine.c0.LEAP_SECOND;
                Boolean bool = Boolean.TRUE;
                if (rVar.F(c0Var, bool)) {
                    rVar.J(c0Var, bool);
                }
            }
            return n0.E0(l0Var, m0Var);
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(n0 n0Var, net.time4j.engine.d dVar) {
            return n0Var;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return l0.Y0().g();
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            net.time4j.format.e eVarB = net.time4j.format.e.b(zVar.a());
            return net.time4j.format.b.x(eVarB, eVarB, locale);
        }

        e(a aVar) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        n0 n0Var = new n0(l0.f114055e, m0.f114107p);
        f114149d = n0Var;
        l0 l0Var = l0.f114056f;
        net.time4j.engine.q<m0> qVar = m0.f114111r;
        n0 n0Var2 = new n0(l0Var, qVar.y0());
        f114150e = n0Var2;
        HashMap map = new HashMap();
        net.time4j.engine.q<l0> qVar2 = l0.f114065o;
        map.put(qVar2, qVar);
        net.time4j.c<Integer, l0> cVar = l0.f114067q;
        q0<Integer, l0> q0Var = l0.f114071u;
        map.put(cVar, q0Var);
        net.time4j.c<Integer, l0> cVar2 = l0.f114068r;
        map.put(cVar2, i1.f113988q.p());
        f0<s0> f0Var = l0.f114069s;
        q0<Integer, l0> q0Var2 = l0.f114075y;
        map.put(f0Var, q0Var2);
        f0<e0> f0Var2 = l0.f114070t;
        q0<Integer, l0> q0Var3 = l0.f114072v;
        map.put(f0Var2, q0Var3);
        map.put(q0Var, q0Var3);
        map.put(q0Var3, qVar);
        f0<g1> f0Var3 = l0.f114073w;
        map.put(f0Var3, qVar);
        q0<Integer, l0> q0Var4 = l0.f114074x;
        map.put(q0Var4, qVar);
        map.put(q0Var2, qVar);
        j0 j0Var = l0.f114076z;
        map.put(j0Var, qVar);
        m1<c0> m1Var = m0.f114113t;
        q0<Integer, m0> q0Var5 = m0.f114116w;
        map.put(m1Var, q0Var5);
        net.time4j.c<Integer, m0> cVar3 = m0.f114114u;
        q0<Integer, m0> q0Var6 = m0.f114119z;
        map.put(cVar3, q0Var6);
        net.time4j.c<Integer, m0> cVar4 = m0.f114115v;
        map.put(cVar4, q0Var6);
        map.put(q0Var5, q0Var6);
        q0<Integer, m0> q0Var7 = m0.f114117x;
        map.put(q0Var7, q0Var6);
        q0<Integer, m0> q0Var8 = m0.f114118y;
        map.put(q0Var8, q0Var6);
        q0<Integer, m0> q0Var9 = m0.B;
        map.put(q0Var6, q0Var9);
        q0<Integer, m0> q0Var10 = m0.A;
        map.put(q0Var10, q0Var9);
        q0<Integer, m0> q0Var11 = m0.F;
        map.put(q0Var9, q0Var11);
        q0<Integer, m0> q0Var12 = m0.C;
        map.put(q0Var12, q0Var11);
        f114151f = Collections.unmodifiableMap(map);
        j0.c cVarN = j0.c.n(z.class, n0.class, new e(), n0Var, n0Var2);
        d dVarM = d.m(qVar2);
        h hVar = h.DAYS;
        cVarN.g(qVar2, dVarM, hVar);
        d dVarM2 = d.m(cVar);
        h hVar2 = h.YEARS;
        cVarN.g(cVar, dVarM2, hVar2);
        cVarN.g(cVar2, d.m(cVar2), f1.f113519a);
        cVarN.g(f0Var, d.m(f0Var), h.QUARTERS);
        d dVarM3 = d.m(f0Var2);
        h hVar3 = h.MONTHS;
        cVarN.g(f0Var2, dVarM3, hVar3);
        cVarN.g(q0Var, d.m(q0Var), hVar3);
        cVarN.g(q0Var3, d.m(q0Var3), hVar);
        cVarN.g(f0Var3, d.m(f0Var3), hVar);
        cVarN.g(q0Var4, d.m(q0Var4), hVar);
        cVarN.g(q0Var2, d.m(q0Var2), hVar);
        cVarN.g(j0Var, d.m(j0Var), h.WEEKS);
        cVarN.f(qVar, d.m(qVar));
        cVarN.f(m1Var, d.m(m1Var));
        d dVarM4 = d.m(cVar3);
        j jVar = j.HOURS;
        cVarN.g(cVar3, dVarM4, jVar);
        cVarN.g(cVar4, d.m(cVar4), jVar);
        cVarN.g(q0Var5, d.m(q0Var5), jVar);
        cVarN.g(q0Var7, d.m(q0Var7), jVar);
        cVarN.g(q0Var8, d.m(q0Var8), jVar);
        d dVarM5 = d.m(q0Var6);
        j jVar2 = j.MINUTES;
        cVarN.g(q0Var6, dVarM5, jVar2);
        cVarN.g(q0Var10, d.m(q0Var10), jVar2);
        d dVarM6 = d.m(q0Var9);
        j jVar3 = j.SECONDS;
        cVarN.g(q0Var9, dVarM6, jVar3);
        cVarN.g(q0Var12, d.m(q0Var12), jVar3);
        q0<Integer, m0> q0Var13 = m0.D;
        d dVarM7 = d.m(q0Var13);
        j jVar4 = j.MILLIS;
        cVarN.g(q0Var13, dVarM7, jVar4);
        q0<Integer, m0> q0Var14 = m0.E;
        d dVarM8 = d.m(q0Var14);
        j jVar5 = j.MICROS;
        cVarN.g(q0Var14, dVarM8, jVar5);
        d dVarM9 = d.m(q0Var11);
        j jVar6 = j.NANOS;
        cVarN.g(q0Var11, dVarM9, jVar6);
        q0<Integer, m0> q0Var15 = m0.G;
        cVarN.g(q0Var15, d.m(q0Var15), jVar4);
        q0<Long, m0> q0Var16 = m0.H;
        cVarN.g(q0Var16, d.m(q0Var16), jVar5);
        q0<Long, m0> q0Var17 = m0.I;
        cVarN.g(q0Var17, d.m(q0Var17), jVar6);
        m1<BigDecimal> m1Var2 = m0.L;
        cVarN.f(m1Var2, new c(m1Var2, null));
        m1<BigDecimal> m1Var3 = m0.M;
        cVarN.f(m1Var3, new c(m1Var3, 0 == true ? 1 : 0));
        m1<BigDecimal> m1Var4 = m0.Q;
        cVarN.f(m1Var4, new c(m1Var4, 0 == true ? 1 : 0));
        net.time4j.engine.q<j> qVar3 = m0.X;
        cVarN.f(qVar3, d.m(qVar3));
        H0(cVarN);
        I0(cVarN);
        J0(cVarN);
        f114152g = cVarN.c();
        f114153h = new p.g(new z[]{hVar2, hVar3, hVar, jVar, jVar2, jVar3, jVar6}, (p.a) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n0(l0 l0Var, m0 m0Var) {
        if (m0Var.b() == 24) {
            this.f114154a = (l0) l0Var.S(1L, h.DAYS);
            this.f114155b = m0.f114107p;
        } else {
            if (l0Var == null) {
                throw new NullPointerException("Missing date.");
            }
            this.f114154a = l0Var;
            this.f114155b = m0Var;
        }
    }

    public static n0 B0() {
        return k1.g().e();
    }

    public static n0 C0(int i10, int i11, int i12, int i13, int i14) {
        return D0(i10, i11, i12, i13, i14, 0);
    }

    public static n0 D0(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new n0(l0.x1(i10, i11, i12), m0.h1(i13, i14, i15));
    }

    public static n0 E0(l0 l0Var, m0 m0Var) {
        return new n0(l0Var, m0Var);
    }

    public static n0 F0(String str, net.time4j.format.t<n0> tVar) {
        try {
            return tVar.j(str);
        } catch (ParseException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    private static void H0(j0.c<z, n0> cVar) {
        EnumSet enumSetRange = EnumSet.range(h.MILLENNIA, h.MONTHS);
        EnumSet enumSetRange2 = EnumSet.range(h.WEEKS, h.DAYS);
        h[] hVarArrValues = h.values();
        int length = hVarArrValues.length;
        int i10 = 0;
        while (i10 < length) {
            h hVar = hVarArrValues[i10];
            j0.c<z, n0> cVar2 = cVar;
            cVar2.j(hVar, new b(hVar), hVar.getLength(), hVar.compareTo(h.WEEKS) < 0 ? enumSetRange : enumSetRange2);
            i10++;
            cVar = cVar2;
        }
    }

    private static void I0(j0.c<z, n0> cVar) {
        for (j jVar : j.values()) {
            cVar.j(jVar, new b(jVar), jVar.getLength(), EnumSet.allOf(j.class));
        }
    }

    private static void J0(j0.c<z, n0> cVar) {
        Iterator<net.time4j.engine.s> it = l0.Y0().K().iterator();
        while (it.hasNext()) {
            cVar.h(it.next());
        }
        Iterator<net.time4j.engine.s> it2 = m0.B0().K().iterator();
        while (it2.hasNext()) {
            cVar.h(it2.next());
        }
    }

    public static <S> net.time4j.engine.x<S> d0(net.time4j.engine.y<S, n0> yVar) {
        return new net.time4j.engine.g(yVar, f114152g);
    }

    public static net.time4j.engine.j0<z, n0> f0() {
        return f114152g;
    }

    static n0 h0(net.time4j.base.f fVar, net.time4j.tz.p pVar) {
        long j10 = fVar.j() + ((long) pVar.m());
        int iL = pVar.l() + fVar.a();
        if (iL < 0) {
            iL += 1000000000;
            j10--;
        } else if (iL >= 1000000000) {
            iL -= 1000000000;
            j10++;
        }
        l0 l0VarC1 = l0.C1(net.time4j.base.c.b(j10, 86400), net.time4j.engine.b0.UNIX);
        int iD = net.time4j.base.c.d(j10, 86400);
        int i10 = iD % 60;
        int i11 = iD / 60;
        return new n0(l0VarC1, m0.i1(i11 / 60, i11 % 60, i10, iL));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 8);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    @Override // net.time4j.engine.f0
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public p<z> g(net.time4j.engine.n0<? extends z> n0Var) {
        return (p) V(T(n0Var), f114153h);
    }

    public String G0(net.time4j.format.t<n0> tVar) {
        return tVar.b(this);
    }

    public l0 K0() {
        return this.f114154a;
    }

    public m0 L0() {
        return this.f114155b;
    }

    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    protected net.time4j.engine.j0<z, n0> z() {
        return f114152g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0 O0(q<?> qVar) {
        return (n0) K(qVar.h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0 P0(l0 l0Var) {
        return (n0) J(l0.f114065o, l0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0 Q0(m0 m0Var) {
        return (n0) J(m0.f114111r, m0Var);
    }

    @Override // net.time4j.base.g
    public int a() {
        return this.f114155b.a();
    }

    @Override // net.time4j.base.g
    public int b() {
        return this.f114155b.b();
    }

    public d0 b0(net.time4j.tz.p pVar) {
        long jI = net.time4j.base.c.i(this.f114154a.k1() + 730, 86400L) + ((long) (this.f114155b.b() * 3600)) + ((long) (this.f114155b.c() * 60)) + ((long) this.f114155b.q());
        int iA = this.f114155b.a();
        long jM = jI - ((long) pVar.m());
        int iL = iA - pVar.l();
        if (iL < 0) {
            iL += 1000000000;
            jM--;
        } else if (iL >= 1000000000) {
            iL -= 1000000000;
            jM++;
        }
        return d0.a1(jM, iL, net.time4j.scale.f.POSIX);
    }

    @Override // net.time4j.base.g
    public int c() {
        return this.f114155b.c();
    }

    public d0 c0() {
        return b0(net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (this.f114154a.equals(n0Var.f114154a) && this.f114155b.equals(n0Var.f114155b)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public int compareTo(n0 n0Var) {
        if (this.f114154a.n(n0Var.f114154a)) {
            return 1;
        }
        if (this.f114154a.h(n0Var.f114154a)) {
            return -1;
        }
        return this.f114155b.compareTo(n0Var.f114155b);
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        return (this.f114155b.hashCode() * 37) + (this.f114154a.hashCode() * 13);
    }

    public l0 i0() {
        return this.f114154a;
    }

    protected n0 j0() {
        return this;
    }

    public m0 k0() {
        return this.f114155b;
    }

    @Override // net.time4j.base.a
    public int l() {
        return this.f114154a.l();
    }

    @Override // net.time4j.base.g
    public int q() {
        return this.f114155b.q();
    }

    public d0 q0(net.time4j.tz.l lVar) {
        if (lVar.U()) {
            return b0(lVar.H(this.f114154a, this.f114155b));
        }
        net.time4j.tz.o oVarO = lVar.O();
        long jB = oVarO.b(this.f114154a, this.f114155b, lVar);
        d0 d0VarA1 = d0.a1(jB, this.f114155b.a(), net.time4j.scale.f.POSIX);
        if (oVarO == net.time4j.tz.l.f114307e) {
            d0.x0(jB, this);
        }
        return d0VarA1;
    }

    public l1 r0() {
        return u0(net.time4j.tz.l.e0());
    }

    public d0 s0() {
        return q0(net.time4j.tz.l.e0());
    }

    public d0 t0(net.time4j.tz.k kVar) {
        return q0(net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        return this.f114154a.toString() + this.f114155b.toString();
    }

    @Override // net.time4j.base.a
    public int u() {
        return this.f114154a.u();
    }

    public l1 u0(net.time4j.tz.l lVar) {
        return l1.h(q0(lVar), lVar);
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public boolean n(n0 n0Var) {
        return compareTo(n0Var) > 0;
    }

    @Override // net.time4j.base.a
    public int w() {
        return this.f114154a.w();
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean h(n0 n0Var) {
        return compareTo(n0Var) < 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public boolean r(n0 n0Var) {
        return compareTo(n0Var) == 0;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f114152g;
    }

    public boolean z0(net.time4j.tz.k kVar) {
        if (kVar == null) {
            return false;
        }
        return !net.time4j.tz.l.c0(kVar).V(this.f114154a, this.f114155b);
    }

    /* JADX INFO: compiled from: PlainTimestamp.java */
    private static class b implements net.time4j.engine.o0<n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f114157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j f114158b;

        b(h hVar) {
            this.f114157a = hVar;
            this.f114158b = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public n0 b(n0 n0Var, long j10) {
            l0 l0Var;
            m0 m0Var;
            if (this.f114157a != null) {
                l0Var = (l0) n0Var.f114154a.S(j10, this.f114157a);
                m0Var = n0Var.f114155b;
            } else {
                m0 m0Var2 = n0Var.f114155b;
                j jVar = this.f114158b;
                m0Var2.getClass();
                m mVarE = m0.c.e(m0Var2, j10, jVar);
                l0 l0Var2 = (l0) n0Var.f114154a.S(mVarE.a(), h.DAYS);
                m0 m0VarB = mVarE.b();
                l0Var = l0Var2;
                m0Var = m0VarB;
            }
            return n0.E0(l0Var, m0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(n0 n0Var, n0 n0Var2) {
            long jF;
            h hVar = this.f114157a;
            if (hVar != null) {
                long jB = hVar.b(n0Var.f114154a, n0Var2.f114154a);
                if (jB == 0) {
                    return jB;
                }
                if (this.f114157a != h.DAYS && ((l0) n0Var.f114154a.S(jB, this.f114157a)).W(n0Var2.f114154a) != 0) {
                    return jB;
                }
                m0 m0Var = n0Var.f114155b;
                m0 m0Var2 = n0Var2.f114155b;
                return (jB <= 0 || !m0Var.n(m0Var2)) ? (jB >= 0 || !m0Var.h(m0Var2)) ? jB : jB + 1 : jB - 1;
            }
            if (n0Var.f114154a.n(n0Var2.f114154a)) {
                return -a(n0Var2, n0Var);
            }
            long jU = n0Var.f114154a.U(n0Var2.f114154a, h.DAYS);
            if (jU == 0) {
                return this.f114158b.a(n0Var.f114155b, n0Var2.f114155b);
            }
            if (this.f114158b.compareTo(j.SECONDS) <= 0) {
                long jI = net.time4j.base.c.i(jU, 86400L);
                m0 m0Var3 = n0Var2.f114155b;
                q0<Integer, m0> q0Var = m0.C;
                jF = net.time4j.base.c.f(jI, net.time4j.base.c.m(((Integer) m0Var3.v(q0Var)).longValue(), ((Integer) n0Var.f114155b.v(q0Var)).longValue()));
                if (n0Var.f114155b.a() > n0Var2.f114155b.a()) {
                    jF--;
                }
            } else {
                long jI2 = net.time4j.base.c.i(jU, 86400000000000L);
                m0 m0Var4 = n0Var2.f114155b;
                q0<Long, m0> q0Var2 = m0.I;
                jF = net.time4j.base.c.f(jI2, net.time4j.base.c.m(((Long) m0Var4.v(q0Var2)).longValue(), ((Long) n0Var.f114155b.v(q0Var2)).longValue()));
            }
            switch (a.f114156a[this.f114158b.ordinal()]) {
                case 1:
                    return jF / 3600;
                case 2:
                    return jF / 60;
                case 3:
                case 6:
                    return jF;
                case 4:
                    return jF / 1000000;
                case 5:
                    return jF / 1000;
                default:
                    throw new UnsupportedOperationException(this.f114158b.name());
            }
        }

        b(j jVar) {
            this.f114157a = null;
            this.f114158b = jVar;
        }
    }
}