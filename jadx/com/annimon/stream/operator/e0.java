package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntIterate.java */
/* JADX INFO: loaded from: classes3.dex */
public class e0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.n0 f73289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73290b;

    public e0(int i10, com.annimon.stream.function.n0 n0Var) {
        this.f73289a = n0Var;
        this.f73290b = i10;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        int i10 = this.f73290b;
        this.f73290b = this.f73289a.applyAsInt(i10);
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}