package com.google.crypto.tink.signature;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.v1;
import com.google.crypto.tink.proto.x1;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.a;
import com.google.crypto.tink.signature.b;
import com.google.crypto.tink.signature.c;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: EcdsaSignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<b, s1> f87345a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.p(), b.class, s1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<c, t1> f87346b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.q(), c.class, t1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s1> f87347c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", s1.class, v1.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<t1> f87348d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", t1.class, j5.c.ASYMMETRIC_PUBLIC, x1.ta());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<a> f87349e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.b f87350f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private g() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() {
        a.b bVarB = a.b();
        bVarB.d(a.e.f87305b);
        bVarB.b(a.c.f87296c);
        bVarB.c(a.d.f87301b);
        bVarB.e(a.f.f87311e);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() {
        a.b bVarB = a.b();
        bVarB.d(a.e.f87306c);
        bVarB.b(a.c.f87296c);
        bVarB.c(a.d.f87301b);
        bVarB.e(a.f.f87308b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static b d(a parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPair keyPairL = com.google.crypto.tink.subtle.s.l(parameters.c().b());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairL.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairL.getPrivate();
        c.b bVarF = c.f();
        bVarF.d(parameters);
        bVarF.c(idRequirement);
        bVarF.e(eCPublicKey.getW());
        c cVarA = bVarF.a();
        b.C0930b c0930bG = b.g();
        c0930bG.c(cVarA);
        c0930bG.b(x5.b.b(eCPrivateKey.getS(), com.google.crypto.tink.u0.a()));
        return c0930bG.a();
    }

    public static final com.google.crypto.tink.b1 e() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new d());
    }

    static String f() {
        return "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> g() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("ECDSA_P256", f0.f87331a);
        map.put("ECDSA_P256_IEEE_P1363", f0.f87334d);
        a.b bVarB = a.b();
        bVarB.c(a.d.f87301b);
        bVarB.b(a.c.f87296c);
        bVarB.d(a.e.f87305b);
        bVarB.e(a.f.f87311e);
        map.put("ECDSA_P256_RAW", bVarB.a());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", f0.f87336f);
        map.put("ECDSA_P384", f0.f87332b);
        map.put("ECDSA_P384_IEEE_P1363", f0.f87335e);
        a.b bVarB2 = a.b();
        bVarB2.c(a.d.f87303d);
        a.c cVar = a.c.f87297d;
        bVarB2.b(cVar);
        a.e eVar = a.e.f87306c;
        bVarB2.d(eVar);
        a.f fVar = a.f.f87308b;
        bVarB2.e(fVar);
        map.put("ECDSA_P384_SHA512", bVarB2.a());
        a.b bVarB3 = a.b();
        bVarB3.c(a.d.f87302c);
        bVarB3.b(cVar);
        bVarB3.d(eVar);
        bVarB3.e(fVar);
        map.put("ECDSA_P384_SHA384", bVarB3.a());
        map.put("ECDSA_P521", f0.f87333c);
        map.put("ECDSA_P521_IEEE_P1363", f0.f87337g);
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 h() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new e());
    }

    public static void i(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f87350f;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.signature.internal.g.m();
        com.google.crypto.tink.internal.b0.c().e(g());
        com.google.crypto.tink.internal.c0.c().d(f87345a);
        com.google.crypto.tink.internal.c0.c().d(f87346b);
        com.google.crypto.tink.internal.y.f().b(f87349e, a.class);
        com.google.crypto.tink.internal.l.d().i(f87347c, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f87348d, bVar, false);
    }
}