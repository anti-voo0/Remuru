package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.x1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAeadConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f87657a = a();

    private e0() {
    }

    private static com.google.crypto.tink.internal.j a() {
        try {
            m0.b bVarC = m0.c();
            l0.e(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.i0(), i.class, x1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.h0(), a.class, x1.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static com.google.crypto.tink.h b() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant StreamingAead in FIPS mode");
        }
        return f87657a;
    }
}