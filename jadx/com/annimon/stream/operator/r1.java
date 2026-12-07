package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjArray.java */
/* JADX INFO: loaded from: classes3.dex */
public class r1<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T[] f73413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73414b = 0;

    public r1(T[] tArr) {
        this.f73413a = tArr;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        T[] tArr = this.f73413a;
        int i10 = this.f73414b;
        this.f73414b = i10 + 1;
        return tArr[i10];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73414b < this.f73413a.length;
    }
}