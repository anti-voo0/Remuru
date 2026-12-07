package com.loc;

import com.loc.cu;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: BasePool.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ThreadPoolExecutor f91917a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<cu, Future<?>> f91919c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected cu.a f91918b = new cu.a() { // from class: com.loc.cv.1
        @Override // com.loc.cu.a
        public final void a(cu cuVar) {
            cv.this.a(cuVar);
        }
    };

    private synchronized boolean c(cu cuVar) {
        boolean zContainsKey;
        try {
            zContainsKey = this.f91919c.containsKey(cuVar);
        } catch (Throwable th) {
            aw.b(th, "TPool", "contain");
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }

    protected final synchronized void a(cu cuVar) {
        try {
            this.f91919c.remove(cuVar);
        } catch (Throwable th) {
            aw.b(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    public final Executor b() {
        return this.f91917a;
    }

    private synchronized void a(cu cuVar, Future<?> future) {
        try {
            this.f91919c.put(cuVar, future);
        } catch (Throwable th) {
            aw.b(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    public final void b(cu cuVar) {
        ThreadPoolExecutor threadPoolExecutor;
        if (c(cuVar) || (threadPoolExecutor = this.f91917a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        cuVar.f91916e = this.f91918b;
        try {
            Future<?> futureSubmit = this.f91917a.submit(cuVar);
            if (futureSubmit == null) {
                return;
            }
            a(cuVar, futureSubmit);
        } catch (RejectedExecutionException e10) {
            aw.b(e10, "TPool", "addTask");
        }
    }
}