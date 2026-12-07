package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservablePublishSelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j2<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.b0<T>, ? extends io.reactivex.g0<R>> f101685b;

    /* JADX INFO: compiled from: ObservablePublishSelector.java */
    static final class a<T, R> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.subjects.e<T> f101686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101687b;

        a(io.reactivex.subjects.e<T> eVar, AtomicReference<io.reactivex.disposables.c> atomicReference) {
            this.f101686a = eVar;
            this.f101687b = atomicReference;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101686a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101686a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101686a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101687b, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservablePublishSelector.java */
    static final class b<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<R>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f101688c = 854110278590336484L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101690b;

        b(io.reactivex.i0<? super R> i0Var) {
            this.f101689a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101690b.dispose();
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101690b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this);
            this.f101689a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this);
            this.f101689a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(R r10) {
            this.f101689a.onNext(r10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101690b, cVar)) {
                this.f101690b = cVar;
                this.f101689a.onSubscribe(this);
            }
        }
    }

    public j2(io.reactivex.g0<T> g0Var, qb.o<? super io.reactivex.b0<T>, ? extends io.reactivex.g0<R>> oVar) {
        super(g0Var);
        this.f101685b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        io.reactivex.subjects.e eVarN8 = io.reactivex.subjects.e.n8();
        try {
            io.reactivex.g0<R> g0VarApply = this.f101685b.apply(eVarN8);
            io.reactivex.internal.functions.b.g(g0VarApply, "The selector returned a null ObservableSource");
            io.reactivex.g0<R> g0Var = g0VarApply;
            b bVar = new b(i0Var);
            g0Var.b(bVar);
            this.f101221a.b(new a(eVarN8, bVar));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}