package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntSample.java */
/* JADX INFO: loaded from: classes3.dex */
public class n0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73372b;

    public n0(g.b bVar, int i10) {
        this.f73371a = bVar;
        this.f73372b = i10;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int iB = this.f73371a.b();
        for (int i10 = 1; i10 < this.f73372b && this.f73371a.hasNext(); i10++) {
            this.f73371a.b();
        }
        return iB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73371a.hasNext();
    }
}