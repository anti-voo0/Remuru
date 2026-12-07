package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableScan.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f99790b;

    /* JADX INFO: compiled from: FlowableScan.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<T, T, T> f99792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f99794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f99795e;

        a(org.reactivestreams.v<? super T> vVar, qb.c<T, T, T> cVar) {
            this.f99791a = vVar;
            this.f99792b = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99793c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99795e) {
                return;
            }
            this.f99795e = true;
            this.f99791a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99795e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99795e = true;
                this.f99791a.onError(th);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99795e) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f99791a;
            T t11 = this.f99794d;
            if (t11 == null) {
                this.f99794d = t10;
                vVar.onNext(t10);
                return;
            }
            try {
                T tApply = this.f99792b.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The value returned by the accumulator is null");
                this.f99794d = tApply;
                vVar.onNext(tApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99793c.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99793c, wVar)) {
                this.f99793c = wVar;
                this.f99791a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99793c.request(j10);
        }
    }

    public n3(io.reactivex.l<T> lVar, qb.c<T, T, T> cVar) {
        super(lVar);
        this.f99790b = cVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99790b));
    }
}