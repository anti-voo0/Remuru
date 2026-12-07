package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.p;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f75097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f75098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m1
    final Map<com.bumptech.glide.load.f, d> f75099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<p<?>> f75100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.a f75101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f75102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private volatile c f75103g;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0785a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0786a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f75104a;

            RunnableC0786a(Runnable runnable) {
                this.f75104a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f75104a.run();
            }
        }

        ThreadFactoryC0785a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@o0 Runnable runnable) {
            return new Thread(new RunnableC0786a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    @m1
    interface c {
        void a();
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    @m1
    static final class d extends WeakReference<p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.f f75107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f75108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        u<?> f75109c;

        d(@o0 com.bumptech.glide.load.f fVar, @o0 p<?> pVar, @o0 ReferenceQueue<? super p<?>> referenceQueue, boolean z10) {
            u<?> uVarD;
            super(pVar, referenceQueue);
            com.bumptech.glide.util.k.e(fVar, "Argument must not be null");
            this.f75107a = fVar;
            if (pVar.e() && z10) {
                uVarD = pVar.d();
                com.bumptech.glide.util.k.e(uVarD, "Argument must not be null");
            } else {
                uVarD = null;
            }
            this.f75109c = uVarD;
            this.f75108b = pVar.e();
        }

        void a() {
            this.f75109c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0785a()));
    }

    synchronized void a(com.bumptech.glide.load.f fVar, p<?> pVar) {
        d dVarPut = this.f75099c.put(fVar, new d(fVar, pVar, this.f75100d, this.f75097a));
        if (dVarPut != null) {
            dVarPut.a();
        }
    }

    void b() {
        while (!this.f75102f) {
            try {
                c((d) this.f75100d.remove());
                c cVar = this.f75103g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(@o0 d dVar) {
        u<?> uVar;
        synchronized (this) {
            this.f75099c.remove(dVar.f75107a);
            if (dVar.f75108b && (uVar = dVar.f75109c) != null) {
                this.f75101e.c(dVar.f75107a, new p<>(uVar, true, false, dVar.f75107a, this.f75101e));
            }
        }
    }

    synchronized void d(com.bumptech.glide.load.f fVar) {
        d dVarRemove = this.f75099c.remove(fVar);
        if (dVarRemove != null) {
            dVarRemove.a();
        }
    }

    @q0
    synchronized p<?> e(com.bumptech.glide.load.f fVar) {
        d dVar = this.f75099c.get(fVar);
        if (dVar == null) {
            return null;
        }
        p<?> pVar = dVar.get();
        if (pVar == null) {
            c(dVar);
        }
        return pVar;
    }

    @m1
    void f(c cVar) {
        this.f75103g = cVar;
    }

    void g(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f75101e = aVar;
            }
        }
    }

    @m1
    void h() {
        this.f75102f = true;
        Executor executor = this.f75098b;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.util.e.c((ExecutorService) executor);
        }
    }

    @m1
    a(boolean z10, Executor executor) {
        this.f75099c = new HashMap();
        this.f75100d = new ReferenceQueue<>();
        this.f75097a = z10;
        this.f75098b = executor;
        executor.execute(new b());
    }
}