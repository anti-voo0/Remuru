package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleScan.java */
/* JADX INFO: loaded from: classes3.dex */
public class q extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.i f73398e;

    public q(g.a aVar, com.annimon.stream.function.i iVar) {
        this.f73397d = aVar;
        this.f73398e = iVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        boolean zHasNext = this.f73397d.hasNext();
        this.f73186b = zHasNext;
        if (zHasNext) {
            double dB = this.f73397d.b();
            if (this.f73187c) {
                this.f73185a = this.f73398e.a(this.f73185a, dB);
            } else {
                this.f73185a = dB;
            }
        }
    }
}