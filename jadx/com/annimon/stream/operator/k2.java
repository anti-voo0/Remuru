package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjMapToInt.java */
/* JADX INFO: loaded from: classes3.dex */
public class k2<T> extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.t1<? super T> f73346b;

    public k2(Iterator<? extends T> it, com.annimon.stream.function.t1<? super T> t1Var) {
        this.f73345a = it;
        this.f73346b = t1Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73346b.applyAsInt(this.f73345a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73345a.hasNext();
    }
}