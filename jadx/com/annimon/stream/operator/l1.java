package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongScan.java */
/* JADX INFO: loaded from: classes3.dex */
public class l1 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.o0 f73352e;

    public l1(g.c cVar, com.annimon.stream.function.o0 o0Var) {
        this.f73351d = cVar;
        this.f73352e = o0Var;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        boolean zHasNext = this.f73351d.hasNext();
        this.f73192b = zHasNext;
        if (zHasNext) {
            long jB = this.f73351d.b();
            if (this.f73193c) {
                this.f73191a = this.f73352e.a(this.f73191a, jB);
            } else {
                this.f73191a = jB;
            }
        }
    }
}