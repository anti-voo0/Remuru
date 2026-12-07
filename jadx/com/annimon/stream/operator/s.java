package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleSkip.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73421c = 0;

    public s(g.a aVar, long j10) {
        this.f73419a = aVar;
        this.f73420b = j10;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73419a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f73419a.hasNext() && this.f73421c != this.f73420b) {
            this.f73419a.b();
            this.f73421c++;
        }
        return this.f73419a.hasNext();
    }
}