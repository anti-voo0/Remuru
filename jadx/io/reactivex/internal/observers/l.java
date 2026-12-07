package io.reactivex.internal.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: DeferredScalarDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public class l<T> extends b<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f98682d = -5502432239815349361L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f98683e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f98684f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f98685g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f98686h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f98687i = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final i0<? super T> f98688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected T f98689c;

    public l(i0<? super T> i0Var) {
        this.f98688b = i0Var;
    }

    public final void a() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f98688b.onComplete();
    }

    public final void b(T t10) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        i0<? super T> i0Var = this.f98688b;
        if (i10 == 8) {
            this.f98689c = t10;
            lazySet(16);
            i0Var.onNext(null);
        } else {
            lazySet(2);
            i0Var.onNext(t10);
        }
        if (get() != 4) {
            i0Var.onComplete();
        }
    }

    @Override // rb.o
    public final void clear() {
        lazySet(32);
        this.f98689c = null;
    }

    public final void d(Throwable th) {
        if ((get() & 54) != 0) {
            io.reactivex.plugins.a.Y(th);
        } else {
            lazySet(2);
            this.f98688b.onError(th);
        }
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        set(4);
        this.f98689c = null;
    }

    @Override // rb.k
    public final int e(int i10) {
        if ((i10 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean g() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // rb.o
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // rb.o
    @pb.g
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t10 = this.f98689c;
        this.f98689c = null;
        lazySet(32);
        return t10;
    }
}