package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.subtle.v0;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: compiled from: RsaSsaPssVerifyConscrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k0 implements t1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f87454k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f87455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PSSParameterSpec f87457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f87460f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f87453j = "MGF1";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c.b f87450g = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87451h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f87452i = {0};

    private k0(final RSAPublicKey pubKey, y0.c sigHash, y0.c mgf1Hash, int saltLength, byte[] outputPrefix, byte[] messageSuffix, Provider conscrypt) throws GeneralSecurityException {
        if (!f87450g.a()) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!sigHash.equals(mgf1Hash)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        v0.f(pubKey.getModulus().bitLength());
        v0.g(pubKey.getPublicExponent());
        this.f87455a = pubKey;
        this.f87456b = d(sigHash);
        this.f87457c = g(sigHash, mgf1Hash, saltLength);
        this.f87458d = outputPrefix;
        this.f87459e = messageSuffix;
        this.f87460f = conscrypt;
    }

    @tb.h
    static Provider b() {
        if (!w0.d() || w0.c().intValue() > 23) {
            return com.google.crypto.tink.internal.c.b();
        }
        return null;
    }

    @com.google.crypto.tink.a
    public static t1 c(a1 key) throws GeneralSecurityException {
        Provider providerB = b();
        if (providerB == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerB).generatePublic(new RSAPublicKeySpec(key.g(), key.i().e()));
        y0 y0VarI = key.i();
        return new k0(rSAPublicKey, y0VarI.g(), y0VarI.c(), y0VarI.f(), key.d().d(), key.i().h().equals(y0.d.f87613d) ? f87452i : f87451h, providerB);
    }

    static String d(y0.c hash) {
        if (hash == y0.c.f87607b) {
            return "SHA256withRSA/PSS";
        }
        if (hash == y0.c.f87608c) {
            return "SHA384withRSA/PSS";
        }
        if (hash == y0.c.f87609d) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: " + hash);
    }

    private static String e(y0.c sigHash) {
        if (sigHash == y0.c.f87607b) {
            return "SHA-256";
        }
        if (sigHash == y0.c.f87608c) {
            return "SHA-384";
        }
        if (sigHash == y0.c.f87609d) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unsupported MD hash: " + sigHash);
    }

    private static MGF1ParameterSpec f(y0.c mgf1Hash) {
        if (mgf1Hash == y0.c.f87607b) {
            return MGF1ParameterSpec.SHA256;
        }
        if (mgf1Hash == y0.c.f87608c) {
            return MGF1ParameterSpec.SHA384;
        }
        if (mgf1Hash == y0.c.f87609d) {
            return MGF1ParameterSpec.SHA512;
        }
        throw new IllegalArgumentException("Unsupported MGF1 hash: " + mgf1Hash);
    }

    static PSSParameterSpec g(y0.c sigHash, y0.c mgf1Hash, int saltLength) {
        return new PSSParameterSpec(e(sigHash), "MGF1", f(mgf1Hash), saltLength, 1);
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        if (!w0.e(this.f87458d, signature)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature2 = Signature.getInstance(this.f87456b, this.f87460f);
        signature2.initVerify(this.f87455a);
        signature2.setParameter(this.f87457c);
        signature2.update(data);
        byte[] bArr = this.f87459e;
        if (bArr.length > 0) {
            signature2.update(bArr);
        }
        byte[] bArr2 = this.f87458d;
        if (!signature2.verify(signature, bArr2.length, signature.length - bArr2.length)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }
}