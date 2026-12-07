package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ScheduledRunnable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f103158b = -6120223772001106981L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f103159c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f103160d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Object f103161e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Object f103162f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f103163g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f103164h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f103165i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f103166a;

    public n(Runnable runnable, io.reactivex.internal.disposables.c cVar) {
        super(3);
        this.f103166a = runnable;
        lazySet(0, cVar);
    }

    public void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f103162f) {
                return;
            }
            if (obj == f103160d) {
                future.cancel(false);
                return;
            } else if (obj == f103161e) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f103162f || obj5 == (obj3 = f103160d) || obj5 == (obj4 = f103161e)) {
                break;
            }
            boolean z10 = get(2) != Thread.currentThread();
            if (z10) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z10);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f103162f || obj == (obj2 = f103159c) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((io.reactivex.internal.disposables.c) obj).b(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        Object obj = get(0);
        return obj == f103159c || obj == f103162f;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        lazySet(2, Thread.currentThread());
        try {
            this.f103166a.run();
        } finally {
            try {
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        Object obj5 = get(0);
        if (obj5 != f103159c && compareAndSet(0, obj5, f103162f) && obj5 != null) {
            ((io.reactivex.internal.disposables.c) obj5).b(this);
        }
        do {
            obj4 = get(1);
            if (obj4 == f103160d || obj4 == f103161e) {
                return;
            }
        } while (!compareAndSet(1, obj4, f103162f));
    }
}