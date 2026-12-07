package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongScanIdentity.java */
/* JADX INFO: loaded from: classes3.dex */
public class m1 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f73361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.annimon.stream.function.o0 f73362f;

    public m1(g.c cVar, long j10, com.annimon.stream.function.o0 o0Var) {
        this.f73360d = cVar;
        this.f73361e = j10;
        this.f73362f = o0Var;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        if (!this.f73193c) {
            this.f73192b = true;
            this.f73191a = this.f73361e;
            return;
        }
        boolean zHasNext = this.f73360d.hasNext();
        this.f73192b = zHasNext;
        if (zHasNext) {
            this.f73191a = this.f73362f.a(this.f73191a, this.f73360d.next().longValue());
        }
    }
}