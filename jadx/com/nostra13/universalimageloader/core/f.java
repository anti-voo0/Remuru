package com.nostra13.universalimageloader.core;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: ImageLoaderEngine.java */
/* JADX INFO: loaded from: classes5.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f93304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f93305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f93306c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, String> f93308e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, ReentrantLock> f93309f = new WeakHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f93310g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f93311h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f93312i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f93313j = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f93307d = com.nostra13.universalimageloader.core.a.i();

    /* JADX INFO: compiled from: ImageLoaderEngine.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f93314a;

        a(h hVar) {
            this.f93314a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = f.this.f93304a.f93269o.get(this.f93314a.f93341i);
            boolean z10 = file != null && file.exists();
            f.this.m();
            if (z10) {
                f.this.f93306c.execute(this.f93314a);
            } else {
                f.this.f93305b.execute(this.f93314a);
            }
        }
    }

    f(e eVar) {
        this.f93304a = eVar;
        this.f93305b = eVar.f93261g;
        this.f93306c = eVar.f93262h;
    }

    private Executor e() {
        e eVar = this.f93304a;
        return com.nostra13.universalimageloader.core.a.c(eVar.f93265k, eVar.f93266l, eVar.f93267m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (!this.f93304a.f93263i && ((ExecutorService) this.f93305b).isShutdown()) {
            this.f93305b = e();
        }
        if (this.f93304a.f93264j || !((ExecutorService) this.f93306c).isShutdown()) {
            return;
        }
        this.f93306c = e();
    }

    void d(com.nostra13.universalimageloader.core.imageaware.a aVar) {
        this.f93308e.remove(Integer.valueOf(aVar.getId()));
    }

    void f(boolean z10) {
        this.f93311h.set(z10);
    }

    void g(Runnable runnable) {
        this.f93307d.execute(runnable);
    }

    String h(com.nostra13.universalimageloader.core.imageaware.a aVar) {
        return this.f93308e.get(Integer.valueOf(aVar.getId()));
    }

    ReentrantLock i(String str) {
        ReentrantLock reentrantLock = this.f93309f.get(str);
        if (reentrantLock != null) {
            return reentrantLock;
        }
        ReentrantLock reentrantLock2 = new ReentrantLock();
        this.f93309f.put(str, reentrantLock2);
        return reentrantLock2;
    }

    AtomicBoolean j() {
        return this.f93310g;
    }

    Object k() {
        return this.f93313j;
    }

    void l(boolean z10) {
        this.f93312i.set(z10);
    }

    boolean n() {
        return this.f93311h.get();
    }

    boolean o() {
        return this.f93312i.get();
    }

    void p() {
        this.f93310g.set(true);
    }

    void q(com.nostra13.universalimageloader.core.imageaware.a aVar, String str) {
        this.f93308e.put(Integer.valueOf(aVar.getId()), str);
    }

    void r() {
        this.f93310g.set(false);
        synchronized (this.f93313j) {
            this.f93313j.notifyAll();
        }
    }

    void s() {
        if (!this.f93304a.f93263i) {
            ((ExecutorService) this.f93305b).shutdownNow();
        }
        if (!this.f93304a.f93264j) {
            ((ExecutorService) this.f93306c).shutdownNow();
        }
        this.f93308e.clear();
        this.f93309f.clear();
    }

    void t(h hVar) {
        this.f93307d.execute(new a(hVar));
    }

    void u(i iVar) {
        m();
        this.f93306c.execute(iVar);
    }
}