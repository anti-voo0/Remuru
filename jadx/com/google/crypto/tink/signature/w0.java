package com.google.crypto.tink.signature;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.t6;
import com.google.crypto.tink.proto.v6;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.signature.p0;
import com.google.crypto.tink.signature.q0;
import com.google.crypto.tink.t1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RsaSsaPkcs1SignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<p0, s1> f87585a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.x(), p0.class, s1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<q0, t1> f87586b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.y(), q0.class, t1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s1> f87587c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", s1.class, t6.Fa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<t1> f87588d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", t1.class, j5.c.ASYMMETRIC_PUBLIC, v6.ta());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<o0> f87589e = new v0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.b f87590f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private w0() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 a() {
        o0.b bVarB = o0.b();
        bVarB.c(4096);
        bVarB.d(o0.f87539e);
        bVarB.b(o0.c.f87552d);
        bVarB.e(o0.d.f87557e);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() {
        o0.b bVarB = o0.b();
        bVarB.c(3072);
        bVarB.d(o0.f87539e);
        bVarB.b(o0.c.f87550b);
        bVarB.e(o0.d.f87557e);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() {
        o0.b bVarB = o0.b();
        bVarB.c(4096);
        bVarB.d(o0.f87539e);
        bVarB.b(o0.c.f87552d);
        bVarB.e(o0.d.f87554b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 d() {
        o0.b bVarB = o0.b();
        bVarB.c(3072);
        bVarB.d(o0.f87539e);
        bVarB.b(o0.c.f87550b);
        bVarB.e(o0.d.f87554b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static p0 f(o0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorA = com.google.crypto.tink.subtle.u.f88030g.a("RSA");
        keyPairGeneratorA.initialize(new RSAKeyGenParameterSpec(parameters.d(), new BigInteger(1, parameters.e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorA.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        q0.b bVarF = q0.f();
        bVarF.e(parameters);
        bVarF.d(rSAPublicKey.getModulus());
        bVarF.c(idRequirement);
        q0 q0VarA = bVarF.a();
        p0.b bVarG = p0.g();
        bVarG.f(q0VarA);
        bVarG.d(x5.b.b(rSAPrivateCrtKey.getPrimeP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeQ(), com.google.crypto.tink.u0.a()));
        bVarG.e(x5.b.b(rSAPrivateCrtKey.getPrivateExponent(), com.google.crypto.tink.u0.a()));
        bVarG.c(x5.b.b(rSAPrivateCrtKey.getPrimeExponentP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeExponentQ(), com.google.crypto.tink.u0.a()));
        bVarG.b(x5.b.b(rSAPrivateCrtKey.getCrtCoefficient(), com.google.crypto.tink.u0.a()));
        return bVarG.a();
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", f0.f87340j);
        o0.b bVarB = o0.b();
        bVarB.b(o0.c.f87550b);
        bVarB.c(3072);
        BigInteger bigInteger = o0.f87539e;
        bVarB.d(bigInteger);
        o0.d dVar = o0.d.f87557e;
        bVarB.e(dVar);
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", bVarB.a());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", f0.f87341k);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", f0.f87342l);
        o0.b bVarB2 = o0.b();
        bVarB2.b(o0.c.f87552d);
        bVarB2.c(4096);
        bVarB2.d(bigInteger);
        bVarB2.e(dVar);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", bVarB2.a());
        return map;
    }

    public static final com.google.crypto.tink.b1 i() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new r0());
    }

    public static final com.google.crypto.tink.b1 j() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new s0());
    }

    public static void k(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f87590f;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.signature.internal.a0.p();
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.c0.c().d(f87585a);
        com.google.crypto.tink.internal.c0.c().d(f87586b);
        com.google.crypto.tink.internal.y.f().b(f87589e, o0.class);
        com.google.crypto.tink.internal.l.d().i(f87587c, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f87588d, bVar, false);
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new u0());
    }

    public static final com.google.crypto.tink.b1 m() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new t0());
    }
}