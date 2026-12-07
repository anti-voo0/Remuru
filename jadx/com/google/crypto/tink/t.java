package com.google.crypto.tink;

import com.google.crypto.tink.internal.m0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ConfigurationFips140v2.java */
/* JADX INFO: loaded from: classes5.dex */
public class t {
    private t() {
    }

    public static h e() throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.c.b()) {
            throw new GeneralSecurityException("Conscrypt is not available or does not support checking for FIPS build.");
        }
        com.google.crypto.tink.internal.s0.g();
        m0.b bVarC = com.google.crypto.tink.internal.m0.c();
        com.google.crypto.tink.mac.e0.f(bVarC);
        com.google.crypto.tink.mac.l.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new i(), com.google.crypto.tink.mac.m.class, m1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new l(), com.google.crypto.tink.mac.m.class, com.google.crypto.tink.mac.i.class));
        com.google.crypto.tink.aead.k.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new m(), com.google.crypto.tink.aead.l.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new n(), com.google.crypto.tink.aead.a0.class, b.class));
        com.google.crypto.tink.prf.j0.e(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new o(), com.google.crypto.tink.prf.n.class, com.google.crypto.tink.prf.z.class));
        com.google.crypto.tink.signature.j0.e(bVarC);
        com.google.crypto.tink.signature.n0.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new p(), com.google.crypto.tink.signature.b.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new q(), com.google.crypto.tink.signature.c.class, t1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new r(), com.google.crypto.tink.signature.p0.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new s(), com.google.crypto.tink.signature.q0.class, t1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new j(), com.google.crypto.tink.signature.z0.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new k(), com.google.crypto.tink.signature.a1.class, t1.class));
        return com.google.crypto.tink.internal.j.a(bVarC.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s1 f(com.google.crypto.tink.signature.p0 key) throws GeneralSecurityException {
        if (key.j().d() == 2048 || key.j().d() == 3072) {
            return com.google.crypto.tink.subtle.i0.b(key);
        }
        throw new GeneralSecurityException("Cannot create FIPS-compliant PublicKeySign: wrong RsaSsaPkcs1 key modulus size");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t1 g(com.google.crypto.tink.signature.q0 key) throws GeneralSecurityException {
        if (key.i().d() == 2048 || key.i().d() == 3072) {
            return com.google.crypto.tink.signature.internal.b0.c(key);
        }
        throw new GeneralSecurityException("Cannot create FIPS-compliant PublicKeyVerify: wrong RsaSsaPkcs1 key modulus size");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s1 h(com.google.crypto.tink.signature.z0 key) throws GeneralSecurityException {
        if (key.j().d() == 2048 || key.j().d() == 3072) {
            return com.google.crypto.tink.signature.internal.j0.b(key);
        }
        throw new GeneralSecurityException("Cannot create FIPS-compliant PublicKeySign: wrong RsaSsaPss key modulus size");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t1 i(com.google.crypto.tink.signature.a1 key) throws GeneralSecurityException {
        if (key.i().d() == 2048 || key.i().d() == 3072) {
            return com.google.crypto.tink.signature.internal.k0.c(key);
        }
        throw new GeneralSecurityException("Cannot create FIPS-compliant PublicKeyVerify: wrong RsaSsaPss key modulus size");
    }
}