package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: FlowableOnErrorReturn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends T> f100064b;

    /* JADX INFO: compiled from: FlowableOnErrorReturn.java */
    static final class a<T> extends io.reactivex.internal.subscribers.t<T, T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f100065i = -3740826063558713822L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends T> f100066h;

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super Throwable, ? extends T> oVar) {
            super(vVar);
            this.f100066h = oVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f103298a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            try {
                T tApply = this.f100066h.apply(th);
                io.reactivex.internal.functions.b.g(tApply, "The valueSupplier returned a null value");
                a(tApply);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f103298a.onError(new CompositeException(th, th2));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f103301d++;
            this.f103298a.onNext((Object) t10);
        }
    }

    public r2(io.reactivex.l<T> lVar, qb.o<? super Throwable, ? extends T> oVar) {
        super(lVar);
        this.f100064b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100064b));
    }
}