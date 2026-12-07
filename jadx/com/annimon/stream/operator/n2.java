package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjPeek.java */
/* JADX INFO: loaded from: classes3.dex */
public class n2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.h<? super T> f73377b;

    public n2(Iterator<? extends T> it, com.annimon.stream.function.h<? super T> hVar) {
        this.f73376a = it;
        this.f73377b = hVar;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        T next = this.f73376a.next();
        this.f73377b.accept(next);
        return next;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73376a.hasNext();
    }
}