package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: FutureCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface c<V> {
    void onFailure(@o0 Throwable th);

    void onSuccess(@q0 V v10);
}