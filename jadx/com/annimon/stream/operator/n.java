package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleMapToObj.java */
/* JADX INFO: loaded from: classes3.dex */
public class n<R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.k<? extends R> f73370b;

    public n(g.a aVar, com.annimon.stream.function.k<? extends R> kVar) {
        this.f73369a = aVar;
        this.f73370b = kVar;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return this.f73370b.a(this.f73369a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73369a.hasNext();
    }
}