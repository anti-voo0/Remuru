package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongPeek.java */
/* JADX INFO: loaded from: classes3.dex */
public class i1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.p0 f73327b;

    public i1(g.c cVar, com.annimon.stream.function.p0 p0Var) {
        this.f73326a = cVar;
        this.f73327b = p0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        long jB = this.f73326a.b();
        this.f73327b.b(jB);
        return jB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73326a.hasNext();
    }
}