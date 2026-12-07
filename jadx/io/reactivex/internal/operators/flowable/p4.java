package io.reactivex.internal.operators.flowable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableTimeoutTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99982e;

    /* JADX INFO: compiled from: FlowableTimeoutTimed.java */
    static final class a<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99984b;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.internal.subscriptions.i iVar) {
            this.f99983a = vVar;
            this.f99984b = iVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99983a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99983a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99983a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99984b.h(wVar);
        }
    }

    /* JADX INFO: compiled from: FlowableTimeoutTimed.java */
    static final class b<T> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<T>, d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final long f99985s = 3764492702657003550L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99986j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final long f99987k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final TimeUnit f99988l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final j0.c f99989m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99990n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99991o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final AtomicLong f99992p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f99993q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        org.reactivestreams.u<? extends T> f99994r;

        b(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar, org.reactivestreams.u<? extends T> uVar) {
            super(true);
            this.f99986j = vVar;
            this.f99987k = j10;
            this.f99988l = timeUnit;
            this.f99989m = cVar;
            this.f99994r = uVar;
            this.f99990n = new io.reactivex.internal.disposables.h();
            this.f99991o = new AtomicReference<>();
            this.f99992p = new AtomicLong();
        }

        @Override // io.reactivex.internal.operators.flowable.p4.d
        public void b(long j10) {
            if (this.f99992p.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.subscriptions.j.a(this.f99991o);
                long j11 = this.f99993q;
                if (j11 != 0) {
                    g(j11);
                }
                org.reactivestreams.u<? extends T> uVar = this.f99994r;
                this.f99994r = null;
                uVar.subscribe(new a(this.f99986j, this));
                this.f99989m.dispose();
            }
        }

        @Override // io.reactivex.internal.subscriptions.i, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f99989m.dispose();
        }

        void i(long j10) {
            io.reactivex.internal.disposables.h hVar = this.f99990n;
            io.reactivex.disposables.c cVarC = this.f99989m.c(new e(j10, this), this.f99987k, this.f99988l);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99992p.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f99990n;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f99986j.onComplete();
                this.f99989m.dispose();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99992p.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f99990n;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f99986j.onError(th);
            this.f99989m.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f99992p.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = j10 + 1;
                if (this.f99992p.compareAndSet(j10, j11)) {
                    ((io.reactivex.disposables.c) this.f99990n.get()).dispose();
                    this.f99993q++;
                    this.f99986j.onNext(t10);
                    i(j11);
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f99991o, wVar)) {
                h(wVar);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableTimeoutTimed.java */
    static final class c<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w, d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99995h = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f99999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f100000e = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100001f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicLong f100002g = new AtomicLong();

        c(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f99996a = vVar;
            this.f99997b = j10;
            this.f99998c = timeUnit;
            this.f99999d = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.p4.d
        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.subscriptions.j.a(this.f100001f);
                this.f99996a.onError(new TimeoutException(io.reactivex.internal.util.k.e(this.f99997b, this.f99998c)));
                this.f99999d.dispose();
            }
        }

        void c(long j10) {
            io.reactivex.internal.disposables.h hVar = this.f100000e;
            io.reactivex.disposables.c cVarC = this.f99999d.c(new e(j10, this), this.f99997b, this.f99998c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f100001f);
            this.f99999d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f100000e;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f99996a.onComplete();
                this.f99999d.dispose();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f100000e;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f99996a.onError(th);
            this.f99999d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    ((io.reactivex.disposables.c) this.f100000e.get()).dispose();
                    this.f99996a.onNext(t10);
                    c(j11);
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f100001f, this.f100002g, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f100001f, this.f100002g, j10);
        }
    }

    /* JADX INFO: compiled from: FlowableTimeoutTimed.java */
    interface d {
        void b(long j10);
    }

    /* JADX INFO: compiled from: FlowableTimeoutTimed.java */
    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f100003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100004b;

        e(long j10, d dVar) {
            this.f100004b = j10;
            this.f100003a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f100003a.b(this.f100004b);
        }
    }

    public p4(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, org.reactivestreams.u<? extends T> uVar) {
        super(lVar);
        this.f99979b = j10;
        this.f99980c = timeUnit;
        this.f99981d = j0Var;
        this.f99982e = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (this.f99982e == null) {
            c cVar = new c(vVar, this.f99979b, this.f99980c, this.f99981d.d());
            vVar.onSubscribe(cVar);
            cVar.c(0L);
            this.f98956a.subscribe((io.reactivex.q) cVar);
            return;
        }
        b bVar = new b(vVar, this.f99979b, this.f99980c, this.f99981d.d(), this.f99982e);
        vVar.onSubscribe(bVar);
        bVar.i(0L);
        this.f98956a.subscribe((io.reactivex.q) bVar);
    }
}