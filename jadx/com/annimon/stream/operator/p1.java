package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongTakeUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public class p1 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.r0 f73393e;

    public p1(g.c cVar, com.annimon.stream.function.r0 r0Var) {
        this.f73392d = cVar;
        this.f73393e = r0Var;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        boolean z10 = this.f73392d.hasNext() && !(this.f73193c && this.f73393e.a(this.f73191a));
        this.f73192b = z10;
        if (z10) {
            this.f73191a = this.f73392d.next().longValue();
        }
    }
}