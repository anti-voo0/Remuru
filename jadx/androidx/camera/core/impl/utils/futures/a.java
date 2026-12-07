package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: AsyncFunction.java */
/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface a<I, O> {
    @o0
    t1<O> apply(@q0 I i10) throws Exception;
}