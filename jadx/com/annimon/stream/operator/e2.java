package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjGenerate.java */
/* JADX INFO: loaded from: classes3.dex */
public class e2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.a1<T> f73293a;

    public e2(com.annimon.stream.function.a1<T> a1Var) {
        this.f73293a = a1Var;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        return (T) this.f73293a.get();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}