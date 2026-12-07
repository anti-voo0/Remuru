package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleFlatMapPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f102808b;

    public c0(io.reactivex.q0<T> q0Var, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        this.f102807a = q0Var;
        this.f102808b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f102807a.subscribe(new a(vVar, this.f102808b));
    }

    /* JADX INFO: compiled from: SingleFlatMapPublisher.java */
    static final class a<S, T> extends AtomicLong implements io.reactivex.n0<S>, io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102809e = 7759721921468635667L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f102810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super S, ? extends org.reactivestreams.u<? extends T>> f102811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f102812c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102813d;

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super S, ? extends org.reactivestreams.u<? extends T>> oVar) {
            this.f102810a = vVar;
            this.f102811b = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102813d.dispose();
            io.reactivex.internal.subscriptions.j.a(this.f102812c);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f102810a.onComplete();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102810a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f102810a.onNext(t10);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102813d = cVar;
            this.f102810a.onSubscribe(this);
        }

        @Override // io.reactivex.n0
        public void onSuccess(S s10) {
            try {
                org.reactivestreams.u<? extends T> uVarApply = this.f102811b.apply(s10);
                io.reactivex.internal.functions.b.g(uVarApply, "the mapper returned a null Publisher");
                uVarApply.subscribe(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102810a.onError(th);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f102812c, this, j10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f102812c, this, wVar);
        }
    }
}