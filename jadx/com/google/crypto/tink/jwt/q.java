package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.c;
import com.google.crypto.tink.jwt.r;
import com.google.crypto.tink.proto.g4;
import com.google.crypto.tink.signature.a;
import com.google.crypto.tink.signature.c;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtEcdsaVerifyKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.crypto.tink.internal.k0<l, o0> f86212a = com.google.crypto.tink.internal.k0.b(new p(), l.class, o0.class);

    /* JADX INFO: compiled from: JwtEcdsaVerifyKeyManager.java */
    class a implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.t1 f86213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f86214b;

        a(final com.google.crypto.tink.t1 val$verifier, final l val$publicKey) {
            this.f86213a = val$verifier;
            this.f86214b = val$publicKey;
        }

        @Override // com.google.crypto.tink.jwt.o0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            r.a aVarN = r.n(compact);
            this.f86213a.a(aVarN.f86222b, aVarN.f86221a.getBytes(StandardCharsets.US_ASCII));
            JsonObject jsonObjectB = com.google.crypto.tink.jwt.a.b(aVarN.f86223c);
            r.r(jsonObjectB, this.f86214b.g().d().b(), this.f86214b.d(), this.f86214b.g().b());
            return validator.c(a2.b(r.l(jsonObjectB), aVarN.f86224d));
        }
    }

    /* JADX INFO: compiled from: JwtEcdsaVerifyKeyManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86215a;

        static {
            int[] iArr = new int[g4.values().length];
            f86215a = iArr;
            try {
                iArr[g4.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86215a[g4.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86215a[g4.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private q() {
    }

    static o0 a(l publicKey) throws GeneralSecurityException {
        return new a(com.google.crypto.tink.subtle.l.b(g(publicKey)), publicKey);
    }

    static final s.b b(g4 algorithm) throws GeneralSecurityException {
        int i10 = b.f86215a[algorithm.ordinal()];
        if (i10 == 1) {
            return s.b.NIST_P256;
        }
        if (i10 == 2) {
            return s.b.NIST_P384;
        }
        if (i10 == 3) {
            return s.b.NIST_P521;
        }
        throw new GeneralSecurityException("unknown algorithm " + algorithm.name());
    }

    static a.c c(c parameters) throws GeneralSecurityException {
        if (parameters.d().equals(c.b.f86078c)) {
            return a.c.f87296c;
        }
        if (parameters.d().equals(c.b.f86079d)) {
            return a.c.f87297d;
        }
        if (parameters.d().equals(c.b.f86080e)) {
            return a.c.f87298e;
        }
        throw new GeneralSecurityException("unknown algorithm in parameters: " + parameters);
    }

    static a.d d(c parameters) throws GeneralSecurityException {
        if (parameters.d().equals(c.b.f86078c)) {
            return a.d.f87301b;
        }
        if (parameters.d().equals(c.b.f86079d)) {
            return a.d.f87302c;
        }
        if (parameters.d().equals(c.b.f86080e)) {
            return a.d.f87303d;
        }
        throw new GeneralSecurityException("unknown algorithm in parameters: " + parameters);
    }

    static String e() {
        return "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
    }

    public static w.a f(g4 algorithm) throws GeneralSecurityException {
        int i10 = b.f86215a[algorithm.ordinal()];
        if (i10 == 1) {
            return w.a.SHA256;
        }
        if (i10 == 2) {
            return w.a.SHA384;
        }
        if (i10 == 3) {
            return w.a.SHA512;
        }
        throw new GeneralSecurityException("unknown algorithm " + algorithm.name());
    }

    @com.google.crypto.tink.a
    static com.google.crypto.tink.signature.c g(l publicKey) throws GeneralSecurityException {
        a.b bVarB = com.google.crypto.tink.signature.a.b();
        bVarB.d(a.e.f87305b);
        bVarB.b(c(publicKey.g()));
        bVarB.c(d(publicKey.g()));
        com.google.crypto.tink.signature.a aVarA = bVarB.a();
        c.b bVarF = com.google.crypto.tink.signature.c.f();
        bVarF.d(aVarA);
        bVarF.e(publicKey.i());
        return bVarF.a();
    }

    static final void h(g4 algorithm) throws GeneralSecurityException {
        f(algorithm);
    }
}