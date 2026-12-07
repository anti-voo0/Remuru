package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.g1;
import com.google.crypto.tink.jwt.r;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtRsaSsaPssVerifyKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.crypto.tink.internal.k0<p1, o0> f86275a = com.google.crypto.tink.internal.k0.b(new t1(), p1.class, o0.class);

    /* JADX INFO: compiled from: JwtRsaSsaPssVerifyKeyManager.java */
    class a implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.t1 f86276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p1 f86277b;

        a(final com.google.crypto.tink.t1 val$verifier, final p1 val$publicKey) {
            this.f86276a = val$verifier;
            this.f86277b = val$publicKey;
        }

        @Override // com.google.crypto.tink.jwt.o0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            r.a aVarN = r.n(compact);
            this.f86276a.a(aVarN.f86222b, aVarN.f86221a.getBytes(StandardCharsets.US_ASCII));
            JsonObject jsonObjectB = com.google.crypto.tink.jwt.a.b(aVarN.f86223c);
            r.r(jsonObjectB, this.f86277b.i().d().a(), this.f86277b.d(), this.f86277b.i().b());
            return validator.c(a2.b(r.l(jsonObjectB), aVarN.f86224d));
        }
    }

    private u1() {
    }

    static o0 a(p1 publicKey) throws GeneralSecurityException {
        return new a(com.google.crypto.tink.subtle.l0.c(e(publicKey)), publicKey);
    }

    static String b() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";
    }

    private static y0.c c(g1.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(g1.b.f86115b)) {
            return y0.c.f87607b;
        }
        if (algorithm.equals(g1.b.f86116c)) {
            return y0.c.f87608c;
        }
        if (algorithm.equals(g1.b.f86117d)) {
            return y0.c.f87609d;
        }
        throw new GeneralSecurityException("unknown algorithm " + algorithm);
    }

    static final int d(g1.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(g1.b.f86115b)) {
            return 32;
        }
        if (algorithm.equals(g1.b.f86116c)) {
            return 48;
        }
        if (algorithm.equals(g1.b.f86117d)) {
            return 64;
        }
        throw new GeneralSecurityException("unknown algorithm " + algorithm);
    }

    @com.google.crypto.tink.a
    static com.google.crypto.tink.signature.a1 e(p1 publicKey) throws GeneralSecurityException {
        y0.b bVarB = com.google.crypto.tink.signature.y0.b();
        bVarB.c(publicKey.i().f());
        bVarB.d(publicKey.i().g());
        bVarB.f(c(publicKey.i().d()));
        bVarB.b(c(publicKey.i().d()));
        bVarB.e(d(publicKey.i().d()));
        bVarB.g(y0.d.f87614e);
        com.google.crypto.tink.signature.y0 y0VarA = bVarB.a();
        a1.b bVarF = com.google.crypto.tink.signature.a1.f();
        bVarF.e(y0VarA);
        bVarF.d(publicKey.g());
        return bVarF.a();
    }
}