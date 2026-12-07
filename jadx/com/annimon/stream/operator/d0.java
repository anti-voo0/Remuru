package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntGenerate.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.annimon.stream.function.k0 f73278a;

    public d0(com.annimon.stream.function.k0 k0Var) {
        this.f73278a = k0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73278a.a();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }
}