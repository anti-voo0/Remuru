package com.google.crypto.tink.prf;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesCmacPrfKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<a, z> f86497a = k0.b(new c(), a.class, z.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0<z> f86498b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesCmacPrfKey", z.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.i.la());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<f> f86499c = new d();

    private e() {
    }

    public static final b1 d() {
        return (b1) TinkBugException.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z e(a key) throws GeneralSecurityException {
        j(key.g());
        return com.google.crypto.tink.subtle.d0.c(key);
    }

    static String f() {
        return "type.googleapis.com/google.crypto.tink.AesCmacPrfKey";
    }

    private static Map<String, o1> g() throws GeneralSecurityException {
        HashMap map = new HashMap();
        f fVar = y.f86581d;
        map.put("AES256_CMAC_PRF", fVar);
        map.put("AES_CMAC_PRF", fVar);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static a h(f parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (idRequirement != null) {
            throw new GeneralSecurityException("Id Requirement is not supported for AES CMAC PRF keys");
        }
        j(parameters);
        return a.e(parameters, x5.c.c(parameters.c()));
    }

    public static void i(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES CMAC PRF is not supported in FIPS mode");
        }
        com.google.crypto.tink.prf.internal.e.g();
        com.google.crypto.tink.internal.y.f().b(f86499c, f.class);
        com.google.crypto.tink.internal.c0.c().d(f86497a);
        com.google.crypto.tink.internal.b0.c().e(g());
        com.google.crypto.tink.internal.l.d().h(f86498b, newKeyAllowed);
    }

    private static void j(f parameters) throws GeneralSecurityException {
        if (parameters.c() != 32) {
            throw new GeneralSecurityException("Key size must be 32 bytes");
        }
    }
}