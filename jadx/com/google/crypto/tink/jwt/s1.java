package com.google.crypto.tink.jwt;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.jwt.g1;
import com.google.crypto.tink.jwt.h1;
import com.google.crypto.tink.jwt.p1;
import com.google.crypto.tink.proto.f5;
import com.google.crypto.tink.proto.h5;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.signature.z0;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPssSignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.r1<Void> f86267a = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey", Void.class, f5.Fa());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<Void> f86268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<g1> f86269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<h1, l0> f86270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f86271e;

    /* JADX INFO: compiled from: JwtRsaSsaPssSignKeyManager.java */
    class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h1 f86273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.s1 f86274c;

        a(final String val$algorithm, final h1 val$privateKey, final com.google.crypto.tink.s1 val$signer) {
            this.f86272a = val$algorithm;
            this.f86273b = val$privateKey;
            this.f86274c = val$signer;
        }

        @Override // com.google.crypto.tink.jwt.l0
        public String a(a2 rawJwt) throws GeneralSecurityException {
            String strC = r.c(this.f86272a, this.f86273b.p().d(), rawJwt);
            return r.b(strC, this.f86274c.a(strC.getBytes(StandardCharsets.US_ASCII)));
        }
    }

    static {
        u1.b();
        f86268b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey", Void.class, j5.c.ASYMMETRIC_PUBLIC, h5.xa());
        f86269c = new q1();
        f86270d = com.google.crypto.tink.internal.k0.b(new r1(), h1.class, l0.class);
        f86271e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    private s1() {
    }

    static l0 b(h1 privateKey) throws GeneralSecurityException {
        return new a(privateKey.j().d().a(), privateKey, com.google.crypto.tink.subtle.k0.c(g(privateKey)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static h1 c(g1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorA = com.google.crypto.tink.subtle.u.f88030g.a("RSA");
        keyPairGeneratorA.initialize(new RSAKeyGenParameterSpec(parameters.f(), new BigInteger(1, parameters.g().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorA.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        p1.b bVarF = p1.f();
        bVarF.f(parameters);
        bVarF.e(rSAPublicKey.getModulus());
        if (idRequirement != null) {
            bVarF.d(idRequirement);
        }
        p1 p1VarA = bVarF.a();
        h1.b bVarG = h1.g();
        bVarG.f(p1VarA);
        bVarG.d(x5.b.b(rSAPrivateCrtKey.getPrimeP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeQ(), com.google.crypto.tink.u0.a()));
        bVarG.e(x5.b.b(rSAPrivateCrtKey.getPrivateExponent(), com.google.crypto.tink.u0.a()));
        bVarG.c(x5.b.b(rSAPrivateCrtKey.getPrimeExponentP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeExponentQ(), com.google.crypto.tink.u0.a()));
        bVarG.b(x5.b.b(rSAPrivateCrtKey.getCrtCoefficient(), com.google.crypto.tink.u0.a()));
        return bVarG.a();
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        g1.c cVarC = g1.c();
        cVarC.d(2048);
        BigInteger bigInteger = g1.f86110e;
        cVarC.f86122b = Optional.of(bigInteger);
        g1.b bVar = g1.b.f86115b;
        cVarC.f86124d = Optional.of(bVar);
        g1.d dVar = g1.d.f86126c;
        cVarC.f86123c = Optional.of(dVar);
        map.put("JWT_PS256_2048_F4_RAW", cVarC.a());
        g1.c cVarC2 = g1.c();
        cVarC2.d(2048);
        cVarC2.f86122b = Optional.of(bigInteger);
        cVarC2.f86124d = Optional.of(bVar);
        g1.d dVar2 = g1.d.f86125b;
        cVarC2.f86123c = Optional.of(dVar2);
        map.put("JWT_PS256_2048_F4", cVarC2.a());
        g1.c cVarC3 = g1.c();
        cVarC3.d(3072);
        cVarC3.f86122b = Optional.of(bigInteger);
        cVarC3.f86124d = Optional.of(bVar);
        cVarC3.f86123c = Optional.of(dVar);
        map.put("JWT_PS256_3072_F4_RAW", cVarC3.a());
        g1.c cVarC4 = g1.c();
        cVarC4.d(3072);
        cVarC4.f86122b = Optional.of(bigInteger);
        cVarC4.f86124d = Optional.of(bVar);
        cVarC4.f86123c = Optional.of(dVar2);
        map.put("JWT_PS256_3072_F4", cVarC4.a());
        g1.c cVarC5 = g1.c();
        cVarC5.d(3072);
        cVarC5.f86122b = Optional.of(bigInteger);
        g1.b bVar2 = g1.b.f86116c;
        cVarC5.f86124d = Optional.of(bVar2);
        cVarC5.f86123c = Optional.of(dVar);
        map.put("JWT_PS384_3072_F4_RAW", cVarC5.a());
        g1.c cVarC6 = g1.c();
        cVarC6.d(3072);
        cVarC6.f86122b = Optional.of(bigInteger);
        cVarC6.f86124d = Optional.of(bVar2);
        cVarC6.f86123c = Optional.of(dVar2);
        map.put("JWT_PS384_3072_F4", cVarC6.a());
        g1.c cVarC7 = g1.c();
        cVarC7.d(4096);
        cVarC7.f86122b = Optional.of(bigInteger);
        g1.b bVar3 = g1.b.f86117d;
        cVarC7.f86124d = Optional.of(bVar3);
        cVarC7.f86123c = Optional.of(dVar);
        map.put("JWT_PS512_4096_F4_RAW", cVarC7.a());
        g1.c cVarC8 = g1.c();
        cVarC8.d(4096);
        cVarC8.f86122b = Optional.of(bigInteger);
        cVarC8.f86124d = Optional.of(bVar3);
        cVarC8.f86123c = Optional.of(dVar2);
        map.put("JWT_PS512_4096_F4", cVarC8.a());
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86271e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        o1.q();
        com.google.crypto.tink.internal.c0.c().d(u1.f86275a);
        com.google.crypto.tink.internal.c0.c().d(f86270d);
        com.google.crypto.tink.internal.b0.c().e(e());
        com.google.crypto.tink.internal.y.f().b(f86269c, g1.class);
        com.google.crypto.tink.internal.l.d().i(f86267a, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f86268b, bVar, false);
    }

    @com.google.crypto.tink.a
    private static com.google.crypto.tink.signature.z0 g(h1 privateKey) throws GeneralSecurityException {
        z0.b bVarG = com.google.crypto.tink.signature.z0.g();
        bVarG.f(u1.e(privateKey.p()));
        bVarG.d(privateKey.m(), privateKey.n());
        bVarG.e(privateKey.o());
        bVarG.c(privateKey.k(), privateKey.l());
        bVarG.b(privateKey.i());
        return bVarG.a();
    }
}