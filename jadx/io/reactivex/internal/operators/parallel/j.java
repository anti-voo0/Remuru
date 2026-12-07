package io.reactivex.internal.operators.parallel;

import io.reactivex.q;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T, R> extends io.reactivex.parallel.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends R> f102674b;

    /* JADX INFO: compiled from: ParallelMap.java */
    static final class a<T, R> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rb.a<? super R> f102675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f102676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w f102677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102678d;

        a(rb.a<? super R> aVar, qb.o<? super T, ? extends R> oVar) {
            this.f102675a = aVar;
            this.f102676b = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102677c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102678d) {
                return;
            }
            this.f102678d = true;
            this.f102675a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102678d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102678d = true;
                this.f102675a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102678d) {
                return;
            }
            try {
                R rApply = this.f102676b.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null value");
                this.f102675a.onNext(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102677c, wVar)) {
                this.f102677c = wVar;
                this.f102675a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102677c.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f102678d) {
                return false;
            }
            try {
                R rApply = this.f102676b.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null value");
                return this.f102675a.tryOnNext(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: ParallelMap.java */
    static final class b<T, R> implements q<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f102679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f102680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w f102681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102682d;

        b(v<? super R> vVar, qb.o<? super T, ? extends R> oVar) {
            this.f102679a = vVar;
            this.f102680b = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102681c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102682d) {
                return;
            }
            this.f102682d = true;
            this.f102679a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102682d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102682d = true;
                this.f102679a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102682d) {
                return;
            }
            try {
                R rApply = this.f102680b.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null value");
                this.f102679a.onNext(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102681c, wVar)) {
                this.f102681c = wVar;
                this.f102679a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102681c.request(j10);
        }
    }

    public j(io.reactivex.parallel.b<T> bVar, qb.o<? super T, ? extends R> oVar) {
        this.f102673a = bVar;
        this.f102674b = oVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102673a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super R>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                v<? super R> vVar = vVarArr[i10];
                if (vVar instanceof rb.a) {
                    vVarArr2[i10] = new a((rb.a) vVar, this.f102674b);
                } else {
                    vVarArr2[i10] = new b(vVar, this.f102674b);
                }
            }
            this.f102673a.Q(vVarArr2);
        }
    }
}