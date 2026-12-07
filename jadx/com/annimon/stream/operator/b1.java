package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongIterate.java */
/* JADX INFO: loaded from: classes3.dex */
public class b1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.v0 f73256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f73257b;

    public b1(long j10, com.annimon.stream.function.v0 v0Var) {
        this.f73256a = v0Var;
        this.f73257b = j10;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        long j10 = this.f73257b;
        this.f73257b = this.f73256a.a(j10);
        return j10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}