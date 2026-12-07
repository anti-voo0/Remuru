package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleFlatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f103010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f103011b;

    /* JADX INFO: compiled from: SingleFlatMapCompletable.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103012c = -2177128922851101253L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f103013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f103014b;

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar) {
            this.f103013a = fVar;
            this.f103014b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f103013a.onComplete();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f103013a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                io.reactivex.i iVarApply = this.f103014b.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                if (isDisposed()) {
                    return;
                }
                iVar.subscribe(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    public y(io.reactivex.q0<T> q0Var, qb.o<? super T, ? extends io.reactivex.i> oVar) {
        this.f103010a = q0Var;
        this.f103011b = oVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this.f103011b);
        fVar.onSubscribe(aVar);
        this.f103010a.subscribe(aVar);
    }
}