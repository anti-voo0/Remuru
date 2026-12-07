package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjMapToDouble.java */
/* JADX INFO: loaded from: classes3.dex */
public class j2<T> extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.s1<? super T> f73338b;

    public j2(Iterator<? extends T> it, com.annimon.stream.function.s1<? super T> s1Var) {
        this.f73337a = it;
        this.f73338b = s1Var;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73338b.a(this.f73337a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73337a.hasNext();
    }
}