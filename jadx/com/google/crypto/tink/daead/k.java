package com.google.crypto.tink.daead;

import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.r0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: DeterministicAeadConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.j f85613a = b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85614b = 64;

    private k() {
    }

    private static com.google.crypto.tink.internal.j b() {
        try {
            m0.b bVarC = m0.c();
            q.f(bVarC);
            bVarC.d(k0.b(new j(), a.class, r0.class));
            return com.google.crypto.tink.internal.j.a(bVarC.c());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 c(a key) throws GeneralSecurityException {
        if (key.i().c() == 64) {
            return com.google.crypto.tink.subtle.f.c(key);
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + key.i().c() + ". Valid keys must have 64 bytes.");
    }

    public static com.google.crypto.tink.h d() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant DeterministicAeadConfigurationV0 in FIPS mode");
        }
        return f85613a;
    }
}