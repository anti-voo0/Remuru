package com.annimon.stream.operator;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObjFilterIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class z1<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.iterator.a<? extends T> f73500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.f0<? super T> f73501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f73504e;

    public z1(com.annimon.stream.iterator.a<? extends T> aVar, com.annimon.stream.function.f0<? super T> f0Var) {
        this.f73500a = aVar;
        this.f73501b = f0Var;
    }

    private void a() {
        while (this.f73500a.hasNext()) {
            int iA = this.f73500a.a();
            T t10 = (T) this.f73500a.next();
            this.f73504e = t10;
            if (this.f73501b.a(iA, t10)) {
                this.f73502c = true;
                return;
            }
        }
        this.f73502c = false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73503d) {
            a();
            this.f73503d = true;
        }
        return this.f73502c;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.f73503d) {
            this.f73502c = hasNext();
        }
        if (!this.f73502c) {
            throw new NoSuchElementException();
        }
        this.f73503d = false;
        return this.f73504e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}