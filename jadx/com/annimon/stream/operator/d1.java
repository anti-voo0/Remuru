package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class d1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.v0 f73280b;

    public d1(g.c cVar, com.annimon.stream.function.v0 v0Var) {
        this.f73279a = cVar;
        this.f73280b = v0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73280b.a(this.f73279a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73279a.hasNext();
    }
}