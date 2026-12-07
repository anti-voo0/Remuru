package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Arrays;

/* JADX INFO: compiled from: IntSorted.java */
/* JADX INFO: loaded from: classes3.dex */
public class r0 extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73411e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f73412f;

    public r0(g.b bVar) {
        this.f73410d = bVar;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        if (!this.f73190c) {
            int[] iArrC = com.annimon.stream.internal.c.c(this.f73410d);
            this.f73412f = iArrC;
            Arrays.sort(iArrC);
        }
        int i10 = this.f73411e;
        int[] iArr = this.f73412f;
        boolean z10 = i10 < iArr.length;
        this.f73189b = z10;
        if (z10) {
            this.f73411e = i10 + 1;
            this.f73188a = iArr[i10];
        }
    }
}