package androidx.camera.core.processing;

import androidx.camera.core.h3;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: SurfaceProcessorInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface r0 extends h3 {
    @androidx.annotation.o0
    default t1<Void> a(@androidx.annotation.g0(from = 0, to = 100) int i10, @androidx.annotation.g0(from = 0, to = 359) int i11) {
        return androidx.camera.core.impl.utils.futures.n.p(null);
    }

    void release();
}