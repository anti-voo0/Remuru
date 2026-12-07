package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: ObservableOnErrorReturn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends T> f101482b;

    /* JADX INFO: compiled from: ObservableOnErrorReturn.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends T> f101484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101485c;

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super Throwable, ? extends T> oVar) {
            this.f101483a = i0Var;
            this.f101484b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101485c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101485c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101483a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            try {
                T tApply = this.f101484b.apply(th);
                if (tApply != null) {
                    this.f101483a.onNext(tApply);
                    this.f101483a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f101483a.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f101483a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101483a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101485c, cVar)) {
                this.f101485c = cVar;
                this.f101483a.onSubscribe(this);
            }
        }
    }

    public f2(io.reactivex.g0<T> g0Var, qb.o<? super Throwable, ? extends T> oVar) {
        super(g0Var);
        this.f101482b = oVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101482b));
    }
}