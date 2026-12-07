package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntMapToLong.java */
/* JADX INFO: loaded from: classes3.dex */
public class j0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.m0 f73333b;

    public j0(g.b bVar, com.annimon.stream.function.m0 m0Var) {
        this.f73332a = bVar;
        this.f73333b = m0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73333b.a(this.f73332a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73332a.hasNext();
    }
}