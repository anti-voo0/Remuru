package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongMapToDouble.java */
/* JADX INFO: loaded from: classes3.dex */
public class f1 extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.t0 f73302b;

    public f1(g.c cVar, com.annimon.stream.function.t0 t0Var) {
        this.f73301a = cVar;
        this.f73302b = t0Var;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73302b.a(this.f73301a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73301a.hasNext();
    }
}