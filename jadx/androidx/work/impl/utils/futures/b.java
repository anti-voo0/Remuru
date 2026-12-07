package androidx.work.impl.utils.futures;

import androidx.annotation.c1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
enum b implements Executor {
    INSTANCE;

    private static /* synthetic */ b[] a() {
        return new b[]{INSTANCE};
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        command.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}