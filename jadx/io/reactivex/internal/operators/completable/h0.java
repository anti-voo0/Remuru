package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: CompletableOnErrorComplete.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super Throwable> f98836b;

    /* JADX INFO: compiled from: CompletableOnErrorComplete.java */
    final class a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.f f98837a;

        a(io.reactivex.f fVar) {
            this.f98837a = fVar;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98837a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            try {
                if (h0.this.f98836b.test(th)) {
                    this.f98837a.onComplete();
                } else {
                    this.f98837a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f98837a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98837a.onSubscribe(cVar);
        }
    }

    public h0(io.reactivex.i iVar, qb.r<? super Throwable> rVar) {
        this.f98835a = iVar;
        this.f98836b = rVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98835a.subscribe(new a(fVar));
    }
}