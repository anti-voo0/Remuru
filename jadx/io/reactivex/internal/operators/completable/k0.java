package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableSubscribeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f98877b;

    /* JADX INFO: compiled from: CompletableSubscribeOn.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98878d = 7000911171163930287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f98880b = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.i f98881c;

        a(io.reactivex.f fVar, io.reactivex.i iVar) {
            this.f98879a = fVar;
            this.f98881c = iVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.h hVar = this.f98880b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98879a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98879a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f98881c.subscribe(this);
        }
    }

    public k0(io.reactivex.i iVar, io.reactivex.j0 j0Var) {
        this.f98876a = iVar;
        this.f98877b = j0Var;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this.f98876a);
        fVar.onSubscribe(aVar);
        io.reactivex.disposables.c cVarF = this.f98877b.f(aVar);
        io.reactivex.internal.disposables.h hVar = aVar.f98880b;
        hVar.getClass();
        io.reactivex.internal.disposables.d.c(hVar, cVarF);
    }
}