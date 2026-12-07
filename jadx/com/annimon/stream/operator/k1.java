package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongSample.java */
/* JADX INFO: loaded from: classes3.dex */
public class k1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73344b;

    public k1(g.c cVar, int i10) {
        this.f73343a = cVar;
        this.f73344b = i10;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        long jB = this.f73343a.b();
        for (int i10 = 1; i10 < this.f73344b && this.f73343a.hasNext(); i10++) {
            this.f73343a.b();
        }
        return jB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73343a.hasNext();
    }
}