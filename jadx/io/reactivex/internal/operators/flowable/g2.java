package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableMergeWithCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f99351b;

    /* JADX INFO: compiled from: FlowableMergeWithCompletable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99352h = -4592979584110982903L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99354b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1077a f99355c = new C1077a(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f99356d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99357e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f99358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99359g;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.g2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableMergeWithCompletable.java */
        static final class C1077a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99360b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f99361a;

            C1077a(a<?> aVar) {
                this.f99361a = aVar;
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f99361a.a();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f99361a.b(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99353a = vVar;
        }

        void a() {
            this.f99359g = true;
            if (this.f99358f) {
                io.reactivex.internal.util.l.b(this.f99353a, this, this.f99356d);
            }
        }

        void b(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99354b);
            io.reactivex.internal.util.l.d(this.f99353a, th, this, this.f99356d);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99354b);
            io.reactivex.internal.disposables.d.a(this.f99355c);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99358f = true;
            if (this.f99359g) {
                io.reactivex.internal.util.l.b(this.f99353a, this, this.f99356d);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f99355c);
            io.reactivex.internal.util.l.d(this.f99353a, th, this, this.f99356d);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            io.reactivex.internal.util.l.f(this.f99353a, t10, this, this.f99356d);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99354b, this.f99357e, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99354b, this.f99357e, j10);
        }
    }

    public g2(io.reactivex.l<T> lVar, io.reactivex.i iVar) {
        super(lVar);
        this.f99351b = iVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f98956a.subscribe((io.reactivex.q) aVar);
        this.f99351b.subscribe(aVar.f99355c);
    }
}