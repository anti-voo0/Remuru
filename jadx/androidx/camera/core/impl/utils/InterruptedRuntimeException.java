package androidx.camera.core.impl.utils;

import androidx.annotation.o0;

/* JADX INFO: loaded from: classes.dex */
public class InterruptedRuntimeException extends RuntimeException {
    public InterruptedRuntimeException() {
    }

    public InterruptedRuntimeException(@o0 String str) {
        super(str);
    }

    public InterruptedRuntimeException(@o0 String str, @o0 Throwable th) {
        super(str, th);
    }

    public InterruptedRuntimeException(@o0 Throwable th) {
        super(th);
    }
}