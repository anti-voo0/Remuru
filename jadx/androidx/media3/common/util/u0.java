package androidx.media3.common.util;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RunnableFutureTask.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class u0<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f49036a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f49037b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f49038c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private Exception f49039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private R f49040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private Thread f49041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49042g;

    protected u0() {
    }

    @g1
    private R e() throws ExecutionException {
        if (this.f49042g) {
            throw new CancellationException();
        }
        if (this.f49039d == null) {
            return this.f49040e;
        }
        throw new ExecutionException(this.f49039d);
    }

    public final void a() {
        this.f49037b.c();
    }

    public final void b() {
        this.f49036a.c();
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this.f49038c) {
            try {
                if (!this.f49042g && !this.f49037b.f()) {
                    this.f49042g = true;
                    c();
                    Thread thread = this.f49041f;
                    if (thread == null) {
                        this.f49036a.g();
                        this.f49037b.g();
                    } else if (z10) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @g1
    protected abstract R d() throws Exception;

    @Override // java.util.concurrent.Future
    @g1
    public final R get() throws ExecutionException, InterruptedException {
        this.f49037b.a();
        return e();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f49042g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f49037b.f();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f49038c) {
            try {
                if (this.f49042g) {
                    return;
                }
                this.f49041f = Thread.currentThread();
                this.f49036a.g();
                try {
                    try {
                        this.f49040e = d();
                        synchronized (this.f49038c) {
                            this.f49037b.g();
                            this.f49041f = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f49038c) {
                            this.f49037b.g();
                            this.f49041f = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e10) {
                    this.f49039d = e10;
                    synchronized (this.f49038c) {
                        this.f49037b.g();
                        this.f49041f = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    @g1
    public final R get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f49037b.b(TimeUnit.MILLISECONDS.convert(j10, timeUnit))) {
            return e();
        }
        throw new TimeoutException();
    }
}