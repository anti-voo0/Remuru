package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIndexedListIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class b<E> extends nb<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82380b;

    protected b(int size, int position) {
        com.google.common.base.j0.d0(position, size);
        this.f82379a = size;
        this.f82380b = position;
    }

    @a9
    protected abstract E a(int index);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f82380b < this.f82379a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f82380b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    @a9
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f82380b;
        this.f82380b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f82380b;
    }

    @Override // java.util.ListIterator
    @a9
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f82380b - 1;
        this.f82380b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f82380b - 1;
    }

    protected b(int size) {
        this(size, 0);
    }
}