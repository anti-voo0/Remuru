package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.p f73331b;

    public j(g.a aVar, com.annimon.stream.function.p pVar) {
        this.f73330a = aVar;
        this.f73331b = pVar;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73331b.applyAsDouble(this.f73330a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73330a.hasNext();
    }
}