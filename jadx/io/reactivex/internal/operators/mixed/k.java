package io.reactivex.internal.operators.mixed;

import io.reactivex.y;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.u;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: MaybeFlatMapPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y<T> f101104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends u<? extends R>> f101105b;

    public k(y<T> yVar, qb.o<? super T, ? extends u<? extends R>> oVar) {
        this.f101104a = yVar;
        this.f101105b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f101104a.subscribe(new a(vVar, this.f101105b));
    }

    /* JADX INFO: compiled from: MaybeFlatMapPublisher.java */
    static final class a<T, R> extends AtomicReference<w> implements io.reactivex.q<R>, io.reactivex.v<T>, w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101106e = -8948264376121066672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f101107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends u<? extends R>> f101108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f101110d = new AtomicLong();

        a(v<? super R> vVar, qb.o<? super T, ? extends u<? extends R>> oVar) {
            this.f101107a = vVar;
            this.f101108b = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f101109c.dispose();
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101107a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f101107a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(R r10) {
            this.f101107a.onNext(r10);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101109c, cVar)) {
                this.f101109c = cVar;
                this.f101107a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                u<? extends R> uVarApply = this.f101108b.apply(t10);
                io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                uVarApply.subscribe(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101107a.onError(th);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this, this.f101110d, j10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            io.reactivex.internal.subscriptions.j.c(this, this.f101110d, wVar);
        }
    }
}