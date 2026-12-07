package com.google.crypto.tink.jwt;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.jwt.c;
import com.google.crypto.tink.jwt.l;
import com.google.crypto.tink.proto.j4;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l4;
import com.google.crypto.tink.signature.b;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: JwtEcdsaSignKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.r1<Void> f86185a = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey", Void.class, j4.qa());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<Void> f86186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<d, l0> f86187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y.a<c> f86188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f86189e;

    /* JADX INFO: compiled from: JwtEcdsaSignKeyManager.java */
    class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f86191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.s1 f86192c;

        a(final String val$algorithm, final d val$privateKey, final com.google.crypto.tink.s1 val$signer) {
            this.f86190a = val$algorithm;
            this.f86191b = val$privateKey;
            this.f86192c = val$signer;
        }

        @Override // com.google.crypto.tink.jwt.l0
        public String a(a2 rawJwt) throws GeneralSecurityException {
            String strC = r.c(this.f86190a, this.f86191b.f86089a.d(), rawJwt);
            return r.b(strC, this.f86192c.a(strC.getBytes(StandardCharsets.US_ASCII)));
        }
    }

    static {
        q.e();
        f86186b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey", Void.class, j5.c.ASYMMETRIC_PUBLIC, l4.xa());
        f86187c = com.google.crypto.tink.internal.k0.b(new m(), d.class, l0.class);
        f86188d = new n();
        f86189e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    private o() {
    }

    static l0 b(d privateKey) throws GeneralSecurityException {
        return new a(privateKey.f86089a.g().d().b(), privateKey, com.google.crypto.tink.signature.internal.h.b(g(privateKey)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static d c(c parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        KeyPair keyPairL = com.google.crypto.tink.subtle.s.l(parameters.d().a());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairL.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairL.getPrivate();
        l.b bVarF = l.f();
        bVarF.e(parameters);
        bVarF.f(eCPublicKey.getW());
        if (idRequirement != null) {
            bVarF.d(idRequirement);
        }
        return d.g(bVarF.a(), x5.b.b(eCPrivateKey.getS(), com.google.crypto.tink.u0.a()));
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        c.C0911c c0911cC = c.c();
        c.b bVar = c.b.f86078c;
        c0911cC.f86084b = Optional.of(bVar);
        c.d dVar = c.d.f86086c;
        c0911cC.f86083a = Optional.of(dVar);
        map.put("JWT_ES256_RAW", c0911cC.a());
        c.C0911c c0911cC2 = c.c();
        c0911cC2.f86084b = Optional.of(bVar);
        c.d dVar2 = c.d.f86085b;
        c0911cC2.f86083a = Optional.of(dVar2);
        map.put("JWT_ES256", c0911cC2.a());
        c.C0911c c0911cC3 = c.c();
        c.b bVar2 = c.b.f86079d;
        c0911cC3.f86084b = Optional.of(bVar2);
        c0911cC3.f86083a = Optional.of(dVar);
        map.put("JWT_ES384_RAW", c0911cC3.a());
        c.C0911c c0911cC4 = c.c();
        c0911cC4.f86084b = Optional.of(bVar2);
        c0911cC4.f86083a = Optional.of(dVar2);
        map.put("JWT_ES384", c0911cC4.a());
        c.C0911c c0911cC5 = c.c();
        c.b bVar3 = c.b.f86080e;
        c0911cC5.f86084b = Optional.of(bVar3);
        c0911cC5.f86083a = Optional.of(dVar);
        map.put("JWT_ES512_RAW", c0911cC5.a());
        c.C0911c c0911cC6 = c.c();
        c0911cC6.f86084b = Optional.of(bVar3);
        c0911cC6.f86083a = Optional.of(dVar2);
        map.put("JWT_ES512", c0911cC6.a());
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86189e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.internal.l.d().i(f86185a, bVar, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().i(f86186b, bVar, false);
        com.google.crypto.tink.internal.y.f().b(f86188d, c.class);
        k.l();
        com.google.crypto.tink.internal.c0.c().d(q.f86212a);
        com.google.crypto.tink.internal.c0.c().d(f86187c);
        com.google.crypto.tink.internal.b0.c().e(e());
    }

    @com.google.crypto.tink.a
    private static com.google.crypto.tink.signature.b g(d privateKey) throws GeneralSecurityException {
        b.C0930b c0930bG = com.google.crypto.tink.signature.b.g();
        c0930bG.c(q.g(privateKey.f86089a));
        c0930bG.b(privateKey.f86090b);
        return c0930bG.a();
    }
}