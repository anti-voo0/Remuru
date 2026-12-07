package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public abstract class m<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    static final class b extends m<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f81933a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81934b = 1;

        b() {
        }

        private Object k() {
            return f81933a;
        }

        @Override // com.google.common.base.m
        protected boolean a(Object a10, Object b10) {
            return a10.equals(b10);
        }

        @Override // com.google.common.base.m
        protected int b(Object o10) {
            return o10.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    private static final class c<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f81935c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<T> f81936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        private final T f81937b;

        c(m<T> equivalence, @tb.a T target) {
            equivalence.getClass();
            this.f81936a = equivalence;
            this.f81937b = target;
        }

        @Override // com.google.common.base.k0
        public boolean apply(@tb.a T input) {
            return this.f81936a.d(input, this.f81937b);
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f81936a.equals(cVar.f81936a) && d0.a(this.f81937b, cVar.f81937b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f81936a, this.f81937b});
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f81936a);
            sb2.append(".equivalentTo(");
            return androidx.camera.core.impl.d.a(sb2, this.f81937b, ")");
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    static final class d extends m<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f81938a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81939b = 1;

        d() {
        }

        private Object k() {
            return f81938a;
        }

        @Override // com.google.common.base.m
        protected boolean a(Object a10, Object b10) {
            return false;
        }

        @Override // com.google.common.base.m
        protected int b(Object o10) {
            return System.identityHashCode(o10);
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    public static final class e<T> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f81940c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<? super T> f81941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @g0
        private final T f81942b;

        @g0
        public T a() {
            return this.f81942b;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f81941a.equals(eVar.f81941a)) {
                return this.f81941a.d(this.f81942b, eVar.f81942b);
            }
            return false;
        }

        public int hashCode() {
            return this.f81941a.f(this.f81942b);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f81941a);
            sb2.append(".wrap(");
            return androidx.camera.core.impl.d.a(sb2, this.f81942b, ")");
        }

        private e(m<? super T> equivalence, @g0 T reference) {
            equivalence.getClass();
            this.f81941a = equivalence;
            this.f81942b = reference;
        }
    }

    protected m() {
    }

    public static m<Object> c() {
        return b.f81933a;
    }

    public static m<Object> g() {
        return d.f81938a;
    }

    @y5.g
    protected abstract boolean a(T a10, T b10);

    @y5.g
    protected abstract int b(T t10);

    public final boolean d(@tb.a T a10, @tb.a T b10) {
        if (a10 == b10) {
            return true;
        }
        if (a10 == null || b10 == null) {
            return false;
        }
        return a(a10, b10);
    }

    public final k0<T> e(@tb.a T target) {
        return new c(this, target);
    }

    public final int f(@tb.a T t10) {
        if (t10 == null) {
            return 0;
        }
        return b(t10);
    }

    public final <F> m<F> h(t<? super F, ? extends T> function) {
        return new u(function, this);
    }

    @com.google.common.annotations.b(serializable = true)
    public final <S extends T> m<Iterable<S>> i() {
        return new f0(this);
    }

    public final <S extends T> e<S> j(@g0 S reference) {
        return new e<>(reference);
    }
}