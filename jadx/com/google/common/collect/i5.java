package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class i5<E> extends u4<E> implements p8<E> {

    /* JADX INFO: compiled from: ForwardingMultiset.java */
    protected class a extends q8.h<E> {
        public a() {
        }

        @Override // com.google.common.collect.q8.h
        p8<E> i() {
            return i5.this;
        }

        @Override // com.google.common.collect.q8.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new q8.e(i().entrySet().iterator());
        }
    }

    protected i5() {
    }

    @Override // com.google.common.collect.p8
    @y5.a
    public int F1(@a9 E element, int occurrences) {
        return b5().F1(element, occurrences);
    }

    @Override // com.google.common.collect.p8
    @y5.a
    public int P2(@a9 E element, int count) {
        return b5().P2(element, count);
    }

    @Override // com.google.common.collect.p8
    @y5.a
    public int P3(@tb.a Object element, int occurrences) {
        return b5().P3(element, occurrences);
    }

    @Override // com.google.common.collect.u4
    protected boolean Q4(Collection<? extends E> elementsToAdd) {
        return q8.c(this, elementsToAdd);
    }

    @Override // com.google.common.collect.u4
    protected void R4() {
        o7.g(entrySet().iterator());
    }

    @Override // com.google.common.collect.u4
    protected boolean S4(@tb.a Object object) {
        return o4(object) > 0;
    }

    @Override // com.google.common.collect.p8
    @y5.a
    public boolean U1(@a9 E element, int oldCount, int newCount) {
        return b5().U1(element, oldCount, newCount);
    }

    @Override // com.google.common.collect.u4
    protected boolean V4(@tb.a Object element) {
        return P3(element, 1) > 0;
    }

    @Override // com.google.common.collect.u4
    protected boolean W4(Collection<?> elementsToRemove) {
        return q8.p(this, elementsToRemove);
    }

    @Override // com.google.common.collect.u4
    protected boolean X4(Collection<?> elementsToRetain) {
        return q8.s(this, elementsToRetain);
    }

    @Override // com.google.common.collect.u4
    protected String a5() {
        return entrySet().toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.u4
    public abstract p8<E> b5();

    protected boolean c5(@a9 E element) {
        F1(element, 1);
        return true;
    }

    @Override // com.google.common.collect.p8
    public Set<E> d() {
        return b5().d();
    }

    protected int d5(@tb.a Object object) {
        for (p8.a<E> aVar : entrySet()) {
            if (com.google.common.base.d0.a(aVar.a(), object)) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    protected boolean e5(@tb.a Object object) {
        return q8.i(this, object);
    }

    @Override // com.google.common.collect.p8
    public Set<p8.a<E>> entrySet() {
        return b5().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.p8
    public boolean equals(@tb.a Object object) {
        return object == this || b5().equals(object);
    }

    protected int f5() {
        return entrySet().hashCode();
    }

    protected Iterator<E> g5() {
        return q8.n(this);
    }

    protected int h5(@a9 E element, int count) {
        return q8.v(this, element, count);
    }

    @Override // java.util.Collection, com.google.common.collect.p8
    public int hashCode() {
        return b5().hashCode();
    }

    protected boolean i5(@a9 E element, int oldCount, int newCount) {
        return q8.w(this, element, oldCount, newCount);
    }

    protected int j5() {
        return q8.o(this);
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        return b5().o4(element);
    }
}