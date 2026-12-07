package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: DescendingImmutableSortedSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
final class w3<E> extends i7<E> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i7<E> f83430l;

    w3(i7<E> forward) {
        super(z8.v(forward.comparator()).l0());
        this.f83430l = forward;
    }

    @Override // com.google.common.collect.i7
    i7<E> S0(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        return this.f83430l.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
    }

    @Override // com.google.common.collect.i7
    i7<E> V0(E fromElement, boolean inclusive) {
        return this.f83430l.headSet(fromElement, inclusive).descendingSet();
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E ceiling(E e10) {
        return (E) this.f83430l.floor(e10);
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return this.f83430l.contains(object);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c("NavigableSet")
    public Iterator descendingIterator() {
        return this.f83430l.iterator();
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c("NavigableSet")
    public NavigableSet descendingSet() {
        return this.f83430l;
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E floor(E e10) {
        return (E) this.f83430l.ceiling(e10);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E higher(E e10) {
        return (E) this.f83430l.lower(e10);
    }

    @Override // com.google.common.collect.i7
    int indexOf(@tb.a Object target) {
        int iIndexOf = this.f83430l.indexOf(target);
        return iIndexOf == -1 ? iIndexOf : (this.f83430l.size() - 1) - iIndexOf;
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    public Iterator iterator() {
        return this.f83430l.descendingIterator();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return this.f83430l.j();
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return this.f83430l.descendingIterator();
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E lower(E e10) {
        return (E) this.f83430l.higher(e10);
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c("NavigableSet")
    i7<E> q0() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c("NavigableSet")
    /* JADX INFO: renamed from: r0 */
    public mb<E> descendingIterator() {
        return this.f83430l.iterator();
    }

    @Override // com.google.common.collect.i7
    @com.google.common.annotations.c("NavigableSet")
    /* JADX INFO: renamed from: s0 */
    public i7<E> descendingSet() {
        return this.f83430l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f83430l.size();
    }

    @Override // com.google.common.collect.i7
    i7<E> y0(E toElement, boolean inclusive) {
        return this.f83430l.tailSet(toElement, inclusive).descendingSet();
    }
}