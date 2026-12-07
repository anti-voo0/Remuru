package io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class f<T> extends AtomicReference<T> implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f98591a = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(T t10) {
        super(t10);
        io.reactivex.internal.functions.b.g(t10, "value is null");
    }

    protected abstract void a(@pb.f T t10);

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return get() == null;
    }
}