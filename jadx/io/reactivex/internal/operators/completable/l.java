package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableDoFinally.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f98883b;

    /* JADX INFO: compiled from: CompletableDoFinally.java */
    static final class a extends AtomicInteger implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98884d = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.a f98886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f98887c;

        a(io.reactivex.f fVar, qb.a aVar) {
            this.f98885a = fVar;
            this.f98886b = aVar;
        }

        void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f98886b.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98887c.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98887c.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98885a.onComplete();
            a();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98885a.onError(th);
            a();
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98887c, cVar)) {
                this.f98887c = cVar;
                this.f98885a.onSubscribe(this);
            }
        }
    }

    public l(io.reactivex.i iVar, qb.a aVar) {
        this.f98882a = iVar;
        this.f98883b = aVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98882a.subscribe(new a(fVar, this.f98883b));
    }
}