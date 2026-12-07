package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public class f<R> implements c<R>, g<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f75987k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f75988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f75990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f75991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    @b0("this")
    private R f75992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    @b0("this")
    private d f75993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @b0("this")
    private boolean f75994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @b0("this")
    private boolean f75995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @b0("this")
    private boolean f75996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    @b0("this")
    private GlideException f75997j;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    @m1
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f75987k);
    }

    private synchronized R c(Long l10) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f75990c && !isDone()) {
                m.a();
            }
            if (this.f75994g) {
                throw new CancellationException();
            }
            if (this.f75996i) {
                throw new ExecutionException(this.f75997j);
            }
            if (this.f75995h) {
                return this.f75992e;
            }
            if (l10 == null) {
                this.f75991d.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f75991d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f75996i) {
                throw new ExecutionException(this.f75997j);
            }
            if (this.f75994g) {
                throw new CancellationException();
            }
            if (!this.f75995h) {
                throw new TimeoutException();
            }
            return this.f75992e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean a(@q0 GlideException glideException, Object obj, p<R> pVar, boolean z10) {
        this.f75996i = true;
        this.f75997j = glideException;
        this.f75991d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean b(R r10, Object obj, p<R> pVar, com.bumptech.glide.load.a aVar, boolean z10) {
        this.f75995h = true;
        this.f75992e = r10;
        this.f75991d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f75994g = true;
                this.f75991d.a(this);
                d dVar = null;
                if (z10) {
                    d dVar2 = this.f75993f;
                    this.f75993f = null;
                    dVar = dVar2;
                }
                if (dVar != null) {
                    dVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return c(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.bumptech.glide.request.target.p
    @q0
    public synchronized d getRequest() {
        return this.f75993f;
    }

    @Override // com.bumptech.glide.request.target.p
    public void getSize(@o0 o oVar) {
        oVar.e(this.f75988a, this.f75989b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f75994g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z10;
        if (this.f75994g || this.f75995h) {
            z10 = true;
        } else if (!this.f75996i) {
            z10 = false;
        }
        return z10;
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadCleared(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    public synchronized void onLoadFailed(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadStarted(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    public synchronized void onResourceReady(@o0 R r10, @q0 com.bumptech.glide.request.transition.f<? super R> fVar) {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.p
    public void removeCallback(@o0 o oVar) {
    }

    @Override // com.bumptech.glide.request.target.p
    public synchronized void setRequest(@q0 d dVar) {
        this.f75993f = dVar;
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f75988a = i10;
        this.f75989b = i11;
        this.f75990c = z10;
        this.f75991d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return c(Long.valueOf(timeUnit.toMillis(j10)));
    }
}