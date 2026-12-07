package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
class q implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f77552a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f77553a;

        a(Runnable runnable) {
            this.f77553a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f77553a.run();
            } catch (Exception e10) {
                g5.a.f("Executor", "Background execution failure.", e10);
            }
        }
    }

    q(Executor executor) {
        this.f77552a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f77552a.execute(new a(runnable));
    }
}