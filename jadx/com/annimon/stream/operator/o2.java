package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjScan.java */
/* JADX INFO: loaded from: classes3.dex */
public class o2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.b<T, T, T> f73386e;

    public o2(Iterator<? extends T> it, com.annimon.stream.function.b<T, T, T> bVar) {
        this.f73385d = it;
        this.f73386e = bVar;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        boolean zHasNext = this.f73385d.hasNext();
        this.f73183b = zHasNext;
        if (zHasNext) {
            T next = this.f73385d.next();
            if (this.f73184c) {
                this.f73182a = this.f73386e.apply(this.f73182a, next);
            } else {
                this.f73182a = next;
            }
        }
    }
}