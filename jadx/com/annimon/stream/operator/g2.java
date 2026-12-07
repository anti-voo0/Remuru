package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjLimit.java */
/* JADX INFO: loaded from: classes3.dex */
public class g2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73312c = 0;

    public g2(Iterator<? extends T> it, long j10) {
        this.f73310a = it;
        this.f73311b = j10;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        this.f73312c++;
        return this.f73310a.next();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73312c < this.f73311b && this.f73310a.hasNext();
    }
}