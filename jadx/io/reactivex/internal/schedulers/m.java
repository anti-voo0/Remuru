package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ScheduledDirectTask.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m extends a implements Callable<Void> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f103157f = 1811839108042568751L;

    public m(Runnable runnable) {
        super(runnable);
    }

    @Override // io.reactivex.internal.schedulers.a, io.reactivex.schedulers.a
    public Runnable a() {
        return this.f103063a;
    }

    public Void c() throws Exception {
        this.f103064b = Thread.currentThread();
        try {
            this.f103063a.run();
            return null;
        } finally {
            lazySet(a.f103061d);
            this.f103064b = null;
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        c();
        return null;
    }
}