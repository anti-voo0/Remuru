package com.google.firebase.concurrent;

import androidx.annotation.m1;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: PausableExecutorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
final class f0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f88321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f88322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m1
    final LinkedBlockingQueue<Runnable> f88323c = new LinkedBlockingQueue<>();

    f0(boolean z10, Executor executor) {
        this.f88321a = z10;
        this.f88322b = executor;
    }

    private void a() {
        if (this.f88321a) {
            return;
        }
        Runnable runnablePoll = this.f88323c.poll();
        while (runnablePoll != null) {
            this.f88322b.execute(runnablePoll);
            runnablePoll = !this.f88321a ? this.f88323c.poll() : null;
        }
    }

    @Override // com.google.firebase.concurrent.e0
    public void Z3() {
        this.f88321a = false;
        a();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f88323c.offer(runnable);
        a();
    }

    @Override // com.google.firebase.concurrent.e0
    public void pause() {
        this.f88321a = true;
    }

    @Override // com.google.firebase.concurrent.e0
    public boolean q3() {
        return this.f88321a;
    }
}