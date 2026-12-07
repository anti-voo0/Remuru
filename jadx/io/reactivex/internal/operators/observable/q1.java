package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableIntervalRange.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q1 extends io.reactivex.b0<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f102084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f102087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f102088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final TimeUnit f102089f;

    /* JADX INFO: compiled from: ObservableIntervalRange.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102090d = 1891866368734007884L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Long> f102091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f102093c;

        a(io.reactivex.i0<? super Long> i0Var, long j10, long j11) {
            this.f102091a = i0Var;
            this.f102093c = j10;
            this.f102092b = j11;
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
            if (isDisposed()) {
                return;
            }
            long j10 = this.f102093c;
            this.f102091a.onNext(Long.valueOf(j10));
            if (j10 != this.f102092b) {
                this.f102093c = j10 + 1;
            } else {
                io.reactivex.internal.disposables.d.a(this);
                this.f102091a.onComplete();
            }
        }
    }

    public q1(long j10, long j11, long j12, long j13, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f102087d = j12;
        this.f102088e = j13;
        this.f102089f = timeUnit;
        this.f102084a = j0Var;
        this.f102085b = j10;
        this.f102086c = j11;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super Long> i0Var) {
        a aVar = new a(i0Var, this.f102085b, this.f102086c);
        i0Var.onSubscribe(aVar);
        io.reactivex.j0 j0Var = this.f102084a;
        if (!(j0Var instanceof io.reactivex.internal.schedulers.s)) {
            io.reactivex.internal.disposables.d.f(aVar, j0Var.h(aVar, this.f102087d, this.f102088e, this.f102089f));
            return;
        }
        j0.c cVarD = j0Var.d();
        io.reactivex.internal.disposables.d.f(aVar, cVarD);
        cVarD.d(aVar, this.f102087d, this.f102088e, this.f102089f);
    }
}