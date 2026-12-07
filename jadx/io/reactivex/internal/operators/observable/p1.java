package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableInterval.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p1 extends io.reactivex.b0<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f102022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f102025d;

    /* JADX INFO: compiled from: ObservableInterval.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102026c = 346773832286157679L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Long> f102027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f102028b;

        a(io.reactivex.i0<? super Long> i0Var) {
            this.f102027a = i0Var;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != io.reactivex.internal.disposables.d.DISPOSED) {
                io.reactivex.i0<? super Long> i0Var = this.f102027a;
                long j10 = this.f102028b;
                this.f102028b = 1 + j10;
                i0Var.onNext(Long.valueOf(j10));
            }
        }
    }

    public p1(long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f102023b = j10;
        this.f102024c = j11;
        this.f102025d = timeUnit;
        this.f102022a = j0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super Long> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        io.reactivex.j0 j0Var = this.f102022a;
        if (!(j0Var instanceof io.reactivex.internal.schedulers.s)) {
            io.reactivex.internal.disposables.d.f(aVar, j0Var.h(aVar, this.f102023b, this.f102024c, this.f102025d));
            return;
        }
        j0.c cVarD = j0Var.d();
        io.reactivex.internal.disposables.d.f(aVar, cVarD);
        cVarD.d(aVar, this.f102023b, this.f102024c, this.f102025d);
    }
}