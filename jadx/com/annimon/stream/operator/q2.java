package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjSkip.java */
/* JADX INFO: loaded from: classes3.dex */
public class q2<T> extends com.annimon.stream.iterator.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f73406c = 0;

    public q2(Iterator<? extends T> it, long j10) {
        this.f73404a = it;
        this.f73405b = j10;
    }

    @Override // com.annimon.stream.iterator.d
    public T a() {
        return this.f73404a.next();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f73406c < this.f73405b) {
            if (!this.f73404a.hasNext()) {
                return false;
            }
            this.f73404a.next();
            this.f73406c++;
        }
        return this.f73404a.hasNext();
    }
}