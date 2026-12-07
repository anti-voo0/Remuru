package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableMapNotification.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x1<T, R> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.g0<? extends R>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.g0<? extends R>> f102453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable<? extends io.reactivex.g0<? extends R>> f102454d;

    /* JADX INFO: compiled from: ObservableMapNotification.java */
    static final class a<T, R> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.g0<? extends R>> f102455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.g0<? extends R>> f102457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Callable<? extends io.reactivex.g0<? extends R>> f102458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f102459e;

        a(io.reactivex.i0<? super io.reactivex.g0<? extends R>> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, qb.o<? super Throwable, ? extends io.reactivex.g0<? extends R>> oVar2, Callable<? extends io.reactivex.g0<? extends R>> callable) {
            this.f102455a = i0Var;
            this.f102456b = oVar;
            this.f102457c = oVar2;
            this.f102458d = callable;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102459e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102459e.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            try {
                io.reactivex.g0<? extends R> g0VarCall = this.f102458d.call();
                io.reactivex.internal.functions.b.g(g0VarCall, "The onComplete ObservableSource returned is null");
                this.f102455a.onNext(g0VarCall);
                this.f102455a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102455a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            try {
                io.reactivex.g0<? extends R> g0VarApply = this.f102457c.apply(th);
                io.reactivex.internal.functions.b.g(g0VarApply, "The onError ObservableSource returned is null");
                this.f102455a.onNext(g0VarApply);
                this.f102455a.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f102455a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                io.reactivex.g0<? extends R> g0VarApply = this.f102456b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The onNext ObservableSource returned is null");
                this.f102455a.onNext(g0VarApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102455a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102459e, cVar)) {
                this.f102459e = cVar;
                this.f102455a.onSubscribe(this);
            }
        }
    }

    public x1(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, qb.o<? super Throwable, ? extends io.reactivex.g0<? extends R>> oVar2, Callable<? extends io.reactivex.g0<? extends R>> callable) {
        super(g0Var);
        this.f102452b = oVar;
        this.f102453c = oVar2;
        this.f102454d = callable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.g0<? extends R>> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102452b, this.f102453c, this.f102454d));
    }
}