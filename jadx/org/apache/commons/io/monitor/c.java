package org.apache.commons.io.monitor;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: FileAlterationMonitor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f116268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f116269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f116270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ThreadFactory f116271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f116272e;

    public c() {
        this(10000L);
    }

    public void a(d dVar) {
        if (dVar != null) {
            this.f116269b.add(dVar);
        }
    }

    public long b() {
        return this.f116268a;
    }

    public Iterable<d> c() {
        return this.f116269b;
    }

    public void d(d dVar) {
        if (dVar != null) {
            while (this.f116269b.remove(dVar)) {
            }
        }
    }

    public synchronized void e(ThreadFactory threadFactory) {
        this.f116271d = threadFactory;
    }

    public synchronized void f() throws Exception {
        try {
            if (this.f116272e) {
                throw new IllegalStateException("Monitor is already running");
            }
            Iterator<d> it = this.f116269b.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
            this.f116272e = true;
            ThreadFactory threadFactory = this.f116271d;
            if (threadFactory != null) {
                this.f116270c = threadFactory.newThread(this);
            } else {
                this.f116270c = new Thread(this);
            }
            this.f116270c.start();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void g() throws Exception {
        h(this.f116268a);
    }

    public synchronized void h(long j10) throws Exception {
        if (!this.f116272e) {
            throw new IllegalStateException("Monitor is not running");
        }
        this.f116272e = false;
        try {
            this.f116270c.join(j10);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        Iterator<d> it = this.f116269b.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f116272e) {
            Iterator<d> it = this.f116269b.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            if (!this.f116272e) {
                return;
            } else {
                try {
                    Thread.sleep(this.f116268a);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public c(long j10) {
        this.f116269b = new CopyOnWriteArrayList();
        this.f116270c = null;
        this.f116272e = false;
        this.f116268a = j10;
    }

    public c(long j10, d... dVarArr) {
        this(j10);
        if (dVarArr != null) {
            for (d dVar : dVarArr) {
                a(dVar);
            }
        }
    }
}