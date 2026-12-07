package androidx.work.impl.utils;

import androidx.annotation.c1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SynchronousExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class o0 implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(@androidx.annotation.o0 Runnable command) {
        command.run();
    }
}