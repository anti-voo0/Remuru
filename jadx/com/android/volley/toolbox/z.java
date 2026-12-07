package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.VolleyError;
import com.android.volley.q;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFuture.java */
/* JADX INFO: loaded from: classes3.dex */
public class z<T> implements Future<T>, q.b<T>, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.android.volley.n<?> f72747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f72748b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f72749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VolleyError f72750d;

    private z() {
    }

    private synchronized T b(Long l10) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f72750d != null) {
            throw new ExecutionException(this.f72750d);
        }
        if (this.f72748b) {
            return this.f72749c;
        }
        if (l10 == null) {
            while (!isDone()) {
                wait(0L);
            }
        } else if (l10.longValue() > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jLongValue = l10.longValue() + jUptimeMillis;
            while (!isDone() && jUptimeMillis < jLongValue) {
                wait(jLongValue - jUptimeMillis);
                jUptimeMillis = SystemClock.uptimeMillis();
            }
        }
        if (this.f72750d != null) {
            throw new ExecutionException(this.f72750d);
        }
        if (!this.f72748b) {
            throw new TimeoutException();
        }
        return this.f72749c;
    }

    public static <E> z<E> c() {
        return new z<>();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z10) {
        if (this.f72747a == null) {
            return false;
        }
        if (isDone()) {
            return false;
        }
        this.f72747a.cancel();
        return true;
    }

    public void d(com.android.volley.n<?> nVar) {
        this.f72747a = nVar;
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        try {
            return b(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        com.android.volley.n<?> nVar = this.f72747a;
        if (nVar == null) {
            return false;
        }
        return nVar.isCanceled();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0014  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z10;
        if (this.f72748b || this.f72750d != null) {
            z10 = true;
        } else if (!isCancelled()) {
            z10 = false;
        }
        return z10;
    }

    @Override // com.android.volley.q.a
    public synchronized void onErrorResponse(VolleyError volleyError) {
        this.f72750d = volleyError;
        notifyAll();
    }

    @Override // com.android.volley.q.b
    public synchronized void onResponse(T t10) {
        this.f72748b = true;
        this.f72749c = t10;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return b(Long.valueOf(TimeUnit.MILLISECONDS.convert(j10, timeUnit)));
    }
}