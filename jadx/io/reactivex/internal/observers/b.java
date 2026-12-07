package io.reactivex.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BasicIntQueueDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<T> extends AtomicInteger implements rb.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f98662a = -1001730202384742097L;

    @Override // rb.o
    public final boolean f(T t10, T t11) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // rb.o
    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called");
    }
}