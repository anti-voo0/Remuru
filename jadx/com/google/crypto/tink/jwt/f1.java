package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.r;
import com.google.crypto.tink.jwt.r0;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.signature.q0;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1VerifyKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.crypto.tink.internal.k0<a1, o0> f86106a = com.google.crypto.tink.internal.k0.b(new e1(), a1.class, o0.class);

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1VerifyKeyManager.java */
    class a implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.t1 f86107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1 f86108b;

        a(final com.google.crypto.tink.t1 val$verifier, final a1 val$publicKey) {
            this.f86107a = val$verifier;
            this.f86108b = val$publicKey;
        }

        @Override // com.google.crypto.tink.jwt.o0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            r.a aVarN = r.n(compact);
            this.f86107a.a(aVarN.f86222b, aVarN.f86221a.getBytes(StandardCharsets.US_ASCII));
            JsonObject jsonObjectB = com.google.crypto.tink.jwt.a.b(aVarN.f86223c);
            r.r(jsonObjectB, this.f86108b.i().d().a(), this.f86108b.d(), this.f86108b.i().b());
            return validator.c(a2.b(r.l(jsonObjectB), aVarN.f86224d));
        }
    }

    private f1() {
    }

    static o0 a(a1 publicKey) throws GeneralSecurityException {
        return new a(com.google.crypto.tink.subtle.j0.c(d(publicKey)), publicKey);
    }

    static String b() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    }

    private static o0.c c(r0.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(r0.b.f86230b)) {
            return o0.c.f87550b;
        }
        if (algorithm.equals(r0.b.f86231c)) {
            return o0.c.f87551c;
        }
        if (algorithm.equals(r0.b.f86232d)) {
            return o0.c.f87552d;
        }
        throw new GeneralSecurityException("unknown algorithm " + algorithm);
    }

    @com.google.crypto.tink.a
    static com.google.crypto.tink.signature.q0 d(a1 publicKey) throws GeneralSecurityException {
        o0.b bVarB = com.google.crypto.tink.signature.o0.b();
        bVarB.c(publicKey.i().f());
        bVarB.d(publicKey.i().g());
        bVarB.b(c(publicKey.i().d()));
        bVarB.e(o0.d.f87557e);
        com.google.crypto.tink.signature.o0 o0VarA = bVarB.a();
        q0.b bVarF = com.google.crypto.tink.signature.q0.f();
        bVarF.e(o0VarA);
        bVarF.d(publicKey.g());
        return bVarF.a();
    }
}