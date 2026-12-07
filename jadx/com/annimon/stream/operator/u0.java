package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: classes3.dex */
public class u0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f73443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73444b = 0;

    public u0(long[] jArr) {
        this.f73443a = jArr;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        long[] jArr = this.f73443a;
        int i10 = this.f73444b;
        this.f73444b = i10 + 1;
        return jArr[i10];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73444b < this.f73443a.length;
    }
}