package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.internal.t0;
import com.google.crypto.tink.x1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAeadFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class f0 {
    private f0() {
    }

    public static x1 a(f1 keysetHandle) throws GeneralSecurityException {
        l0.d();
        return (x1) keysetHandle.B(t0.e(), x1.class);
    }
}