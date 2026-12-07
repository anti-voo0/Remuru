package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableAndThenCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f98766b;

    /* JADX INFO: compiled from: CompletableAndThenCompletable.java */
    static final class a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f98767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.f f98768b;

        a(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.f fVar) {
            this.f98767a = atomicReference;
            this.f98768b = fVar;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98768b.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98768b.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f98767a, cVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompletableAndThenCompletable.java */
    static final class C1067b extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f98769c = -4101678820158072998L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i f98771b;

        C1067b(io.reactivex.f fVar, io.reactivex.i iVar) {
            this.f98770a = fVar;
            this.f98771b = iVar;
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
            this.f98771b.subscribe(new a(this, this.f98770a));
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98770a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f98770a.onSubscribe(this);
            }
        }
    }

    public b(io.reactivex.i iVar, io.reactivex.i iVar2) {
        this.f98765a = iVar;
        this.f98766b = iVar2;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98765a.subscribe(new C1067b(fVar, this.f98766b));
    }
}