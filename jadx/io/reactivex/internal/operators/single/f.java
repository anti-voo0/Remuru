package io.reactivex.internal.operators.single;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SingleDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f102828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f102829e;

    /* JADX INFO: compiled from: SingleDelay.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.internal.disposables.h f102830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102831b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.single.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleDelay.java */
        final class RunnableC1131a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f102833a;

            RunnableC1131a(Throwable th) {
                this.f102833a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f102831b.onError(this.f102833a);
            }
        }

        /* JADX INFO: compiled from: SingleDelay.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final T f102835a;

            b(T t10) {
                this.f102835a = t10;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f102831b.onSuccess(this.f102835a);
            }
        }

        a(io.reactivex.internal.disposables.h hVar, io.reactivex.n0<? super T> n0Var) {
            this.f102830a = hVar;
            this.f102831b = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.h hVar = this.f102830a;
            f fVar = f.this;
            io.reactivex.disposables.c cVarG = fVar.f102828d.g(new RunnableC1131a(th), fVar.f102829e ? fVar.f102826b : 0L, fVar.f102827c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarG);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f102830a;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            io.reactivex.internal.disposables.h hVar = this.f102830a;
            f fVar = f.this;
            io.reactivex.disposables.c cVarG = fVar.f102828d.g(new b(t10), fVar.f102826b, fVar.f102827c);
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVarG);
        }
    }

    public f(io.reactivex.q0<? extends T> q0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        this.f102825a = q0Var;
        this.f102826b = j10;
        this.f102827c = timeUnit;
        this.f102828d = j0Var;
        this.f102829e = z10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
        n0Var.onSubscribe(hVar);
        this.f102825a.subscribe(new a(hVar, n0Var));
    }
}