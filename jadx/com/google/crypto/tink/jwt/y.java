package com.google.crypto.tink.jwt;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.jwt.r;
import com.google.crypto.tink.jwt.s;
import com.google.crypto.tink.jwt.z;
import com.google.crypto.tink.mac.m;
import com.google.crypto.tink.mac.u;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.p4;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: JwtHmacKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<Void> f86285a = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.JwtHmacKey", Void.class, j5.c.SYMMETRIC, p4.ua());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<s, f0> f86286b = com.google.crypto.tink.internal.k0.b(new w(), s.class, f0.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<z> f86287c = new x();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c.b f86288d = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: compiled from: JwtHmacKeyManager.java */
    @y5.j
    private static final class b implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.m1 f86289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f86290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s f86291c;

        @Override // com.google.crypto.tink.jwt.f0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            r.a aVarN = r.n(compact);
            this.f86289a.a(aVarN.f86222b, aVarN.f86221a.getBytes(StandardCharsets.US_ASCII));
            JsonObject jsonObjectB = com.google.crypto.tink.jwt.a.b(aVarN.f86223c);
            r.r(jsonObjectB, this.f86291c.e().d().a(), this.f86291c.d(), this.f86291c.e().b());
            return validator.c(a2.b(r.l(jsonObjectB), aVarN.f86224d));
        }

        @Override // com.google.crypto.tink.jwt.f0
        public String b(a2 rawJwt) throws GeneralSecurityException {
            String strC = r.c(this.f86290b, this.f86291c.d(), rawJwt);
            return r.b(strC, this.f86289a.b(strC.getBytes(StandardCharsets.US_ASCII)));
        }

        private b(com.google.crypto.tink.m1 plainMac, s jwtHmacKey) {
            this.f86290b = jwtHmacKey.e().d().a();
            this.f86289a = plainMac;
            this.f86291c = jwtHmacKey;
        }
    }

    private y() {
    }

    public static com.google.crypto.tink.b1 c() {
        z.c cVarC = z.c();
        cVarC.c(32);
        cVarC.f86300b = Optional.of(z.d.f86303c);
        cVarC.f86301c = Optional.of(z.b.f86295b);
        return com.google.crypto.tink.b1.b(cVarC.a());
    }

    public static com.google.crypto.tink.b1 d() {
        z.c cVarC = z.c();
        cVarC.c(48);
        cVarC.f86300b = Optional.of(z.d.f86303c);
        cVarC.f86301c = Optional.of(z.b.f86296c);
        return com.google.crypto.tink.b1.b(cVarC.a());
    }

    public static com.google.crypto.tink.b1 e() {
        z.c cVarC = z.c();
        cVarC.c(64);
        cVarC.f86300b = Optional.of(z.d.f86303c);
        cVarC.f86301c = Optional.of(z.b.f86297d);
        return com.google.crypto.tink.b1.b(cVarC.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static f0 f(s key) throws GeneralSecurityException {
        q(key.e());
        m.b bVarF = com.google.crypto.tink.mac.m.f();
        u.b bVarB = com.google.crypto.tink.mac.u.b();
        bVarB.c(key.e().e());
        bVarB.b(i(key.e().d()));
        bVarB.d(k(key.e().d()));
        bVarF.e(bVarB.a());
        bVarF.d(key.g());
        return new b(com.google.crypto.tink.subtle.f0.d(bVarF.a()), key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static s g(z parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        q(parameters);
        s.b bVarF = s.f();
        bVarF.f(parameters);
        bVarF.e(x5.c.c(parameters.e()));
        if (parameters.a()) {
            if (idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            bVarF.d(idRequirement.intValue());
        }
        return bVarF.a();
    }

    private static u.c i(z.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(z.b.f86295b)) {
            return u.c.f86475d;
        }
        if (algorithm.equals(z.b.f86296c)) {
            return u.c.f86476e;
        }
        if (algorithm.equals(z.b.f86297d)) {
            return u.c.f86477f;
        }
        throw new GeneralSecurityException("Unsupported algorithm: " + algorithm);
    }

    static String j() {
        return "type.googleapis.com/google.crypto.tink.JwtHmacKey";
    }

    private static int k(z.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(z.b.f86295b)) {
            return 32;
        }
        if (algorithm.equals(z.b.f86296c)) {
            return 48;
        }
        if (algorithm.equals(z.b.f86297d)) {
            return 64;
        }
        throw new GeneralSecurityException("Unsupported algorithm: " + algorithm);
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new u());
    }

    public static final com.google.crypto.tink.b1 m() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new t());
    }

    public static final com.google.crypto.tink.b1 n() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new v());
    }

    private static Map<String, com.google.crypto.tink.o1> o() throws GeneralSecurityException {
        HashMap map = new HashMap();
        z.c cVarC = z.c();
        cVarC.c(32);
        z.b bVar = z.b.f86295b;
        cVarC.f86301c = Optional.of(bVar);
        z.d dVar = z.d.f86303c;
        cVarC.f86300b = Optional.of(dVar);
        map.put("JWT_HS256_RAW", cVarC.a());
        z.c cVarC2 = z.c();
        cVarC2.c(32);
        cVarC2.f86301c = Optional.of(bVar);
        z.d dVar2 = z.d.f86302b;
        cVarC2.f86300b = Optional.of(dVar2);
        map.put("JWT_HS256", cVarC2.a());
        z.c cVarC3 = z.c();
        cVarC3.c(48);
        z.b bVar2 = z.b.f86296c;
        cVarC3.f86301c = Optional.of(bVar2);
        cVarC3.f86300b = Optional.of(dVar);
        map.put("JWT_HS384_RAW", cVarC3.a());
        z.c cVarC4 = z.c();
        cVarC4.c(48);
        cVarC4.f86301c = Optional.of(bVar2);
        cVarC4.f86300b = Optional.of(dVar2);
        map.put("JWT_HS384", cVarC4.a());
        z.c cVarC5 = z.c();
        cVarC5.c(64);
        z.b bVar3 = z.b.f86297d;
        cVarC5.f86301c = Optional.of(bVar3);
        cVarC5.f86300b = Optional.of(dVar);
        map.put("JWT_HS512_RAW", cVarC5.a());
        z.c cVarC6 = z.c();
        cVarC6.c(64);
        cVarC6.f86301c = Optional.of(bVar3);
        cVarC6.f86300b = Optional.of(dVar2);
        map.put("JWT_HS512", cVarC6.a());
        return Collections.unmodifiableMap(map);
    }

    public static void p(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86288d;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        e0.g();
        com.google.crypto.tink.internal.y.f().b(f86287c, z.class);
        com.google.crypto.tink.internal.c0.c().d(f86286b);
        com.google.crypto.tink.internal.b0.c().e(o());
        com.google.crypto.tink.internal.l.d().i(f86285a, bVar, newKeyAllowed);
    }

    private static void q(z parameters) throws GeneralSecurityException {
        int i10 = parameters.d().equals(z.b.f86295b) ? 32 : Integer.MAX_VALUE;
        if (parameters.d().equals(z.b.f86296c)) {
            i10 = 48;
        }
        if (parameters.d().equals(z.b.f86297d)) {
            i10 = 64;
        }
        if (parameters.e() < i10) {
            throw new GeneralSecurityException(android.support.v4.media.a.a("Key size must be at least ", i10));
        }
    }

    public c.b h() {
        return f86288d;
    }
}