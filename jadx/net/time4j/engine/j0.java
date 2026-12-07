package net.time4j.engine;

import androidx.camera.camera2.internal.q2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.time4j.engine.b0;
import net.time4j.engine.m0;
import net.time4j.engine.x;

/* JADX INFO: compiled from: TimeAxis.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<U, T extends m0<U, T>> extends x<T> implements k0<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class<U> f113478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<U, o0<T>> f113479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<U, Double> f113480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<U, Set<U>> f113481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<q<?>, U> f113482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final T f113483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final T f113484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l<T> f113485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q<T> f113486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k0<T> f113487q;

    /* JADX INFO: compiled from: TimeAxis.java */
    class a implements Comparator<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f113488a;

        a(Map map) {
            this.f113488a = map;
        }

        @Override // java.util.Comparator
        public int compare(U u10, U u11) {
            return Double.compare(j0.l0(this.f113488a, u10), j0.l0(this.f113488a, u11));
        }
    }

    /* JADX INFO: compiled from: TimeAxis.java */
    class b implements Comparator<U> {
        b() {
        }

        @Override // java.util.Comparator
        public int compare(U u10, U u11) {
            return Double.compare(j0.this.k0(u11), j0.this.k0(u10));
        }
    }

    /* JADX INFO: compiled from: TimeAxis.java */
    public static final class c<U, T extends m0<U, T>> extends x.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Class<U> f113491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map<U, o0<T>> f113492g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map<U, Double> f113493h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Map<U, Set<U>> f113494i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Map<q<?>, U> f113495j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final T f113496k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final T f113497l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final l<T> f113498m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private k0<T> f113499n;

        private c(Class<U> cls, Class<T> cls2, u<T> uVar, T t10, T t11, l<T> lVar, k0<T> k0Var) {
            super(cls2, uVar);
            this.f113499n = null;
            if (cls == null) {
                throw new NullPointerException("Missing unit type.");
            }
            if (t10 == null) {
                throw new NullPointerException("Missing minimum of range.");
            }
            if (t11 == null) {
                throw new NullPointerException("Missing maximum of range.");
            }
            if (n.class.isAssignableFrom(cls2) && lVar == null) {
                throw new NullPointerException("Missing calendar system.");
            }
            this.f113491f = cls;
            this.f113492g = new HashMap();
            this.f113493h = new HashMap();
            this.f113494i = new HashMap();
            this.f113495j = new HashMap();
            this.f113496k = t10;
            this.f113497l = t11;
            this.f113498m = lVar;
            this.f113499n = k0Var;
        }

        private void l(U u10) {
            if (this.f113514b) {
                return;
            }
            Iterator<U> it = this.f113492g.keySet().iterator();
            while (it.hasNext()) {
                if (it.next().equals(u10)) {
                    throw new IllegalArgumentException("Unit duplicate found: " + u10.toString());
                }
            }
            if (u10 instanceof Enum) {
                String strName = ((Enum) Enum.class.cast(u10)).name();
                for (U u11 : this.f113492g.keySet()) {
                    if ((u11 instanceof Enum) && ((Enum) Enum.class.cast(u11)).name().equals(strName)) {
                        throw new IllegalArgumentException(q2.a("Unit duplicate found: ", strName));
                    }
                }
            }
        }

        public static <U, D extends n<U, D>> c<U, D> m(Class<U> cls, Class<D> cls2, u<D> uVar, l<D> lVar) {
            c<U, D> cVar = new c<>(cls, cls2, uVar, lVar.f(lVar.g()), lVar.f(lVar.e()), lVar, null);
            for (b0 b0Var : b0.values()) {
                b0Var.getClass();
                super.a(b0Var, new b0.a(b0Var, lVar));
            }
            return cVar;
        }

        public static <U, T extends m0<U, T>> c<U, T> n(Class<U> cls, Class<T> cls2, u<T> uVar, T t10, T t11) {
            return new c<>(cls, cls2, uVar, t10, t11, null, null);
        }

        @Override // net.time4j.engine.x.a
        public x.a a(q qVar, a0 a0Var) {
            super.a(qVar, a0Var);
            return this;
        }

        @Override // net.time4j.engine.x.a
        public x.a b(s sVar) {
            super.b(sVar);
            return this;
        }

        public <V> c<U, T> f(q<V> qVar, a0<T, V> a0Var) {
            super.a(qVar, a0Var);
            return this;
        }

        public <V> c<U, T> g(q<V> qVar, a0<T, V> a0Var, U u10) {
            if (u10 == null) {
                throw new NullPointerException("Missing base unit.");
            }
            super.a(qVar, a0Var);
            this.f113495j.put(qVar, u10);
            return this;
        }

        public c<U, T> h(s sVar) {
            super.b(sVar);
            return this;
        }

        public c<U, T> i(U u10, o0<T> o0Var, double d10) {
            j(u10, o0Var, d10, Collections.EMPTY_SET);
            return this;
        }

        public c<U, T> j(U u10, o0<T> o0Var, double d10, Set<? extends U> set) {
            if (u10 == null) {
                throw new NullPointerException("Missing time unit.");
            }
            if (o0Var == null) {
                throw new NullPointerException("Missing unit rule.");
            }
            l(u10);
            Iterator<? extends U> it = set.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    throw new NullPointerException("Found convertible unit which is null.");
                }
            }
            if (Double.isNaN(d10)) {
                throw new IllegalArgumentException(androidx.compose.ui.graphics.colorspace.k0.a("Not a number: ", d10));
            }
            if (Double.isInfinite(d10)) {
                throw new IllegalArgumentException(androidx.compose.ui.graphics.colorspace.k0.a("Infinite: ", d10));
            }
            this.f113492g.put(u10, o0Var);
            this.f113493h.put(u10, Double.valueOf(d10));
            HashSet hashSet = new HashSet(set);
            hashSet.remove(u10);
            this.f113494i.put(u10, hashSet);
            return this;
        }

        @Override // net.time4j.engine.x.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public j0<U, T> c() {
            if (this.f113492g.isEmpty()) {
                throw new IllegalStateException("No time unit was registered.");
            }
            j0<U, T> j0Var = new j0<>(this.f113513a, this.f113491f, this.f113515c, this.f113516d, this.f113492g, this.f113493h, this.f113494i, this.f113517e, this.f113495j, this.f113496k, this.f113497l, this.f113498m, this.f113499n, null);
            x.a0(j0Var);
            return j0Var;
        }

        public c<U, T> o(k0<T> k0Var) {
            if (k0Var == null) {
                throw new NullPointerException("Missing time line.");
            }
            this.f113499n = k0Var;
            return this;
        }
    }

    /* JADX INFO: compiled from: TimeAxis.java */
    private static class d<U, T extends m0<U, T>> implements k0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final U f113500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f113501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final T f113502c;

        d(U u10, T t10, T t11) {
            this.f113500a = u10;
            this.f113501b = t10;
            this.f113502c = t11;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(T t10, T t11) {
            return t10.compareTo(t11);
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public T r0(T t10) {
            if (t10.compareTo(this.f113501b) <= 0) {
                return null;
            }
            return (T) t10.Q(1L, this.f113500a);
        }

        @Override // net.time4j.engine.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T A0(T t10) {
            if (t10.compareTo(this.f113502c) >= 0) {
                return null;
            }
            return (T) t10.S(1L, this.f113500a);
        }

        @Override // net.time4j.engine.k0
        public boolean o() {
            return this.f113502c instanceof h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TimeAxis.java */
    static class e<T extends m0<?, T>> extends net.time4j.engine.e<T> implements a0<T, T> {
        private static final long serialVersionUID = 4777240530511579802L;
        private final T max;
        private final T min;
        private final Class<T> type;

        /* synthetic */ e(Class cls, m0 m0Var, m0 m0Var2, a aVar) {
            this(cls, m0Var, m0Var2);
        }

        @Override // net.time4j.engine.e
        protected String D(x<?> xVar) {
            return null;
        }

        public q<?> L(T t10) {
            throw new UnsupportedOperationException();
        }

        public q<?> N(T t10) {
            throw new UnsupportedOperationException();
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public T y0() {
            return this.max;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public T Y0() {
            return this.min;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public T u(T t10) {
            return (T) y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public T v(T t10) {
            return (T) Y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public T p(T t10) {
            return t10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, T t11) {
            return t11 != null;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(Object obj) {
            N((m0) obj);
            throw null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public T o(T t10, T t11, boolean z10) {
            if (t11 != null) {
                return t11;
            }
            throw new IllegalArgumentException("Missing value.");
        }

        @Override // net.time4j.engine.q
        public Class<T> getType() {
            return this.type;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(Object obj) {
            L((m0) obj);
            throw null;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return false;
        }

        @Override // net.time4j.engine.e
        protected <X extends r<X>> a0<X, T> y(x<X> xVar) {
            if (xVar.D().equals(this.type)) {
                return this;
            }
            return null;
        }

        private e(Class<T> cls, T t10, T t11) {
            super(cls.getName().concat("-AXIS"));
            this.type = cls;
            this.min = t10;
            this.max = t11;
        }
    }

    /* synthetic */ j0(Class cls, Class cls2, u uVar, Map map, Map map2, Map map3, Map map4, List list, Map map5, m0 m0Var, m0 m0Var2, l lVar, k0 k0Var, a aVar) {
        this(cls, cls2, uVar, map, map2, map3, map4, list, map5, m0Var, m0Var2, lVar, k0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <U> double l0(Map<U, Double> map, U u10) {
        Double d10 = map.get(u10);
        if (d10 != null) {
            return d10.doubleValue();
        }
        if (u10 instanceof w) {
            return ((w) w.class.cast(u10)).getLength();
        }
        return Double.NaN;
    }

    @Override // net.time4j.engine.x
    public l<T> A(String str) {
        if (str.isEmpty()) {
            return y();
        }
        super.A(str);
        throw null;
    }

    public boolean M0(U u10) {
        return this.f113479i.containsKey(u10);
    }

    public boolean N0(U u10) {
        if (this.f113479i.containsKey(u10)) {
            return true;
        }
        return (u10 instanceof f) && ((f) f.class.cast(u10)).b(this) != null;
    }

    @Override // net.time4j.engine.x
    public boolean Q() {
        return this.f113485o != null;
    }

    @Override // net.time4j.engine.k0
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public T r0(T t10) {
        return this.f113487q.r0(t10);
    }

    @Override // net.time4j.engine.k0
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public T A0(T t10) {
        return this.f113487q.A0(t10);
    }

    public Comparator<? super U> a1() {
        return new b();
    }

    public int c0(T t10, T t11) {
        return t10.compareTo(t11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((m0) obj).compareTo((m0) obj2);
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public T d(r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
        return rVar.o(this.f113486p) ? (T) rVar.v(this.f113486p) : (T) super.d(rVar, dVar, z10, z11);
    }

    public q<T> e0() {
        return this.f113486p;
    }

    public U g0(q<?> qVar) {
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        U u10 = this.f113482l.get(qVar);
        if (u10 == null && (qVar instanceof net.time4j.engine.e)) {
            u10 = this.f113482l.get(((net.time4j.engine.e) qVar).C());
        }
        if (u10 != null) {
            return u10;
        }
        throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("Base unit not found for: ")));
    }

    public double k0(U u10) {
        return l0(this.f113480j, u10);
    }

    public T m0() {
        return this.f113484n;
    }

    public T n0() {
        return this.f113483m;
    }

    @Override // net.time4j.engine.k0
    public boolean o() {
        return this.f113485o != null;
    }

    public Set<U> o0() {
        return this.f113479i.keySet();
    }

    o0<T> p0(U u10) {
        o0<T> o0VarB;
        if (u10 == null) {
            throw new NullPointerException("Missing chronological unit.");
        }
        if (this.f113479i.containsKey(u10)) {
            return this.f113479i.get(u10);
        }
        if (!(u10 instanceof f) || (o0VarB = ((f) f.class.cast(u10)).b(this)) == null) {
            throw new RuleNotFoundException(this, u10);
        }
        return o0VarB;
    }

    public Class<U> t0() {
        return this.f113478h;
    }

    public boolean v0(q<?> qVar) {
        if (qVar == null) {
            return false;
        }
        boolean zContainsKey = this.f113482l.containsKey(qVar);
        if (zContainsKey || !(qVar instanceof net.time4j.engine.e)) {
            return zContainsKey;
        }
        q<?> qVarC = ((net.time4j.engine.e) qVar).C();
        return qVarC != null && this.f113482l.containsKey(qVarC);
    }

    public boolean w0(U u10, U u11) {
        Set<U> set = this.f113481k.get(u10);
        return set != null && set.contains(u11);
    }

    @Override // net.time4j.engine.x
    public l<T> y() {
        l<T> lVar = this.f113485o;
        if (lVar != null) {
            return lVar;
        }
        super.y();
        throw null;
    }

    private j0(Class<T> cls, Class<U> cls2, u<T> uVar, Map<q<?>, a0<T, ?>> map, Map<U, o0<T>> map2, Map<U, Double> map3, Map<U, Set<U>> map4, List<s> list, Map<q<?>, U> map5, T t10, T t11, l<T> lVar, k0<T> k0Var) {
        super(cls, uVar, map, list);
        this.f113478h = cls2;
        this.f113479i = Collections.unmodifiableMap(map2);
        this.f113480j = Collections.unmodifiableMap(map3);
        this.f113481k = Collections.unmodifiableMap(map4);
        this.f113482l = Collections.unmodifiableMap(map5);
        this.f113483m = t10;
        this.f113484n = t11;
        this.f113485o = lVar;
        this.f113486p = new e(cls, t10, t11, null);
        if (k0Var != null) {
            this.f113487q = k0Var;
            return;
        }
        ArrayList arrayList = new ArrayList(map2.keySet());
        Collections.sort(arrayList, new a(map3));
        this.f113487q = new d(arrayList.get(0), t10, t11);
    }
}