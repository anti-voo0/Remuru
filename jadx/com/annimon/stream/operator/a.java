package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleArray.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f73236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73237b = 0;

    public a(double[] dArr) {
        this.f73236a = dArr;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        double[] dArr = this.f73236a;
        int i10 = this.f73237b;
        this.f73237b = i10 + 1;
        return dArr[i10];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73237b < this.f73236a.length;
    }
}