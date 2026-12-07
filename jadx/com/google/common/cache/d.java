package com.google.common.cache;

import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.base.s0;
import com.google.common.base.t0;
import com.google.common.base.w0;
import com.google.common.cache.a;
import com.google.common.cache.m;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: CacheBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b(emulated = true)
public final class d<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f82075q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f82076r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f82077s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f82078t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final s0<? extends a.b> f82079u = t0.e(new a());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final g f82080v = new g(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final s0<a.b> f82081w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final w0 f82082x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f82083y = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.a
    b0<? super K, ? super V> f82089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.a
    m.t f82090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @tb.a
    m.t f82091h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @tb.a
    com.google.common.base.m<Object> f82095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @tb.a
    com.google.common.base.m<Object> f82096m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @tb.a
    v<? super K, ? super V> f82097n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @tb.a
    w0 f82098o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f82084a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f82085b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f82086c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f82087d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f82088e = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f82092i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f82093j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f82094k = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    s0<? extends a.b> f82099p = f82079u;

    /* JADX INFO: compiled from: CacheBuilder.java */
    class a implements a.b {
        a() {
        }

        @Override // com.google.common.cache.a.b
        public void a(int count) {
        }

        @Override // com.google.common.cache.a.b
        public void b() {
        }

        @Override // com.google.common.cache.a.b
        public void c(long loadTime) {
        }

        @Override // com.google.common.cache.a.b
        public void d(int count) {
        }

        @Override // com.google.common.cache.a.b
        public void e(long loadTime) {
        }

        @Override // com.google.common.cache.a.b
        public g f() {
            return d.f82080v;
        }
    }

    /* JADX INFO: compiled from: CacheBuilder.java */
    class b implements s0<a.b> {
        b() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a.b get() {
            return new a.C0854a();
        }
    }

    /* JADX INFO: compiled from: CacheBuilder.java */
    class c extends w0 {
        c() {
        }

        @Override // com.google.common.base.w0
        public long a() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheBuilder.java */
    private static final class C0855d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Logger f82100a = Logger.getLogger(d.class.getName());

        private C0855d() {
        }
    }

    /* JADX INFO: compiled from: CacheBuilder.java */
    enum e implements v<Object, Object> {
        INSTANCE;

        private static /* synthetic */ e[] b() {
            return new e[]{INSTANCE};
        }

        @Override // com.google.common.cache.v
        public void a(z<Object, Object> notification) {
        }
    }

    /* JADX INFO: compiled from: CacheBuilder.java */
    enum f implements b0<Object, Object> {
        INSTANCE;

        private static /* synthetic */ f[] b() {
            return new f[]{INSTANCE};
        }

        @Override // com.google.common.cache.b0
        public int a(Object key, Object value) {
            return 1;
        }
    }

    private d() {
    }

    public static d<Object, Object> F() {
        return new d<>();
    }

    @com.google.common.annotations.c
    @k
    private static long O(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }

    private void c() {
        j0.h0(this.f82094k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void d() {
        if (this.f82089f == null) {
            j0.h0(this.f82088e == -1, "maximumWeight requires weigher");
        } else if (this.f82084a) {
            j0.h0(this.f82088e != -1, "weigher requires maximumWeight");
        } else if (this.f82088e == -1) {
            C0855d.f82100a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    @com.google.common.annotations.c
    public static d<Object, Object> j(com.google.common.cache.e spec) {
        d<Object, Object> dVarF = spec.f();
        dVarF.f82084a = false;
        return dVarF;
    }

    @com.google.common.annotations.c
    public static d<Object, Object> k(String spec) {
        d<Object, Object> dVarF = com.google.common.cache.e.e(spec).f();
        dVarF.f82084a = false;
        return dVarF;
    }

    boolean A() {
        return this.f82099p == f82081w;
    }

    @com.google.common.annotations.c
    @y5.a
    d<K, V> B(com.google.common.base.m<Object> equivalence) {
        com.google.common.base.m<Object> mVar = this.f82095l;
        j0.x0(mVar == null, "key equivalence was already set to %s", mVar);
        equivalence.getClass();
        this.f82095l = equivalence;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    d<K, V> C() {
        this.f82084a = false;
        return this;
    }

    @y5.a
    public d<K, V> D(long maximumSize) {
        long j10 = this.f82087d;
        j0.s0(j10 == -1, "maximum size was already set to %s", j10);
        long j11 = this.f82088e;
        j0.s0(j11 == -1, "maximum weight was already set to %s", j11);
        j0.h0(this.f82089f == null, "maximum size can not be combined with weigher");
        j0.e(maximumSize >= 0, "maximum size must not be negative");
        this.f82087d = maximumSize;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public d<K, V> E(long maximumWeight) {
        long j10 = this.f82088e;
        j0.s0(j10 == -1, "maximum weight was already set to %s", j10);
        long j11 = this.f82087d;
        j0.s0(j11 == -1, "maximum size was already set to %s", j11);
        j0.e(maximumWeight >= 0, "maximum weight must not be negative");
        this.f82088e = maximumWeight;
        return this;
    }

    @y5.a
    public d<K, V> G() {
        this.f82099p = f82081w;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public d<K, V> H(long duration, TimeUnit unit) {
        unit.getClass();
        long j10 = this.f82094k;
        j0.s0(j10 == -1, "refresh was already set to %s ns", j10);
        j0.t(duration > 0, "duration must be positive: %s %s", duration, unit);
        this.f82094k = unit.toNanos(duration);
        return this;
    }

    @com.google.common.annotations.c
    @k
    @y5.a
    public d<K, V> I(Duration duration) {
        H(O(duration), TimeUnit.NANOSECONDS);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> d<K1, V1> J(v<? super K1, ? super V1> listener) {
        j0.g0(this.f82097n == null);
        listener.getClass();
        this.f82097n = listener;
        return this;
    }

    @y5.a
    d<K, V> K(m.t strength) {
        m.t tVar = this.f82090g;
        j0.x0(tVar == null, "Key strength was already set to %s", tVar);
        strength.getClass();
        this.f82090g = strength;
        return this;
    }

    @y5.a
    d<K, V> L(m.t strength) {
        m.t tVar = this.f82091h;
        j0.x0(tVar == null, "Value strength was already set to %s", tVar);
        strength.getClass();
        this.f82091h = strength;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public d<K, V> M() {
        L(m.t.SOFT);
        return this;
    }

    @y5.a
    public d<K, V> N(w0 ticker) {
        j0.g0(this.f82098o == null);
        ticker.getClass();
        this.f82098o = ticker;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    d<K, V> P(com.google.common.base.m<Object> equivalence) {
        com.google.common.base.m<Object> mVar = this.f82096m;
        j0.x0(mVar == null, "value equivalence was already set to %s", mVar);
        equivalence.getClass();
        this.f82096m = equivalence;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public d<K, V> Q() {
        K(m.t.WEAK);
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public d<K, V> R() {
        L(m.t.WEAK);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    @y5.a
    public <K1 extends K, V1 extends V> d<K1, V1> S(b0<? super K1, ? super V1> weigher) {
        j0.g0(this.f82089f == null);
        if (this.f82084a) {
            long j10 = this.f82087d;
            j0.s0(j10 == -1, "weigher can not be combined with maximum size (%s provided)", j10);
        }
        weigher.getClass();
        this.f82089f = weigher;
        return this;
    }

    public <K1 extends K, V1 extends V> com.google.common.cache.c<K1, V1> a() {
        d();
        c();
        return new m.o(this);
    }

    public <K1 extends K, V1 extends V> l<K1, V1> b(CacheLoader<? super K1, V1> loader) {
        d();
        return new m.n(this, loader);
    }

    @y5.a
    public d<K, V> e(int concurrencyLevel) {
        int i10 = this.f82086c;
        j0.n0(i10 == -1, "concurrency level was already set to %s", i10);
        j0.d(concurrencyLevel > 0);
        this.f82086c = concurrencyLevel;
        return this;
    }

    @y5.a
    public d<K, V> f(long duration, TimeUnit unit) {
        long j10 = this.f82093j;
        j0.s0(j10 == -1, "expireAfterAccess was already set to %s ns", j10);
        j0.t(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.f82093j = unit.toNanos(duration);
        return this;
    }

    @com.google.common.annotations.c
    @k
    @y5.a
    public d<K, V> g(Duration duration) {
        f(O(duration), TimeUnit.NANOSECONDS);
        return this;
    }

    @y5.a
    public d<K, V> h(long duration, TimeUnit unit) {
        long j10 = this.f82092i;
        j0.s0(j10 == -1, "expireAfterWrite was already set to %s ns", j10);
        j0.t(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.f82092i = unit.toNanos(duration);
        return this;
    }

    @com.google.common.annotations.c
    @k
    @y5.a
    public d<K, V> i(Duration duration) {
        h(O(duration), TimeUnit.NANOSECONDS);
        return this;
    }

    int l() {
        int i10 = this.f82086c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    long m() {
        long j10 = this.f82093j;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    long n() {
        long j10 = this.f82092i;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    int o() {
        int i10 = this.f82085b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    com.google.common.base.m<Object> p() {
        return (com.google.common.base.m) com.google.common.base.b0.a(this.f82095l, q().b());
    }

    m.t q() {
        return (m.t) com.google.common.base.b0.a(this.f82090g, m.t.STRONG);
    }

    long r() {
        if (this.f82092i == 0 || this.f82093j == 0) {
            return 0L;
        }
        return this.f82089f == null ? this.f82087d : this.f82088e;
    }

    long s() {
        long j10 = this.f82094k;
        if (j10 == -1) {
            return 0L;
        }
        return j10;
    }

    <K1 extends K, V1 extends V> v<K1, V1> t() {
        return (v) com.google.common.base.b0.a(this.f82097n, e.INSTANCE);
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        int i10 = this.f82085b;
        if (i10 != -1) {
            bVarC.d("initialCapacity", i10);
        }
        int i11 = this.f82086c;
        if (i11 != -1) {
            bVarC.d("concurrencyLevel", i11);
        }
        long j10 = this.f82087d;
        if (j10 != -1) {
            bVarC.e("maximumSize", j10);
        }
        long j11 = this.f82088e;
        if (j11 != -1) {
            bVarC.e("maximumWeight", j11);
        }
        if (this.f82092i != -1) {
            bVarC.f("expireAfterWrite", android.support.v4.media.session.b.a(new StringBuilder(), this.f82092i, "ns"));
        }
        if (this.f82093j != -1) {
            bVarC.f("expireAfterAccess", android.support.v4.media.session.b.a(new StringBuilder(), this.f82093j, "ns"));
        }
        m.t tVar = this.f82090g;
        if (tVar != null) {
            bVarC.f("keyStrength", com.google.common.base.c.g(tVar.toString()));
        }
        m.t tVar2 = this.f82091h;
        if (tVar2 != null) {
            bVarC.f("valueStrength", com.google.common.base.c.g(tVar2.toString()));
        }
        if (this.f82095l != null) {
            bVarC.s("keyEquivalence");
        }
        if (this.f82096m != null) {
            bVarC.s("valueEquivalence");
        }
        if (this.f82097n != null) {
            bVarC.s("removalListener");
        }
        return bVarC.toString();
    }

    s0<? extends a.b> u() {
        return this.f82099p;
    }

    w0 v(boolean recordsTime) {
        w0 w0Var = this.f82098o;
        return w0Var != null ? w0Var : recordsTime ? w0.b() : f82082x;
    }

    com.google.common.base.m<Object> w() {
        return (com.google.common.base.m) com.google.common.base.b0.a(this.f82096m, x().b());
    }

    m.t x() {
        return (m.t) com.google.common.base.b0.a(this.f82091h, m.t.STRONG);
    }

    <K1 extends K, V1 extends V> b0<K1, V1> y() {
        return (b0) com.google.common.base.b0.a(this.f82089f, f.INSTANCE);
    }

    @y5.a
    public d<K, V> z(int initialCapacity) {
        int i10 = this.f82085b;
        j0.n0(i10 == -1, "initial capacity was already set to %s", i10);
        j0.d(initialCapacity >= 0);
        this.f82085b = initialCapacity;
        return this;
    }
}