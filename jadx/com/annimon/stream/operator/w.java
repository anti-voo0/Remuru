package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntArray.java */
/* JADX INFO: loaded from: classes3.dex */
public class w extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f73459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73460b = 0;

    public w(int[] iArr) {
        this.f73459a = iArr;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int[] iArr = this.f73459a;
        int i10 = this.f73460b;
        this.f73460b = i10 + 1;
        return iArr[i10];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73460b < this.f73459a.length;
    }
}