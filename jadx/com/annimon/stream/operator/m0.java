package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntRangeClosed.java */
/* JADX INFO: loaded from: classes3.dex */
public class m0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f73357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73359c;

    public m0(int i10, int i11) {
        this.f73357a = i11;
        this.f73358b = i10;
        this.f73359c = i10 <= i11;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int i10 = this.f73358b;
        int i11 = this.f73357a;
        if (i10 >= i11) {
            this.f73359c = false;
            return i11;
        }
        this.f73358b = i10 + 1;
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73359c;
    }
}