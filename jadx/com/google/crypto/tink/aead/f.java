package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AeadFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class f {
    private f() {
    }

    @Deprecated
    public static com.google.crypto.tink.b a(com.google.crypto.tink.f1 keysetHandle) throws GeneralSecurityException {
        k.e();
        return (com.google.crypto.tink.b) keysetHandle.B(com.google.crypto.tink.internal.t0.e(), com.google.crypto.tink.b.class);
    }
}