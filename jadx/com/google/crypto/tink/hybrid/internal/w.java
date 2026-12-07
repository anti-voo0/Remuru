package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.l0;
import com.google.crypto.tink.m0;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.b4;
import com.google.crypto.tink.proto.d4;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w0;
import com.google.crypto.tink.t0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HpkePrivateKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<com.google.crypto.tink.hybrid.m, s0> f85764a = k0.b(new m0(), com.google.crypto.tink.hybrid.m.class, s0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0<com.google.crypto.tink.hybrid.u, t0> f85765b = k0.b(new l0(), com.google.crypto.tink.hybrid.u.class, t0.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s0> f85766c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.HpkePrivateKey", s0.class, b4.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z0<t0> f85767d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.HpkePublicKey", t0.class, j5.c.ASYMMETRIC_PUBLIC, d4.qa());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<com.google.crypto.tink.hybrid.l> f85768e = new v();

    private w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static com.google.crypto.tink.hybrid.m b(com.google.crypto.tink.hybrid.l parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        x5.a aVarA;
        x5.c cVarA;
        if (parameters.e().equals(l.f.f85816f)) {
            byte[] bArrB = w0.b();
            cVarA = x5.c.a(bArrB, u0.a());
            aVarA = x5.a.a(w0.c(bArrB));
        } else {
            if (!parameters.e().equals(l.f.f85813c) && !parameters.e().equals(l.f.f85814d) && !parameters.e().equals(l.f.f85815e)) {
                throw new GeneralSecurityException("Unknown KEM ID");
            }
            s.b bVarI = y.i(parameters.e());
            KeyPair keyPairK = com.google.crypto.tink.subtle.s.k(bVarI);
            aVarA = x5.a.a(com.google.crypto.tink.subtle.s.E(bVarI, s.d.UNCOMPRESSED, ((ECPublicKey) keyPairK.getPublic()).getW()));
            cVarA = x5.c.a(com.google.crypto.tink.internal.a.c(((ECPrivateKey) keyPairK.getPrivate()).getS(), y.b(parameters.e())), u0.a());
        }
        return com.google.crypto.tink.hybrid.m.g(com.google.crypto.tink.hybrid.u.f(parameters, aVarA, idRequirement), cVarA);
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.HpkePrivateKey";
    }

    private static Map<String, o1> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        l.d dVarB = com.google.crypto.tink.hybrid.l.b();
        l.g gVar = l.g.f85817b;
        dVarB.e(gVar);
        l.f fVar = l.f.f85816f;
        dVarB.d(fVar);
        l.e eVar = l.e.f85810c;
        dVarB.c(eVar);
        l.b bVar = l.b.f85801c;
        dVarB.b(bVar);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", dVarB.a());
        l.d dVarB2 = com.google.crypto.tink.hybrid.l.b();
        l.g gVar2 = l.g.f85819d;
        dVarB2.e(gVar2);
        dVarB2.d(fVar);
        dVarB2.c(eVar);
        dVarB2.b(bVar);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", dVarB2.a());
        l.d dVarB3 = com.google.crypto.tink.hybrid.l.b();
        dVarB3.e(gVar);
        dVarB3.d(fVar);
        dVarB3.c(eVar);
        l.b bVar2 = l.b.f85802d;
        dVarB3.b(bVar2);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", dVarB3.a());
        l.d dVarB4 = com.google.crypto.tink.hybrid.l.b();
        dVarB4.e(gVar2);
        dVarB4.d(fVar);
        dVarB4.c(eVar);
        dVarB4.b(bVar2);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", dVarB4.a());
        l.d dVarB5 = com.google.crypto.tink.hybrid.l.b();
        dVarB5.e(gVar);
        dVarB5.d(fVar);
        dVarB5.c(eVar);
        l.b bVar3 = l.b.f85803e;
        dVarB5.b(bVar3);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", dVarB5.a());
        l.d dVarB6 = com.google.crypto.tink.hybrid.l.b();
        dVarB6.e(gVar2);
        dVarB6.d(fVar);
        dVarB6.c(eVar);
        dVarB6.b(bVar3);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", dVarB6.a());
        l.d dVarB7 = com.google.crypto.tink.hybrid.l.b();
        dVarB7.e(gVar);
        l.f fVar2 = l.f.f85813c;
        dVarB7.d(fVar2);
        dVarB7.c(eVar);
        dVarB7.b(bVar);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", dVarB7.a());
        l.d dVarB8 = com.google.crypto.tink.hybrid.l.b();
        dVarB8.e(gVar2);
        dVarB8.d(fVar2);
        dVarB8.c(eVar);
        dVarB8.b(bVar);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", dVarB8.a());
        l.d dVarB9 = com.google.crypto.tink.hybrid.l.b();
        dVarB9.e(gVar);
        dVarB9.d(fVar2);
        dVarB9.c(eVar);
        dVarB9.b(bVar2);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", dVarB9.a());
        l.d dVarB10 = com.google.crypto.tink.hybrid.l.b();
        dVarB10.e(gVar2);
        dVarB10.d(fVar2);
        dVarB10.c(eVar);
        dVarB10.b(bVar2);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", dVarB10.a());
        l.d dVarB11 = com.google.crypto.tink.hybrid.l.b();
        dVarB11.e(gVar);
        l.f fVar3 = l.f.f85814d;
        dVarB11.d(fVar3);
        l.e eVar2 = l.e.f85811d;
        dVarB11.c(eVar2);
        dVarB11.b(bVar);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", dVarB11.a());
        l.d dVarB12 = com.google.crypto.tink.hybrid.l.b();
        dVarB12.e(gVar2);
        dVarB12.d(fVar3);
        dVarB12.c(eVar2);
        dVarB12.b(bVar);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", dVarB12.a());
        l.d dVarB13 = com.google.crypto.tink.hybrid.l.b();
        dVarB13.e(gVar);
        dVarB13.d(fVar3);
        dVarB13.c(eVar2);
        dVarB13.b(bVar2);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", dVarB13.a());
        l.d dVarB14 = com.google.crypto.tink.hybrid.l.b();
        dVarB14.e(gVar2);
        dVarB14.d(fVar3);
        dVarB14.c(eVar2);
        dVarB14.b(bVar2);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", dVarB14.a());
        l.d dVarB15 = com.google.crypto.tink.hybrid.l.b();
        dVarB15.e(gVar);
        l.f fVar4 = l.f.f85815e;
        dVarB15.d(fVar4);
        l.e eVar3 = l.e.f85812e;
        dVarB15.c(eVar3);
        dVarB15.b(bVar);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", dVarB15.a());
        l.d dVarB16 = com.google.crypto.tink.hybrid.l.b();
        dVarB16.e(gVar2);
        dVarB16.d(fVar4);
        dVarB16.c(eVar3);
        dVarB16.b(bVar);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", dVarB16.a());
        l.d dVarB17 = com.google.crypto.tink.hybrid.l.b();
        dVarB17.e(gVar);
        dVarB17.d(fVar4);
        dVarB17.c(eVar3);
        dVarB17.b(bVar2);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", dVarB17.a());
        l.d dVarB18 = com.google.crypto.tink.hybrid.l.b();
        dVarB18.e(gVar2);
        dVarB18.d(fVar4);
        dVarB18.c(eVar3);
        dVarB18.b(bVar2);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", dVarB18.a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering HPKE Hybrid Encryption is not supported in FIPS mode");
        }
        com.google.crypto.tink.hybrid.t.m();
        com.google.crypto.tink.internal.b0.c().e(d());
        com.google.crypto.tink.internal.c0.c().d(f85764a);
        com.google.crypto.tink.internal.c0.c().d(f85765b);
        com.google.crypto.tink.internal.y.f().b(f85768e, com.google.crypto.tink.hybrid.l.class);
        com.google.crypto.tink.internal.l.d().h(f85766c, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().h(f85767d, false);
    }
}