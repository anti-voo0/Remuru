package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntDropWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class z extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.b f73494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.j0 f73495e;

    public z(g.b bVar, com.annimon.stream.function.j0 j0Var) {
        this.f73494d = bVar;
        this.f73495e = j0Var;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        int iIntValue;
        if (!this.f73190c) {
            do {
                boolean zHasNext = this.f73494d.hasNext();
                this.f73189b = zHasNext;
                if (zHasNext) {
                    iIntValue = this.f73494d.next().intValue();
                    this.f73188a = iIntValue;
                }
            } while (this.f73495e.a(iIntValue));
            return;
        }
        boolean z10 = this.f73189b && this.f73494d.hasNext();
        this.f73189b = z10;
        if (z10) {
            this.f73188a = this.f73494d.next().intValue();
        }
    }
}