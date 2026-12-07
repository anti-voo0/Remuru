package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.t0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HybridEncryptFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class c0 {
    private c0() {
    }

    @Deprecated
    public static t0 a(f1 keysetHandle) throws GeneralSecurityException {
        e0.d();
        return (t0) keysetHandle.B(com.google.crypto.tink.internal.t0.e(), t0.class);
    }
}