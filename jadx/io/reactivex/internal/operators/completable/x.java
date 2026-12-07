package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableHide.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98950a;

    /* JADX INFO: compiled from: CompletableHide.java */
    static final class a implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f98952b;

        a(io.reactivex.f fVar) {
            this.f98951a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98952b.dispose();
            this.f98952b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98952b.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98951a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98951a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98952b, cVar)) {
                this.f98952b = cVar;
                this.f98951a.onSubscribe(this);
            }
        }
    }

    public x(io.reactivex.i iVar) {
        this.f98950a = iVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98950a.subscribe(new a(fVar));
    }
}