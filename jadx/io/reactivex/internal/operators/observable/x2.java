package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSampleTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f102462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f102463e;

    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f102464i = -7139995637533111443L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicInteger f102465h;

        a(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(i0Var, j10, timeUnit, j0Var);
            this.f102465h = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.observable.x2.c
        void b() {
            c();
            if (this.f102465h.decrementAndGet() == 0) {
                this.f102468a.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f102465h.incrementAndGet() == 2) {
                c();
                if (this.f102465h.decrementAndGet() == 0) {
                    this.f102468a.onComplete();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102466h = -7139995637533111443L;

        b(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(i0Var, j10, timeUnit, j0Var);
        }

        @Override // io.reactivex.internal.operators.observable.x2.c
        void b() {
            this.f102468a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    static abstract class c<T> extends AtomicReference<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102467g = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f102470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f102471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102472e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f102473f;

        c(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f102468a = i0Var;
            this.f102469b = j10;
            this.f102470c = timeUnit;
            this.f102471d = j0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.a(this.f102472e);
        }

        abstract void b();

        void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f102468a.onNext(andSet);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            a();
            this.f102473f.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102473f.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            a();
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            a();
            this.f102468a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            lazySet(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102473f, cVar)) {
                this.f102473f = cVar;
                this.f102468a.onSubscribe(this);
                io.reactivex.j0 j0Var = this.f102471d;
                long j10 = this.f102469b;
                io.reactivex.internal.disposables.d.c(this.f102472e, j0Var.h(this, j10, j10, this.f102470c));
            }
        }
    }

    public x2(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(g0Var);
        this.f102460b = j10;
        this.f102461c = timeUnit;
        this.f102462d = j0Var;
        this.f102463e = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.observers.m mVar = new io.reactivex.observers.m(i0Var, false);
        if (this.f102463e) {
            this.f101221a.b(new a(mVar, this.f102460b, this.f102461c, this.f102462d));
        } else {
            this.f101221a.b(new b(mVar, this.f102460b, this.f102461c, this.f102462d));
        }
    }
}