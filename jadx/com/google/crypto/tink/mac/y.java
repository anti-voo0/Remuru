package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.m1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: MacConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f86488a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f86489b = 32;

    private y() {
    }

    private static com.google.crypto.tink.internal.j c() {
        try {
            m0.b bVarC = m0.c();
            e0.f(bVarC);
            l.f(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new w(), a.class, m1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.i(), m.class, m1.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new x(), a.class, i.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.l(), m.class, i.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1 d(a key) throws GeneralSecurityException {
        if (key.i().d() == 32) {
            return com.google.crypto.tink.subtle.f0.c(key);
        }
        throw new GeneralSecurityException("AesCmac key size is not 32 bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i e(a key) throws GeneralSecurityException {
        if (key.i().d() == 32) {
            return new com.google.crypto.tink.mac.internal.h(key);
        }
        throw new GeneralSecurityException("AesCmac key size is not 32 bytes");
    }

    public static com.google.crypto.tink.h f() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant MacConfigurationV0 in FIPS mode");
        }
        return f86488a;
    }
}