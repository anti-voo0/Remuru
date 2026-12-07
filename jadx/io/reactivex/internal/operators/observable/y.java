package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatWithMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f102491b;

    /* JADX INFO: compiled from: ObservableConcatWithMaybe.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102492d = -1953724749712440952L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.y<? extends T> f102494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102495c;

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.y<? extends T> yVar) {
            this.f102493a = i0Var;
            this.f102494b = yVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102495c) {
                this.f102493a.onComplete();
                return;
            }
            this.f102495c = true;
            io.reactivex.internal.disposables.d.c(this, null);
            io.reactivex.y<? extends T> yVar = this.f102494b;
            this.f102494b = null;
            yVar.subscribe(this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102493a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102493a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (!io.reactivex.internal.disposables.d.f(this, cVar) || this.f102495c) {
                return;
            }
            this.f102493a.onSubscribe(this);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f102493a.onNext(t10);
            this.f102493a.onComplete();
        }
    }

    public y(io.reactivex.b0<T> b0Var, io.reactivex.y<? extends T> yVar) {
        super(b0Var);
        this.f102491b = yVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102491b));
    }
}