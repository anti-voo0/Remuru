package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: compiled from: ForwardingListIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class d5<E> extends b5<E> implements ListIterator<E> {
    protected d5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.b5
    /* JADX INFO: renamed from: Q4, reason: merged with bridge method [inline-methods] */
    public abstract ListIterator<E> P4();

    @Override // java.util.ListIterator
    public void add(@a9 E element) {
        P4().add(element);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return P4().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return P4().nextIndex();
    }

    @Override // java.util.ListIterator
    @a9
    @y5.a
    public E previous() {
        return P4().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return P4().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(@a9 E element) {
        P4().set(element);
    }
}