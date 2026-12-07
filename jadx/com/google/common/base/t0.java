package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
@k
public final class t0 {

    /* JADX INFO: compiled from: Suppliers.java */
    @com.google.common.annotations.e
    static class a<T> implements s0<T>, Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f81988f = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f81989a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s0<T> f81990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f81991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        volatile transient T f81992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile transient long f81993e;

        a(s0<T> delegate, long durationNanos) {
            this.f81990b = delegate;
            this.f81991c = durationNanos;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void c(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.f81989a = new Object();
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            long j10 = this.f81993e;
            long jNanoTime = System.nanoTime();
            if (j10 == 0 || jNanoTime - j10 >= 0) {
                synchronized (this.f81989a) {
                    try {
                        if (j10 == this.f81993e) {
                            T t10 = this.f81990b.get();
                            this.f81992d = t10;
                            long j11 = jNanoTime + this.f81991c;
                            if (j11 == 0) {
                                j11 = 1;
                            }
                            this.f81993e = j11;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f81992d;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Suppliers.memoizeWithExpiration(");
            sb2.append(this.f81990b);
            sb2.append(", ");
            return android.support.v4.media.session.b.a(sb2, this.f81991c, ", NANOS)");
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    @com.google.common.annotations.e
    static class b<T> implements s0<T>, Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f81994e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f81995a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s0<T> f81996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile transient boolean f81997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        transient T f81998d;

        b(s0<T> delegate) {
            delegate.getClass();
            this.f81996b = delegate;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void c(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.f81995a = new Object();
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            if (!this.f81997c) {
                synchronized (this.f81995a) {
                    try {
                        if (!this.f81997c) {
                            T t10 = this.f81996b.get();
                            this.f81998d = t10;
                            this.f81997c = true;
                            return t10;
                        }
                    } finally {
                    }
                }
            }
            return this.f81998d;
        }

        public String toString() {
            return androidx.camera.core.impl.d.a(new StringBuilder("Suppliers.memoize("), this.f81997c ? androidx.camera.core.impl.d.a(new StringBuilder("<supplier that returned "), this.f81998d, ">") : this.f81996b, ")");
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    @com.google.common.annotations.e
    static class c<T> implements s0<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final s0<Void> f81999d = new u0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f82000a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile s0<T> f82001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private T f82002c;

        c(s0<T> delegate) {
            delegate.getClass();
            this.f82001b = delegate;
        }

        public static /* synthetic */ Void c() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            s0<T> s0Var = this.f82001b;
            s0<T> s0Var2 = (s0<T>) f81999d;
            if (s0Var != s0Var2) {
                synchronized (this.f82000a) {
                    try {
                        if (this.f82001b != s0Var2) {
                            T t10 = this.f82001b.get();
                            this.f82002c = t10;
                            this.f82001b = s0Var2;
                            return t10;
                        }
                    } finally {
                    }
                }
            }
            return this.f82002c;
        }

        public String toString() {
            Object objA = this.f82001b;
            StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
            if (objA == f81999d) {
                objA = androidx.camera.core.impl.d.a(new StringBuilder("<supplier that returned "), this.f82002c, ">");
            }
            return androidx.camera.core.impl.d.a(sb2, objA, ")");
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    private static class d<F, T> implements s0<T>, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82003c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t<? super F, T> f82004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s0<F> f82005b;

        d(t<? super F, T> function, s0<F> supplier) {
            function.getClass();
            this.f82004a = function;
            supplier.getClass();
            this.f82005b = supplier;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f82004a.equals(dVar.f82004a) && this.f82005b.equals(dVar.f82005b)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            return this.f82004a.apply(this.f82005b.get());
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f82004a, this.f82005b});
        }

        public String toString() {
            return "Suppliers.compose(" + this.f82004a + ", " + this.f82005b + ")";
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    private interface e<T> extends t<s0<T>, T> {
    }

    /* JADX INFO: compiled from: Suppliers.java */
    private enum f implements e<Object> {
        INSTANCE;

        private static /* synthetic */ f[] a() {
            return new f[]{INSTANCE};
        }

        @Override // com.google.common.base.t
        @tb.a
        public Object apply(Object input) {
            return ((s0) input).get();
        }

        @tb.a
        public Object b(s0<Object> input) {
            return input.get();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    private static class g<T> implements s0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82006b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @g0
        final T f82007a;

        g(@g0 T instance) {
            this.f82007a = instance;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof g) {
                return d0.a(this.f82007a, ((g) obj).f82007a);
            }
            return false;
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            return this.f82007a;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f82007a});
        }

        public String toString() {
            return androidx.camera.core.impl.d.a(new StringBuilder("Suppliers.ofInstance("), this.f82007a, ")");
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    @com.google.common.annotations.d
    private static class h<T> implements s0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82008b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s0<T> f82009a;

        h(s0<T> delegate) {
            delegate.getClass();
            this.f82009a = delegate;
        }

        @Override // com.google.common.base.s0
        @g0
        public T get() {
            T t10;
            synchronized (this.f82009a) {
                t10 = this.f82009a.get();
            }
            return t10;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.f82009a + ")";
        }
    }

    private t0() {
    }

    public static <F, T> s0<T> a(t<? super F, T> function, s0<F> supplier) {
        return new d(function, supplier);
    }

    public static <T> s0<T> b(s0<T> delegate) {
        return ((delegate instanceof c) || (delegate instanceof b)) ? delegate : delegate instanceof Serializable ? new b(delegate) : new c(delegate);
    }

    public static <T> s0<T> c(s0<T> delegate, long duration, TimeUnit unit) {
        delegate.getClass();
        j0.t(duration > 0, "duration (%s %s) must be > 0", duration, unit);
        return new a(delegate, unit.toNanos(duration));
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    @w
    public static <T> s0<T> d(s0<T> delegate, Duration duration) {
        delegate.getClass();
        j0.u((duration.isNegative() || duration.isZero()) ? false : true, "duration (%s) must be > 0", duration);
        return new a(delegate, x.a(duration));
    }

    public static <T> s0<T> e(@g0 T instance) {
        return new g(instance);
    }

    public static <T> t<s0<T>, T> f() {
        return f.INSTANCE;
    }

    @com.google.common.annotations.d
    public static <T> s0<T> g(s0<T> delegate) {
        return new h(delegate);
    }
}