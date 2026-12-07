package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f98840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f98841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f98842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f98843e;

    /* JADX INFO: compiled from: CompletableDelay.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, Runnable, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f98844g = 465972761105851022L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f98846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f98847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f98848d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f98849e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Throwable f98850f;

        a(io.reactivex.f fVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
            this.f98845a = fVar;
            this.f98846b = j10;
            this.f98847c = timeUnit;
            this.f98848d = j0Var;
            this.f98849e = z10;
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
            io.reactivex.internal.disposables.d.c(this, this.f98848d.g(this, this.f98846b, this.f98847c));
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98850f = th;
            io.reactivex.internal.disposables.d.c(this, this.f98848d.g(this, this.f98849e ? this.f98846b : 0L, this.f98847c));
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f98845a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f98850f;
            this.f98850f = null;
            if (th != null) {
                this.f98845a.onError(th);
            } else {
                this.f98845a.onComplete();
            }
        }
    }

    public i(io.reactivex.i iVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        this.f98839a = iVar;
        this.f98840b = j10;
        this.f98841c = timeUnit;
        this.f98842d = j0Var;
        this.f98843e = z10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98839a.subscribe(new a(fVar, this.f98840b, this.f98841c, this.f98842d, this.f98843e));
    }
}