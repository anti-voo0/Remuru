package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntPeek.java */
/* JADX INFO: loaded from: classes3.dex */
public class l0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.h0 f73350b;

    public l0(g.b bVar, com.annimon.stream.function.h0 h0Var) {
        this.f73349a = bVar;
        this.f73350b = h0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int iB = this.f73349a.b();
        this.f73350b.accept(iB);
        return iB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73349a.hasNext();
    }
}