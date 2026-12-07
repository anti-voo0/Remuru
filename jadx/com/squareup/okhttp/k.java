package com.squareup.okhttp;

import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConnectionPool.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f95186g = 300000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final k f95187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ boolean f95188i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f95189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f95190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f95191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f95192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<com.squareup.okhttp.internal.io.b> f95193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final com.squareup.okhttp.internal.i f95194f;

    /* JADX INFO: compiled from: ConnectionPool.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long jA = k.this.a(System.nanoTime());
                if (jA == -1) {
                    return;
                }
                if (jA > 0) {
                    long j10 = jA / 1000000;
                    long j11 = jA - (1000000 * j10);
                    synchronized (k.this) {
                        try {
                            k.this.wait(j10, (int) j11);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static {
        String property = System.getProperty("http.keepAlive");
        String property2 = System.getProperty("http.keepAliveDuration");
        String property3 = System.getProperty("http.maxConnections");
        long j10 = property2 != null ? Long.parseLong(property2) : 300000L;
        if (property != null && !Boolean.parseBoolean(property)) {
            f95187h = new k(0, j10);
        } else if (property3 != null) {
            f95187h = new k(Integer.parseInt(property3), j10);
        } else {
            f95187h = new k(5, j10);
        }
    }

    public k(int i10, long j10) {
        this(i10, j10, TimeUnit.MILLISECONDS);
    }

    public static k f() {
        return f95187h;
    }

    private int k(com.squareup.okhttp.internal.io.b bVar, long j10) {
        List<Reference<com.squareup.okhttp.internal.http.q>> list = bVar.f95167j;
        int i10 = 0;
        while (i10 < list.size()) {
            if (list.get(i10).get() != null) {
                i10++;
            } else {
                com.squareup.okhttp.internal.d.f94784a.warning("A connection to " + bVar.b().f94686a.f94612a + " was leaked. Did you forget to close a response body?");
                list.remove(i10);
                bVar.f95168k = true;
                if (list.isEmpty()) {
                    bVar.f95169l = j10 - this.f95191c;
                    return 0;
                }
            }
        }
        return list.size();
    }

    long a(long j10) {
        synchronized (this) {
            try {
                int i10 = 0;
                long j11 = Long.MIN_VALUE;
                com.squareup.okhttp.internal.io.b bVar = null;
                int i11 = 0;
                for (com.squareup.okhttp.internal.io.b bVar2 : this.f95193e) {
                    if (k(bVar2, j10) > 0) {
                        i11++;
                    } else {
                        i10++;
                        long j12 = j10 - bVar2.f95169l;
                        if (j12 > j11) {
                            bVar = bVar2;
                            j11 = j12;
                        }
                    }
                }
                long j13 = this.f95191c;
                if (j11 < j13 && i10 <= this.f95190b) {
                    if (i10 > 0) {
                        return j13 - j11;
                    }
                    if (i11 > 0) {
                        return j13;
                    }
                    return -1L;
                }
                this.f95193e.remove(bVar);
                com.squareup.okhttp.internal.j.e(bVar.f95160c);
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean b(com.squareup.okhttp.internal.io.b bVar) {
        if (bVar.f95168k || this.f95190b == 0) {
            this.f95193e.remove(bVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public void c() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<com.squareup.okhttp.internal.io.b> it = this.f95193e.iterator();
                while (it.hasNext()) {
                    com.squareup.okhttp.internal.io.b next = it.next();
                    if (next.f95167j.isEmpty()) {
                        next.f95168k = true;
                        arrayList.add(next);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.squareup.okhttp.internal.j.e(((com.squareup.okhttp.internal.io.b) obj).f95160c);
        }
    }

    com.squareup.okhttp.internal.io.b d(com.squareup.okhttp.a aVar, com.squareup.okhttp.internal.http.q qVar) {
        for (com.squareup.okhttp.internal.io.b bVar : this.f95193e) {
            if (bVar.f95167j.size() < bVar.d() && aVar.equals(bVar.b().f94686a) && !bVar.f95168k) {
                qVar.a(bVar);
                return bVar;
            }
        }
        return null;
    }

    public synchronized int e() {
        return this.f95193e.size();
    }

    public synchronized int g() {
        return this.f95193e.size() - i();
    }

    public synchronized int h() {
        int i10;
        Iterator<com.squareup.okhttp.internal.io.b> it = this.f95193e.iterator();
        i10 = 0;
        while (it.hasNext()) {
            if (it.next().f95167j.isEmpty()) {
                i10++;
            }
        }
        return i10;
    }

    public synchronized int i() {
        int i10;
        Iterator<com.squareup.okhttp.internal.io.b> it = this.f95193e.iterator();
        i10 = 0;
        while (it.hasNext()) {
            if (it.next().m()) {
                i10++;
            }
        }
        return i10;
    }

    @Deprecated
    public synchronized int j() {
        return i();
    }

    void l(com.squareup.okhttp.internal.io.b bVar) {
        if (this.f95193e.isEmpty()) {
            this.f95189a.execute(this.f95192d);
        }
        this.f95193e.add(bVar);
    }

    void m(Runnable runnable) {
        this.f95192d = runnable;
    }

    public k(int i10, long j10, TimeUnit timeUnit) {
        this.f95189a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.squareup.okhttp.internal.j.u("OkHttp ConnectionPool", true));
        this.f95192d = new a();
        this.f95193e = new ArrayDeque();
        this.f95194f = new com.squareup.okhttp.internal.i();
        this.f95190b = i10;
        this.f95191c = timeUnit.toNanos(j10);
        if (j10 <= 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("keepAliveDuration <= 0: ", j10));
        }
    }
}