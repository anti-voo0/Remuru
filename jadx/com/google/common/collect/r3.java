package com.google.common.collect;

import com.google.common.collect.i7;
import com.google.common.collect.y3;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: ContiguousSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public abstract class r3<C extends Comparable> extends i7<C> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final y3<C> f83245l;

    r3(y3<C> domain) {
        super(s8.f83305e);
        this.f83245l = domain;
    }

    public static r3<Integer> Z0(int lower, int upper) {
        return d1(e9.f(Integer.valueOf(lower), Integer.valueOf(upper)), y3.c.f83577b);
    }

    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public static <E> i7.a<E> a0() {
        throw new UnsupportedOperationException();
    }

    public static r3<Long> a1(long lower, long upper) {
        return d1(e9.f(Long.valueOf(lower), Long.valueOf(upper)), y3.d.f83579b);
    }

    public static r3<Integer> b1(int lower, int upper) {
        return d1(e9.g(Integer.valueOf(lower), Integer.valueOf(upper)), y3.c.f83577b);
    }

    public static r3<Long> c1(long lower, long upper) {
        return d1(e9.g(Long.valueOf(lower), Long.valueOf(upper)), y3.d.f83579b);
    }

    public static <C extends Comparable> r3<C> d1(e9<C> range, y3<C> domain) {
        range.getClass();
        domain.getClass();
        try {
            e9<C> e9VarS = !range.q() ? range.s(e9.c(domain.f())) : range;
            if (!range.r()) {
                e9VarS = e9VarS.s(e9.d(domain.e()));
            }
            if (!e9VarS.u()) {
                Comparable comparableL = range.f82558a.l(domain);
                Objects.requireNonNull(comparableL);
                Comparable comparableJ = range.f82559b.j(domain);
                Objects.requireNonNull(comparableJ);
                if (comparableL.compareTo(comparableJ) <= 0) {
                    return new i9(e9VarS, domain);
                }
            }
            return new a4(domain);
        } catch (NoSuchElementException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // com.google.common.collect.i7
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public r3<C> headSet(C toElement) {
        toElement.getClass();
        return y0(toElement, false);
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public r3<C> headSet(C toElement, boolean inclusive) {
        toElement.getClass();
        return y0(toElement, inclusive);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i7
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public abstract r3<C> y0(C toElement, boolean inclusive);

    public abstract r3<C> i1(r3<C> other);

    public abstract e9<C> j1();

    public abstract e9<C> k1(x lowerBoundType, x upperBoundType);

    @Override // com.google.common.collect.i7, java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public r3<C> subSet(C fromElement, C toElement) {
        fromElement.getClass();
        toElement.getClass();
        com.google.common.base.j0.d(comparator().compare(fromElement, toElement) <= 0);
        return S0(fromElement, true, toElement, false);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public r3<C> subSet(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        fromElement.getClass();
        toElement.getClass();
        com.google.common.base.j0.d(comparator().compare(fromElement, toElement) <= 0);
        return S0(fromElement, fromInclusive, toElement, toInclusive);
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i7
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public abstract r3<C> S0(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive);

    @Override // com.google.common.collect.i7, java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public r3<C> tailSet(C fromElement) {
        fromElement.getClass();
        return V0(fromElement, true);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public r3<C> tailSet(C fromElement, boolean inclusive) {
        fromElement.getClass();
        return V0(fromElement, inclusive);
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c
    i7<C> q0() {
        return new w3(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i7
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public abstract r3<C> V0(C fromElement, boolean inclusive);

    @Override // java.util.AbstractCollection
    public String toString() {
        return j1().toString();
    }
}