package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjMapIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class i2<T, R> extends com.annimon.stream.iterator.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.iterator.a<? extends T> f73328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.x<? super T, ? extends R> f73329b;

    public i2(com.annimon.stream.iterator.a<? extends T> aVar, com.annimon.stream.function.x<? super T, ? extends R> xVar) {
        this.f73328a = aVar;
        this.f73329b = xVar;
    }

    @Override // com.annimon.stream.iterator.d
    public R a() {
        return (R) this.f73329b.a(this.f73328a.a(), this.f73328a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73328a.hasNext();
    }
}