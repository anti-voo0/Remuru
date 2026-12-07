package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleResumeNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.q0<? extends T>> f102917b;

    /* JADX INFO: compiled from: SingleResumeNext.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102918c = -5314538511045349925L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.q0<? extends T>> f102920b;

        a(io.reactivex.n0<? super T> n0Var, qb.o<? super Throwable, ? extends io.reactivex.q0<? extends T>> oVar) {
            this.f102919a = n0Var;
            this.f102920b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            try {
                io.reactivex.q0<? extends T> q0VarApply = this.f102920b.apply(th);
                io.reactivex.internal.functions.b.g(q0VarApply, "The nextFunction returned a null SingleSource.");
                q0VarApply.subscribe(new io.reactivex.internal.observers.z(this, this.f102919a));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f102919a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f102919a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102919a.onSuccess(t10);
        }
    }

    public p0(io.reactivex.q0<? extends T> q0Var, qb.o<? super Throwable, ? extends io.reactivex.q0<? extends T>> oVar) {
        this.f102916a = q0Var;
        this.f102917b = oVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102916a.subscribe(new a(n0Var, this.f102917b));
    }
}