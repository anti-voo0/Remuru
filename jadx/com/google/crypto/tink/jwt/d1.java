package com.google.crypto.tink.jwt;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.jwt.a1;
import com.google.crypto.tink.jwt.r0;
import com.google.crypto.tink.jwt.s0;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.x4;
import com.google.crypto.tink.proto.z4;
import com.google.crypto.tink.signature.p0;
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

/* JADX INFO: compiled from: JwtRsaSsaPkcs1SignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.r1<Void> f86091a = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey", Void.class, x4.Fa());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<Void> f86092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<s0, l0> f86093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y.a<r0> f86094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f86095e;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1SignKeyManager.java */
    class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f86097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.s1 f86098c;

        a(final String val$algorithm, final s0 val$privateKey, final com.google.crypto.tink.s1 val$signer) {
            this.f86096a = val$algorithm;
            this.f86097b = val$privateKey;
            this.f86098c = val$signer;
        }

        @Override // com.google.crypto.tink.jwt.l0
        public String a(a2 rawJwt) throws GeneralSecurityException {
            String strC = r.c(this.f86096a, this.f86097b.p().d(), rawJwt);
            return r.b(strC, this.f86098c.a(strC.getBytes(StandardCharsets.US_ASCII)));
        }
    }

    static {
        f1.b();
        f86092b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey", Void.class, j5.c.ASYMMETRIC_PUBLIC, z4.xa());
        f86093c = com.google.crypto.tink.internal.k0.b(new b1(), s0.class, l0.class);
        f86094d = new c1();
        f86095e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    private d1() {
    }

    static l0 b(s0 privateKey) throws GeneralSecurityException {
        return new a(privateKey.j().d().a(), privateKey, com.google.crypto.tink.subtle.i0.b(g(privateKey)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static s0 c(r0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorA = com.google.crypto.tink.subtle.u.f88030g.a("RSA");
        keyPairGeneratorA.initialize(new RSAKeyGenParameterSpec(parameters.f(), new BigInteger(1, parameters.g().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorA.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        a1.b bVarF = a1.f();
        bVarF.f(parameters);
        bVarF.e(rSAPublicKey.getModulus());
        if (idRequirement != null) {
            bVarF.d(idRequirement);
        }
        a1 a1VarA = bVarF.a();
        s0.b bVarG = s0.g();
        bVarG.f(a1VarA);
        bVarG.d(x5.b.b(rSAPrivateCrtKey.getPrimeP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeQ(), com.google.crypto.tink.u0.a()));
        bVarG.e(x5.b.b(rSAPrivateCrtKey.getPrivateExponent(), com.google.crypto.tink.u0.a()));
        bVarG.c(x5.b.b(rSAPrivateCrtKey.getPrimeExponentP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeExponentQ(), com.google.crypto.tink.u0.a()));
        bVarG.b(x5.b.b(rSAPrivateCrtKey.getCrtCoefficient(), com.google.crypto.tink.u0.a()));
        return bVarG.a();
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        r0.c cVarC = r0.c();
        cVarC.d(2048);
        BigInteger bigInteger = r0.f86225e;
        cVarC.f86237b = Optional.of(bigInteger);
        r0.b bVar = r0.b.f86230b;
        cVarC.f86239d = Optional.of(bVar);
        r0.d dVar = r0.d.f86241c;
        cVarC.f86238c = Optional.of(dVar);
        map.put("JWT_RS256_2048_F4_RAW", cVarC.a());
        r0.c cVarC2 = r0.c();
        cVarC2.d(2048);
        cVarC2.f86237b = Optional.of(bigInteger);
        cVarC2.f86239d = Optional.of(bVar);
        r0.d dVar2 = r0.d.f86240b;
        cVarC2.f86238c = Optional.of(dVar2);
        map.put("JWT_RS256_2048_F4", cVarC2.a());
        r0.c cVarC3 = r0.c();
        cVarC3.d(3072);
        cVarC3.f86237b = Optional.of(bigInteger);
        cVarC3.f86239d = Optional.of(bVar);
        cVarC3.f86238c = Optional.of(dVar);
        map.put("JWT_RS256_3072_F4_RAW", cVarC3.a());
        r0.c cVarC4 = r0.c();
        cVarC4.d(3072);
        cVarC4.f86237b = Optional.of(bigInteger);
        cVarC4.f86239d = Optional.of(bVar);
        cVarC4.f86238c = Optional.of(dVar2);
        map.put("JWT_RS256_3072_F4", cVarC4.a());
        r0.c cVarC5 = r0.c();
        cVarC5.d(3072);
        cVarC5.f86237b = Optional.of(bigInteger);
        r0.b bVar2 = r0.b.f86231c;
        cVarC5.f86239d = Optional.of(bVar2);
        cVarC5.f86238c = Optional.of(dVar);
        map.put("JWT_RS384_3072_F4_RAW", cVarC5.a());
        r0.c cVarC6 = r0.c();
        cVarC6.d(3072);
        cVarC6.f86237b = Optional.of(bigInteger);
        cVarC6.f86239d = Optional.of(bVar2);
        cVarC6.f86238c = Optional.of(dVar2);
        map.put("JWT_RS384_3072_F4", cVarC6.a());
        r0.c cVarC7 = r0.c();
        cVarC7.d(4096);
        cVarC7.f86237b = Optional.of(bigInteger);
        r0.b bVar3 = r0.b.f86232d;
        cVarC7.f86239d = Optional.of(bVar3);
        cVarC7.f86238c = Optional.of(dVar);
        map.put("JWT_RS512_4096_F4_RAW", cVarC7.a());
        r0.c cVarC8 = r0.c();
        cVarC8.d(4096);
        cVarC8.f86237b = Optional.of(bigInteger);
        cVarC8.f86239d = Optional.of(bVar3);
        cVarC8.f86238c = Optional.of(dVar2);
        map.put("JWT_RS512_4096_F4", cVarC8.a());
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86095e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        z0.q();
        com.google.crypto.tink.internal.c0.c().d(f1.f86106a);
        com.google.crypto.tink.internal.c0.c().d(f86093c);
        com.google.crypto.tink.internal.b0.c().e(e());
        com.google.crypto.tink.internal.y.f().b(f86094d, r0.class);
        com.google.crypto.tink.internal.l.d().i(f86091a, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f86092b, bVar, false);
    }

    @com.google.crypto.tink.a
    static com.google.crypto.tink.signature.p0 g(s0 privateKey) throws GeneralSecurityException {
        com.google.crypto.tink.signature.q0 q0VarD = f1.d(privateKey.p());
        p0.b bVarG = com.google.crypto.tink.signature.p0.g();
        bVarG.f(q0VarD);
        bVarG.d(privateKey.m(), privateKey.n());
        bVarG.e(privateKey.o());
        bVarG.c(privateKey.k(), privateKey.l());
        bVarG.b(privateKey.i());
        return bVarG.a();
    }
}