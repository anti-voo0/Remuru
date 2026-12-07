package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: LongRangeClosed.java */
/* JADX INFO: loaded from: classes3.dex */
public class j1 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f73334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f73335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73336c;

    public j1(long j10, long j11) {
        this.f73334a = j11;
        this.f73335b = j10;
        this.f73336c = j10 <= j11;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        long j10 = this.f73335b;
        long j11 = this.f73334a;
        if (j10 >= j11) {
            this.f73336c = false;
            return j11;
        }
        this.f73335b = 1 + j10;
        return j10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73336c;
    }
}