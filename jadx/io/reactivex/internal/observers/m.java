package io.reactivex.internal.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: DeferredScalarObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m<T, R> extends l<R> implements i0<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f98690k = -266195175408988651L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected io.reactivex.disposables.c f98691j;

    public m(i0<? super R> i0Var) {
        super(i0Var);
    }

    @Override // io.reactivex.internal.observers.l, io.reactivex.disposables.c
    public void dispose() {
        super.dispose();
        this.f98691j.dispose();
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        Object obj = this.f98689c;
        if (obj == null) {
            a();
        } else {
            this.f98689c = null;
            b(obj);
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        this.f98689c = null;
        d(th);
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f98691j, cVar)) {
            this.f98691j = cVar;
            this.f98688b.onSubscribe(this);
        }
    }
}