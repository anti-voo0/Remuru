package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDematerialize.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m0<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.a0<R>> f99729b;

    /* JADX INFO: compiled from: FlowableDematerialize.java */
    static final class a<T, R> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.a0<R>> f99731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f99732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99733d;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.a0<R>> oVar) {
            this.f99730a = vVar;
            this.f99731b = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99733d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99732c) {
                return;
            }
            this.f99732c = true;
            this.f99730a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99732c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99732c = true;
                this.f99730a.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99732c) {
                if (t10 instanceof io.reactivex.a0) {
                    io.reactivex.a0 a0Var = (io.reactivex.a0) t10;
                    if (a0Var.g()) {
                        io.reactivex.plugins.a.Y(a0Var.d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                io.reactivex.a0<R> a0VarApply = this.f99731b.apply(t10);
                io.reactivex.internal.functions.b.g(a0VarApply, "The selector returned a null Notification");
                io.reactivex.a0<R> a0Var2 = a0VarApply;
                if (a0Var2.g()) {
                    this.f99733d.cancel();
                    onError(a0Var2.d());
                } else if (!a0Var2.f()) {
                    this.f99730a.onNext((Object) a0Var2.e());
                } else {
                    this.f99733d.cancel();
                    onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99733d.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99733d, wVar)) {
                this.f99733d = wVar;
                this.f99730a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99733d.request(j10);
        }
    }

    public m0(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.a0<R>> oVar) {
        super(lVar);
        this.f99729b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99729b));
    }
}