package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableWithLatestFrom.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a5<T, U, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<? super T, ? super U, ? extends R> f99013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final org.reactivestreams.u<? extends U> f99014c;

    /* JADX INFO: compiled from: FlowableWithLatestFrom.java */
    final class a implements io.reactivex.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<T, U, R> f99015a;

        a(b<T, U, R> bVar) {
            this.f99015a = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99015a.a(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(U u10) {
            this.f99015a.lazySet(u10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f99015a.f99022e, wVar)) {
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableWithLatestFrom.java */
    static final class b<T, U, R> extends AtomicReference<U> implements rb.a<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99017f = -312246233408980075L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<? super T, ? super U, ? extends R> f99019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99020c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99021d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99022e = new AtomicReference<>();

        b(org.reactivestreams.v<? super R> vVar, qb.c<? super T, ? super U, ? extends R> cVar) {
            this.f99018a = vVar;
            this.f99019b = cVar;
        }

        public void a(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99020c);
            this.f99018a.onError(th);
        }

        public boolean b(org.reactivestreams.w wVar) {
            return io.reactivex.internal.subscriptions.j.h(this.f99022e, wVar);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99020c);
            io.reactivex.internal.subscriptions.j.a(this.f99022e);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f99022e);
            this.f99018a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f99022e);
            this.f99018a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10)) {
                return;
            }
            this.f99020c.get().request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99020c, this.f99021d, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99020c, this.f99021d, j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            U u10 = get();
            if (u10 != null) {
                try {
                    R rApply = this.f99019b.apply(t10, u10);
                    io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
                    this.f99018a.onNext(rApply);
                    return true;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    this.f99018a.onError(th);
                }
            }
            return false;
        }
    }

    public a5(io.reactivex.l<T> lVar, qb.c<? super T, ? super U, ? extends R> cVar, org.reactivestreams.u<? extends U> uVar) {
        super(lVar);
        this.f99013b = cVar;
        this.f99014c = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        b bVar = new b(eVar, this.f99013b);
        eVar.onSubscribe(bVar);
        this.f99014c.subscribe(new a(bVar));
        this.f98956a.subscribe((io.reactivex.q) bVar);
    }
}