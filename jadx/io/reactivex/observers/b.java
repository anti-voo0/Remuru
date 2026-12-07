package io.reactivex.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: DefaultObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<T> implements i0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.c f103403a;

    protected final void a() {
        io.reactivex.disposables.c cVar = this.f103403a;
        this.f103403a = io.reactivex.internal.disposables.d.DISPOSED;
        cVar.dispose();
    }

    protected void b() {
    }

    @Override // io.reactivex.i0
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.util.i.e(this.f103403a, cVar, getClass())) {
            this.f103403a = cVar;
        }
    }
}