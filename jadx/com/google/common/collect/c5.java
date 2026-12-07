package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: ForwardingList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class c5<E> extends u4<E> implements List<E> {
    protected c5() {
    }

    @Override // com.google.common.collect.u4, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected /* bridge */ /* synthetic */ Object P4() {
        b5();
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.u4
    /* JADX INFO: renamed from: P4 */
    public /* bridge */ /* synthetic */ Collection b5() {
        b5();
        return Collections.EMPTY_LIST;
    }

    @Override // java.util.List
    public void add(int index, @a9 E element) {
        b5();
        Collections.EMPTY_LIST.add(index, element);
    }

    @Override // java.util.List
    @y5.a
    public boolean addAll(int index, Collection<? extends E> elements) {
        b5();
        return Collections.EMPTY_LIST.addAll(index, elements);
    }

    protected abstract List<E> b5();

    protected boolean c5(@a9 E element) {
        add(size(), element);
        return true;
    }

    protected boolean d5(int index, Iterable<? extends E> elements) {
        return w7.a(this, index, elements);
    }

    protected boolean e5(@tb.a Object object) {
        return w7.j(this, object);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        b5();
        return Collections.EMPTY_LIST.equals(object);
    }

    protected int f5() {
        return w7.k(this);
    }

    protected int g5(@tb.a Object element) {
        return w7.l(this, element);
    }

    @Override // java.util.List
    @a9
    public E get(int i10) {
        b5();
        return (E) Collections.EMPTY_LIST.get(i10);
    }

    protected Iterator<E> h5() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        b5();
        return Collections.EMPTY_LIST.hashCode();
    }

    protected int i5(@tb.a Object element) {
        return w7.n(this, element);
    }

    @Override // java.util.List
    public int indexOf(@tb.a Object element) {
        b5();
        return Collections.EMPTY_LIST.indexOf(element);
    }

    protected ListIterator<E> j5() {
        return listIterator(0);
    }

    protected ListIterator<E> k5(int start) {
        return w7.p(this, start);
    }

    protected List<E> l5(int fromIndex, int toIndex) {
        return w7.C(this, fromIndex, toIndex);
    }

    @Override // java.util.List
    public int lastIndexOf(@tb.a Object element) {
        b5();
        return Collections.EMPTY_LIST.lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        b5();
        return Collections.EMPTY_LIST.listIterator();
    }

    @Override // java.util.List
    @a9
    @y5.a
    public E remove(int i10) {
        b5();
        return (E) Collections.EMPTY_LIST.remove(i10);
    }

    @Override // java.util.List
    @a9
    @y5.a
    public E set(int i10, @a9 E e10) {
        b5();
        return (E) Collections.EMPTY_LIST.set(i10, e10);
    }

    @Override // java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        b5();
        return Collections.EMPTY_LIST.subList(fromIndex, toIndex);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        b5();
        return Collections.EMPTY_LIST.listIterator(index);
    }
}