package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongConcat.java */
/* JADX INFO: loaded from: classes3.dex */
public class v0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.c f73452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73453c = true;

    public v0(g.c cVar, g.c cVar2) {
        this.f73451a = cVar;
        this.f73452b = cVar2;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return (this.f73453c ? this.f73451a : this.f73452b).b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f73453c) {
            if (this.f73451a.hasNext()) {
                return true;
            }
            this.f73453c = false;
        }
        return this.f73452b.hasNext();
    }
}