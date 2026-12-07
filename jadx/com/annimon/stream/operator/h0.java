package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntMapIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class h0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.b f73315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.g0 f73316b;

    public h0(f.b bVar, com.annimon.stream.function.g0 g0Var) {
        this.f73315a = bVar;
        this.f73316b = g0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73316b.a(this.f73315a.c(), this.f73315a.next().intValue());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73315a.hasNext();
    }
}