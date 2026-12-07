package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleSample.java */
/* JADX INFO: loaded from: classes3.dex */
public class p extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73388b;

    public p(g.a aVar, int i10) {
        this.f73387a = aVar;
        this.f73388b = i10;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        double dB = this.f73387a.b();
        for (int i10 = 1; i10 < this.f73388b && this.f73387a.hasNext(); i10++) {
            this.f73387a.b();
        }
        return dB;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73387a.hasNext();
    }
}