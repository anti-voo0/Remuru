package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntMapToDouble.java */
/* JADX INFO: loaded from: classes3.dex */
public class i0 extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.l0 f73325b;

    public i0(g.b bVar, com.annimon.stream.function.l0 l0Var) {
        this.f73324a = bVar;
        this.f73325b = l0Var;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73325b.a(this.f73324a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73324a.hasNext();
    }
}