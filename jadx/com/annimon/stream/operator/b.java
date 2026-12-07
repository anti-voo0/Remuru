package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: DoubleConcat.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.a f73249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73250c = true;

    public b(g.a aVar, g.a aVar2) {
        this.f73248a = aVar;
        this.f73249b = aVar2;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        return (this.f73250c ? this.f73248a : this.f73249b).b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f73250c) {
            if (this.f73248a.hasNext()) {
                return true;
            }
            this.f73250c = false;
        }
        return this.f73249b.hasNext();
    }
}