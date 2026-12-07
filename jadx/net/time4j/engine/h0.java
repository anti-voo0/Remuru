package net.time4j.engine;

import net.time4j.engine.r;

/* JADX INFO: compiled from: StdOperator.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0<T extends r<T>> implements v<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f113465d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f113466e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f113467f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f113468g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113469h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113470i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f113471j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f113472k = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f113473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q<?> f113474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f113475c;

    private h0(int i10, q<?> qVar) {
        this(i10, qVar, null);
    }

    private static <U, T extends m0<U, T>> T a(m0<U, T> m0Var, q<?> qVar, boolean z10) {
        U uG0 = m0Var.z().g0(qVar);
        return z10 ? m0Var.S(1L, uG0) : m0Var.Q(1L, uG0);
    }

    public static <T extends r<T>> v<T> c(q<?> qVar) {
        return new h0(4, qVar, null);
    }

    public static <T extends r<T>> v<T> d(q<?> qVar) {
        return new h0(3, qVar, null);
    }

    private <V> T e(r<T> rVar, q<V> qVar) {
        T t10 = (T) rVar.A();
        while (true) {
            qVar = (q<V>) t10.z().P(qVar).r(t10);
            if (qVar == null) {
                return t10;
            }
            t10 = (T) q(t10, qVar);
        }
    }

    public static <T extends r<T>> v<T> f(q<?> qVar) {
        return new h0(6, qVar, null);
    }

    private <V> T g(r<T> rVar, q<V> qVar) {
        T t10 = (T) rVar.A();
        while (true) {
            qVar = (q<V>) t10.z().P(qVar).a(t10);
            if (qVar == null) {
                return t10;
            }
            t10 = (T) r(t10, qVar);
        }
    }

    public static <T extends r<T>> v<T> h(q<?> qVar) {
        return new h0(7, qVar, null);
    }

    private <V> T i(r<T> rVar, q<V> qVar) {
        return (T) rVar.J(qVar, rVar.p(qVar));
    }

    public static <T extends r<T>> v<T> j(q<?> qVar) {
        return new h0(2, qVar, null);
    }

    private <V> T k(r<T> rVar, q<V> qVar) {
        return (T) rVar.J(qVar, rVar.i(qVar));
    }

    public static <T extends r<T>> v<T> l(q<?> qVar) {
        return new h0(1, qVar, null);
    }

    private T m(T t10, boolean z10) {
        if (t10 instanceof m0) {
            return t10.z().D().cast(a((m0) m0.class.cast(t10), this.f113474b, z10));
        }
        throw new ChronoException("Base units not supported by: " + t10.z().D());
    }

    public static <T extends r<T>, V> v<T> n(V v10, q<V> qVar) {
        return new h0(0, qVar, v10);
    }

    public static <T extends r<T>, V> v<T> o(V v10, q<V> qVar) {
        return new h0(5, qVar, v10);
    }

    private <V> T p(r<T> rVar, q<V> qVar, Object obj, boolean z10) {
        r rVarA = rVar.A();
        return (T) rVarA.z().P(qVar).o(rVarA, qVar.getType().cast(obj), z10);
    }

    private <V> T q(T t10, q<V> qVar) {
        a0<T, V> a0VarP = t10.z().P(qVar);
        return a0VarP.o(t10, a0VarP.u(t10), qVar.x());
    }

    private <V> T r(T t10, q<V> qVar) {
        a0<T, V> a0VarP = t10.z().P(qVar);
        return a0VarP.o(t10, a0VarP.v(t10), qVar.x());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T apply(T t10) {
        switch (this.f113473a) {
            case 0:
                return (T) p(t10, this.f113474b, this.f113475c, false);
            case 1:
                return (T) k(t10, this.f113474b);
            case 2:
                return (T) i(t10, this.f113474b);
            case 3:
                return (T) g(t10, this.f113474b);
            case 4:
                return (T) e(t10, this.f113474b);
            case 5:
                return (T) p(t10, this.f113474b, this.f113475c, true);
            case 6:
                return (T) m(t10, false);
            case 7:
                return (T) m(t10, true);
            default:
                throw new UnsupportedOperationException("Unknown mode: " + this.f113473a);
        }
    }

    private h0(int i10, q<?> qVar, Object obj) {
        if (qVar == null) {
            throw new NullPointerException("Missing chronological element.");
        }
        this.f113473a = i10;
        this.f113474b = qVar;
        this.f113475c = obj;
    }
}