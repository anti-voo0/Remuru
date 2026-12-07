package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: compiled from: TransformedListIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class eb<F, T> extends db<F, T> implements ListIterator<T> {
    eb(ListIterator<? extends F> backingIterator) {
        super(backingIterator);
    }

    private ListIterator<? extends F> b() {
        return (ListIterator) this.f82498a;
    }

    @Override // java.util.ListIterator
    public void add(@a9 T element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f82498a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f82498a).nextIndex();
    }

    @Override // java.util.ListIterator
    @a9
    public final T previous() {
        return (T) a(((ListIterator) this.f82498a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f82498a).previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(@a9 T element) {
        throw new UnsupportedOperationException();
    }
}