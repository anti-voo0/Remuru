package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.signature.z0;
import com.google.crypto.tink.subtle.v0;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: compiled from: RsaSsaPssSignConscrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j0 implements s1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c.b f87441g = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87442h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f87443i = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPrivateCrtKey f87444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PSSParameterSpec f87446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f87449f;

    private j0(final RSAPrivateCrtKey privateKey, y0.c sigHash, y0.c mgf1Hash, int saltLength, byte[] outputPrefix, byte[] messageSuffix, Provider conscrypt) throws GeneralSecurityException {
        if (!f87441g.a()) {
            throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        v0.f(privateKey.getModulus().bitLength());
        v0.g(privateKey.getPublicExponent());
        this.f87444a = privateKey;
        this.f87445b = k0.d(sigHash);
        this.f87446c = k0.g(sigHash, mgf1Hash, saltLength);
        this.f87447d = outputPrefix;
        this.f87448e = messageSuffix;
        this.f87449f = conscrypt;
    }

    @com.google.crypto.tink.a
    public static s1 b(z0 key) throws GeneralSecurityException {
        Provider providerB = k0.b();
        if (providerB == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerB);
        y0 y0VarJ = key.j();
        return new j0((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(key.p().g(), y0VarJ.e(), key.o().c(u0.a()), key.m().c(u0.a()), key.n().c(u0.a()), key.k().c(u0.a()), key.l().c(u0.a()), key.i().c(u0.a()))), y0VarJ.g(), y0VarJ.c(), y0VarJ.f(), key.d().d(), y0VarJ.h().equals(y0.d.f87613d) ? f87443i : f87442h, providerB);
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        Signature signature = Signature.getInstance(this.f87445b, this.f87449f);
        signature.initSign(this.f87444a);
        signature.setParameter(this.f87446c);
        signature.update(data);
        byte[] bArr = this.f87448e;
        if (bArr.length > 0) {
            signature.update(bArr);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr2 = this.f87447d;
        return bArr2.length == 0 ? bArrSign : com.google.crypto.tink.subtle.h.d(bArr2, bArrSign);
    }
}