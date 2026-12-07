package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.internal.c0;
import com.google.crypto.tink.internal.w0;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* JADX INFO: compiled from: X25519Conscrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class d0 implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85718b = 32;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85719c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f85720d = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f85721e = {48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Provider f85722a;

    private d0(Provider provider) {
        this.f85722a = provider;
    }

    public static c0 c() throws GeneralSecurityException {
        Provider providerB = com.google.crypto.tink.internal.c.b();
        if (providerB == null) {
            throw new GeneralSecurityException("Conscrypt is not available.");
        }
        KeyFactory.getInstance("XDH", providerB);
        KeyAgreement.getInstance("XDH", providerB);
        d0 d0Var = new d0(providerB);
        d0Var.a();
        return d0Var;
    }

    @Override // com.google.crypto.tink.hybrid.internal.c0
    public c0.a a() throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("XDH", this.f85722a);
        keyPairGenerator.initialize(255);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        int length = encoded.length;
        byte[] bArr = f85720d;
        if (length != bArr.length + 32) {
            throw new GeneralSecurityException("Invalid encoded private key length");
        }
        if (!w0.e(bArr, encoded)) {
            throw new GeneralSecurityException("Invalid encoded private key prefix");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, bArr.length, encoded.length);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        int length2 = encoded2.length;
        byte[] bArr2 = f85721e;
        if (length2 != bArr2.length + 32) {
            throw new GeneralSecurityException("Invalid encoded public key length");
        }
        if (w0.e(bArr2, encoded2)) {
            return new c0.a(bArrCopyOfRange, Arrays.copyOfRange(encoded2, bArr2.length, encoded2.length));
        }
        throw new GeneralSecurityException("Invalid encoded public key prefix");
    }

    @Override // com.google.crypto.tink.hybrid.internal.c0
    public byte[] b(byte[] privateValue, byte[] peersPublicValue) throws GeneralSecurityException {
        KeyFactory keyFactory = KeyFactory.getInstance("XDH", this.f85722a);
        if (privateValue.length != 32) {
            throw new InvalidKeyException("Invalid X25519 private key");
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(com.google.crypto.tink.subtle.h.d(f85720d, privateValue)));
        if (peersPublicValue.length != 32) {
            throw new InvalidKeyException("Invalid X25519 public key");
        }
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(com.google.crypto.tink.subtle.h.d(f85721e, peersPublicValue)));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("XDH", this.f85722a);
        keyAgreement.init(privateKeyGeneratePrivate);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }
}