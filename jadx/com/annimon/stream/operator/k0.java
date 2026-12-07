package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntMapToObj.java */
/* JADX INFO: loaded from: classes3.dex */
public class k0<R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.i0<? extends R> f73342b;

    public k0(g.b bVar, com.annimon.stream.function.i0<? extends R> i0Var) {
        this.f73341a = bVar;
        this.f73342b = i0Var;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return (R) this.f73342b.apply(this.f73341a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73341a.hasNext();
    }
}