package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableDebounceTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99503d;

    /* JADX INFO: compiled from: FlowableDebounceTimed.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements Runnable, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99504e = 6812032969491025141L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f99505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b<T> f99507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f99508d = new AtomicBoolean();

        a(T t10, long j10, b<T> bVar) {
            this.f99505a = t10;
            this.f99506b = j10;
            this.f99507c = bVar;
        }

        void a() {
            if (this.f99508d.compareAndSet(false, true)) {
                this.f99507c.a(this.f99506b, this.f99505a, this);
            }
        }

        public void b(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    /* JADX INFO: compiled from: FlowableDebounceTimed.java */
    static final class b<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99509i = -9102637559663639004L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f99513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f99514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f99515f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f99516g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f99517h;

        b(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f99510a = vVar;
            this.f99511b = j10;
            this.f99512c = timeUnit;
            this.f99513d = cVar;
        }

        void a(long j10, T t10, a<T> aVar) {
            if (j10 == this.f99516g) {
                if (get() == 0) {
                    cancel();
                    this.f99510a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                } else {
                    this.f99510a.onNext(t10);
                    io.reactivex.internal.util.d.e(this, 1L);
                    aVar.getClass();
                    io.reactivex.internal.disposables.d.a(aVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99514e.cancel();
            this.f99513d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99517h) {
                return;
            }
            this.f99517h = true;
            io.reactivex.disposables.c cVar = this.f99515f;
            if (cVar != null) {
                cVar.dispose();
            }
            a aVar = (a) cVar;
            if (aVar != null) {
                aVar.a();
            }
            this.f99510a.onComplete();
            this.f99513d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99517h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99517h = true;
            io.reactivex.disposables.c cVar = this.f99515f;
            if (cVar != null) {
                cVar.dispose();
            }
            this.f99510a.onError(th);
            this.f99513d.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99517h) {
                return;
            }
            long j10 = this.f99516g + 1;
            this.f99516g = j10;
            io.reactivex.disposables.c cVar = this.f99515f;
            if (cVar != null) {
                cVar.dispose();
            }
            a aVar = new a(t10, j10, this);
            this.f99515f = aVar;
            io.reactivex.internal.disposables.d.c(aVar, this.f99513d.c(aVar, this.f99511b, this.f99512c));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99514e, wVar)) {
                this.f99514e = wVar;
                this.f99510a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }
    }

    public i0(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(lVar);
        this.f99501b = j10;
        this.f99502c = timeUnit;
        this.f99503d = j0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new b(new io.reactivex.subscribers.e(vVar, false), this.f99501b, this.f99502c, this.f99503d.d()));
    }
}