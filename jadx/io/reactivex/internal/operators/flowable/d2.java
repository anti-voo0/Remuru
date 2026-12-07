package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableMapNotification.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d2<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends R> f99199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends R> f99200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable<? extends R> f99201d;

    /* JADX INFO: compiled from: FlowableMapNotification.java */
    static final class a<T, R> extends io.reactivex.internal.subscribers.t<T, R> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f99202k = 2757120512858778108L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f99203h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends R> f99204i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Callable<? extends R> f99205j;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends R> oVar, qb.o<? super Throwable, ? extends R> oVar2, Callable<? extends R> callable) {
            super(vVar);
            this.f99203h = oVar;
            this.f99204i = oVar2;
            this.f99205j = callable;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            try {
                R rCall = this.f99205j.call();
                io.reactivex.internal.functions.b.g(rCall, "The onComplete publisher returned is null");
                a(rCall);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f103298a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            try {
                R rApply = this.f99204i.apply(th);
                io.reactivex.internal.functions.b.g(rApply, "The onError publisher returned is null");
                a(rApply);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f103298a.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            try {
                R rApply = this.f99203h.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The onNext publisher returned is null");
                this.f103301d++;
                this.f103298a.onNext(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f103298a.onError(th);
            }
        }
    }

    public d2(io.reactivex.l<T> lVar, qb.o<? super T, ? extends R> oVar, qb.o<? super Throwable, ? extends R> oVar2, Callable<? extends R> callable) {
        super(lVar);
        this.f99199b = oVar;
        this.f99200c = oVar2;
        this.f99201d = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99199b, this.f99200c, this.f99201d));
    }
}