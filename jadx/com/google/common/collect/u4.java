package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingCollection.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class u4<E> extends l5 implements Collection<E> {
    protected u4() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract Collection<E> P4();

    protected boolean Q4(Collection<? extends E> collection) {
        return o7.a(this, collection.iterator());
    }

    protected void R4() {
        o7.g(iterator());
    }

    protected boolean S4(@tb.a Object object) {
        return o7.p(iterator(), object);
    }

    protected boolean T4(Collection<?> collection) {
        return b3.b(this, collection);
    }

    protected boolean U4() {
        return !iterator().hasNext();
    }

    protected boolean V4(@tb.a Object object) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (com.google.common.base.d0.a(it.next(), object)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    protected boolean W4(Collection<?> collection) {
        return o7.U(iterator(), collection);
    }

    protected boolean X4(Collection<?> collection) {
        return o7.W(iterator(), collection);
    }

    protected Object[] Y4() {
        return toArray(new Object[size()]);
    }

    protected <T> T[] Z4(T[] tArr) {
        return (T[]) w8.m(this, tArr);
    }

    protected String a5() {
        return b3.l(this);
    }

    @y5.a
    public boolean add(@a9 E element) {
        return P4().add(element);
    }

    @y5.a
    public boolean addAll(Collection<? extends E> collection) {
        return P4().addAll(collection);
    }

    public void clear() {
        P4().clear();
    }

    public boolean contains(@tb.a Object object) {
        return P4().contains(object);
    }

    public boolean containsAll(Collection<?> collection) {
        return P4().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return P4().isEmpty();
    }

    public Iterator<E> iterator() {
        return P4().iterator();
    }

    @y5.a
    public boolean remove(@tb.a Object object) {
        return P4().remove(object);
    }

    @y5.a
    public boolean removeAll(Collection<?> collection) {
        return P4().removeAll(collection);
    }

    @y5.a
    public boolean retainAll(Collection<?> collection) {
        return P4().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return P4().size();
    }

    public Object[] toArray() {
        return P4().toArray();
    }

    @y5.a
    public <T> T[] toArray(T[] tArr) {
        return (T[]) P4().toArray(tArr);
    }
}