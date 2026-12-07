package io.reactivex.internal.observers;

import io.reactivex.i0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BlockingObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends AtomicReference<io.reactivex.disposables.c> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98673b = -4875965440900746268L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f98674c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Queue<Object> f98675a;

    public i(Queue<Object> queue) {
        this.f98675a = queue;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        if (io.reactivex.internal.disposables.d.a(this)) {
            this.f98675a.offer(f98674c);
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        this.f98675a.offer(io.reactivex.internal.util.q.COMPLETE);
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        this.f98675a.offer(io.reactivex.internal.util.q.g(th));
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        this.f98675a.offer(t10);
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.f(this, cVar);
    }
}