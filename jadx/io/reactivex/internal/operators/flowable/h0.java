package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableDebounce.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0<T, U> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<U>> f99444b;

    /* JADX INFO: compiled from: FlowableDebounce.java */
    static final class a<T, U> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99445g = 6725975399620862591L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<U>> f99447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f99449d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f99450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f99451f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableDebounce.java */
        static final class C1078a<T, U> extends io.reactivex.subscribers.b<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<T, U> f99452b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f99453c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final T f99454d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f99455e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final AtomicBoolean f99456f = new AtomicBoolean();

            C1078a(a<T, U> aVar, long j10, T t10) {
                this.f99452b = aVar;
                this.f99453c = j10;
                this.f99454d = t10;
            }

            void d() {
                if (this.f99456f.compareAndSet(false, true)) {
                    this.f99452b.a(this.f99453c, this.f99454d);
                }
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                if (this.f99455e) {
                    return;
                }
                this.f99455e = true;
                d();
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                if (this.f99455e) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f99455e = true;
                    this.f99452b.onError(th);
                }
            }

            @Override // org.reactivestreams.v
            public void onNext(U u10) {
                if (this.f99455e) {
                    return;
                }
                this.f99455e = true;
                dispose();
                d();
            }
        }

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
            this.f99446a = vVar;
            this.f99447b = oVar;
        }

        void a(long j10, T t10) {
            if (j10 == this.f99450e) {
                if (get() != 0) {
                    this.f99446a.onNext(t10);
                    io.reactivex.internal.util.d.e(this, 1L);
                } else {
                    cancel();
                    this.f99446a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99448c.cancel();
            io.reactivex.internal.disposables.d.a(this.f99449d);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99451f) {
                return;
            }
            this.f99451f = true;
            io.reactivex.disposables.c cVar = this.f99449d.get();
            if (io.reactivex.internal.disposables.d.b(cVar)) {
                return;
            }
            C1078a c1078a = (C1078a) cVar;
            if (c1078a != null) {
                c1078a.d();
            }
            io.reactivex.internal.disposables.d.a(this.f99449d);
            this.f99446a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f99449d);
            this.f99446a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99451f) {
                return;
            }
            long j10 = this.f99450e + 1;
            this.f99450e = j10;
            io.reactivex.disposables.c cVar = this.f99449d.get();
            if (cVar != null) {
                cVar.dispose();
            }
            try {
                org.reactivestreams.u<U> uVarApply = this.f99447b.apply(t10);
                io.reactivex.internal.functions.b.g(uVarApply, "The publisher supplied is null");
                org.reactivestreams.u<U> uVar = uVarApply;
                C1078a c1078a = new C1078a(this, j10, t10);
                if (androidx.compose.animation.core.a2.a(this.f99449d, cVar, c1078a)) {
                    uVar.subscribe(c1078a);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                this.f99446a.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99448c, wVar)) {
                this.f99448c = wVar;
                this.f99446a.onSubscribe(this);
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

    public h0(io.reactivex.l<T> lVar, qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
        super(lVar);
        this.f99444b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(new io.reactivex.subscribers.e(vVar, false), this.f99444b));
    }
}