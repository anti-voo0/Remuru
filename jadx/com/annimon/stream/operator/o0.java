package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntScan.java */
/* JADX INFO: loaded from: classes3.dex */
public class o0 extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.g0 f73381e;

    public o0(g.b bVar, com.annimon.stream.function.g0 g0Var) {
        this.f73380d = bVar;
        this.f73381e = g0Var;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        boolean zHasNext = this.f73380d.hasNext();
        this.f73189b = zHasNext;
        if (zHasNext) {
            int iIntValue = this.f73380d.next().intValue();
            if (this.f73190c) {
                this.f73188a = this.f73381e.a(this.f73188a, iIntValue);
            } else {
                this.f73188a = iIntValue;
            }
        }
    }
}