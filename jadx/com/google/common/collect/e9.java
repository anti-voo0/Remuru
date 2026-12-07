package com.google.common.collect;

import com.google.common.collect.t3;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: Range.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.j(containerOf = {"C"})
@com.google.common.annotations.b
public final class e9<C extends Comparable> extends f9 implements com.google.common.base.k0<C>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e9<Comparable> f82556c = new e9<>(t3.d.f83319c, t3.b.f83316c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f82557d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t3<C> f82558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t3<C> f82559b;

    /* JADX INFO: compiled from: Range.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82560a;

        static {
            int[] iArr = new int[x.values().length];
            f82560a = iArr;
            try {
                iArr[x.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82560a[x.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Range.java */
    private static class b extends z8<e9<?>> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final z8<?> f82561c = new b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f82562d = 0;

        private b() {
        }

        @Override // com.google.common.collect.z8, java.util.Comparator
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public int compare(e9<?> left, e9<?> right) {
            return n3.n().i(left.f82558a, right.f82558a).i(left.f82559b, right.f82559b).m();
        }
    }

    private e9(t3<C> lowerBound, t3<C> upperBound) {
        lowerBound.getClass();
        this.f82558a = lowerBound;
        upperBound.getClass();
        this.f82559b = upperBound;
        if (lowerBound.compareTo(upperBound) > 0 || lowerBound == t3.b.f83316c || upperBound == t3.d.f83319c) {
            throw new IllegalArgumentException("Invalid range: " + G(lowerBound, upperBound));
        }
    }

    public static <C extends Comparable<?>> e9<C> A(C lower, C upper) {
        return new e9<>(new t3.c(lower), new t3.c(upper));
    }

    public static <C extends Comparable<?>> e9<C> B(C lower, x lowerType, C upper, x upperType) {
        lowerType.getClass();
        upperType.getClass();
        x xVar = x.OPEN;
        return new e9<>(lowerType == xVar ? new t3.c(lower) : new t3.e(lower), upperType == xVar ? new t3.e(upper) : new t3.c(upper));
    }

    static <C extends Comparable<?>> z8<e9<C>> C() {
        return (z8<e9<C>>) b.f82561c;
    }

    public static <C extends Comparable<?>> e9<C> E(C value) {
        return f(value, value);
    }

    private static String G(t3<?> lowerBound, t3<?> upperBound) {
        StringBuilder sb2 = new StringBuilder(16);
        lowerBound.g(sb2);
        sb2.append("..");
        upperBound.h(sb2);
        return sb2.toString();
    }

    public static <C extends Comparable<?>> e9<C> H(C endpoint, x boundType) {
        int i10 = a.f82560a[boundType.ordinal()];
        if (i10 == 1) {
            return v(endpoint);
        }
        if (i10 == 2) {
            return d(endpoint);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> e9<C> a() {
        return (e9<C>) f82556c;
    }

    public static <C extends Comparable<?>> e9<C> c(C endpoint) {
        return new e9<>(new t3.e(endpoint), t3.b.f83316c);
    }

    public static <C extends Comparable<?>> e9<C> d(C endpoint) {
        return new e9<>(t3.d.f83319c, new t3.c(endpoint));
    }

    public static <C extends Comparable<?>> e9<C> f(C lower, C upper) {
        return new e9<>(new t3.e(lower), new t3.c(upper));
    }

    public static <C extends Comparable<?>> e9<C> g(C lower, C upper) {
        return new e9<>(new t3.e(lower), new t3.e(upper));
    }

    static int h(Comparable left, Comparable right) {
        return left.compareTo(right);
    }

    static <C extends Comparable<?>> e9<C> k(t3<C> lowerBound, t3<C> upperBound) {
        return new e9<>(lowerBound, upperBound);
    }

    public static <C extends Comparable<?>> e9<C> l(C endpoint, x boundType) {
        int i10 = a.f82560a[boundType.ordinal()];
        if (i10 == 1) {
            return p(endpoint);
        }
        if (i10 == 2) {
            return c(endpoint);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> e9<C> m(Iterable<C> values) {
        values.getClass();
        if (values instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) values;
            Comparator comparator = sortedSet.comparator();
            if (s8.f83305e.equals(comparator) || comparator == null) {
                return f((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it = values.iterator();
        C next = it.next();
        next.getClass();
        Comparable comparable = next;
        while (it.hasNext()) {
            C next2 = it.next();
            next2.getClass();
            s8 s8Var = s8.f83305e;
            next = (Comparable) s8Var.Z(next, next2);
            comparable = (Comparable) s8Var.Q(comparable, next2);
        }
        return f(next, comparable);
    }

    public static <C extends Comparable<?>> e9<C> p(C endpoint) {
        return new e9<>(new t3.c(endpoint), t3.b.f83316c);
    }

    public static <C extends Comparable<?>> e9<C> v(C endpoint) {
        return new e9<>(t3.d.f83319c, new t3.e(endpoint));
    }

    public static <C extends Comparable<?>> e9<C> z(C lower, C upper) {
        return new e9<>(new t3.c(lower), new t3.e(upper));
    }

    Object D() {
        e9<Comparable> e9Var = f82556c;
        return equals(e9Var) ? e9Var : this;
    }

    public e9<C> F(e9<C> other) {
        int iCompareTo = this.f82558a.compareTo(other.f82558a);
        int iCompareTo2 = this.f82559b.compareTo(other.f82559b);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return new e9<>(iCompareTo <= 0 ? this.f82558a : other.f82558a, iCompareTo2 >= 0 ? this.f82559b : other.f82559b);
        }
        return other;
    }

    t3<C> I() {
        return this.f82559b;
    }

    public x J() {
        return this.f82559b.n();
    }

    public C K() {
        return (C) this.f82559b.i();
    }

    @Override // com.google.common.base.k0
    @Deprecated
    public boolean apply(Object input) {
        return i((Comparable) input);
    }

    @Deprecated
    public boolean b(C input) {
        return i(input);
    }

    public e9<C> e(y3<C> domain) {
        domain.getClass();
        t3<C> t3VarE = this.f82558a.e(domain);
        t3<C> t3VarE2 = this.f82559b.e(domain);
        return (t3VarE == this.f82558a && t3VarE2 == this.f82559b) ? this : new e9<>(t3VarE, t3VarE2);
    }

    @Override // com.google.common.base.k0
    public boolean equals(@tb.a Object object) {
        if (object instanceof e9) {
            e9 e9Var = (e9) object;
            if (this.f82558a.equals(e9Var.f82558a) && this.f82559b.equals(e9Var.f82559b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f82558a.hashCode() * 31) + this.f82559b.hashCode();
    }

    public boolean i(C value) {
        value.getClass();
        return this.f82558a.k(value) && !this.f82559b.k(value);
    }

    public boolean j(Iterable<? extends C> values) {
        if (n7.C(values)) {
            return true;
        }
        if (values instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) values;
            Comparator comparator = sortedSet.comparator();
            if (s8.f83305e.equals(comparator) || comparator == null) {
                return i((Comparable) sortedSet.first()) && i((Comparable) sortedSet.last());
            }
        }
        Iterator<? extends C> it = values.iterator();
        while (it.hasNext()) {
            if (!i(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean n(e9<C> other) {
        return this.f82558a.compareTo(other.f82558a) <= 0 && this.f82559b.compareTo(other.f82559b) >= 0;
    }

    public e9<C> o(e9<C> otherRange) {
        if (this.f82558a.compareTo(otherRange.f82559b) >= 0 || otherRange.f82558a.compareTo(this.f82559b) >= 0) {
            boolean z10 = this.f82558a.compareTo(otherRange.f82558a) < 0;
            e9<C> e9Var = z10 ? this : otherRange;
            if (!z10) {
                otherRange = this;
            }
            return new e9<>(e9Var.f82559b, otherRange.f82558a);
        }
        throw new IllegalArgumentException("Ranges have a nonempty intersection: " + this + ", " + otherRange);
    }

    public boolean q() {
        return this.f82558a != t3.d.f83319c;
    }

    public boolean r() {
        return this.f82559b != t3.b.f83316c;
    }

    public e9<C> s(e9<C> connectedRange) {
        int iCompareTo = this.f82558a.compareTo(connectedRange.f82558a);
        int iCompareTo2 = this.f82559b.compareTo(connectedRange.f82559b);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return connectedRange;
        }
        t3<C> t3Var = iCompareTo >= 0 ? this.f82558a : connectedRange.f82558a;
        t3<C> t3Var2 = iCompareTo2 <= 0 ? this.f82559b : connectedRange.f82559b;
        com.google.common.base.j0.y(t3Var.compareTo(t3Var2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, connectedRange);
        return new e9<>(t3Var, t3Var2);
    }

    public boolean t(e9<C> other) {
        return this.f82558a.compareTo(other.f82559b) <= 0 && other.f82558a.compareTo(this.f82559b) <= 0;
    }

    public String toString() {
        return G(this.f82558a, this.f82559b);
    }

    public boolean u() {
        return this.f82558a.equals(this.f82559b);
    }

    t3<C> w() {
        return this.f82558a;
    }

    public x x() {
        return this.f82558a.m();
    }

    public C y() {
        return (C) this.f82558a.i();
    }
}