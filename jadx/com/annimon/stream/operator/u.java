package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleTakeUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public class u extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.l f73442e;

    public u(g.a aVar, com.annimon.stream.function.l lVar) {
        this.f73441d = aVar;
        this.f73442e = lVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        boolean z10 = this.f73441d.hasNext() && !(this.f73187c && this.f73442e.a(this.f73185a));
        this.f73186b = z10;
        if (z10) {
            this.f73185a = this.f73441d.next().doubleValue();
        }
    }
}