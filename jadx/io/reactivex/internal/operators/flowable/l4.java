package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableThrottleFirstTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99688d;

    /* JADX INFO: compiled from: FlowableThrottleFirstTimed.java */
    static final class a<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99689i = -9102637559663639004L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f99693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f99694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99695f = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99696g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f99697h;

        a(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f99690a = vVar;
            this.f99691b = j10;
            this.f99692c = timeUnit;
            this.f99693d = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99694e.cancel();
            this.f99693d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99697h) {
                return;
            }
            this.f99697h = true;
            this.f99690a.onComplete();
            this.f99693d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99697h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99697h = true;
            this.f99690a.onError(th);
            this.f99693d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99697h || this.f99696g) {
                return;
            }
            this.f99696g = true;
            if (get() == 0) {
                this.f99697h = true;
                cancel();
                this.f99690a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return;
            }
            this.f99690a.onNext(t10);
            io.reactivex.internal.util.d.e(this, 1L);
            io.reactivex.disposables.c cVar = (io.reactivex.disposables.c) this.f99695f.get();
            if (cVar != null) {
                cVar.dispose();
            }
            io.reactivex.internal.disposables.h hVar = this.f99695f;
            io.reactivex.disposables.c cVarC = this.f99693d.c(this, this.f99691b, this.f99692c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarC);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99694e, wVar)) {
                this.f99694e = wVar;
                this.f99690a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f99696g = false;
        }
    }

    public l4(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(lVar);
        this.f99686b = j10;
        this.f99687c = timeUnit;
        this.f99688d = j0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(new io.reactivex.subscribers.e(vVar, false), this.f99686b, this.f99687c, this.f99688d.d()));
    }
}