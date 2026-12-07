package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongLimit.java */
/* JADX INFO: loaded from: classes3.dex */
public class c1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73269c = 0;

    public c1(g.c cVar, long j10) {
        this.f73267a = cVar;
        this.f73268b = j10;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        this.f73269c++;
        return this.f73267a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73269c < this.f73268b && this.f73267a.hasNext();
    }
}