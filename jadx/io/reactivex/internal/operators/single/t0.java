package io.reactivex.internal.operators.single;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleTimer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends io.reactivex.k0<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f102965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f102966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.j0 f102967c;

    /* JADX INFO: compiled from: SingleTimer.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f102968b = 8465401857522493082L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Long> f102969a;

        a(io.reactivex.n0<? super Long> n0Var) {
            this.f102969a = n0Var;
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
            this.f102969a.onSuccess(0L);
        }
    }

    public t0(long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f102965a = j10;
        this.f102966b = timeUnit;
        this.f102967c = j0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Long> n0Var) {
        a aVar = new a(n0Var);
        n0Var.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.c(aVar, this.f102967c.g(aVar, this.f102965a, this.f102966b));
    }
}