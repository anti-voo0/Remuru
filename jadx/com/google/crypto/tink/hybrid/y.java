package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.internal.t0;
import com.google.crypto.tink.s0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HybridDecryptFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class y {
    private y() {
    }

    @Deprecated
    public static s0 a(f1 keysetHandle) throws GeneralSecurityException {
        a0.e();
        return (s0) keysetHandle.B(t0.e(), s0.class);
    }
}