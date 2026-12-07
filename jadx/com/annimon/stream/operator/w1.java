package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjDropWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class w1<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.z0<? super T> f73464e;

    public w1(Iterator<? extends T> it, com.annimon.stream.function.z0<? super T> z0Var) {
        this.f73463d = it;
        this.f73464e = z0Var;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        T next;
        if (!this.f73184c) {
            do {
                boolean zHasNext = this.f73463d.hasNext();
                this.f73183b = zHasNext;
                if (zHasNext) {
                    next = this.f73463d.next();
                    this.f73182a = next;
                }
            } while (this.f73464e.test(next));
            return;
        }
        boolean z10 = this.f73183b && this.f73463d.hasNext();
        this.f73183b = z10;
        if (z10) {
            this.f73182a = this.f73463d.next();
        }
    }
}