package com.annimon.stream.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LsaExtIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected T f73182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f73183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f73184c;

    protected abstract void a();

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73184c) {
            a();
            this.f73184c = true;
        }
        return this.f73183b;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f73184c) {
            hasNext();
        }
        if (!this.f73183b) {
            throw new NoSuchElementException();
        }
        T t10 = this.f73182a;
        a();
        if (!this.f73183b) {
            this.f73182a = null;
        }
        return t10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}