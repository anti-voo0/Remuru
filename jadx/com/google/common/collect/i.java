package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: AbstractMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class i<E> extends AbstractCollection<E> implements p8<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<E> f82654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<p8.a<E>> f82655b;

    /* JADX INFO: compiled from: AbstractMultiset.java */
    class a extends q8.h<E> {
        a() {
        }

        @Override // com.google.common.collect.q8.h
        p8<E> i() {
            return i.this;
        }

        @Override // com.google.common.collect.q8.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return i.this.f();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiset.java */
    class b extends q8.i<E> {
        b() {
        }

        @Override // com.google.common.collect.q8.i
        p8<E> i() {
            return i.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<p8.a<E>> iterator() {
            return i.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i.this.e();
        }
    }

    i() {
    }

    @y5.a
    public int F1(@a9 E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @y5.a
    public int P2(@a9 E element, int count) {
        return q8.v(this, element, count);
    }

    @y5.a
    public int P3(@tb.a Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @y5.a
    public boolean U1(@a9 E element, int oldCount, int newCount) {
        return q8.w(this, element, oldCount, newCount);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    @y5.a
    public final boolean add(@a9 E element) {
        F1(element, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @y5.a
    public final boolean addAll(Collection<? extends E> elementsToAdd) {
        return q8.c(this, elementsToAdd);
    }

    Set<E> b() {
        return new a();
    }

    Set<p8.a<E>> c() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public boolean contains(@tb.a Object element) {
        return o4(element) > 0;
    }

    public Set<E> d() {
        Set<E> set = this.f82654a;
        if (set != null) {
            return set;
        }
        Set<E> setB = b();
        this.f82654a = setB;
        return setB;
    }

    abstract int e();

    public Set<p8.a<E>> entrySet() {
        Set<p8.a<E>> set = this.f82655b;
        if (set != null) {
            return set;
        }
        Set<p8.a<E>> setC = c();
        this.f82655b = setC;
        return setC;
    }

    @Override // java.util.Collection, com.google.common.collect.p8
    public final boolean equals(@tb.a Object object) {
        return q8.i(this, object);
    }

    abstract Iterator<E> f();

    @Override // java.util.Collection, com.google.common.collect.p8
    public final int hashCode() {
        return entrySet().hashCode();
    }

    abstract Iterator<p8.a<E>> i();

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    @y5.a
    public final boolean remove(@tb.a Object element) {
        return P3(element, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    @y5.a
    public final boolean removeAll(Collection<?> elementsToRemove) {
        return q8.p(this, elementsToRemove);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    @y5.a
    public final boolean retainAll(Collection<?> elementsToRetain) {
        return q8.s(this, elementsToRetain);
    }

    @Override // java.util.AbstractCollection, com.google.common.collect.p8
    public final String toString() {
        return entrySet().toString();
    }
}