package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: AesGcmJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class e implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c.b f87803c = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f87804d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f87805e = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f87806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87807b;

    private e(final byte[] key, x5.a outputPrefix) throws GeneralSecurityException {
        if (!f87803c.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f87806a = com.google.crypto.tink.aead.internal.k.c(key);
        this.f87807b = outputPrefix.d();
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(com.google.crypto.tink.aead.a0 key) throws GeneralSecurityException {
        if (key.i().c() != 12) {
            throw new GeneralSecurityException("Expected IV Size 12, got " + key.i().c());
        }
        if (key.i().e() == 16) {
            return new e(key.g().e(com.google.crypto.tink.u0.a()), key.d());
        }
        throw new GeneralSecurityException("Expected tag Size 16, got " + key.i().e());
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        if (plaintext == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(12);
        AlgorithmParameterSpec algorithmParameterSpecA = com.google.crypto.tink.aead.internal.k.a(bArrD);
        Cipher cipherD = com.google.crypto.tink.aead.internal.k.d();
        cipherD.init(1, this.f87806a, algorithmParameterSpecA);
        if (associatedData != null && associatedData.length != 0) {
            cipherD.updateAAD(associatedData);
        }
        int outputSize = cipherD.getOutputSize(plaintext.length);
        byte[] bArr = this.f87807b;
        if (outputSize > 2147483635 - bArr.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 12 + outputSize);
        System.arraycopy(bArrD, 0, bArrCopyOf, this.f87807b.length, 12);
        if (cipherD.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.f87807b.length + 12) == outputSize) {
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
        byte[] bArr = this.f87807b;
        if (length < bArr.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecB = com.google.crypto.tink.aead.internal.k.b(ciphertext, this.f87807b.length, 12);
        Cipher cipherD = com.google.crypto.tink.aead.internal.k.d();
        cipherD.init(2, this.f87806a, algorithmParameterSpecB);
        if (associatedData != null && associatedData.length != 0) {
            cipherD.updateAAD(associatedData);
        }
        byte[] bArr2 = this.f87807b;
        return cipherD.doFinal(ciphertext, bArr2.length + 12, (ciphertext.length - bArr2.length) - 12);
    }

    public e(final byte[] key) throws GeneralSecurityException {
        this(key, x5.a.a(new byte[0]));
    }
}