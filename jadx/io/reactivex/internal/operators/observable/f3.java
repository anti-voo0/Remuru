package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableSingleMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f3<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101486a;

    /* JADX INFO: compiled from: ObservableSingleMaybe.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f101487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f101489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101490d;

        a(io.reactivex.v<? super T> vVar) {
            this.f101487a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101488b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101488b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101490d) {
                return;
            }
            this.f101490d = true;
            T t10 = this.f101489c;
            this.f101489c = null;
            if (t10 == null) {
                this.f101487a.onComplete();
            } else {
                this.f101487a.onSuccess(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101490d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101490d = true;
                this.f101487a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101490d) {
                return;
            }
            if (this.f101489c == null) {
                this.f101489c = t10;
                return;
            }
            this.f101490d = true;
            this.f101488b.dispose();
            this.f101487a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101488b, cVar)) {
                this.f101488b = cVar;
                this.f101487a.onSubscribe(this);
            }
        }
    }

    public f3(io.reactivex.g0<T> g0Var) {
        this.f101486a = g0Var;
    }

    @Override // io.reactivex.s
    public void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f101486a.b(new a(vVar));
    }
}