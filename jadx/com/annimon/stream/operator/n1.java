package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongSkip.java */
/* JADX INFO: loaded from: classes3.dex */
public class n1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73375c = 0;

    public n1(g.c cVar, long j10) {
        this.f73373a = cVar;
        this.f73374b = j10;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        return this.f73373a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f73373a.hasNext() && this.f73375c != this.f73374b) {
            this.f73373a.b();
            this.f73375c++;
        }
        return this.f73373a.hasNext();
    }
}