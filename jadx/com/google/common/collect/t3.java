package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Cut.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class t3<C extends Comparable> implements Comparable<t3<C>>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f83313b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C f83314a;

    /* JADX INFO: compiled from: Cut.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f83315a;

        static {
            int[] iArr = new int[x.values().length];
            f83315a = iArr;
            try {
                iArr[x.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83315a[x.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cut.java */
    static final class b extends t3<Comparable<?>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f83316c = new b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83317d = 0;

        private b() {
            super("");
        }

        private Object r() {
            return f83316c;
        }

        @Override // com.google.common.collect.t3, java.lang.Comparable
        public int compareTo(Object o10) {
            return ((t3) o10) == this ? 0 : 1;
        }

        @Override // com.google.common.collect.t3
        /* JADX INFO: renamed from: f */
        public int compareTo(t3<Comparable<?>> o10) {
            return o10 == this ? 0 : 1;
        }

        @Override // com.google.common.collect.t3
        void g(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.t3
        void h(StringBuilder sb2) {
            sb2.append("+∞)");
        }

        @Override // com.google.common.collect.t3
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.t3
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.t3
        Comparable<?> j(y3<Comparable<?>> domain) {
            return domain.e();
        }

        @Override // com.google.common.collect.t3
        boolean k(Comparable<?> value) {
            return false;
        }

        @Override // com.google.common.collect.t3
        Comparable<?> l(y3<Comparable<?>> domain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.t3
        x m() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.t3
        x n() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.t3
        t3<Comparable<?>> o(x boundType, y3<Comparable<?>> domain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.t3
        t3<Comparable<?>> p(x boundType, y3<Comparable<?>> domain) {
            throw new IllegalStateException();
        }

        public String toString() {
            return "+∞";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cut.java */
    static final class c<C extends Comparable> extends t3<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83318c = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C endpoint) {
            super(endpoint);
            endpoint.getClass();
        }

        @Override // com.google.common.collect.t3, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return compareTo((t3) that);
        }

        @Override // com.google.common.collect.t3
        t3<C> e(y3<C> domain) {
            Comparable comparableG = domain.g(this.f83314a);
            return comparableG != null ? new e(comparableG) : b.f83316c;
        }

        @Override // com.google.common.collect.t3
        void g(StringBuilder sb2) {
            sb2.append('(');
            sb2.append(this.f83314a);
        }

        @Override // com.google.common.collect.t3
        void h(StringBuilder sb2) {
            sb2.append(this.f83314a);
            sb2.append(']');
        }

        @Override // com.google.common.collect.t3
        public int hashCode() {
            return ~this.f83314a.hashCode();
        }

        @Override // com.google.common.collect.t3
        C j(y3<C> domain) {
            return this.f83314a;
        }

        @Override // com.google.common.collect.t3
        boolean k(C value) {
            return e9.h(this.f83314a, value) < 0;
        }

        @Override // com.google.common.collect.t3
        @tb.a
        C l(y3<C> y3Var) {
            return (C) y3Var.g(this.f83314a);
        }

        @Override // com.google.common.collect.t3
        x m() {
            return x.OPEN;
        }

        @Override // com.google.common.collect.t3
        x n() {
            return x.CLOSED;
        }

        @Override // com.google.common.collect.t3
        t3<C> o(x boundType, y3<C> domain) {
            int i10 = a.f83315a[boundType.ordinal()];
            if (i10 == 1) {
                Comparable comparableG = domain.g(this.f83314a);
                return comparableG == null ? d.f83319c : new e(comparableG);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.t3
        t3<C> p(x boundType, y3<C> domain) {
            int i10 = a.f83315a[boundType.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable comparableG = domain.g(this.f83314a);
            return comparableG == null ? b.f83316c : new e(comparableG);
        }

        public String toString() {
            return "/" + this.f83314a + "\\";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cut.java */
    static final class d extends t3<Comparable<?>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f83319c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83320d = 0;

        private d() {
            super("");
        }

        private Object r() {
            return f83319c;
        }

        @Override // com.google.common.collect.t3, java.lang.Comparable
        public int compareTo(Object o10) {
            return ((t3) o10) == this ? 0 : -1;
        }

        @Override // com.google.common.collect.t3
        t3<Comparable<?>> e(y3<Comparable<?>> domain) {
            try {
                return new e(domain.f());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.t3
        /* JADX INFO: renamed from: f */
        public int compareTo(t3<Comparable<?>> o10) {
            return o10 == this ? 0 : -1;
        }

        @Override // com.google.common.collect.t3
        void g(StringBuilder sb2) {
            sb2.append("(-∞");
        }

        @Override // com.google.common.collect.t3
        void h(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.t3
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.t3
        Comparable<?> i() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.t3
        Comparable<?> j(y3<Comparable<?>> domain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.t3
        boolean k(Comparable<?> value) {
            return true;
        }

        @Override // com.google.common.collect.t3
        Comparable<?> l(y3<Comparable<?>> domain) {
            return domain.f();
        }

        @Override // com.google.common.collect.t3
        x m() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.t3
        x n() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.t3
        t3<Comparable<?>> o(x boundType, y3<Comparable<?>> domain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.t3
        t3<Comparable<?>> p(x boundType, y3<Comparable<?>> domain) {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "-∞";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cut.java */
    static final class e<C extends Comparable> extends t3<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83321c = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C endpoint) {
            super(endpoint);
            endpoint.getClass();
        }

        @Override // com.google.common.collect.t3, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return compareTo((t3) that);
        }

        @Override // com.google.common.collect.t3
        void g(StringBuilder sb2) {
            sb2.append('[');
            sb2.append(this.f83314a);
        }

        @Override // com.google.common.collect.t3
        void h(StringBuilder sb2) {
            sb2.append(this.f83314a);
            sb2.append(')');
        }

        @Override // com.google.common.collect.t3
        public int hashCode() {
            return this.f83314a.hashCode();
        }

        @Override // com.google.common.collect.t3
        @tb.a
        C j(y3<C> y3Var) {
            return (C) y3Var.i(this.f83314a);
        }

        @Override // com.google.common.collect.t3
        boolean k(C value) {
            return e9.h(this.f83314a, value) <= 0;
        }

        @Override // com.google.common.collect.t3
        C l(y3<C> domain) {
            return this.f83314a;
        }

        @Override // com.google.common.collect.t3
        x m() {
            return x.CLOSED;
        }

        @Override // com.google.common.collect.t3
        x n() {
            return x.OPEN;
        }

        @Override // com.google.common.collect.t3
        t3<C> o(x boundType, y3<C> domain) {
            int i10 = a.f83315a[boundType.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable comparableI = domain.i(this.f83314a);
            return comparableI == null ? d.f83319c : new c(comparableI);
        }

        @Override // com.google.common.collect.t3
        t3<C> p(x boundType, y3<C> domain) {
            int i10 = a.f83315a[boundType.ordinal()];
            if (i10 == 1) {
                Comparable comparableI = domain.i(this.f83314a);
                return comparableI == null ? b.f83316c : new c(comparableI);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "\\" + this.f83314a + "/";
        }
    }

    t3(C endpoint) {
        this.f83314a = endpoint;
    }

    static <C extends Comparable> t3<C> a() {
        return b.f83316c;
    }

    static <C extends Comparable> t3<C> b(C endpoint) {
        return new c(endpoint);
    }

    static <C extends Comparable> t3<C> c() {
        return d.f83319c;
    }

    static <C extends Comparable> t3<C> d(C endpoint) {
        return new e(endpoint);
    }

    t3<C> e(y3<C> domain) {
        return this;
    }

    public boolean equals(@tb.a Object obj) {
        if (obj instanceof t3) {
            try {
                if (compareTo((t3) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(t3<C> that) {
        if (that == d.f83319c) {
            return 1;
        }
        if (that == b.f83316c) {
            return -1;
        }
        int iH = e9.h(this.f83314a, that.f83314a);
        return iH != 0 ? iH : Boolean.compare(this instanceof c, that instanceof c);
    }

    abstract void g(StringBuilder sb2);

    abstract void h(StringBuilder sb2);

    public abstract int hashCode();

    C i() {
        return this.f83314a;
    }

    @tb.a
    abstract C j(y3<C> domain);

    abstract boolean k(C value);

    @tb.a
    abstract C l(y3<C> domain);

    abstract x m();

    abstract x n();

    abstract t3<C> o(x boundType, y3<C> domain);

    abstract t3<C> p(x boundType, y3<C> domain);
}