package androidx.arch.core.executor;

import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: TaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public abstract class e {
    public abstract void a(@o0 Runnable runnable);

    public void b(@o0 Runnable runnable) {
        if (c()) {
            runnable.run();
        } else {
            d(runnable);
        }
    }

    public abstract boolean c();

    public abstract void d(@o0 Runnable runnable);
}