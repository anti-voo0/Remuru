package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: ObservableOnErrorNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.g0<? extends T>> f101455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101456c;

    /* JADX INFO: compiled from: ObservableOnErrorNext.java */
    static final class a<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.g0<? extends T>> f101458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101460d = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f101462f;

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super Throwable, ? extends io.reactivex.g0<? extends T>> oVar, boolean z10) {
            this.f101457a = i0Var;
            this.f101458b = oVar;
            this.f101459c = z10;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101462f) {
                return;
            }
            this.f101462f = true;
            this.f101461e = true;
            this.f101457a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101461e) {
                if (this.f101462f) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                } else {
                    this.f101457a.onError(th);
                    return;
                }
            }
            this.f101461e = true;
            if (this.f101459c && !(th instanceof Exception)) {
                this.f101457a.onError(th);
                return;
            }
            try {
                io.reactivex.g0<? extends T> g0VarApply = this.f101458b.apply(th);
                if (g0VarApply != null) {
                    g0VarApply.b(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.f101457a.onError(nullPointerException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f101457a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101462f) {
                return;
            }
            this.f101457a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f101460d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public e2(io.reactivex.g0<T> g0Var, qb.o<? super Throwable, ? extends io.reactivex.g0<? extends T>> oVar, boolean z10) {
        super(g0Var);
        this.f101455b = oVar;
        this.f101456c = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var, this.f101455b, this.f101456c);
        i0Var.onSubscribe(aVar.f101460d);
        this.f101221a.b(aVar);
    }
}