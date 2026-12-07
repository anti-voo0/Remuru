package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractSequentialIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class l<T> extends mb<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private T f82846a;

    protected l(@tb.a T firstOrNull) {
        this.f82846a = firstOrNull;
    }

    @tb.a
    protected abstract T a(T previous);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f82846a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t10 = this.f82846a;
        if (t10 == null) {
            throw new NoSuchElementException();
        }
        this.f82846a = a(t10);
        return t10;
    }
}