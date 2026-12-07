package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntScanIdentity.java */
/* JADX INFO: loaded from: classes3.dex */
public class p0 extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f73390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.annimon.stream.function.g0 f73391f;

    public p0(g.b bVar, int i10, com.annimon.stream.function.g0 g0Var) {
        this.f73389d = bVar;
        this.f73390e = i10;
        this.f73391f = g0Var;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        if (!this.f73190c) {
            this.f73189b = true;
            this.f73188a = this.f73390e;
            return;
        }
        boolean zHasNext = this.f73389d.hasNext();
        this.f73189b = zHasNext;
        if (zHasNext) {
            this.f73188a = this.f73391f.a(this.f73188a, this.f73389d.next().intValue());
        }
    }
}