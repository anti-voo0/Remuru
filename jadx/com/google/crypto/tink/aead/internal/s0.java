package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.k2;
import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: XChaCha20Poly1305Jce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class s0 implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85371d = 24;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85372e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f85373f = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85377b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f85374g = "ChaCha20-Poly1305";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f85375h = "ChaCha20";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.b f85370c = c.b.ALGORITHM_NOT_FIPS;

    private s0(final byte[] key, final byte[] outputPrefix) throws GeneralSecurityException {
        if (!f85370c.a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (!e()) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        if (key.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f85376a = key;
        this.f85377b = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(k2 key) throws GeneralSecurityException {
        return new s0(key.i().e(com.google.crypto.tink.u0.a()), key.d().d());
    }

    static byte[] d(byte[] nonce) {
        byte[] bArr = new byte[12];
        System.arraycopy(nonce, 16, bArr, 4, 8);
        return bArr;
    }

    public static boolean e() {
        return v.e() != null;
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(b0.a(this.f85376a, bArrD), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(d(bArrD));
        Cipher cipherE = v.e();
        cipherE.init(1, secretKeySpec, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        int outputSize = cipherE.getOutputSize(plaintext.length);
        byte[] bArr = this.f85377b;
        if (outputSize > 2147483623 - bArr.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 24 + outputSize);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.f85377b.length, 24);
        if (cipherE.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.f85377b.length + 24) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = ciphertext.length;
        byte[] bArr = this.f85377b;
        if (length < bArr.length + 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr2 = new byte[24];
        System.arraycopy(ciphertext, this.f85377b.length, bArr2, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(b0.a(this.f85376a, bArr2), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(d(bArr2));
        Cipher cipherE = v.e();
        cipherE.init(2, secretKeySpec, ivParameterSpec);
        if (associatedData != null && associatedData.length != 0) {
            cipherE.updateAAD(associatedData);
        }
        byte[] bArr3 = this.f85377b;
        return cipherE.doFinal(ciphertext, bArr3.length + 24, (ciphertext.length - bArr3.length) - 24);
    }
}