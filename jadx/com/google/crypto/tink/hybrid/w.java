package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.t0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HybridConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f85860a = a();

    private w() {
    }

    private static com.google.crypto.tink.internal.j a() {
        try {
            m0.b bVarC = com.google.crypto.tink.internal.m0.c();
            e0.e(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.j0(), k.class, t0.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.l0(), u.class, t0.class));
            a0.f(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.k0(), j.class, s0.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.m0(), m.class, s0.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static com.google.crypto.tink.h b() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant HybridConfigurationV0 in FIPS mode");
        }
        return f85860a;
    }
}