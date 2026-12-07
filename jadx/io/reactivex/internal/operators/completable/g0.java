package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableObserveOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f98829b;

    /* JADX INFO: compiled from: CompletableObserveOn.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98830d = 8571289934935992137L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f98832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Throwable f98833c;

        a(io.reactivex.f fVar, io.reactivex.j0 j0Var) {
            this.f98831a = fVar;
            this.f98832b = j0Var;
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
            io.reactivex.internal.disposables.d.c(this, this.f98832b.f(this));
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98833c = th;
            io.reactivex.internal.disposables.d.c(this, this.f98832b.f(this));
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f98831a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f98833c;
            if (th == null) {
                this.f98831a.onComplete();
            } else {
                this.f98833c = null;
                this.f98831a.onError(th);
            }
        }
    }

    public g0(io.reactivex.i iVar, io.reactivex.j0 j0Var) {
        this.f98828a = iVar;
        this.f98829b = j0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98828a.subscribe(new a(fVar, this.f98829b));
    }
}