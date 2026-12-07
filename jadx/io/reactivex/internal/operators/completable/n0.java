package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableTimer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f98914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f98915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.j0 f98916c;

    /* JADX INFO: compiled from: CompletableTimer.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f98917b = 3167244060586201109L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98918a;

        a(io.reactivex.f fVar) {
            this.f98918a = fVar;
        }

        void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f98918a.onComplete();
        }
    }

    public n0(long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f98914a = j10;
        this.f98915b = timeUnit;
        this.f98916c = j0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar);
        fVar.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.c(aVar, this.f98916c.g(aVar, this.f98914a, this.f98915b));
    }
}