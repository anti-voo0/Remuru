package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleMapToLong.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.o f73356b;

    public m(g.a aVar, com.annimon.stream.function.o oVar) {
        this.f73355a = aVar;
        this.f73356b = oVar;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73356b.a(this.f73355a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73355a.hasNext();
    }
}