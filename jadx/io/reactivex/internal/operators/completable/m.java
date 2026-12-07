package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: CompletableDoOnEvent.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super Throwable> f98897b;

    /* JADX INFO: compiled from: CompletableDoOnEvent.java */
    final class a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.f f98898a;

        a(io.reactivex.f fVar) {
            this.f98898a = fVar;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            try {
                m.this.f98897b.accept(null);
                this.f98898a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f98898a.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            try {
                m.this.f98897b.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f98898a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98898a.onSubscribe(cVar);
        }
    }

    public m(io.reactivex.i iVar, qb.g<? super Throwable> gVar) {
        this.f98896a = iVar;
        this.f98897b = gVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98896a.subscribe(new a(fVar));
    }
}