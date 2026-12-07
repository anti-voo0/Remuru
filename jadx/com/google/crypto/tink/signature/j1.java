package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SignatureConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f87507a = a();

    private j1() {
    }

    private static com.google.crypto.tink.internal.j a() {
        try {
            m0.b bVarC = com.google.crypto.tink.internal.m0.c();
            j0.e(bVarC);
            n0.f(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.p(), b.class, s1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.q(), c.class, t1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.z(), z0.class, s1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.a0(), a1.class, t1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.x(), p0.class, s1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.y(), q0.class, t1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.v(), j.class, s1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.w(), p.class, t1.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static com.google.crypto.tink.h b() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant SignatureConfigurationV0 in FIPS mode");
        }
        return f87507a;
    }
}