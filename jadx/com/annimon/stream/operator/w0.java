package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongDropWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class w0 extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g.c f73461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.r0 f73462e;

    public w0(g.c cVar, com.annimon.stream.function.r0 r0Var) {
        this.f73461d = cVar;
        this.f73462e = r0Var;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        long jLongValue;
        if (!this.f73193c) {
            do {
                boolean zHasNext = this.f73461d.hasNext();
                this.f73192b = zHasNext;
                if (zHasNext) {
                    jLongValue = this.f73461d.next().longValue();
                    this.f73191a = jLongValue;
                }
            } while (this.f73462e.a(jLongValue));
            return;
        }
        boolean z10 = this.f73192b && this.f73461d.hasNext();
        this.f73192b = z10;
        if (z10) {
            this.f73191a = this.f73461d.next().longValue();
        }
    }
}