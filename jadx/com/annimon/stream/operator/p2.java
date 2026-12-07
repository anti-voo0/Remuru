package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjScanIdentity.java */
/* JADX INFO: loaded from: classes3.dex */
public class p2<T, R> extends com.annimon.stream.iterator.c<R> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final R f73395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.annimon.stream.function.b<? super R, ? super T, ? extends R> f73396f;

    public p2(Iterator<? extends T> it, R r10, com.annimon.stream.function.b<? super R, ? super T, ? extends R> bVar) {
        this.f73394d = it;
        this.f73395e = r10;
        this.f73396f = bVar;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        if (!this.f73184c) {
            this.f73183b = true;
            this.f73182a = this.f73395e;
            return;
        }
        boolean zHasNext = this.f73394d.hasNext();
        this.f73183b = zHasNext;
        if (zHasNext) {
            this.f73182a = this.f73396f.apply(this.f73182a, this.f73394d.next());
        }
    }
}