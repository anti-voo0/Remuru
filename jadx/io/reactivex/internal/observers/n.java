package io.reactivex.internal.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: DisposableLambdaObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i0<? super T> f98692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f98693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f98694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    io.reactivex.disposables.c f98695d;

    public n(i0<? super T> i0Var, qb.g<? super io.reactivex.disposables.c> gVar, qb.a aVar) {
        this.f98692a = i0Var;
        this.f98693b = gVar;
        this.f98694c = aVar;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.disposables.c cVar = this.f98695d;
        io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
        if (cVar != dVar) {
            this.f98695d = dVar;
            try {
                this.f98694c.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            cVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f98695d.isDisposed();
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        io.reactivex.disposables.c cVar = this.f98695d;
        io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
        if (cVar != dVar) {
            this.f98695d = dVar;
            this.f98692a.onComplete();
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.disposables.c cVar = this.f98695d;
        io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
        if (cVar == dVar) {
            io.reactivex.plugins.a.Y(th);
        } else {
            this.f98695d = dVar;
            this.f98692a.onError(th);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        this.f98692a.onNext(t10);
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        try {
            this.f98693b.accept(cVar);
            if (io.reactivex.internal.disposables.d.h(this.f98695d, cVar)) {
                this.f98695d = cVar;
                this.f98692a.onSubscribe(this);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            cVar.dispose();
            this.f98695d = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.internal.disposables.e.k(th, this.f98692a);
        }
    }
}