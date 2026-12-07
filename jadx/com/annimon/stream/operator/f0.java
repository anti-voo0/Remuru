package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntLimit.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73300c = 0;

    public f0(g.b bVar, long j10) {
        this.f73298a = bVar;
        this.f73299b = j10;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        this.f73300c++;
        return this.f73298a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73300c < this.f73299b && this.f73298a.hasNext();
    }
}