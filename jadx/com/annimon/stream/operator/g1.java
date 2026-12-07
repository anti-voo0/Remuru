package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongMapToInt.java */
/* JADX INFO: loaded from: classes3.dex */
public class g1 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.u0 f73309b;

    public g1(g.c cVar, com.annimon.stream.function.u0 u0Var) {
        this.f73308a = cVar;
        this.f73309b = u0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73309b.a(this.f73308a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73308a.hasNext();
    }
}