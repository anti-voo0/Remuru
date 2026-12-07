package com.annimon.stream.operator;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObjFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class y1<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.z0<? super T> f73490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f73493e;

    public y1(Iterator<? extends T> it, com.annimon.stream.function.z0<? super T> z0Var) {
        this.f73489a = it;
        this.f73490b = z0Var;
    }

    private void a() {
        while (this.f73489a.hasNext()) {
            T next = this.f73489a.next();
            this.f73493e = next;
            if (this.f73490b.test(next)) {
                this.f73491c = true;
                return;
            }
        }
        this.f73491c = false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73492d) {
            a();
            this.f73492d = true;
        }
        return this.f73491c;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f73492d) {
            this.f73491c = hasNext();
        }
        if (!this.f73491c) {
            throw new NoSuchElementException();
        }
        this.f73492d = false;
        return this.f73493e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}