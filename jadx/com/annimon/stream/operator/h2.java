package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class h2<T, R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends R> f73320b;

    public h2(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends R> qVar) {
        this.f73319a = it;
        this.f73320b = qVar;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return (R) this.f73320b.apply(this.f73319a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73319a.hasNext();
    }
}