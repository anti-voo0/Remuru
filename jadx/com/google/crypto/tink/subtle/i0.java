package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.subtle.v;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: compiled from: RsaSsaPkcs1SignJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class i0 implements s1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c.b f87863f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f87864g = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87865h = {0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f87866i = {1, 2, 3};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPrivateCrtKey f87867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RSAPublicKey f87868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f87869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87871e;

    private i0(final RSAPrivateCrtKey priv, w.a hash, byte[] outputPrefix, byte[] messageSuffix) throws GeneralSecurityException {
        if (!f87863f.a()) {
            throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        v0.h(hash);
        v0.f(priv.getModulus().bitLength());
        v0.g(priv.getPublicExponent());
        this.f87867a = priv;
        this.f87869c = u0.i(hash);
        this.f87868b = (RSAPublicKey) u.f88031h.a("RSA").generatePublic(new RSAPublicKeySpec(priv.getModulus(), priv.getPublicExponent()));
        this.f87870d = outputPrefix;
        this.f87871e = messageSuffix;
    }

    @com.google.crypto.tink.a
    public static s1 b(com.google.crypto.tink.signature.p0 key) throws GeneralSecurityException {
        i0 i0Var = new i0((RSAPrivateCrtKey) u.f88031h.a("RSA").generatePrivate(new RSAPrivateCrtKeySpec(key.p().g(), key.j().e(), key.o().c(com.google.crypto.tink.u0.a()), key.m().c(com.google.crypto.tink.u0.a()), key.n().c(com.google.crypto.tink.u0.a()), key.k().c(com.google.crypto.tink.u0.a()), key.l().c(com.google.crypto.tink.u0.a()), key.i().c(com.google.crypto.tink.u0.a()))), (w.a) j0.f87877e.c(key.j().c()), key.d().d(), key.j().f().equals(o0.d.f87556d) ? f87865h : f87864g);
        t1 t1VarC = j0.c(key.p());
        try {
            byte[] bArr = f87866i;
            t1VarC.a(i0Var.a(bArr), bArr);
            return i0Var;
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("RsaSsaPkcs1 signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    private byte[] c(final byte[] data) throws GeneralSecurityException {
        u<v.g, Signature> uVar = u.f88027d;
        Signature signatureA = uVar.a(this.f87869c);
        signatureA.initSign(this.f87867a);
        signatureA.update(data);
        byte[] bArr = this.f87871e;
        if (bArr.length > 0) {
            signatureA.update(bArr);
        }
        byte[] bArrSign = signatureA.sign();
        Signature signatureA2 = uVar.a(this.f87869c);
        signatureA2.initVerify(this.f87868b);
        signatureA2.update(data);
        byte[] bArr2 = this.f87871e;
        if (bArr2.length > 0) {
            signatureA2.update(bArr2);
        }
        if (signatureA2.verify(bArrSign)) {
            return bArrSign;
        }
        throw new IllegalStateException("Security bug: RSA signature computation error");
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        byte[] bArrC = c(data);
        byte[] bArr = this.f87870d;
        return bArr.length == 0 ? bArrC : h.d(bArr, bArrC);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(final RSAPrivateCrtKey priv, w.a hash) throws GeneralSecurityException {
        byte[] bArr = f87864g;
        this(priv, hash, bArr, bArr);
    }
}