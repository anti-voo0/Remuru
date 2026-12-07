package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: compiled from: ExecutionList.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s1 f85094c = new s1(q0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.a("this")
    @tb.a
    private a f85095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.a("this")
    private boolean f85096b;

    /* JADX INFO: compiled from: ExecutionList.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f85097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f85098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        a f85099c;

        a(Runnable runnable, Executor executor, @tb.a a next) {
            this.f85097a = runnable;
            this.f85098b = executor;
            this.f85099c = next;
        }
    }

    private static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f85094c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public void a(Runnable runnable, Executor executor) {
        com.google.common.base.j0.F(runnable, "Runnable was null.");
        com.google.common.base.j0.F(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.f85096b) {
                    c(runnable, executor);
                } else {
                    this.f85095a = new a(runnable, executor, this.f85095a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this) {
            try {
                if (this.f85096b) {
                    return;
                }
                this.f85096b = true;
                a aVar = this.f85095a;
                a aVar2 = null;
                this.f85095a = null;
                while (aVar != null) {
                    a aVar3 = aVar.f85099c;
                    aVar.f85099c = aVar2;
                    aVar2 = aVar;
                    aVar = aVar3;
                }
                while (aVar2 != null) {
                    c(aVar2.f85097a, aVar2.f85098b);
                    aVar2 = aVar2.f85099c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}