package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableToList.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r4<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f100067b;

    /* JADX INFO: compiled from: FlowableToList.java */
    static final class a<T, U extends Collection<? super T>> extends io.reactivex.internal.subscriptions.f<U> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f100068n = -8134157938864266736L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        org.reactivestreams.w f100069m;

        /* JADX WARN: Multi-variable type inference failed */
        a(org.reactivestreams.v<? super U> vVar, U u10) {
            super(vVar);
            this.f103329c = u10;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100069m.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            d(this.f103329c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f103329c = null;
            this.f103328b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            Collection collection = (Collection) this.f103329c;
            if (collection != null) {
                collection.add(t10);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100069m, wVar)) {
                this.f100069m = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public r4(io.reactivex.l<T> lVar, Callable<U> callable) {
        super(lVar);
        this.f100067b = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        try {
            U uCall = this.f100067b.call();
            io.reactivex.internal.functions.b.g(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, uCall));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}