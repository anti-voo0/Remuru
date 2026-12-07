package com.google.crypto.tink.aead;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.v5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KmsAeadKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<g1, com.google.crypto.tink.b> f85229a = com.google.crypto.tink.internal.k0.b(new z0(), g1.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85230b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.KmsAeadKey", com.google.crypto.tink.b.class, j5.c.REMOTE, v5.na());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<h1> f85231c = new a1();

    private b1() {
    }

    public static g1 b(h1 h1Var, Integer num) {
        return g1.g(h1Var, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.b c(g1 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.k0.c(com.google.crypto.tink.k1.b(key.c().d()).c(key.c().d()), key.d());
    }

    public static com.google.crypto.tink.b1 d(String keyUri) {
        try {
            return com.google.crypto.tink.b1.b(h1.b(keyUri));
        } catch (GeneralSecurityException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    static String e() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @com.google.crypto.tink.a
    private static g1 f(h1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return g1.g(parameters, idRequirement);
    }

    public static void g(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        o1.g();
        com.google.crypto.tink.internal.c0.c().d(f85229a);
        com.google.crypto.tink.internal.y.f().b(f85231c, h1.class);
        com.google.crypto.tink.internal.l.d().h(f85230b, newKeyAllowed);
    }
}