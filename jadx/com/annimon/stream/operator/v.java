package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleTakeWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class v extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.l f73450e;

    public v(g.a aVar, com.annimon.stream.function.l lVar) {
        this.f73449d = aVar;
        this.f73450e = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // com.annimon.stream.iterator.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void c() {
        boolean z10;
        if (this.f73449d.hasNext()) {
            com.annimon.stream.function.l lVar = this.f73450e;
            double dDoubleValue = this.f73449d.next().doubleValue();
            this.f73185a = dDoubleValue;
            z10 = lVar.a(dDoubleValue);
        }
        this.f73186b = z10;
    }
}