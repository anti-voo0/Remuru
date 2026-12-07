package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleMapIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f73339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.w f73340b;

    public k(f.a aVar, com.annimon.stream.function.w wVar) {
        this.f73339a = aVar;
        this.f73340b = wVar;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return this.f73340b.a(this.f73339a.c(), this.f73339a.next().doubleValue());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73339a.hasNext();
    }
}