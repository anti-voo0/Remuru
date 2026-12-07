package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntTakeWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class t0 extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.j0 f73435e;

    public t0(g.b bVar, com.annimon.stream.function.j0 j0Var) {
        this.f73434d = bVar;
        this.f73435e = j0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // com.annimon.stream.iterator.e.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void c() {
        boolean z10;
        if (this.f73434d.hasNext()) {
            com.annimon.stream.function.j0 j0Var = this.f73435e;
            int iIntValue = this.f73434d.next().intValue();
            this.f73188a = iIntValue;
            z10 = j0Var.a(iIntValue);
        }
        this.f73189b = z10;
    }
}