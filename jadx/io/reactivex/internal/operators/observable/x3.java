package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableThrottleLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f102476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f102477e;

    /* JADX INFO: compiled from: ObservableThrottleLatest.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f102478m = -8296689127439125014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f102481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f102482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f102483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<T> f102484f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f102485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Throwable f102487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f102488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f102489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f102490l;

        a(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar, boolean z10) {
            this.f102479a = i0Var;
            this.f102480b = j10;
            this.f102481c = timeUnit;
            this.f102482d = cVar;
            this.f102483e = z10;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f102484f;
            io.reactivex.i0<? super T> i0Var = this.f102479a;
            int iAddAndGet = 1;
            while (!this.f102488j) {
                boolean z10 = this.f102486h;
                if (z10 && this.f102487i != null) {
                    atomicReference.lazySet(null);
                    i0Var.onError(this.f102487i);
                    this.f102482d.dispose();
                    return;
                }
                boolean z11 = atomicReference.get() == null;
                if (z10) {
                    T andSet = atomicReference.getAndSet(null);
                    if (!z11 && this.f102483e) {
                        i0Var.onNext(andSet);
                    }
                    i0Var.onComplete();
                    this.f102482d.dispose();
                    return;
                }
                if (z11) {
                    if (this.f102489k) {
                        this.f102490l = false;
                        this.f102489k = false;
                    }
                } else if (!this.f102490l || this.f102489k) {
                    i0Var.onNext(atomicReference.getAndSet(null));
                    this.f102489k = false;
                    this.f102490l = true;
                    this.f102482d.c(this, this.f102480b, this.f102481c);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102488j = true;
            this.f102485g.dispose();
            this.f102482d.dispose();
            if (getAndIncrement() == 0) {
                this.f102484f.lazySet(null);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102488j;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102486h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102487i = th;
            this.f102486h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102484f.set(t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102485g, cVar)) {
                this.f102485g = cVar;
                this.f102479a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f102489k = true;
            a();
        }
    }

    public x3(io.reactivex.b0<T> b0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(b0Var);
        this.f102474b = j10;
        this.f102475c = timeUnit;
        this.f102476d = j0Var;
        this.f102477e = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102474b, this.f102475c, this.f102476d.d(), this.f102477e));
    }
}