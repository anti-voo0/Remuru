package com.google.crypto.tink.mac;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.internal.t0;
import com.google.crypto.tink.m1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: MacFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class z {
    private z() {
    }

    @Deprecated
    public static m1 a(f1 keysetHandle) throws GeneralSecurityException {
        e0.e();
        return (m1) keysetHandle.B(t0.e(), m1.class);
    }
}