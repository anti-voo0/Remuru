package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: InsecureNonceChaCha20Poly1305Jce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85325c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85326d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85327e = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f85330a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f85328f = "ChaCha20-Poly1305";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f85329g = "ChaCha20";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.b f85324b = c.b.ALGORITHM_NOT_FIPS;

    private h0(final byte[] key) throws GeneralSecurityException {
        if (!f85324b.a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (!f()) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        if (key.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f85330a = new SecretKeySpec(key, "ChaCha20");
    }

    @com.google.crypto.tink.a
    public static h0 a(final byte[] key) throws GeneralSecurityException {
        return new h0(key);
    }

    public static boolean f() {
        return v.e() != null;
    }

    public byte[] b(final byte[] nonce, final byte[] ciphertextWithPrefix, int ciphertextOffset, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertextWithPrefix == null) {
            throw new NullPointerException("ciphertext is null");
        }
        if (nonce.length != 12) {
            throw new GeneralSecurityException("nonce length must be 12 bytes.");
        }
        if (ciphertextWithPrefix.length < ciphertextOffset + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(nonce);
        Cipher cipherE = v.e();
        cipherE.init(2, this.f85330a, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        return cipherE.doFinal(ciphertextWithPrefix, ciphertextOffset, ciphertextWithPrefix.length - ciphertextOffset);
    }

    public byte[] c(final byte[] nonce, final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        return b(nonce, ciphertext, 0, associatedData);
    }

    public byte[] d(final byte[] nonce, final byte[] plaintext, int ciphertextOffset, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw new NullPointerException("plaintext is null");
        }
        if (nonce.length != 12) {
            throw new GeneralSecurityException("nonce length must be 12 bytes.");
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(nonce);
        Cipher cipherE = v.e();
        cipherE.init(1, this.f85330a, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        int outputSize = cipherE.getOutputSize(plaintext.length);
        if (outputSize > Integer.MAX_VALUE - ciphertextOffset) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr = new byte[ciphertextOffset + outputSize];
        if (cipherE.doFinal(plaintext, 0, plaintext.length, bArr, ciphertextOffset) == outputSize) {
            return bArr;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    public byte[] e(final byte[] nonce, final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        return d(nonce, plaintext, 0, associatedData);
    }
}