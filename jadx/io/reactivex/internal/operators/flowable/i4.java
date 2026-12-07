package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableTakeUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i4<T, U> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends U> f99548b;

    /* JADX INFO: compiled from: FlowableTakeUntil.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99549f = -4945480365982832967L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f99551b = new AtomicLong();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99552c = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final a<T>.C1081a f99554e = new C1081a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f99553d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.i4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableTakeUntil.java */
        final class C1081a extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99555b = -3592821756711087922L;

            C1081a() {
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                io.reactivex.internal.subscriptions.j.a(a.this.f99552c);
                a aVar = a.this;
                io.reactivex.internal.util.l.b(aVar.f99550a, aVar, aVar.f99553d);
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                io.reactivex.internal.subscriptions.j.a(a.this.f99552c);
                a aVar = a.this;
                io.reactivex.internal.util.l.d(aVar.f99550a, th, aVar, aVar.f99553d);
            }

            @Override // org.reactivestreams.v
            public void onNext(Object obj) {
                io.reactivex.internal.subscriptions.j.a(this);
                onComplete();
            }

            @Override // io.reactivex.q, org.reactivestreams.v
            public void onSubscribe(org.reactivestreams.w wVar) {
                io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
            }
        }

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99550a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99552c);
            io.reactivex.internal.subscriptions.j.a(this.f99554e);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f99554e);
            io.reactivex.internal.util.l.b(this.f99550a, this, this.f99553d);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99554e);
            io.reactivex.internal.util.l.d(this.f99550a, th, this, this.f99553d);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            io.reactivex.internal.util.l.f(this.f99550a, t10, this, this.f99553d);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99552c, this.f99551b, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99552c, this.f99551b, j10);
        }
    }

    public i4(io.reactivex.l<T> lVar, org.reactivestreams.u<? extends U> uVar) {
        super(lVar);
        this.f99548b = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f99548b.subscribe(aVar.f99554e);
        this.f98956a.subscribe((io.reactivex.q) aVar);
    }
}