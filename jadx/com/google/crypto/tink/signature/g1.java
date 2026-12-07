package com.google.crypto.tink.signature;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.c7;
import com.google.crypto.tink.proto.e7;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.signature.z0;
import com.google.crypto.tink.t1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RsaSsaPssSignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<z0, s1> f87351a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.z(), z0.class, s1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<a1, t1> f87352b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.a0(), a1.class, t1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s1> f87353c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", s1.class, c7.Fa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<t1> f87354d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", t1.class, j5.c.ASYMMETRIC_PUBLIC, e7.ta());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<y0> f87355e = new c1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.b f87356f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private g1() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() throws GeneralSecurityException {
        y0.b bVarB = y0.b();
        y0.c cVar = y0.c.f87607b;
        bVarB.f(cVar);
        bVarB.b(cVar);
        bVarB.e(32);
        bVarB.c(3072);
        bVarB.d(y0.f87591g);
        bVarB.g(y0.d.f87614e);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() throws GeneralSecurityException {
        y0.b bVarB = y0.b();
        y0.c cVar = y0.c.f87607b;
        bVarB.f(cVar);
        bVarB.b(cVar);
        bVarB.e(32);
        bVarB.c(3072);
        bVarB.d(y0.f87591g);
        bVarB.g(y0.d.f87611b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 d() throws GeneralSecurityException {
        y0.b bVarB = y0.b();
        y0.c cVar = y0.c.f87609d;
        bVarB.f(cVar);
        bVarB.b(cVar);
        bVarB.e(64);
        bVarB.c(4096);
        bVarB.d(y0.f87591g);
        bVarB.g(y0.d.f87614e);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 e() throws GeneralSecurityException {
        y0.b bVarB = y0.b();
        y0.c cVar = y0.c.f87609d;
        bVarB.f(cVar);
        bVarB.b(cVar);
        bVarB.e(64);
        bVarB.c(4096);
        bVarB.d(y0.f87591g);
        bVarB.g(y0.d.f87611b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static z0 f(y0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorA = com.google.crypto.tink.subtle.u.f88030g.a("RSA");
        keyPairGeneratorA.initialize(new RSAKeyGenParameterSpec(parameters.d(), new BigInteger(1, parameters.e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorA.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        a1.b bVarF = a1.f();
        bVarF.e(parameters);
        bVarF.d(rSAPublicKey.getModulus());
        bVarF.c(idRequirement);
        a1 a1VarA = bVarF.a();
        z0.b bVarG = z0.g();
        bVarG.f(a1VarA);
        bVarG.d(x5.b.b(rSAPrivateCrtKey.getPrimeP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeQ(), com.google.crypto.tink.u0.a()));
        bVarG.e(x5.b.b(rSAPrivateCrtKey.getPrivateExponent(), com.google.crypto.tink.u0.a()));
        bVarG.c(x5.b.b(rSAPrivateCrtKey.getPrimeExponentP(), com.google.crypto.tink.u0.a()), x5.b.b(rSAPrivateCrtKey.getPrimeExponentQ(), com.google.crypto.tink.u0.a()));
        bVarG.b(x5.b.b(rSAPrivateCrtKey.getCrtCoefficient(), com.google.crypto.tink.u0.a()));
        return bVarG.a();
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        y0.b bVarB = y0.b();
        y0.c cVar = y0.c.f87607b;
        bVarB.f(cVar);
        bVarB.b(cVar);
        bVarB.e(32);
        bVarB.c(3072);
        BigInteger bigInteger = y0.f87591g;
        bVarB.d(bigInteger);
        y0.d dVar = y0.d.f87611b;
        bVarB.g(dVar);
        map.put("RSA_SSA_PSS_3072_SHA256_F4", bVarB.a());
        y0.b bVarB2 = y0.b();
        bVarB2.f(cVar);
        bVarB2.b(cVar);
        bVarB2.e(32);
        bVarB2.c(3072);
        bVarB2.d(bigInteger);
        y0.d dVar2 = y0.d.f87614e;
        bVarB2.g(dVar2);
        map.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", bVarB2.a());
        map.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", f0.f87343m);
        y0.b bVarB3 = y0.b();
        y0.c cVar2 = y0.c.f87609d;
        bVarB3.f(cVar2);
        bVarB3.b(cVar2);
        bVarB3.e(64);
        bVarB3.c(4096);
        bVarB3.d(bigInteger);
        bVarB3.g(dVar);
        map.put("RSA_SSA_PSS_4096_SHA512_F4", bVarB3.a());
        y0.b bVarB4 = y0.b();
        bVarB4.f(cVar2);
        bVarB4.b(cVar2);
        bVarB4.e(64);
        bVarB4.c(4096);
        bVarB4.d(bigInteger);
        bVarB4.g(dVar2);
        map.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", bVarB4.a());
        map.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", f0.f87344n);
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 i() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new d1());
    }

    public static final com.google.crypto.tink.b1 j() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new e1());
    }

    public static void k(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f87356f;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.signature.internal.i0.p();
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.c0.c().d(f87351a);
        com.google.crypto.tink.internal.c0.c().d(f87352b);
        com.google.crypto.tink.internal.y.f().b(f87355e, y0.class);
        com.google.crypto.tink.internal.l.d().i(f87353c, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f87354d, bVar, false);
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new f1());
    }

    public static final com.google.crypto.tink.b1 m() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new b1());
    }
}