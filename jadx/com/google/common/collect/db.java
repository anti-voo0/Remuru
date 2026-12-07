package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class db<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<? extends F> f82498a;

    db(Iterator<? extends F> backingIterator) {
        backingIterator.getClass();
        this.f82498a = backingIterator;
    }

    @a9
    abstract T a(@a9 F from);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f82498a.hasNext();
    }

    @Override // java.util.Iterator
    @a9
    public final T next() {
        return a(this.f82498a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f82498a.remove();
    }
}