package com.google.common.collect;

import com.google.common.collect.y9;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: ForwardingNavigableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public abstract class k5<E> extends r5<E> implements NavigableSet<E> {

    /* JADX INFO: compiled from: ForwardingNavigableSet.java */
    protected class a extends y9.g<E> {
        public a() {
            super(k5.this);
        }
    }

    protected k5() {
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E ceiling(@a9 E e10) {
        return P4().ceiling(e10);
    }

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return P4().descendingIterator();
    }

    public NavigableSet<E> descendingSet() {
        return P4().descendingSet();
    }

    @Override // com.google.common.collect.r5
    protected SortedSet<E> f5(@a9 E fromElement, @a9 E toElement) {
        return subSet(fromElement, true, toElement, false);
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E floor(@a9 E e10) {
        return P4().floor(e10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.r5
    /* JADX INFO: renamed from: g5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract NavigableSet<E> P4();

    @tb.a
    protected E h5(@a9 E e10) {
        return (E) o7.I(tailSet(e10, true).iterator(), null);
    }

    public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
        return P4().headSet(toElement, inclusive);
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E higher(@a9 E e10) {
        return P4().higher(e10);
    }

    @a9
    protected E i5() {
        return iterator().next();
    }

    @tb.a
    protected E j5(@a9 E e10) {
        return (E) o7.I(headSet(e10, true).descendingIterator(), null);
    }

    protected SortedSet<E> k5(@a9 E toElement) {
        return headSet(toElement, false);
    }

    @tb.a
    protected E l5(@a9 E e10) {
        return (E) o7.I(tailSet(e10, false).iterator(), null);
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E lower(@a9 E e10) {
        return P4().lower(e10);
    }

    @a9
    protected E m5() {
        return descendingIterator().next();
    }

    @tb.a
    protected E n5(@a9 E e10) {
        return (E) o7.I(headSet(e10, false).descendingIterator(), null);
    }

    @tb.a
    protected E o5() {
        return (E) o7.T(iterator());
    }

    @tb.a
    protected E p5() {
        return (E) o7.T(descendingIterator());
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E pollFirst() {
        return P4().pollFirst();
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E pollLast() {
        return P4().pollLast();
    }

    protected NavigableSet<E> q5(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
        return tailSet(fromElement, fromInclusive).headSet(toElement, toInclusive);
    }

    protected SortedSet<E> r5(@a9 E fromElement) {
        return tailSet(fromElement, true);
    }

    public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
        return P4().subSet(fromElement, fromInclusive, toElement, toInclusive);
    }

    public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
        return P4().tailSet(fromElement, inclusive);
    }
}