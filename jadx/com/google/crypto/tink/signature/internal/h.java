package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.a;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.u0;
import com.google.crypto.tink.subtle.w;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: compiled from: EcdsaSignJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class h implements s1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c.b f87408g = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87409h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f87410i = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f87411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.c f87413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f87416f;

    private h(final ECPrivateKey privateKey, w.a hash, s.c encoding, byte[] outputPrefix, byte[] messageSuffix, Provider provider) throws GeneralSecurityException {
        if (!f87408g.a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.f87411a = privateKey;
        this.f87412b = u0.h(hash);
        this.f87413c = encoding;
        this.f87414d = outputPrefix;
        this.f87415e = messageSuffix;
        this.f87416f = provider;
    }

    @com.google.crypto.tink.a
    public static s1 b(com.google.crypto.tink.signature.b key) throws GeneralSecurityException {
        w.a aVar = (w.a) i.f87420j.c(key.i().d());
        s.c cVar = (s.c) i.f87421k.c(key.i().e());
        s.b bVar = (s.b) i.f87422l.c(key.i().c());
        Provider providerB = com.google.crypto.tink.internal.c.b();
        return new h((ECPrivateKey) (providerB != null ? KeyFactory.getInstance("EC", providerB) : com.google.crypto.tink.subtle.u.f88031h.a("EC")).generatePrivate(new ECPrivateKeySpec(key.j().c(com.google.crypto.tink.u0.a()), com.google.crypto.tink.subtle.s.m(bVar))), aVar, cVar, key.d().d(), key.i().f().equals(a.f.f87310d) ? f87410i : f87409h, providerB);
    }

    private Signature c(String signatureAlgorithm) throws GeneralSecurityException {
        Provider provider = this.f87416f;
        return provider != null ? Signature.getInstance(signatureAlgorithm, provider) : com.google.crypto.tink.subtle.u.f88027d.a(signatureAlgorithm);
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        Signature signatureC = c(this.f87412b);
        signatureC.initSign(this.f87411a);
        signatureC.update(data);
        byte[] bArr = this.f87415e;
        if (bArr.length > 0) {
            signatureC.update(bArr);
        }
        byte[] bArrSign = signatureC.sign();
        if (this.f87413c == s.c.IEEE_P1363) {
            bArrSign = com.google.crypto.tink.subtle.s.f(bArrSign, com.google.crypto.tink.subtle.s.j(this.f87411a.getParams().getCurve()) * 2);
        }
        byte[] bArr2 = this.f87414d;
        return bArr2.length == 0 ? bArrSign : com.google.crypto.tink.subtle.h.d(bArr2, bArrSign);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(final ECPrivateKey privateKey, w.a hash, s.c encoding) throws GeneralSecurityException {
        byte[] bArr = f87409h;
        this(privateKey, hash, encoding, bArr, bArr, com.google.crypto.tink.internal.c.b());
    }
}