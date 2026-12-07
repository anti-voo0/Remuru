package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoublePeek.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.j f73379b;

    public o(g.a aVar, com.annimon.stream.function.j jVar) {
        this.f73378a = aVar;
        this.f73379b = jVar;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        double dB = this.f73378a.b();
        this.f73379b.c(dB);
        return dB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73378a.hasNext();
    }
}