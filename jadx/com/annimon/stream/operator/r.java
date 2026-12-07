package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleScanIdentity.java */
/* JADX INFO: loaded from: classes3.dex */
public class r extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f73408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.annimon.stream.function.i f73409f;

    public r(g.a aVar, double d10, com.annimon.stream.function.i iVar) {
        this.f73407d = aVar;
        this.f73408e = d10;
        this.f73409f = iVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        if (!this.f73187c) {
            this.f73186b = true;
            this.f73185a = this.f73408e;
            return;
        }
        boolean zHasNext = this.f73407d.hasNext();
        this.f73186b = zHasNext;
        if (zHasNext) {
            this.f73185a = this.f73409f.a(this.f73185a, this.f73407d.next().doubleValue());
        }
    }
}