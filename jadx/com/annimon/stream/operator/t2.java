package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjTakeUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public class t2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.z0<? super T> f73440e;

    public t2(Iterator<? extends T> it, com.annimon.stream.function.z0<? super T> z0Var) {
        this.f73439d = it;
        this.f73440e = z0Var;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        boolean z10 = this.f73439d.hasNext() && !(this.f73184c && this.f73440e.test(this.f73182a));
        this.f73183b = z10;
        if (z10) {
            this.f73182a = this.f73439d.next();
        }
    }
}