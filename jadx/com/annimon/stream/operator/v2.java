package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjTakeWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public class v2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.z0<? super T> f73458e;

    public v2(Iterator<? extends T> it, com.annimon.stream.function.z0<? super T> z0Var) {
        this.f73457d = it;
        this.f73458e = z0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // com.annimon.stream.iterator.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void a() {
        boolean z10;
        if (this.f73457d.hasNext()) {
            com.annimon.stream.function.z0<? super T> z0Var = this.f73458e;
            T next = this.f73457d.next();
            this.f73182a = next;
            z10 = z0Var.test(next);
        }
        this.f73183b = z10;
    }
}