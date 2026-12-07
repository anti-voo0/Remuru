package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f98947a;

    /* JADX INFO: compiled from: CompletableFromSingle.java */
    static final class a<T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98948a;

        a(io.reactivex.f fVar) {
            this.f98948a = fVar;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f98948a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98948a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f98948a.onComplete();
        }
    }

    public v(io.reactivex.q0<T> q0Var) {
        this.f98947a = q0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98947a.subscribe(new a(fVar));
    }
}