package androidx.work.impl.utils.taskexecutor;

import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.concurrent.Executor;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: TaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public interface b {
    @o0
    default m0 a() {
        return z1.c(d());
    }

    default void b(@o0 Runnable runnable) {
        d().execute(runnable);
    }

    @o0
    Executor c();

    @o0
    a d();
}