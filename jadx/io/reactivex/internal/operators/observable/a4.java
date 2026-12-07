package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimeoutTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a4<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f101262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101263e;

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    static final class a<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101265b;

        a(io.reactivex.i0<? super T> i0Var, AtomicReference<io.reactivex.disposables.c> atomicReference) {
            this.f101264a = i0Var;
            this.f101265b = atomicReference;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101264a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101264a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101264a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f101265b, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    static final class b<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.disposables.c, d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f101266i = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f101269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f101270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101271e = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f101272f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101273g = new AtomicReference<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.g0<? extends T> f101274h;

        b(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar, io.reactivex.g0<? extends T> g0Var) {
            this.f101267a = i0Var;
            this.f101268b = j10;
            this.f101269c = timeUnit;
            this.f101270d = cVar;
            this.f101274h = g0Var;
        }

        @Override // io.reactivex.internal.operators.observable.a4.d
        public void b(long j10) {
            if (this.f101272f.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.disposables.d.a(this.f101273g);
                io.reactivex.g0<? extends T> g0Var = this.f101274h;
                this.f101274h = null;
                g0Var.b(new a(this.f101267a, this));
                this.f101270d.dispose();
            }
        }

        void c(long j10) {
            io.reactivex.internal.disposables.h hVar = this.f101271e;
            io.reactivex.disposables.c cVarC = this.f101270d.c(new e(j10, this), this.f101268b, this.f101269c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f101273g);
            io.reactivex.internal.disposables.d.a(this);
            this.f101270d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101272f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f101271e;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f101267a.onComplete();
                this.f101270d.dispose();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101272f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f101271e;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f101267a.onError(th);
            this.f101270d.dispose();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = this.f101272f.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (this.f101272f.compareAndSet(j10, j11)) {
                    this.f101271e.get().dispose();
                    this.f101267a.onNext(t10);
                    c(j11);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101273g, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    static final class c<T> extends AtomicLong implements io.reactivex.i0<T>, io.reactivex.disposables.c, d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f101275g = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f101278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f101279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101280e = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101281f = new AtomicReference<>();

        c(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f101276a = i0Var;
            this.f101277b = j10;
            this.f101278c = timeUnit;
            this.f101279d = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.a4.d
        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.disposables.d.a(this.f101281f);
                this.f101276a.onError(new TimeoutException(io.reactivex.internal.util.k.e(this.f101277b, this.f101278c)));
                this.f101279d.dispose();
            }
        }

        void c(long j10) {
            io.reactivex.internal.disposables.h hVar = this.f101280e;
            io.reactivex.disposables.c cVarC = this.f101279d.c(new e(j10, this), this.f101277b, this.f101278c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f101281f);
            this.f101279d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101281f.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f101280e;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f101276a.onComplete();
                this.f101279d.dispose();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f101280e;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f101276a.onError(th);
            this.f101279d.dispose();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    this.f101280e.get().dispose();
                    this.f101276a.onNext(t10);
                    c(j11);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101281f, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    interface d {
        void b(long j10);
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f101282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101283b;

        e(long j10, d dVar) {
            this.f101283b = j10;
            this.f101282a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f101282a.b(this.f101283b);
        }
    }

    public a4(io.reactivex.b0<T> b0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, io.reactivex.g0<? extends T> g0Var) {
        super(b0Var);
        this.f101260b = j10;
        this.f101261c = timeUnit;
        this.f101262d = j0Var;
        this.f101263e = g0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        if (this.f101263e == null) {
            c cVar = new c(i0Var, this.f101260b, this.f101261c, this.f101262d.d());
            i0Var.onSubscribe(cVar);
            cVar.c(0L);
            this.f101221a.b(cVar);
            return;
        }
        b bVar = new b(i0Var, this.f101260b, this.f101261c, this.f101262d.d(), this.f101263e);
        i0Var.onSubscribe(bVar);
        bVar.c(0L);
        this.f101221a.b(bVar);
    }
}