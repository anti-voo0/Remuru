package io.reactivex.internal.operators.maybe;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeTimer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l1 extends io.reactivex.s<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f100814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f100815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.j0 f100816c;

    /* JADX INFO: compiled from: MaybeTimer.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100817b = 2875964065294031672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super Long> f100818a;

        a(io.reactivex.v<? super Long> vVar) {
            this.f100818a = vVar;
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
            this.f100818a.onSuccess(0L);
        }
    }

    public l1(long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f100814a = j10;
        this.f100815b = timeUnit;
        this.f100816c = j0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super Long> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.c(aVar, this.f100816c.g(aVar, this.f100814a, this.f100815b));
    }
}