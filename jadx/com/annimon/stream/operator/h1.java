package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongMapToObj.java */
/* JADX INFO: loaded from: classes3.dex */
public class h1<R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.q0<? extends R> f73318b;

    public h1(g.c cVar, com.annimon.stream.function.q0<? extends R> q0Var) {
        this.f73317a = cVar;
        this.f73318b = q0Var;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return (R) this.f73318b.a(this.f73317a.b());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73317a.hasNext();
    }
}