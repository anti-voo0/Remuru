package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSkipUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y3<T, U> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f100530b;

    /* JADX INFO: compiled from: FlowableSkipUntil.java */
    static final class a<T> extends AtomicInteger implements rb.a<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100531g = -6270983465606289181L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100533b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicLong f100534c = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a<T>.C1086a f100535d = new C1086a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f100536e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f100537f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.y3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSkipUntil.java */
        final class C1086a extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f100538b = -5592042965931999169L;

            C1086a() {
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                a.this.f100537f = true;
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                io.reactivex.internal.subscriptions.j.a(a.this.f100533b);
                a aVar = a.this;
                io.reactivex.internal.util.l.d(aVar.f100532a, th, aVar, aVar.f100536e);
            }

            @Override // org.reactivestreams.v
            public void onNext(Object obj) {
                a.this.f100537f = true;
                get().cancel();
            }

            @Override // io.reactivex.q, org.reactivestreams.v
            public void onSubscribe(org.reactivestreams.w wVar) {
                io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
            }
        }

        a(org.reactivestreams.v<? super T> vVar) {
            this.f100532a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f100533b);
            io.reactivex.internal.subscriptions.j.a(this.f100535d);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f100535d);
            io.reactivex.internal.util.l.b(this.f100532a, this, this.f100536e);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f100535d);
            io.reactivex.internal.util.l.d(this.f100532a, th, this, this.f100536e);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10)) {
                return;
            }
            this.f100533b.get().request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f100533b, this.f100534c, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f100533b, this.f100534c, j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (!this.f100537f) {
                return false;
            }
            io.reactivex.internal.util.l.f(this.f100532a, t10, this, this.f100536e);
            return true;
        }
    }

    public y3(io.reactivex.l<T> lVar, org.reactivestreams.u<U> uVar) {
        super(lVar);
        this.f100530b = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f100530b.subscribe(aVar.f100535d);
        this.f98956a.subscribe((io.reactivex.q) aVar);
    }
}