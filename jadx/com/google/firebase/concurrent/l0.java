package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PausableScheduledExecutorServiceImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class l0 extends o implements k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0 f88350c;

    l0(g0 g0Var, ScheduledExecutorService scheduledExecutorService) {
        super(g0Var, scheduledExecutorService);
        this.f88350c = g0Var;
    }

    @Override // com.google.firebase.concurrent.e0
    public void Z3() {
        this.f88350c.Z3();
    }

    @Override // com.google.firebase.concurrent.e0
    public void pause() {
        this.f88350c.pause();
    }

    @Override // com.google.firebase.concurrent.e0
    public boolean q3() {
        return this.f88350c.q3();
    }

    @Override // com.google.firebase.concurrent.o, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.firebase.concurrent.o, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}