package io.reactivex.internal.schedulers;

/* JADX INFO: compiled from: ScheduledDirectPeriodicTask.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l extends a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f103156f = 1811839108042568751L;

    public l(Runnable runnable) {
        super(runnable);
    }

    @Override // io.reactivex.internal.schedulers.a, io.reactivex.schedulers.a
    public Runnable a() {
        return this.f103063a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f103064b = Thread.currentThread();
        try {
            this.f103063a.run();
            this.f103064b = null;
        } catch (Throwable th) {
            this.f103064b = null;
            lazySet(a.f103061d);
            io.reactivex.plugins.a.Y(th);
        }
    }
}