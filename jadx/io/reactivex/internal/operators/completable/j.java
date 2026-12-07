package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableDetach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98861a;

    /* JADX INFO: compiled from: CompletableDetach.java */
    static final class a implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        io.reactivex.f f98862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f98863b;

        a(io.reactivex.f fVar) {
            this.f98862a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98862a = null;
            this.f98863b.dispose();
            this.f98863b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98863b.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98863b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.f fVar = this.f98862a;
            if (fVar != null) {
                this.f98862a = null;
                fVar.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98863b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.f fVar = this.f98862a;
            if (fVar != null) {
                this.f98862a = null;
                fVar.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98863b, cVar)) {
                this.f98863b = cVar;
                this.f98862a.onSubscribe(this);
            }
        }
    }

    public j(io.reactivex.i iVar) {
        this.f98861a = iVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98861a.subscribe(new a(fVar));
    }
}