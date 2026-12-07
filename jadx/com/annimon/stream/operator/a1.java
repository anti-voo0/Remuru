package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongGenerate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.s0 f73243a;

    public a1(com.annimon.stream.function.s0 s0Var) {
        this.f73243a = s0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73243a.a();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}