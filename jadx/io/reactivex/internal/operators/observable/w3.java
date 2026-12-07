package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableThrottleFirstTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f102426d;

    /* JADX INFO: compiled from: ObservableThrottleFirstTimed.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102427h = 786994795061867455L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f102430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f102431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f102432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f102434g;

        a(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f102428a = i0Var;
            this.f102429b = j10;
            this.f102430c = timeUnit;
            this.f102431d = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102432e.dispose();
            this.f102431d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102431d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102434g) {
                return;
            }
            this.f102434g = true;
            this.f102428a.onComplete();
            this.f102431d.dispose();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102434g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102434g = true;
            this.f102428a.onError(th);
            this.f102431d.dispose();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102433f || this.f102434g) {
                return;
            }
            this.f102433f = true;
            this.f102428a.onNext(t10);
            io.reactivex.disposables.c cVar = get();
            if (cVar != null) {
                cVar.dispose();
            }
            io.reactivex.internal.disposables.d.c(this, this.f102431d.c(this, this.f102429b, this.f102430c));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102432e, cVar)) {
                this.f102432e = cVar;
                this.f102428a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f102433f = false;
        }
    }

    public w3(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(g0Var);
        this.f102424b = j10;
        this.f102425c = timeUnit;
        this.f102426d = j0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(new io.reactivex.observers.m(i0Var, false), this.f102424b, this.f102425c, this.f102426d.d()));
    }
}