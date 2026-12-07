package com.google.crypto.tink.aead;

import com.google.crypto.tink.internal.y;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: XAesGcmKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y.a<j2> f85293a = new h2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<g2, com.google.crypto.tink.b> f85294b = com.google.crypto.tink.internal.k0.b(new d(), g2.class, com.google.crypto.tink.b.class);

    private i2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static g2 b(j2 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return g2.f(parameters, x5.c.c(32), idRequirement);
    }

    private static Map<String, com.google.crypto.tink.o1> c() {
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", f2.f85252i);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", f2.f85253j);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", f2.f85254k);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", f2.f85255l);
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean newKeyAllowed) throws GeneralSecurityException {
        com.google.crypto.tink.aead.internal.r0.g();
        com.google.crypto.tink.internal.b0.c().e(c());
        com.google.crypto.tink.internal.c0.c().d(f85294b);
        com.google.crypto.tink.internal.y.f().b(f85293a, j2.class);
    }
}