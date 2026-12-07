package io.reactivex.disposables;

/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
final class g extends f<Runnable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98592b = -8219729196779211169L;

    g(Runnable runnable) {
        super(runnable);
    }

    @Override // io.reactivex.disposables.f
    protected void a(@pb.f Runnable runnable) {
        runnable.run();
    }

    protected void b(@pb.f Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }
}