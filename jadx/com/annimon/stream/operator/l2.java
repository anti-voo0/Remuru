package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjMapToLong.java */
/* JADX INFO: loaded from: classes3.dex */
public class l2<T> extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.u1<? super T> f73354b;

    public l2(Iterator<? extends T> it, com.annimon.stream.function.u1<? super T> u1Var) {
        this.f73353a = it;
        this.f73354b = u1Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73354b.a(this.f73353a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73353a.hasNext();
    }
}