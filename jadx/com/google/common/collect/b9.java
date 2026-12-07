package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: PeekingIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use Iterators.peekingIterator")
@com.google.common.annotations.b
public interface b9<E> extends Iterator<E> {
    @Override // java.util.Iterator
    @a9
    @y5.a
    E next();

    @a9
    E peek();

    @Override // java.util.Iterator
    void remove();
}