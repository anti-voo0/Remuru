package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.h2;
import com.google.crypto.tink.proto.j2;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.t0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: EciesAeadHkdfPrivateKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<j, s0> f85660a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.k0(), j.class, s0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<k, t0> f85661b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.j0(), k.class, t0.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s0> f85662c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", s0.class, h2.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z0<t0> f85663d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", t0.class, j5.c.ASYMMETRIC_PUBLIC, j2.ta());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<i> f85664e = new e();

    private f() {
    }

    public static /* synthetic */ b1 a() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85694c);
        bVarD.g(i.f.f85697b);
        r.b bVarB = com.google.crypto.tink.aead.r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.f(16);
        bVarB.e(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85500d);
        bVarD.c(bVarB.a());
        return b1.b(bVarD.a());
    }

    public static /* synthetic */ b1 b() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85694c);
        bVarD.g(i.f.f85697b);
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        bVarD.c(bVarB.a());
        return b1.b(bVarD.a());
    }

    public static /* synthetic */ b1 c() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85693b);
        bVarD.g(i.f.f85699d);
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        bVarD.c(bVarB.a());
        return b1.b(bVarD.a());
    }

    public static /* synthetic */ b1 e() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85693b);
        bVarD.g(i.f.f85699d);
        r.b bVarB = com.google.crypto.tink.aead.r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.f(16);
        bVarB.e(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85500d);
        bVarD.c(bVarB.a());
        return b1.b(bVarD.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static j f(i parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPair keyPairL = com.google.crypto.tink.subtle.s.l(n(parameters.e()));
        return j.i(k.g(parameters, ((ECPublicKey) keyPairL.getPublic()).getW(), idRequirement), x5.b.b(((ECPrivateKey) keyPairL.getPrivate()).getS(), u0.a()));
    }

    public static final b1 g() {
        return (b1) TinkBugException.a(new b());
    }

    public static final b1 h() {
        return (b1) TinkBugException.a(new a());
    }

    static String i() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    private static Map<String, o1> j() throws GeneralSecurityException {
        HashMap map = new HashMap();
        i.b bVarD = i.d();
        i.c cVar = i.c.f85682b;
        bVarD.b(cVar);
        i.d dVar = i.d.f85689d;
        bVarD.d(dVar);
        i.e eVar = i.e.f85694c;
        bVarD.e(eVar);
        i.f fVar = i.f.f85697b;
        bVarD.g(fVar);
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        i0.c cVar2 = i0.c.f85291d;
        bVarB.e(cVar2);
        bVarD.c(bVarB.a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", bVarD.a());
        i.b bVarD2 = i.d();
        bVarD2.b(cVar);
        bVarD2.d(dVar);
        bVarD2.e(eVar);
        i.f fVar2 = i.f.f85699d;
        bVarD2.g(fVar2);
        i0.b bVarB2 = com.google.crypto.tink.aead.i0.b();
        bVarB2.b(12);
        bVarB2.c(16);
        bVarB2.d(16);
        bVarB2.e(cVar2);
        bVarD2.c(bVarB2.a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", bVarD2.a());
        i.b bVarD3 = i.d();
        bVarD3.b(cVar);
        bVarD3.d(dVar);
        i.e eVar2 = i.e.f85693b;
        bVarD3.e(eVar2);
        bVarD3.g(fVar);
        i0.b bVarB3 = com.google.crypto.tink.aead.i0.b();
        bVarB3.b(12);
        bVarB3.c(16);
        bVarB3.d(16);
        bVarB3.e(cVar2);
        bVarD3.c(bVarB3.a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", bVarD3.a());
        i.b bVarD4 = i.d();
        bVarD4.b(cVar);
        bVarD4.d(dVar);
        bVarD4.e(eVar2);
        bVarD4.g(fVar2);
        i0.b bVarB4 = com.google.crypto.tink.aead.i0.b();
        bVarB4.b(12);
        bVarB4.c(16);
        bVarB4.d(16);
        bVarB4.e(cVar2);
        bVarD4.c(bVarB4.a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", bVarD4.a());
        i.b bVarD5 = i.d();
        bVarD5.b(cVar);
        bVarD5.d(dVar);
        bVarD5.e(eVar2);
        bVarD5.g(fVar2);
        i0.b bVarB5 = com.google.crypto.tink.aead.i0.b();
        bVarB5.b(12);
        bVarB5.c(16);
        bVarB5.d(16);
        bVarB5.e(cVar2);
        bVarD5.c(bVarB5.a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", bVarD5.a());
        i.b bVarD6 = i.d();
        bVarD6.b(cVar);
        bVarD6.d(dVar);
        bVarD6.e(eVar);
        bVarD6.g(fVar);
        r.b bVarB6 = com.google.crypto.tink.aead.r.b();
        bVarB6.b(16);
        bVarB6.d(32);
        bVarB6.f(16);
        bVarB6.e(16);
        r.c cVar3 = r.c.f85494d;
        bVarB6.c(cVar3);
        r.d dVar2 = r.d.f85500d;
        bVarB6.g(dVar2);
        bVarD6.c(bVarB6.a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", bVarD6.a());
        i.b bVarD7 = i.d();
        bVarD7.b(cVar);
        bVarD7.d(dVar);
        bVarD7.e(eVar);
        bVarD7.g(fVar2);
        r.b bVarB7 = com.google.crypto.tink.aead.r.b();
        bVarB7.b(16);
        bVarB7.d(32);
        bVarB7.f(16);
        bVarB7.e(16);
        bVarB7.c(cVar3);
        bVarB7.g(dVar2);
        bVarD7.c(bVarB7.a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", bVarD7.a());
        i.b bVarD8 = i.d();
        bVarD8.b(cVar);
        bVarD8.d(dVar);
        bVarD8.e(eVar2);
        bVarD8.g(fVar);
        r.b bVarB8 = com.google.crypto.tink.aead.r.b();
        bVarB8.b(16);
        bVarB8.d(32);
        bVarB8.f(16);
        bVarB8.e(16);
        bVarB8.c(cVar3);
        bVarB8.g(dVar2);
        bVarD8.c(bVarB8.a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", bVarD8.a());
        i.b bVarD9 = i.d();
        bVarD9.b(cVar);
        bVarD9.d(dVar);
        bVarD9.e(eVar2);
        bVarD9.g(fVar2);
        r.b bVarB9 = com.google.crypto.tink.aead.r.b();
        bVarB9.b(16);
        bVarB9.d(32);
        bVarB9.f(16);
        bVarB9.e(16);
        bVarB9.c(cVar3);
        bVarB9.g(dVar2);
        bVarD9.c(bVarB9.a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", bVarD9.a());
        return Collections.unmodifiableMap(map);
    }

    public static final b1 k() {
        return (b1) TinkBugException.a(new d());
    }

    public static final b1 l() {
        return (b1) TinkBugException.a(new c());
    }

    public static void m(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering ECIES Hybrid Encryption is not supported in FIPS mode");
        }
        com.google.crypto.tink.hybrid.internal.j.l();
        com.google.crypto.tink.internal.b0.c().e(j());
        com.google.crypto.tink.internal.c0.c().d(f85660a);
        com.google.crypto.tink.internal.c0.c().d(f85661b);
        com.google.crypto.tink.internal.y.f().b(f85664e, i.class);
        com.google.crypto.tink.internal.l.d().h(f85662c, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().h(f85663d, false);
    }

    private static final ECParameterSpec n(i.c curveType) throws GeneralSecurityException {
        if (curveType == i.c.f85682b) {
            return com.google.crypto.tink.internal.g.f85930a;
        }
        if (curveType == i.c.f85683c) {
            return com.google.crypto.tink.internal.g.f85931b;
        }
        if (curveType == i.c.f85684d) {
            return com.google.crypto.tink.internal.g.f85932c;
        }
        throw new GeneralSecurityException("Unsupported curve type: " + curveType);
    }
}