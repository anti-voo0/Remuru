package com.google.common.collect;

import com.google.common.collect.o7;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: EmptyContiguousSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class a4<C extends Comparable> extends r3<C> {

    /* JADX INFO: compiled from: EmptyContiguousSet.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final class b<C extends Comparable> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82294b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y3<C> f82295a;

        private Object a() {
            return new a4(this.f82295a);
        }

        private b(y3<C> domain) {
            this.f82295a = domain;
        }
    }

    a4(y3<C> domain) {
        super(domain);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    i7 S0(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive) {
        return this;
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    i7 V0(Object fromElement, boolean fromInclusive) {
        return this;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    public k6<C> b() {
        return k6.I();
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return false;
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c
    public Iterator descendingIterator() {
        return o7.k.f83112d;
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        if (object instanceof Set) {
            return ((Set) object).isEmpty();
        }
        return false;
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    public Object first() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3
    /* JADX INFO: renamed from: g1 */
    public r3<C> y0(C toElement, boolean inclusive) {
        return this;
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // com.google.common.collect.r3
    public r3<C> i1(r3<C> other) {
        return this;
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c
    int indexOf(@tb.a Object target) {
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    public Iterator iterator() {
        return o7.k.f83112d;
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.r3
    public e9<C> j1() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.r3
    public e9<C> k1(x lowerBoundType, x upperBoundType) {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    /* JADX INFO: renamed from: l */
    public mb<C> iterator() {
        return o7.k.f83112d;
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    public Object last() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new b(this.f83245l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3
    /* JADX INFO: renamed from: n1 */
    public r3<C> S0(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        return this;
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    @com.google.common.annotations.c
    i7<C> q0() {
        s8.f83305e.getClass();
        return i7.u0(t9.f83322c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.r3
    /* JADX INFO: renamed from: q1 */
    public r3<C> V0(C fromElement, boolean fromInclusive) {
        return this;
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: r0 */
    public mb<C> descendingIterator() {
        return o7.k.f83112d;
    }

    public C r1() {
        throw new NoSuchElementException();
    }

    public C s1() {
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // com.google.common.collect.r3, java.util.AbstractCollection
    public String toString() {
        return "[]";
    }

    @Override // com.google.common.collect.r3, com.google.common.collect.i7
    i7 y0(Object toElement, boolean inclusive) {
        return this;
    }
}