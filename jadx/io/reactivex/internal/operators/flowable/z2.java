package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableReduceMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z2<T> extends io.reactivex.s<T> implements rb.h<T>, rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f100575b;

    /* JADX INFO: compiled from: FlowableReduceMaybe.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<T, T, T> f100577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f100578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f100579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f100580e;

        a(io.reactivex.v<? super T> vVar, qb.c<T, T, T> cVar) {
            this.f100576a = vVar;
            this.f100577b = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100579d.cancel();
            this.f100580e = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100580e;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100580e) {
                return;
            }
            this.f100580e = true;
            T t10 = this.f100578c;
            if (t10 != null) {
                this.f100576a.onSuccess(t10);
            } else {
                this.f100576a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100580e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100580e = true;
                this.f100576a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100580e) {
                return;
            }
            T t11 = this.f100578c;
            if (t11 == null) {
                this.f100578c = t10;
                return;
            }
            try {
                T tApply = this.f100577b.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The reducer returned a null value");
                this.f100578c = tApply;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100579d.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100579d, wVar)) {
                this.f100579d = wVar;
                this.f100576a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public z2(io.reactivex.l<T> lVar, qb.c<T, T, T> cVar) {
        this.f100574a = lVar;
        this.f100575b = cVar;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new y2(this.f100574a, this.f100575b));
    }

    @Override // rb.h
    public org.reactivestreams.u<T> source() {
        return this.f100574a;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100574a.subscribe((io.reactivex.q) new a(vVar, this.f100575b));
    }
}