package com.annimon.stream.iterator;

import java.util.Iterator;

/* JADX INFO: compiled from: IndexedIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73179c;

    public a(Iterator<? extends T> it) {
        this(0, 1, it);
    }

    public int a() {
        return this.f73179c;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73177a.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.f73177a.next();
        this.f73179c += this.f73178b;
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f73177a.remove();
    }

    public a(int i10, int i11, Iterator<? extends T> it) {
        this.f73177a = it;
        this.f73178b = i11;
        this.f73179c = i10;
    }
}