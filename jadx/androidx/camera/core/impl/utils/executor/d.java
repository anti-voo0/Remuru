package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f4729a;

    d() {
    }

    static Executor a() {
        if (f4729a != null) {
            return f4729a;
        }
        synchronized (d.class) {
            try {
                if (f4729a == null) {
                    f4729a = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4729a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}