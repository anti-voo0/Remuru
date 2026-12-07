package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes3.dex */
public class e1<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f70257e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<y0<T>> f70258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<y0<Throwable>> f70259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f70260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private volatile c1<T> f70261d;

    /* JADX INFO: compiled from: LottieTask.java */
    private class a extends FutureTask<c1<T>> {
        a(Callable<c1<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                e1.this.j(get());
            } catch (InterruptedException | ExecutionException e10) {
                e1.this.j(new c1(e10));
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public e1(Callable<c1<T>> callable) {
        this(callable, false);
    }

    public static /* synthetic */ void a(e1 e1Var) {
        c1<T> c1Var = e1Var.f70261d;
        if (c1Var == null) {
            return;
        }
        if (c1Var.b() != null) {
            e1Var.g(c1Var.b());
        } else {
            e1Var.e(c1Var.a());
        }
    }

    private synchronized void e(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f70259b);
        if (arrayList.isEmpty()) {
            com.airbnb.lottie.utils.d.f("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((y0) obj).onResult(th);
        }
    }

    private void f() {
        this.f70260c.post(new Runnable() { // from class: com.airbnb.lottie.d1
            @Override // java.lang.Runnable
            public final void run() {
                e1.a(this.f70241a);
            }
        });
    }

    private synchronized void g(T t10) {
        ArrayList arrayList = new ArrayList(this.f70258a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((y0) obj).onResult(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(@androidx.annotation.q0 c1<T> c1Var) {
        if (this.f70261d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f70261d = c1Var;
        f();
    }

    public synchronized e1<T> c(y0<Throwable> y0Var) {
        try {
            c1<T> c1Var = this.f70261d;
            if (c1Var != null && c1Var.a() != null) {
                y0Var.onResult(c1Var.a());
            }
            this.f70259b.add(y0Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized e1<T> d(y0<T> y0Var) {
        try {
            c1<T> c1Var = this.f70261d;
            if (c1Var != null && c1Var.b() != null) {
                y0Var.onResult(c1Var.b());
            }
            this.f70258a.add(y0Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized e1<T> h(y0<Throwable> y0Var) {
        this.f70259b.remove(y0Var);
        return this;
    }

    public synchronized e1<T> i(y0<T> y0Var) {
        this.f70258a.remove(y0Var);
        return this;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    e1(Callable<c1<T>> callable, boolean z10) {
        this.f70258a = new LinkedHashSet(1);
        this.f70259b = new LinkedHashSet(1);
        this.f70260c = new Handler(Looper.getMainLooper());
        this.f70261d = null;
        if (!z10) {
            f70257e.execute(new a(callable));
            return;
        }
        try {
            j(callable.call());
        } catch (Throwable th) {
            j(new c1<>(th));
        }
    }
}