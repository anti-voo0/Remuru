package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjIterate.java */
/* JADX INFO: loaded from: classes3.dex */
public class f2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.v1<T> f73303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f73304b;

    public f2(T t10, com.annimon.stream.function.v1<T> v1Var) {
        this.f73303a = v1Var;
        this.f73304b = t10;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        T t10 = this.f73304b;
        this.f73304b = (T) this.f73303a.apply(t10);
        return t10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}