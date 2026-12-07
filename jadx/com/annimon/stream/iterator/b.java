package com.annimon.stream.iterator;

import java.util.Iterator;

/* JADX INFO: compiled from: LazyIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public class b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<? extends T> f73180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator<? extends T> f73181b;

    public b(Iterable<? extends T> iterable) {
        this.f73180a = iterable;
    }

    private void a() {
        if (this.f73181b != null) {
            return;
        }
        this.f73181b = this.f73180a.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        a();
        return this.f73181b.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        a();
        return this.f73181b.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        a();
        this.f73181b.remove();
    }
}