package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101922b;

    /* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
    static final class a<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f101924b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101926d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101925c = new io.reactivex.internal.disposables.h();

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.g0<? extends T> g0Var) {
            this.f101923a = i0Var;
            this.f101924b = g0Var;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (!this.f101926d) {
                this.f101923a.onComplete();
            } else {
                this.f101926d = false;
                this.f101924b.b(this);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101923a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101926d) {
                this.f101926d = false;
            }
            this.f101923a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f101925c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.e(hVar, cVar);
        }
    }

    public n3(io.reactivex.g0<T> g0Var, io.reactivex.g0<? extends T> g0Var2) {
        super(g0Var);
        this.f101922b = g0Var2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var, this.f101922b);
        i0Var.onSubscribe(aVar.f101925c);
        this.f101221a.b(aVar);
    }
}