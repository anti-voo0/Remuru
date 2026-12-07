package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongTakeWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class q1 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.r0 f73403e;

    public q1(g.c cVar, com.annimon.stream.function.r0 r0Var) {
        this.f73402d = cVar;
        this.f73403e = r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // com.annimon.stream.iterator.e.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void c() {
        boolean z10;
        if (this.f73402d.hasNext()) {
            com.annimon.stream.function.r0 r0Var = this.f73403e;
            long jLongValue = this.f73402d.next().longValue();
            this.f73191a = jLongValue;
            z10 = r0Var.a(jLongValue);
        }
        this.f73192b = z10;
    }
}