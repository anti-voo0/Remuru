package androidx.camera.core.internal;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.w0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface n extends u2 {
    public static final w0.a<Executor> L = w0.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    /* JADX INFO: compiled from: ThreadConfig.java */
    public interface a<B> {
        @o0
        B l(@o0 Executor executor);
    }

    @q0
    default Executor N(@q0 Executor executor) {
        return (Executor) f(L, executor);
    }

    @o0
    default Executor Q() {
        return (Executor) c(L);
    }
}