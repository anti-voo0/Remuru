package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.signature.q0;
import com.google.crypto.tink.subtle.v0;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: RsaSsaPkcs1VerifyConscrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class b0 implements t1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c.b f87386f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f87387g = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87388h = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f87389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f87393e;

    private b0(final RSAPublicKey pubKey, o0.c hashType, byte[] outputPrefix, byte[] messageSuffix, Provider conscrypt) throws GeneralSecurityException {
        if (!f87386f.a()) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        v0.f(pubKey.getModulus().bitLength());
        v0.g(pubKey.getPublicExponent());
        this.f87389a = pubKey;
        this.f87390b = d(hashType);
        this.f87391c = outputPrefix;
        this.f87392d = messageSuffix;
        this.f87393e = conscrypt;
    }

    @tb.h
    private static Provider b() {
        if (!w0.d() || w0.c().intValue() > 21) {
            return com.google.crypto.tink.internal.c.b();
        }
        return null;
    }

    @com.google.crypto.tink.a
    public static t1 c(q0 key) throws GeneralSecurityException {
        Provider providerB = b();
        if (providerB != null) {
            return new b0((RSAPublicKey) KeyFactory.getInstance("RSA", providerB).generatePublic(new RSAPublicKeySpec(key.g(), key.i().e())), key.i().c(), key.d().d(), key.i().f().equals(o0.d.f87556d) ? f87388h : f87387g, providerB);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    public static String d(o0.c hashType) throws GeneralSecurityException {
        if (hashType == o0.c.f87550b) {
            return "SHA256withRSA";
        }
        if (hashType == o0.c.f87551c) {
            return "SHA384withRSA";
        }
        if (hashType == o0.c.f87552d) {
            return "SHA512withRSA";
        }
        throw new GeneralSecurityException("unknown hash type");
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        boolean zVerify;
        if (!w0.e(this.f87391c, signature)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature2 = Signature.getInstance(this.f87390b, this.f87393e);
        signature2.initVerify(this.f87389a);
        signature2.update(data);
        byte[] bArr = this.f87392d;
        if (bArr.length > 0) {
            signature2.update(bArr);
        }
        try {
            zVerify = signature2.verify(Arrays.copyOfRange(signature, this.f87391c.length, signature.length));
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (!zVerify) {
            throw new GeneralSecurityException("Invalid signature");
        }
    }
}