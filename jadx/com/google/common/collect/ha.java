package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedMultisets.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class ha {

    /* JADX INFO: compiled from: SortedMultisets.java */
    static class a<E> extends q8.h<E> implements SortedSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        private final fa<E> f82650a;

        a(fa<E> multiset) {
            this.f82650a = multiset;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return this.f82650a.comparator();
        }

        @Override // java.util.SortedSet
        @a9
        public E first() {
            return (E) ha.d(this.f82650a.firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(@a9 E toElement) {
            return this.f82650a.a2(toElement, x.OPEN).d();
        }

        @Override // com.google.common.collect.q8.h
        p8 i() {
            return this.f82650a;
        }

        @Override // com.google.common.collect.q8.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new q8.e(this.f82650a.entrySet().iterator());
        }

        final fa<E> j() {
            return this.f82650a;
        }

        @Override // java.util.SortedSet
        @a9
        public E last() {
            return (E) ha.d(this.f82650a.lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
            return this.f82650a.N3(fromElement, x.CLOSED, toElement, x.OPEN).d();
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(@a9 E fromElement) {
            return this.f82650a.t4(fromElement, x.CLOSED).d();
        }
    }

    /* JADX INFO: compiled from: SortedMultisets.java */
    @com.google.common.annotations.c
    static class b<E> extends a<E> implements NavigableSet<E> {
        b(fa<E> multiset) {
            super(multiset);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E ceiling(@a9 E e10) {
            return (E) ha.c(j().t4(e10, x.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return ((a) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new b(j().K1());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E floor(@a9 E e10) {
            return (E) ha.c(j().a2(e10, x.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
            return new b(j().a2(toElement, x.b(inclusive)));
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E higher(@a9 E e10) {
            return (E) ha.c(j().t4(e10, x.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E lower(@a9 E e10) {
            return (E) ha.c(j().a2(e10, x.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollFirst() {
            return (E) ha.c(j().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public E pollLast() {
            return (E) ha.c(j().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
            return new b(j().N3(fromElement, x.b(fromInclusive), toElement, x.b(toInclusive)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
            return new b(j().t4(fromElement, x.b(inclusive)));
        }
    }

    private ha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public static <E> E c(@tb.a p8.a<E> entry) {
        if (entry == null) {
            return null;
        }
        return entry.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> E d(@tb.a p8.a<E> entry) {
        if (entry != null) {
            return entry.a();
        }
        throw new NoSuchElementException();
    }
}