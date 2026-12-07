package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleLimit.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73323c = 0;

    public i(g.a aVar, long j10) {
        this.f73321a = aVar;
        this.f73322b = j10;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        this.f73323c++;
        return this.f73321a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73323c < this.f73322b && this.f73321a.hasNext();
    }
}