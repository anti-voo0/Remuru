package com.google.crypto.tink.aead;

import com.google.crypto.tink.internal.m0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AeadConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f85239a = c();

    private e() {
    }

    private static com.google.crypto.tink.internal.j c() {
        try {
            m0.b bVarC = com.google.crypto.tink.internal.m0.c();
            k.f(bVarC);
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.m(), l.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.n(), a0.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.d0(), j0.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.c0(), s.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new b(), s0.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new c(), k2.class, com.google.crypto.tink.b.class));
            bVarC.d(com.google.crypto.tink.internal.k0.b(new d(), g2.class, com.google.crypto.tink.b.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.b d(s0 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.v.f() ? com.google.crypto.tink.aead.internal.v.d(key) : com.google.crypto.tink.subtle.j.c(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.b e(k2 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.s0.e() ? com.google.crypto.tink.aead.internal.s0.c(key) : com.google.crypto.tink.subtle.y0.c(key);
    }

    public static com.google.crypto.tink.h f() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV0 in FIPS mode");
        }
        return f85239a;
    }
}