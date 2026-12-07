package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntConcat.java */
/* JADX INFO: loaded from: classes3.dex */
public class y extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.b f73482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73483c = true;

    public y(g.b bVar, g.b bVar2) {
        this.f73481a = bVar;
        this.f73482b = bVar2;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return (this.f73483c ? this.f73481a : this.f73482b).b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f73483c) {
            if (this.f73481a.hasNext()) {
                return true;
            }
            this.f73483c = false;
        }
        return this.f73482b.hasNext();
    }
}