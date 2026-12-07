package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Arrays;

/* JADX INFO: compiled from: LongSorted.java */
/* JADX INFO: loaded from: classes3.dex */
public class o1 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73383e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long[] f73384f;

    public o1(g.c cVar) {
        this.f73382d = cVar;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        if (!this.f73193c) {
            long[] jArrE = com.annimon.stream.internal.c.e(this.f73382d);
            this.f73384f = jArrE;
            Arrays.sort(jArrE);
        }
        int i10 = this.f73383e;
        long[] jArr = this.f73384f;
        boolean z10 = i10 < jArr.length;
        this.f73192b = z10;
        if (z10) {
            this.f73383e = i10 + 1;
            this.f73191a = jArr[i10];
        }
    }
}