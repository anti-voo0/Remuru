package com.google.crypto.tink.signature;

import com.google.crypto.tink.s1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PublicKeySignFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class h0 {
    private h0() {
    }

    @Deprecated
    public static s1 a(com.google.crypto.tink.f1 keysetHandle) throws GeneralSecurityException {
        j0.d();
        return (s1) keysetHandle.B(com.google.crypto.tink.internal.t0.e(), s1.class);
    }
}