package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableDisposeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f98871b;

    /* JADX INFO: compiled from: CompletableDisposeOn.java */
    static final class a implements io.reactivex.f, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f98873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f98874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f98875d;

        a(io.reactivex.f fVar, io.reactivex.j0 j0Var) {
            this.f98872a = fVar;
            this.f98873b = j0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98875d = true;
            this.f98873b.f(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98875d;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98875d) {
                return;
            }
            this.f98872a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (this.f98875d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f98872a.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98874c, cVar)) {
                this.f98874c = cVar;
                this.f98872a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f98874c.dispose();
            this.f98874c = io.reactivex.internal.disposables.d.DISPOSED;
        }
    }

    public k(io.reactivex.i iVar, io.reactivex.j0 j0Var) {
        this.f98870a = iVar;
        this.f98871b = j0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98870a.subscribe(new a(fVar, this.f98871b));
    }
}