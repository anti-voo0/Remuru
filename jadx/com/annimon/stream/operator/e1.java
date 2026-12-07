package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongMapIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class e1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.c f73291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.e0 f73292b;

    public e1(f.c cVar, com.annimon.stream.function.e0 e0Var) {
        this.f73291a = cVar;
        this.f73292b = e0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73292b.a(this.f73291a.c(), this.f73291a.next().longValue());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73291a.hasNext();
    }
}