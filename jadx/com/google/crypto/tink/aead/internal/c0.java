package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b f85307b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f85308c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f85309d = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f85310a;

    public c0(final byte[] key) throws GeneralSecurityException {
        if (!f85307b.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f85310a = k.c(key);
    }

    public byte[] a(final byte[] iv, final byte[] ciphertextWithPrefix, int ciphertextOffset, final byte[] associatedData) throws GeneralSecurityException {
        if (iv.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (ciphertextWithPrefix.length < ciphertextOffset + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = k.a(iv);
        Cipher cipherD = k.d();
        cipherD.init(2, this.f85310a, algorithmParameterSpecA);
        if (associatedData != null && associatedData.length != 0) {
            cipherD.updateAAD(associatedData);
        }
        return cipherD.doFinal(ciphertextWithPrefix, ciphertextOffset, ciphertextWithPrefix.length - ciphertextOffset);
    }

    public byte[] b(final byte[] iv, final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        return a(iv, ciphertext, 0, associatedData);
    }

    public byte[] c(final byte[] iv, final byte[] plaintext, int ciphertextOffset, final byte[] associatedData) throws GeneralSecurityException {
        if (iv.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = k.a(iv);
        Cipher cipherD = k.d();
        cipherD.init(1, this.f85310a, algorithmParameterSpecA);
        if (associatedData != null && associatedData.length != 0) {
            cipherD.updateAAD(associatedData);
        }
        int outputSize = cipherD.getOutputSize(plaintext.length);
        if (outputSize > Integer.MAX_VALUE - ciphertextOffset) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr = new byte[ciphertextOffset + outputSize];
        if (cipherD.doFinal(plaintext, 0, plaintext.length, bArr, ciphertextOffset) == outputSize) {
            return bArr;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    public byte[] d(final byte[] iv, final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        return c(iv, plaintext, 0, associatedData);
    }
}