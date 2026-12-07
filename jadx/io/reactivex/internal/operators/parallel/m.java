package io.reactivex.internal.operators.parallel;

import java.util.concurrent.Callable;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelReduce.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T, R> extends io.reactivex.parallel.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<? extends T> f102710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<R> f102711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<R, ? super T, R> f102712c;

    /* JADX INFO: compiled from: ParallelReduce.java */
    static final class a<T, R> extends io.reactivex.internal.subscribers.h<T, R> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final long f102713s = 8200530050639449080L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final qb.c<R, ? super T, R> f102714p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        R f102715q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f102716r;

        a(v<? super R> vVar, R r10, qb.c<R, ? super T, R> cVar) {
            super(vVar);
            this.f102715q = r10;
            this.f102714p = cVar;
        }

        @Override // io.reactivex.internal.subscribers.h, io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f103239m.cancel();
        }

        @Override // io.reactivex.internal.subscribers.h, org.reactivestreams.v
        public void onComplete() {
            if (this.f102716r) {
                return;
            }
            this.f102716r = true;
            R r10 = this.f102715q;
            this.f102715q = null;
            d(r10);
        }

        @Override // io.reactivex.internal.subscribers.h, org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102716r) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102716r = true;
            this.f102715q = null;
            this.f103328b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102716r) {
                return;
            }
            try {
                R rApply = this.f102714p.apply(this.f102715q, t10);
                io.reactivex.internal.functions.b.g(rApply, "The reducer returned a null value");
                this.f102715q = rApply;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.internal.subscribers.h, io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f103239m, wVar)) {
                this.f103239m = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public m(io.reactivex.parallel.b<? extends T> bVar, Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        this.f102710a = bVar;
        this.f102711b = callable;
        this.f102712c = cVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102710a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super R>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super Object>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    R rCall = this.f102711b.call();
                    io.reactivex.internal.functions.b.g(rCall, "The initialSupplier returned a null value");
                    vVarArr2[i10] = new a(vVarArr[i10], rCall, this.f102712c);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    V(vVarArr, th);
                    return;
                }
            }
            this.f102710a.Q(vVarArr2);
        }
    }

    void V(v<?>[] vVarArr, Throwable th) {
        for (v<?> vVar : vVarArr) {
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}