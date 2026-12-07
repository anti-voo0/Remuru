package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import io.reactivex.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rb.o;

/* JADX INFO: compiled from: UnicastSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.internal.queue.c<T> f103677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<i0<? super T>> f103678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<Runnable> f103679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f103680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f103681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f103682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Throwable f103683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicBoolean f103684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final io.reactivex.internal.observers.b<T> f103685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f103686j;

    /* JADX INFO: compiled from: UnicastSubject.java */
    final class a extends io.reactivex.internal.observers.b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103687c = 7926949470189395511L;

        a() {
        }

        @Override // rb.o
        public void clear() {
            j.this.f103677a.clear();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (j.this.f103681e) {
                return;
            }
            j.this.f103681e = true;
            j.this.r8();
            j.this.f103678b.lazySet(null);
            if (j.this.f103685i.getAndIncrement() == 0) {
                j.this.f103678b.lazySet(null);
                j jVar = j.this;
                if (jVar.f103686j) {
                    return;
                }
                jVar.f103677a.clear();
            }
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            j.this.f103686j = true;
            return 2;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return j.this.f103681e;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return j.this.f103677a.isEmpty();
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            return j.this.f103677a.poll();
        }
    }

    j(int i10, Runnable runnable, boolean z10) {
        io.reactivex.internal.functions.b.h(i10, "capacityHint");
        this.f103677a = new io.reactivex.internal.queue.c<>(i10);
        io.reactivex.internal.functions.b.g(runnable, "onTerminate");
        this.f103679c = new AtomicReference<>(runnable);
        this.f103680d = z10;
        this.f103678b = new AtomicReference<>();
        this.f103684h = new AtomicBoolean();
        this.f103685i = new a();
    }

    @pb.f
    @pb.d
    public static <T> j<T> m8() {
        return new j<>(l.bufferSize(), true);
    }

    @pb.f
    @pb.d
    public static <T> j<T> n8(int i10) {
        return new j<>(i10, true);
    }

    @pb.f
    @pb.d
    public static <T> j<T> o8(int i10, Runnable runnable) {
        return new j<>(i10, runnable, true);
    }

    @pb.f
    @pb.d
    public static <T> j<T> p8(int i10, Runnable runnable, boolean z10) {
        return new j<>(i10, runnable, z10);
    }

    @pb.f
    @pb.d
    public static <T> j<T> q8(boolean z10) {
        return new j<>(l.bufferSize(), z10);
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        if (this.f103684h.get() || !this.f103684h.compareAndSet(false, true)) {
            io.reactivex.internal.disposables.e.k(new IllegalStateException("Only a single observer allowed."), i0Var);
            return;
        }
        i0Var.onSubscribe(this.f103685i);
        this.f103678b.lazySet(i0Var);
        if (this.f103681e) {
            this.f103678b.lazySet(null);
        } else {
            s8();
        }
    }

    @Override // io.reactivex.subjects.i
    @pb.g
    public Throwable h8() {
        if (this.f103682f) {
            return this.f103683g;
        }
        return null;
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return this.f103682f && this.f103683g == null;
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103678b.get() != null;
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return this.f103682f && this.f103683g != null;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f103682f || this.f103681e) {
            return;
        }
        this.f103682f = true;
        r8();
        s8();
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103682f || this.f103681e) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103683g = th;
        this.f103682f = true;
        r8();
        s8();
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103682f || this.f103681e) {
            return;
        }
        this.f103677a.offer(t10);
        s8();
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103682f || this.f103681e) {
            cVar.dispose();
        }
    }

    void r8() {
        Runnable runnable = this.f103679c.get();
        if (runnable == null || !a2.a(this.f103679c, runnable, null)) {
            return;
        }
        runnable.run();
    }

    void s8() {
        if (this.f103685i.getAndIncrement() != 0) {
            return;
        }
        i0<? super T> i0Var = this.f103678b.get();
        int iAddAndGet = 1;
        while (i0Var == null) {
            iAddAndGet = this.f103685i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                i0Var = this.f103678b.get();
            }
        }
        if (this.f103686j) {
            t8(i0Var);
        } else {
            u8(i0Var);
        }
    }

    void t8(i0<? super T> i0Var) {
        io.reactivex.internal.queue.c<T> cVar = this.f103677a;
        boolean z10 = this.f103680d;
        int iAddAndGet = 1;
        while (!this.f103681e) {
            boolean z11 = this.f103682f;
            if (!z10 && z11 && w8(cVar, i0Var)) {
                return;
            }
            i0Var.onNext(null);
            if (z11) {
                v8(i0Var);
                return;
            } else {
                iAddAndGet = this.f103685i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f103678b.lazySet(null);
    }

    void u8(i0<? super T> i0Var) {
        io.reactivex.internal.queue.c<T> cVar = this.f103677a;
        boolean z10 = this.f103680d;
        boolean z11 = true;
        int iAddAndGet = 1;
        while (!this.f103681e) {
            boolean z12 = this.f103682f;
            T tPoll = this.f103677a.poll();
            boolean z13 = tPoll == null;
            if (z12) {
                if (!z10 && z11) {
                    if (w8(cVar, i0Var)) {
                        return;
                    } else {
                        z11 = false;
                    }
                }
                if (z13) {
                    v8(i0Var);
                    return;
                }
            }
            if (z13) {
                iAddAndGet = this.f103685i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                i0Var.onNext(tPoll);
            }
        }
        this.f103678b.lazySet(null);
        cVar.clear();
    }

    void v8(i0<? super T> i0Var) {
        this.f103678b.lazySet(null);
        Throwable th = this.f103683g;
        if (th != null) {
            i0Var.onError(th);
        } else {
            i0Var.onComplete();
        }
    }

    boolean w8(o<T> oVar, i0<? super T> i0Var) {
        Throwable th = this.f103683g;
        if (th == null) {
            return false;
        }
        this.f103678b.lazySet(null);
        oVar.clear();
        i0Var.onError(th);
        return true;
    }

    j(int i10, boolean z10) {
        io.reactivex.internal.functions.b.h(i10, "capacityHint");
        this.f103677a = new io.reactivex.internal.queue.c<>(i10);
        this.f103679c = new AtomicReference<>();
        this.f103680d = z10;
        this.f103678b = new AtomicReference<>();
        this.f103684h = new AtomicBoolean();
        this.f103685i = new a();
    }

    j(int i10, Runnable runnable) {
        this(i10, runnable, true);
    }
}