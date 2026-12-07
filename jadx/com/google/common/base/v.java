package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class v {

    /* JADX INFO: compiled from: Functions.java */
    private static class b<E> implements t<Object, E>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82013b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @g0
        private final E f82014a;

        public b(@g0 E value) {
            this.f82014a = value;
        }

        @Override // com.google.common.base.t
        @g0
        public E apply(@tb.a Object from) {
            return this.f82014a;
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof b) {
                return d0.a(this.f82014a, ((b) obj).f82014a);
            }
            return false;
        }

        public int hashCode() {
            E e10 = this.f82014a;
            if (e10 == null) {
                return 0;
            }
            return e10.hashCode();
        }

        public String toString() {
            return androidx.camera.core.impl.d.a(new StringBuilder("Functions.constant("), this.f82014a, ")");
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private static class c<K, V> implements t<K, V>, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82015c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, ? extends V> f82016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @g0
        final V f82017b;

        c(Map<K, ? extends V> map, @g0 V defaultValue) {
            map.getClass();
            this.f82016a = map;
            this.f82017b = defaultValue;
        }

        @Override // com.google.common.base.t
        @g0
        public V apply(@g0 K key) {
            V v10 = this.f82016a.get(key);
            return (v10 != null || this.f82016a.containsKey(key)) ? v10 : this.f82017b;
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof c) {
                c cVar = (c) o10;
                if (this.f82016a.equals(cVar.f82016a) && d0.a(this.f82017b, cVar.f82017b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f82016a, this.f82017b});
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Functions.forMap(");
            sb2.append(this.f82016a);
            sb2.append(", defaultValue=");
            return androidx.camera.core.impl.d.a(sb2, this.f82017b, ")");
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private static class d<A, B, C> implements t<A, C>, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82018c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t<B, C> f82019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t<A, ? extends B> f82020b;

        public d(t<B, C> g10, t<A, ? extends B> f10) {
            g10.getClass();
            this.f82019a = g10;
            f10.getClass();
            this.f82020b = f10;
        }

        @Override // com.google.common.base.t
        @g0
        public C apply(@g0 A a10) {
            return (C) this.f82019a.apply(this.f82020b.apply(a10));
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f82020b.equals(dVar.f82020b) && this.f82019a.equals(dVar.f82019a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f82020b.hashCode() ^ this.f82019a.hashCode();
        }

        public String toString() {
            return this.f82019a + "(" + this.f82020b + ")";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private static class e<K, V> implements t<K, V>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82021b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V> f82022a;

        e(Map<K, V> map) {
            map.getClass();
            this.f82022a = map;
        }

        @Override // com.google.common.base.t
        @g0
        public V apply(@g0 K key) {
            V v10 = this.f82022a.get(key);
            j0.u(v10 != null || this.f82022a.containsKey(key), "Key '%s' not present in map", key);
            return v10;
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof e) {
                return this.f82022a.equals(((e) o10).f82022a);
            }
            return false;
        }

        public int hashCode() {
            return this.f82022a.hashCode();
        }

        public String toString() {
            return "Functions.forMap(" + this.f82022a + ")";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private enum f implements t<Object, Object> {
        INSTANCE;

        private static /* synthetic */ f[] a() {
            return new f[]{INSTANCE};
        }

        @Override // com.google.common.base.t
        @tb.a
        public Object apply(@tb.a Object o10) {
            return o10;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private static class g<T> implements t<T, Boolean>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82023b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k0<T> f82024a;

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(@g0 T t10) {
            return Boolean.valueOf(this.f82024a.apply(t10));
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof g) {
                return this.f82024a.equals(((g) obj).f82024a);
            }
            return false;
        }

        public int hashCode() {
            return this.f82024a.hashCode();
        }

        public String toString() {
            return "Functions.forPredicate(" + this.f82024a + ")";
        }

        private g(k0<T> predicate) {
            predicate.getClass();
            this.f82024a = predicate;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private static class h<F, T> implements t<F, T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82025b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0<T> f82026a;

        @Override // com.google.common.base.t
        @g0
        public T apply(@g0 F f10) {
            return (T) this.f82026a.get();
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof h) {
                return this.f82026a.equals(((h) obj).f82026a);
            }
            return false;
        }

        public int hashCode() {
            return this.f82026a.hashCode();
        }

        public String toString() {
            return "Functions.forSupplier(" + this.f82026a + ")";
        }

        private h(s0<T> supplier) {
            supplier.getClass();
            this.f82026a = supplier;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    private enum i implements t<Object, String> {
        INSTANCE;

        private static /* synthetic */ i[] a() {
            return new i[]{INSTANCE};
        }

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String apply(Object o10) {
            o10.getClass();
            return o10.toString();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }
    }

    private v() {
    }

    public static <A, B, C> t<A, C> a(t<B, C> g10, t<A, ? extends B> f10) {
        return new d(g10, f10);
    }

    public static <E> t<Object, E> b(@g0 E value) {
        return new b(value);
    }

    public static <K, V> t<K, V> c(Map<K, V> map) {
        return new e(map);
    }

    public static <K, V> t<K, V> d(Map<K, ? extends V> map, @g0 V defaultValue) {
        return new c(map, defaultValue);
    }

    public static <T> t<T, Boolean> e(k0<T> predicate) {
        return new g(predicate);
    }

    public static <F, T> t<F, T> f(s0<T> supplier) {
        return new h(supplier);
    }

    public static <E> t<E, E> g() {
        return f.INSTANCE;
    }

    public static t<Object, String> h() {
        return i.INSTANCE;
    }
}