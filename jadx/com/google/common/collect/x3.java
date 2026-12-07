package com.google.common.collect;

import com.google.common.collect.ha;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: DescendingMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class x3<E> extends i5<E> implements fa<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Comparator<? super E> f83477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient NavigableSet<E> f83478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<p8.a<E>> f83479c;

    /* JADX INFO: compiled from: DescendingMultiset.java */
    class a extends q8.i<E> {
        a() {
        }

        @Override // com.google.common.collect.q8.i
        p8<E> i() {
            return x3.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<p8.a<E>> iterator() {
            return x3.this.l5();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return x3.this.m5().entrySet().size();
        }
    }

    x3() {
    }

    @Override // com.google.common.collect.fa
    public fa<E> K1() {
        return m5();
    }

    @Override // com.google.common.collect.fa
    public fa<E> N3(@a9 E fromElement, x fromBoundType, @a9 E toElement, x toBoundType) {
        return m5().N3(toElement, toBoundType, fromElement, fromBoundType).K1();
    }

    @Override // com.google.common.collect.fa
    public fa<E> a2(@a9 E toElement, x boundType) {
        return m5().t4(toElement, boundType).K1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.i5, com.google.common.collect.u4
    /* JADX INFO: renamed from: b5, reason: merged with bridge method [inline-methods] */
    public p8<E> P4() {
        return m5();
    }

    @Override // com.google.common.collect.fa, com.google.common.collect.ba
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.f83477a;
        if (comparator != null) {
            return comparator;
        }
        z8 z8VarL0 = z8.v(m5().comparator()).l0();
        this.f83477a = z8VarL0;
        return z8VarL0;
    }

    @Override // com.google.common.collect.i5, com.google.common.collect.p8
    public Set<p8.a<E>> entrySet() {
        Set<p8.a<E>> set = this.f83479c;
        if (set != null) {
            return set;
        }
        Set<p8.a<E>> setK5 = k5();
        this.f83479c = setK5;
        return setK5;
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> firstEntry() {
        return m5().lastEntry();
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return q8.n(this);
    }

    Set<p8.a<E>> k5() {
        return new a();
    }

    abstract Iterator<p8.a<E>> l5();

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> lastEntry() {
        return m5().firstEntry();
    }

    abstract fa<E> m5();

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollFirstEntry() {
        return m5().pollLastEntry();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollLastEntry() {
        return m5().pollFirstEntry();
    }

    @Override // com.google.common.collect.fa
    public fa<E> t4(@a9 E fromElement, x boundType) {
        return m5().a2(fromElement, boundType).K1();
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return Y4();
    }

    @Override // com.google.common.collect.l5
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) Z4(tArr);
    }

    @Override // com.google.common.collect.i5, com.google.common.collect.p8
    public NavigableSet<E> d() {
        NavigableSet<E> navigableSet = this.f83478b;
        if (navigableSet != null) {
            return navigableSet;
        }
        ha.b bVar = new ha.b(this);
        this.f83478b = bVar;
        return bVar;
    }
}