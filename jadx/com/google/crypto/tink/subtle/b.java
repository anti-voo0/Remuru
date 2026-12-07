package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesCtrJceCipher.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f87764h = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f87765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87767c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f87762f = "AES";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f87763g = "AES/CTR/NoPadding";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87760d = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f87761e = new a();

    /* JADX INFO: compiled from: AesCtrJceCipher.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return u.f88025b.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public b(final byte[] key, int ivSize) throws GeneralSecurityException {
        if (!f87760d.a()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        v0.a(key.length);
        this.f87765a = new SecretKeySpec(key, "AES");
        int blockSize = f87761e.get().getBlockSize();
        this.f87767c = blockSize;
        if (ivSize < 12 || ivSize > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f87766b = ivSize;
    }

    private void c(final byte[] input, int inputOffset, int inputLen, byte[] output, int outputOffset, final byte[] iv, boolean encrypt) throws GeneralSecurityException {
        Cipher cipher = f87761e.get();
        byte[] bArr = new byte[this.f87767c];
        System.arraycopy(iv, 0, bArr, 0, this.f87766b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        if (encrypt) {
            cipher.init(1, this.f87765a, ivParameterSpec);
        } else {
            cipher.init(2, this.f87765a, ivParameterSpec);
        }
        if (cipher.doFinal(input, inputOffset, inputLen, output, outputOffset) != inputLen) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] a(final byte[] plaintext) throws GeneralSecurityException {
        int length = plaintext.length;
        int i10 = this.f87766b;
        if (length > Integer.MAX_VALUE - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f87766b));
        }
        byte[] bArr = new byte[plaintext.length + i10];
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(i10);
        System.arraycopy(bArrD, 0, bArr, 0, this.f87766b);
        c(plaintext, 0, plaintext.length, bArr, this.f87766b, bArrD, true);
        return bArr;
    }

    @Override // com.google.crypto.tink.subtle.z
    public byte[] b(final byte[] ciphertext) throws GeneralSecurityException {
        int length = ciphertext.length;
        int i10 = this.f87766b;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(ciphertext, 0, bArr, 0, i10);
        int length2 = ciphertext.length;
        int i11 = this.f87766b;
        byte[] bArr2 = new byte[length2 - i11];
        c(ciphertext, i11, ciphertext.length - i11, bArr2, 0, bArr, false);
        return bArr2;
    }
}