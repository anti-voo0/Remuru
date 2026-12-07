package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f98941a;

    /* JADX INFO: compiled from: CompletableFromObservable.java */
    static final class a<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98942a;

        a(io.reactivex.f fVar) {
            this.f98942a = fVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f98942a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f98942a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98942a.onSubscribe(cVar);
        }
    }

    public s(io.reactivex.g0<T> g0Var) {
        this.f98941a = g0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98941a.b(new a(fVar));
    }
}