package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.n0;
import io.reactivex.q0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleFlatMapObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q0<T> f101216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends g0<? extends R>> f101217b;

    /* JADX INFO: compiled from: SingleFlatMapObservable.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements i0<R>, n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f101218c = -8948264376121066672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends g0<? extends R>> f101220b;

        a(i0<? super R> i0Var, qb.o<? super T, ? extends g0<? extends R>> oVar) {
            this.f101219a = i0Var;
            this.f101220b = oVar;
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
            this.f101219a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101219a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(R r10) {
            this.f101219a.onNext(r10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                g0<? extends R> g0VarApply = this.f101220b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null Publisher");
                g0VarApply.b(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101219a.onError(th);
            }
        }
    }

    public s(q0<T> q0Var, qb.o<? super T, ? extends g0<? extends R>> oVar) {
        this.f101216a = q0Var;
        this.f101217b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        a aVar = new a(i0Var, this.f101217b);
        i0Var.onSubscribe(aVar);
        this.f101216a.subscribe(aVar);
    }
}