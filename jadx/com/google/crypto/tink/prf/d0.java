package com.google.crypto.tink.prf;

import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.prf.m;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrfConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f86495a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f86496b = 32;

    private d0() {
    }

    private static com.google.crypto.tink.internal.j c() {
        try {
            m0.b bVarC = m0.c();
            j0.e(bVarC);
            bVarC.d(k0.b(new com.google.crypto.tink.o(), n.class, z.class));
            bVarC.d(k0.b(new b0(), g.class, z.class));
            bVarC.d(k0.b(new c0(), a.class, z.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z d(a key) throws GeneralSecurityException {
        if (key.g().c() == 32) {
            return com.google.crypto.tink.subtle.d0.c(key);
        }
        throw new GeneralSecurityException("AesCmacPrf key size must be 32 bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z e(g key) throws GeneralSecurityException {
        if (key.g().d() < 32) {
            throw new GeneralSecurityException("HkdfPrf key size must be at least 32");
        }
        if (key.g().c() == m.c.f86554d || key.g().c() == m.c.f86556f) {
            return com.google.crypto.tink.subtle.prf.b.c(com.google.crypto.tink.subtle.prf.a.f(key));
        }
        throw new GeneralSecurityException("HkdfPrf hash type must be SHA256 or SHA512");
    }

    public static com.google.crypto.tink.h f() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant PrfConfigurationV0 in FIPS mode");
        }
        return f86495a;
    }
}