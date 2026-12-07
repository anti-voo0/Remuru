package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleMapToInt.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.n f73348b;

    public l(g.a aVar, com.annimon.stream.function.n nVar) {
        this.f73347a = aVar;
        this.f73348b = nVar;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73348b.a(this.f73347a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73347a.hasNext();
    }
}