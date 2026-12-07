package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SequentialDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f98612a = -754898800686245608L;

    public h() {
    }

    public boolean a(io.reactivex.disposables.c cVar) {
        return d.c(this, cVar);
    }

    public boolean b(io.reactivex.disposables.c cVar) {
        return d.e(this, cVar);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return d.b(get());
    }

    public h(io.reactivex.disposables.c cVar) {
        lazySet(cVar);
    }
}