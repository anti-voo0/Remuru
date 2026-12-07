package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: FlowableOnErrorNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends T>> f100013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f100014c;

    /* JADX INFO: compiled from: FlowableOnErrorNext.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f100015p = 4063763155303814625L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100016j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends T>> f100017k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final boolean f100018l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f100019m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f100020n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f100021o;

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends T>> oVar, boolean z10) {
            super(false);
            this.f100016j = vVar;
            this.f100017k = oVar;
            this.f100018l = z10;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100020n) {
                return;
            }
            this.f100020n = true;
            this.f100019m = true;
            this.f100016j.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100019m) {
                if (this.f100020n) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                } else {
                    this.f100016j.onError(th);
                    return;
                }
            }
            this.f100019m = true;
            if (this.f100018l && !(th instanceof Exception)) {
                this.f100016j.onError(th);
                return;
            }
            try {
                org.reactivestreams.u<? extends T> uVarApply = this.f100017k.apply(th);
                io.reactivex.internal.functions.b.g(uVarApply, "The nextSupplier returned a null Publisher");
                org.reactivestreams.u<? extends T> uVar = uVarApply;
                long j10 = this.f100021o;
                if (j10 != 0) {
                    g(j10);
                }
                uVar.subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f100016j.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100020n) {
                return;
            }
            if (!this.f100019m) {
                this.f100021o++;
            }
            this.f100016j.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            h(wVar);
        }
    }

    public q2(io.reactivex.l<T> lVar, qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends T>> oVar, boolean z10) {
        super(lVar);
        this.f100013b = oVar;
        this.f100014c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar, this.f100013b, this.f100014c);
        vVar.onSubscribe(aVar);
        this.f98956a.subscribe((io.reactivex.q) aVar);
    }
}