package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: IntSkip.java */
/* JADX INFO: loaded from: classes3.dex */
public class q0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73401c = 0;

    public q0(g.b bVar, long j10) {
        this.f73399a = bVar;
        this.f73400b = j10;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        return this.f73399a.b();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f73399a.hasNext() && this.f73401c != this.f73400b) {
            this.f73399a.b();
            this.f73401c++;
        }
        return this.f73399a.hasNext();
    }
}