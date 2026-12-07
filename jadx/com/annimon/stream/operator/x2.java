package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjZip.java */
/* JADX INFO: loaded from: classes3.dex */
public class x2<F, S, R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends F> f73478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator<? extends S> f73479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.annimon.stream.function.b<? super F, ? super S, ? extends R> f73480c;

    public x2(Iterator<? extends F> it, Iterator<? extends S> it2, com.annimon.stream.function.b<? super F, ? super S, ? extends R> bVar) {
        this.f73478a = it;
        this.f73479b = it2;
        this.f73480c = bVar;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return (R) this.f73480c.apply(this.f73478a.next(), this.f73479b.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73478a.hasNext() && this.f73479b.hasNext();
    }
}