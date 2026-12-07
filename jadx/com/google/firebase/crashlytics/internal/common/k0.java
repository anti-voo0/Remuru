package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: OnDemandCounter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f88507a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f88508b = new AtomicInteger();

    public int a() {
        return this.f88508b.get();
    }

    public int b() {
        return this.f88507a.get();
    }

    public void c() {
        this.f88508b.getAndIncrement();
    }

    public void d() {
        this.f88507a.getAndIncrement();
    }

    public void e() {
        this.f88508b.set(0);
    }
}