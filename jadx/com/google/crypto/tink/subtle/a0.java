package com.google.crypto.tink.subtle;

import com.google.crypto.tink.d1;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Kwp.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class a0 implements d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f87754b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f87755c = 4096;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f87756d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final byte[] f87757e = {-90, 89, 89, -90};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f87758f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f87759a;

    public a0(final byte[] key) throws GeneralSecurityException {
        if (key.length != 16 && key.length != 32) {
            throw new GeneralSecurityException("Unsupported key length");
        }
        this.f87759a = new SecretKeySpec(key, "AES");
    }

    private byte[] c(final byte[] iv, final byte[] key) throws GeneralSecurityException {
        if (key.length <= 8 || key.length > 2147483631 || iv.length != 8) {
            throw new GeneralSecurityException("computeW called with invalid parameters");
        }
        int iE = e(key.length);
        byte[] bArr = new byte[iE];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(key, 0, bArr, 8, key.length);
        int i10 = 1;
        int i11 = (iE / 8) - 1;
        Cipher cipherA = u.f88025b.a("AES/ECB/NoPadding");
        cipherA.init(1, this.f87759a);
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 8);
        int i12 = 0;
        while (i12 < 6) {
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i13 + 1;
                int i15 = i14 * 8;
                System.arraycopy(bArr, i15, bArr2, 8, 8);
                cipherA.doFinal(bArr2, 0, 16, bArr2);
                int i16 = (i12 * i11) + i13 + i10;
                for (int i17 = 0; i17 < 4; i17++) {
                    int i18 = 7 - i17;
                    bArr2[i18] = (byte) (((byte) (i16 & 255)) ^ bArr2[i18]);
                    i16 >>>= 8;
                }
                System.arraycopy(bArr2, 8, bArr, i15, 8);
                i13 = i14;
                i10 = 1;
            }
            i12++;
            i10 = 1;
        }
        System.arraycopy(bArr2, 0, bArr, 0, 8);
        return bArr;
    }

    private byte[] d(final byte[] wrapped) throws GeneralSecurityException {
        if (wrapped.length < 24 || wrapped.length % 8 != 0) {
            throw new GeneralSecurityException("Incorrect data size");
        }
        byte[] bArrCopyOf = Arrays.copyOf(wrapped, wrapped.length);
        int length = bArrCopyOf.length / 8;
        int i10 = length - 1;
        Cipher cipherA = u.f88025b.a("AES/ECB/NoPadding");
        cipherA.init(2, this.f87759a);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrCopyOf, 0, bArr, 0, 8);
        for (int i11 = 5; i11 >= 0; i11--) {
            for (int i12 = length - 2; i12 >= 0; i12--) {
                int i13 = (i12 + 1) * 8;
                System.arraycopy(bArrCopyOf, i13, bArr, 8, 8);
                int i14 = (i11 * i10) + i12 + 1;
                for (int i15 = 0; i15 < 4; i15++) {
                    int i16 = 7 - i15;
                    bArr[i16] = (byte) (bArr[i16] ^ ((byte) (i14 & 255)));
                    i14 >>>= 8;
                }
                cipherA.doFinal(bArr, 0, 16, bArr);
                System.arraycopy(bArr, 8, bArrCopyOf, i13, 8);
            }
        }
        System.arraycopy(bArr, 0, bArrCopyOf, 0, 8);
        return bArrCopyOf;
    }

    private int e(int inputSize) {
        return (7 - ((inputSize + 7) % 8)) + inputSize + 8;
    }

    @Override // com.google.crypto.tink.d1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        int i10;
        if (data.length < e(16)) {
            throw new GeneralSecurityException("Wrapped key size is too small");
        }
        if (data.length > e(4096)) {
            throw new GeneralSecurityException("Wrapped key size is too large");
        }
        if (data.length % 8 != 0) {
            throw new GeneralSecurityException("Wrapped key size must be a multiple of 8 bytes");
        }
        byte[] bArrD = d(data);
        boolean z10 = true;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= 4) {
                break;
            }
            if (f87757e[i11] != bArrD[i11]) {
                z10 = false;
            }
            i11++;
        }
        int i12 = 0;
        for (i10 = 4; i10 < 8; i10++) {
            i12 = (i12 << 8) + (bArrD[i10] & 255);
        }
        if (e(i12) == bArrD.length) {
            for (int i13 = i12 + 8; i13 < bArrD.length; i13++) {
                if (bArrD[i13] != 0) {
                    z10 = false;
                }
            }
            z11 = z10;
        }
        if (z11) {
            return Arrays.copyOfRange(bArrD, 8, i12 + 8);
        }
        throw new BadPaddingException("Invalid padding");
    }

    @Override // com.google.crypto.tink.d1
    public byte[] b(final byte[] data) throws GeneralSecurityException {
        if (data.length < 16) {
            throw new GeneralSecurityException("Key size of key to wrap too small");
        }
        if (data.length > 4096) {
            throw new GeneralSecurityException("Key size of key to wrap too large");
        }
        byte[] bArr = new byte[8];
        byte[] bArr2 = f87757e;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i10 + 4] = (byte) ((data.length >> ((3 - i10) * 8)) & 255);
        }
        return c(bArr, data);
    }
}