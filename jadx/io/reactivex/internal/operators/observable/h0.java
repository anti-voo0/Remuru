package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0<T, U> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<U> f101577b;

    /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
    final class a implements io.reactivex.i0<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101580c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
        final class C1116a implements io.reactivex.i0<T> {
            C1116a() {
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                a.this.f101579b.onComplete();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                a.this.f101579b.onError(th);
            }

            @Override // io.reactivex.i0
            public void onNext(T t10) {
                a.this.f101579b.onNext(t10);
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.h hVar = a.this.f101578a;
                hVar.getClass();
                io.reactivex.internal.disposables.d.e(hVar, cVar);
            }
        }

        a(io.reactivex.internal.disposables.h hVar, io.reactivex.i0<? super T> i0Var) {
            this.f101578a = hVar;
            this.f101579b = i0Var;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101580c) {
                return;
            }
            this.f101580c = true;
            h0.this.f101576a.b(new C1116a());
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101580c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101580c = true;
                this.f101579b.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(U u10) {
            onComplete();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f101578a;
            hVar.getClass();
            io.reactivex.internal.disposables.d.e(hVar, cVar);
        }
    }

    public h0(io.reactivex.g0<? extends T> g0Var, io.reactivex.g0<U> g0Var2) {
        this.f101576a = g0Var;
        this.f101577b = g0Var2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
        i0Var.onSubscribe(hVar);
        this.f101577b.b(new a(hVar, i0Var));
    }
}