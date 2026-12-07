package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class g0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.n0 f73307b;

    public g0(g.b bVar, com.annimon.stream.function.n0 n0Var) {
        this.f73306a = bVar;
        this.f73307b = n0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73307b.applyAsInt(this.f73306a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73306a.hasNext();
    }
}