package com.google.crypto.tink.signature;

import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PublicKeyVerifyFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class l0 {
    private l0() {
    }

    @Deprecated
    public static t1 a(com.google.crypto.tink.f1 keysetHandle) throws GeneralSecurityException {
        n0.e();
        return (t1) keysetHandle.B(com.google.crypto.tink.internal.t0.e(), t1.class);
    }
}