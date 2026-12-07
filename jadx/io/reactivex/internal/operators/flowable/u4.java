package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FlowableUsing.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u4<T, D> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends D> f100244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super D, ? extends org.reactivestreams.u<? extends T>> f100245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super D> f100246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f100247d;

    /* JADX INFO: compiled from: FlowableUsing.java */
    static final class a<T, D> extends AtomicBoolean implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f100248f = 5904473792286235046L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final D f100250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.g<? super D> f100251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f100252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f100253e;

        a(org.reactivestreams.v<? super T> vVar, D d10, qb.g<? super D> gVar, boolean z10) {
            this.f100249a = vVar;
            this.f100250b = d10;
            this.f100251c = gVar;
            this.f100252d = z10;
        }

        void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f100251c.accept(this.f100250b);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            a();
            this.f100253e.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (!this.f100252d) {
                this.f100249a.onComplete();
                this.f100253e.cancel();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f100251c.accept(this.f100250b);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100249a.onError(th);
                    return;
                }
            }
            this.f100253e.cancel();
            this.f100249a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (!this.f100252d) {
                this.f100249a.onError(th);
                this.f100253e.cancel();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f100251c.accept(this.f100250b);
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                    io.reactivex.exceptions.a.b(th);
                }
            } else {
                th = null;
            }
            this.f100253e.cancel();
            if (th != null) {
                this.f100249a.onError(new CompositeException(th, th));
            } else {
                this.f100249a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100249a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100253e, wVar)) {
                this.f100253e = wVar;
                this.f100249a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100253e.request(j10);
        }
    }

    public u4(Callable<? extends D> callable, qb.o<? super D, ? extends org.reactivestreams.u<? extends T>> oVar, qb.g<? super D> gVar, boolean z10) {
        this.f100244a = callable;
        this.f100245b = oVar;
        this.f100246c = gVar;
        this.f100247d = z10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            D dCall = this.f100244a.call();
            try {
                org.reactivestreams.u<? extends T> uVarApply = this.f100245b.apply(dCall);
                io.reactivex.internal.functions.b.g(uVarApply, "The sourceSupplier returned a null Publisher");
                uVarApply.subscribe(new a(vVar, dCall, this.f100246c, this.f100247d));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                try {
                    this.f100246c.accept(dCall);
                    io.reactivex.internal.subscriptions.g.b(th, vVar);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.internal.subscriptions.g.b(new CompositeException(th, th2), vVar);
                }
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            io.reactivex.internal.subscriptions.g.b(th3, vVar);
        }
    }
}