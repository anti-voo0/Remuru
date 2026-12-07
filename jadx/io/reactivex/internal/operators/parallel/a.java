package io.reactivex.internal.operators.parallel;

import java.util.concurrent.Callable;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelCollect.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T, C> extends io.reactivex.parallel.b<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<? extends T> f102586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends C> f102587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.b<? super C, ? super T> f102588c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParallelCollect.java */
    static final class C1127a<T, C> extends io.reactivex.internal.subscribers.h<T, C> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final long f102589s = -4767392946044436228L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final qb.b<? super C, ? super T> f102590p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        C f102591q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f102592r;

        C1127a(v<? super C> vVar, C c10, qb.b<? super C, ? super T> bVar) {
            super(vVar);
            this.f102591q = c10;
            this.f102590p = bVar;
        }

        @Override // io.reactivex.internal.subscribers.h, io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f103239m.cancel();
        }

        @Override // io.reactivex.internal.subscribers.h, org.reactivestreams.v
        public void onComplete() {
            if (this.f102592r) {
                return;
            }
            this.f102592r = true;
            C c10 = this.f102591q;
            this.f102591q = null;
            d(c10);
        }

        @Override // io.reactivex.internal.subscribers.h, org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102592r) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102592r = true;
            this.f102591q = null;
            this.f103328b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102592r) {
                return;
            }
            try {
                this.f102590p.accept(this.f102591q, t10);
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

    public a(io.reactivex.parallel.b<? extends T> bVar, Callable<? extends C> callable, qb.b<? super C, ? super T> bVar2) {
        this.f102586a = bVar;
        this.f102587b = callable;
        this.f102588c = bVar2;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102586a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super C>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super Object>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    C cCall = this.f102587b.call();
                    io.reactivex.internal.functions.b.g(cCall, "The initialSupplier returned a null value");
                    vVarArr2[i10] = new C1127a(vVarArr[i10], cCall, this.f102588c);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    V(vVarArr, th);
                    return;
                }
            }
            this.f102586a.Q(vVarArr2);
        }
    }

    void V(v<?>[] vVarArr, Throwable th) {
        for (v<?> vVar : vVarArr) {
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}