package io.reactivex.internal.operators.flowable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FlowableDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f99582e;

    /* JADX INFO: compiled from: FlowableDelay.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f99586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f99587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.w f99588f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.k0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableDelay.java */
        final class RunnableC1082a implements Runnable {
            RunnableC1082a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f99583a.onComplete();
                } finally {
                    a.this.f99586d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: FlowableDelay.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f99590a;

            b(Throwable th) {
                this.f99590a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f99583a.onError(this.f99590a);
                } finally {
                    a.this.f99586d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: FlowableDelay.java */
        final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final T f99592a;

            c(T t10) {
                this.f99592a = t10;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f99583a.onNext(this.f99592a);
            }
        }

        a(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar, boolean z10) {
            this.f99583a = vVar;
            this.f99584b = j10;
            this.f99585c = timeUnit;
            this.f99586d = cVar;
            this.f99587e = z10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99588f.cancel();
            this.f99586d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99586d.c(new RunnableC1082a(), this.f99584b, this.f99585c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99586d.c(new b(th), this.f99587e ? this.f99584b : 0L, this.f99585c);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99586d.c(new c(t10), this.f99584b, this.f99585c);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99588f, wVar)) {
                this.f99588f = wVar;
                this.f99583a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99588f.request(j10);
        }
    }

    public k0(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(lVar);
        this.f99579b = j10;
        this.f99580c = timeUnit;
        this.f99581d = j0Var;
        this.f99582e = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(this.f99582e ? vVar : new io.reactivex.subscribers.e(vVar, false), this.f99579b, this.f99580c, this.f99581d.d(), this.f99582e));
    }
}