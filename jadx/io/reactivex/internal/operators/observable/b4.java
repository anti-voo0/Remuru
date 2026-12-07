package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b4 extends io.reactivex.b0<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.j0 f101322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101324c;

    /* JADX INFO: compiled from: ObservableTimer.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f101325b = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Long> f101326a;

        a(io.reactivex.i0<? super Long> i0Var) {
            this.f101326a = i0Var;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.g(this, cVar);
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
            this.f101326a.onNext(0L);
            lazySet(io.reactivex.internal.disposables.e.INSTANCE);
            this.f101326a.onComplete();
        }
    }

    public b4(long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f101323b = j10;
        this.f101324c = timeUnit;
        this.f101322a = j0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super Long> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.g(aVar, this.f101322a.g(aVar, this.f101323b, this.f101324c));
    }
}