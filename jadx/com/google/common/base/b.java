package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
abstract class b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f81800a = a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private T f81801b;

    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.f81800a = a.FAILED;
        this.f81801b = a();
        if (this.f81800a == a.DONE) {
            return false;
        }
        this.f81800a = a.READY;
        return true;
    }

    @tb.a
    protected abstract T a();

    @tb.a
    @y5.a
    protected final T b() {
        this.f81800a = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        j0.g0(this.f81800a != a.FAILED);
        int iOrdinal = this.f81800a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    @g0
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f81800a = a.NOT_READY;
        T t10 = this.f81801b;
        this.f81801b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}