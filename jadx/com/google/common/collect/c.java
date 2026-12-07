package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class c<T> extends mb<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f82440a = a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private T f82441b;

    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected c() {
    }

    private boolean c() {
        this.f82440a = a.FAILED;
        this.f82441b = a();
        if (this.f82440a == a.DONE) {
            return false;
        }
        this.f82440a = a.READY;
        return true;
    }

    @tb.a
    protected abstract T a();

    @tb.a
    @y5.a
    protected final T b() {
        this.f82440a = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        com.google.common.base.j0.g0(this.f82440a != a.FAILED);
        int iOrdinal = this.f82440a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    @a9
    @y5.a
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f82440a = a.NOT_READY;
        T t10 = this.f82441b;
        this.f82441b = null;
        return t10;
    }

    @a9
    public final T peek() {
        if (hasNext()) {
            return this.f82441b;
        }
        throw new NoSuchElementException();
    }
}