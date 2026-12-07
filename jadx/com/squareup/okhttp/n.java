package com.squareup.okhttp;

import com.squareup.okhttp.e;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f95210c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f95208a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95209b = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Deque<e.c> f95211d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<e.c> f95212e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Deque<e> f95213f = new ArrayDeque();

    public n(ExecutorService executorService) {
        this.f95210c = executorService;
    }

    private void k() {
        if (this.f95212e.size() < this.f95208a && !this.f95211d.isEmpty()) {
            Iterator<e.c> it = this.f95211d.iterator();
            while (it.hasNext()) {
                e.c next = it.next();
                if (l(next) < this.f95209b) {
                    it.remove();
                    this.f95212e.add(next);
                    f().execute(next);
                }
                if (this.f95212e.size() >= this.f95208a) {
                    return;
                }
            }
        }
    }

    private int l(e.c cVar) {
        Iterator<e.c> it = this.f95212e.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().d().equals(cVar.d())) {
                i10++;
            }
        }
        return i10;
    }

    public synchronized void a(Object obj) {
        try {
            for (e.c cVar : this.f95211d) {
                if (com.squareup.okhttp.internal.j.i(obj, cVar.f())) {
                    cVar.b();
                }
            }
            for (e.c cVar2 : this.f95212e) {
                if (com.squareup.okhttp.internal.j.i(obj, cVar2.f())) {
                    e.this.f94712c = true;
                    com.squareup.okhttp.internal.http.h hVar = e.this.f94714e;
                    if (hVar != null) {
                        hVar.e();
                    }
                }
            }
            for (e eVar : this.f95213f) {
                if (com.squareup.okhttp.internal.j.i(obj, eVar.l())) {
                    eVar.d();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void b(e.c cVar) {
        try {
            if (this.f95212e.size() >= this.f95208a || l(cVar) >= this.f95209b) {
                this.f95211d.add(cVar);
            } else {
                this.f95212e.add(cVar);
                f().execute(cVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void c(e eVar) {
        this.f95213f.add(eVar);
    }

    synchronized void d(e.c cVar) {
        if (!this.f95212e.remove(cVar)) {
            throw new AssertionError("AsyncCall wasn't running!");
        }
        k();
    }

    synchronized void e(e eVar) {
        if (!this.f95213f.remove(eVar)) {
            throw new AssertionError("Call wasn't in-flight!");
        }
    }

    public synchronized ExecutorService f() {
        try {
            if (this.f95210c == null) {
                this.f95210c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.squareup.okhttp.internal.j.u("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f95210c;
    }

    public synchronized int g() {
        return this.f95208a;
    }

    public synchronized int h() {
        return this.f95209b;
    }

    public synchronized int i() {
        return this.f95211d.size();
    }

    public synchronized int j() {
        return this.f95212e.size();
    }

    public synchronized void m(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("max < 1: " + i10);
        }
        this.f95208a = i10;
        k();
    }

    public synchronized void n(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("max < 1: " + i10);
        }
        this.f95209b = i10;
        k();
    }

    public n() {
    }
}