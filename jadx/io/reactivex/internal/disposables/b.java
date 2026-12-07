package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CancellableDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends AtomicReference<qb.f> implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f98609a = 5718521705281392066L;

    public b(qb.f fVar) {
        super(fVar);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        qb.f andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Exception e10) {
            io.reactivex.exceptions.a.b(e10);
            io.reactivex.plugins.a.Y(e10);
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return get() == null;
    }
}