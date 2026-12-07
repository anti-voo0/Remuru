package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: compiled from: UnmodifiableListIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class nb<E> extends mb<E> implements ListIterator<E> {
    protected nb() {
    }

    @Override // java.util.ListIterator
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void add(@a9 E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void set(@a9 E e10) {
        throw new UnsupportedOperationException();
    }
}