package com.google.crypto.tink.daead;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.internal.t0;
import com.google.crypto.tink.r0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: DeterministicAeadFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class l {
    private l() {
    }

    @Deprecated
    public static r0 a(f1 keysetHandle) throws GeneralSecurityException {
        q.e();
        return (r0) keysetHandle.B(t0.e(), r0.class);
    }
}