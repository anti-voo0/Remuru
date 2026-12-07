package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.l;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.proto.j5;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<l, com.google.crypto.tink.b> f85447a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.m(), l.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85448b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.o.sa());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z.a<r> f85449c = new n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y.a<r> f85450d = new o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f85451e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private q() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 a() throws GeneralSecurityException {
        r.b bVarB = r.b();
        bVarB.b(32);
        bVarB.d(32);
        bVarB.e(16);
        bVarB.f(32);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85498b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() throws GeneralSecurityException {
        r.b bVarB = r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.e(16);
        bVarB.f(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85498b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static final com.google.crypto.tink.b1 c() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new p());
    }

    public static final com.google.crypto.tink.b1 d() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new m());
    }

    @com.google.crypto.tink.a
    static l e(r parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        j(parameters);
        l.b bVarF = l.f();
        bVarF.f(parameters);
        bVarF.e(idRequirement);
        bVarF.c(x5.c.c(parameters.c()));
        bVarF.d(x5.c.c(parameters.f()));
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    static l f(r parameters, InputStream stream, @tb.h Integer idRequirement, com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        l.b bVarF = l.f();
        bVarF.f(parameters);
        bVarF.e(idRequirement);
        bVarF.c(com.google.crypto.tink.internal.w0.g(stream, parameters.c(), access));
        bVarF.d(com.google.crypto.tink.internal.w0.g(stream, parameters.f(), access));
        return bVarF.a();
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    private static Map<String, com.google.crypto.tink.o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", f2.f85248e);
        r.b bVarB = r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.f(16);
        bVarB.e(16);
        r.c cVar = r.c.f85494d;
        bVarB.c(cVar);
        r.d dVar = r.d.f85500d;
        bVarB.g(dVar);
        map.put("AES128_CTR_HMAC_SHA256_RAW", bVarB.a());
        map.put("AES256_CTR_HMAC_SHA256", f2.f85249f);
        r.b bVarB2 = r.b();
        bVarB2.b(32);
        bVarB2.d(32);
        bVarB2.f(32);
        bVarB2.e(16);
        bVarB2.c(cVar);
        bVarB2.g(dVar);
        map.put("AES256_CTR_HMAC_SHA256_RAW", bVarB2.a());
        return Collections.unmodifiableMap(map);
    }

    public static void i(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f85451e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.aead.internal.e.h();
        com.google.crypto.tink.internal.c0.c().d(f85447a);
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.z.d().a(f85449c, r.class);
        com.google.crypto.tink.internal.y.f().b(f85450d, r.class);
        com.google.crypto.tink.internal.l.d().i(f85448b, bVar, newKeyAllowed);
    }

    private static void j(r parameters) throws GeneralSecurityException {
        if (parameters.c() != 16 && parameters.c() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
    }
}