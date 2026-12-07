package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleIterate.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.p f73313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f73314b;

    public h(double d10, com.annimon.stream.function.p pVar) {
        this.f73313a = pVar;
        this.f73314b = d10;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        double d10 = this.f73314b;
        this.f73314b = this.f73313a.applyAsDouble(d10);
        return d10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}