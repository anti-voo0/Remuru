package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: RegularContiguousSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class i9<C extends Comparable> extends r3<C> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f82691n = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final e9<C> f82692m;

    /* JADX INFO: compiled from: RegularContiguousSet.java */
    class a extends l<C> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C f82693b;

        a(Comparable comparable) {
            super(comparable);
            this.f82693b = (C) i9.this.last();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.l
        @tb.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C a(C c10) {
            if (i9.s1(c10, this.f82693b)) {
                return null;
            }
            return (C) i9.this.f83245l.g(c10);
        }
    }

    /* JADX INFO: compiled from: RegularContiguousSet.java */
    class b extends l<C> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C f82695b;

        b(Comparable comparable) {
            super(comparable);
            this.f82695b = (C) i9.this.first();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.l
        @tb.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C a(C c10) {
            if (i9.s1(c10, this.f82695b)) {
                return null;
            }
            return (C) i9.this.f83245l.i(c10);
        }
    }

    /* JADX INFO: compiled from: RegularContiguousSet.java */
    class c extends d6<C> {
        c() {
        }

        @Override // com.google.common.collect.d6, com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d6
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public i7<C> n0() {
            return i9.this;
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public C get(int i10) {
            com.google.common.base.j0.C(i10, size());
            i9 i9Var = i9.this;
            return (C) i9Var.f83245l.h(i9Var.first(), i10);
        }
    }

    /* JADX INFO: compiled from: RegularContiguousSet.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final class d<C extends Comparable> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e9<C> f82698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final y3<C> f82699b;

        /* synthetic */ d(e9 e9Var, y3 y3Var, a aVar) {
            this(e9Var, y3Var);
        }

        private Object a() {
            return new i9(this.f82698a, this.f82699b);
        }

        private d(e9<C> range, y3<C> domain) {
            this.f82698a = range;
            this.f82699b = domain;
        }
    }

    i9(e9<C> range, y3<C> domain) {
        super(domain);
        this.f82692m = range;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s1(Comparable<?> left, @tb.a Comparable<?> right) {
        return right != null && e9.h(left, right) == 0;
    }

    private r3<C> u1(e9<C> other) {
        return this.f82692m.t(other) ? r3.d1(this.f82692m.s(other), this.f83245l) : new a4(this.f83245l);
    }

    @Override // com.google.common.collect.y6
    k6<C> G() {
        return this.f83245l.f83572a ? new c() : super.G();
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        if (object == null) {
            return false;
        }
        try {
            return this.f82692m.i((Comparable) object);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> targets) {
        return b3.b(this, targets);
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof i9) {
            i9 i9Var = (i9) object;
            if (this.f83245l.equals(i9Var.f83245l)) {
                return first().equals(i9Var.first()) && last().equals(i9Var.last());
            }
        }
        return super.equals(object);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    /* JADX INFO: renamed from: g1 */
    public r3<C> y0(C toElement, boolean inclusive) {
        return u1(e9.H(toElement, x.b(inclusive)));
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public int hashCode() {
        return y9.k(this);
    }

    @Override // com.google.common.collect.r3
    public r3<C> i1(r3<C> other) {
        other.getClass();
        com.google.common.base.j0.d(this.f83245l.equals(other.f83245l));
        if (other.isEmpty()) {
            return other;
        }
        s8 s8Var = s8.f83305e;
        Comparable comparable = (Comparable) s8Var.Q(first(), (Comparable) other.first());
        Comparable comparable2 = (Comparable) s8Var.Z(last(), (Comparable) other.last());
        return comparable.compareTo(comparable2) <= 0 ? r3.d1(e9.f(comparable, comparable2), this.f83245l) : new a4(this.f83245l);
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c
    int indexOf(@tb.a Object target) {
        if (!contains(target)) {
            return -1;
        }
        Objects.requireNonNull(target);
        return (int) this.f83245l.b(first(), (Comparable) target);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.r3
    public e9<C> j1() {
        x xVar = x.CLOSED;
        return k1(xVar, xVar);
    }

    @Override // com.google.common.collect.r3
    public e9<C> k1(x lowerBoundType, x upperBoundType) {
        return e9.k(this.f82692m.f82558a.o(lowerBoundType, this.f83245l), this.f82692m.f82559b.p(upperBoundType, this.f83245l));
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<C> iterator() {
        return new a(first());
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new d(this.f82692m, this.f83245l, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    /* JADX INFO: renamed from: n1 */
    public r3<C> S0(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        return (fromElement.compareTo(toElement) != 0 || fromInclusive || toInclusive) ? u1(e9.B(fromElement, x.b(fromInclusive), toElement, x.b(toInclusive))) : new a4(this.f83245l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    /* JADX INFO: renamed from: q1 */
    public r3<C> V0(C fromElement, boolean inclusive) {
        return u1(e9.l(fromElement, x.b(inclusive)));
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: r0 */
    public mb<C> descendingIterator() {
        return new b(last());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jB = this.f83245l.b(first(), last());
        if (jB >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jB) + 1;
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C first() {
        C c10 = (C) this.f82692m.f82558a.l(this.f83245l);
        Objects.requireNonNull(c10);
        return c10;
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public C last() {
        C c10 = (C) this.f82692m.f82559b.j(this.f83245l);
        Objects.requireNonNull(c10);
        return c10;
    }
}