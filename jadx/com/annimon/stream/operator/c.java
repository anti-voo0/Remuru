package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleDropWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.a f73261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.l f73262e;

    public c(g.a aVar, com.annimon.stream.function.l lVar) {
        this.f73261d = aVar;
        this.f73262e = lVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        double dDoubleValue;
        if (!this.f73187c) {
            do {
                boolean zHasNext = this.f73261d.hasNext();
                this.f73186b = zHasNext;
                if (zHasNext) {
                    dDoubleValue = this.f73261d.next().doubleValue();
                    this.f73185a = dDoubleValue;
                }
            } while (this.f73262e.a(dDoubleValue));
            return;
        }
        boolean z10 = this.f73186b && this.f73261d.hasNext();
        this.f73186b = z10;
        if (z10) {
            this.f73185a = this.f73261d.next().doubleValue();
        }
    }
}