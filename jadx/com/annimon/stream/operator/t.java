package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Arrays;

/* JADX INFO: compiled from: DoubleSorted.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73432e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double[] f73433f;

    public t(g.a aVar) {
        this.f73431d = aVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        if (!this.f73187c) {
            double[] dArrB = com.annimon.stream.internal.c.b(this.f73431d);
            this.f73433f = dArrB;
            Arrays.sort(dArrB);
        }
        int i10 = this.f73432e;
        double[] dArr = this.f73433f;
        boolean z10 = i10 < dArr.length;
        this.f73186b = z10;
        if (z10) {
            this.f73432e = i10 + 1;
            this.f73185a = dArr[i10];
        }
    }
}