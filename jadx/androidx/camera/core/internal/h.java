package androidx.camera.core.internal;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.w0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: IoConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface h extends u2 {
    public static final w0.a<Executor> I = w0.a.a("camerax.core.io.ioExecutor", Executor.class);

    /* JADX INFO: compiled from: IoConfig.java */
    public interface a<B> {
        @o0
        B l(@o0 Executor executor);
    }

    @q0
    default Executor E(@q0 Executor executor) {
        return (Executor) f(I, executor);
    }

    @o0
    default Executor J() {
        return (Executor) c(I);
    }
}