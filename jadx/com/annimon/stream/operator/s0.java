package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntTakeUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public class s0 extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.j0 f73423e;

    public s0(g.b bVar, com.annimon.stream.function.j0 j0Var) {
        this.f73422d = bVar;
        this.f73423e = j0Var;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        boolean z10 = this.f73422d.hasNext() && !(this.f73190c && this.f73423e.a(this.f73188a));
        this.f73189b = z10;
        if (z10) {
            this.f73188a = this.f73422d.next().intValue();
        }
    }
}