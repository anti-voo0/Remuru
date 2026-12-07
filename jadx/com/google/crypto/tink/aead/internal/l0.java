package com.google.crypto.tink.aead.internal;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: Poly1305.java */
/* JADX INFO: loaded from: classes5.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f85345a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f85346b = 32;

    private l0() {
    }

    public static byte[] a(final byte[] key, byte[] data) {
        if (key.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jD = d(key, 0) & 67108863;
        long jD2 = (d(key, 3) >> 2) & 67108611;
        long jD3 = (d(key, 6) >> 4) & 67092735;
        int i10 = 9;
        long jD4 = (d(key, 9) >> 6) & 66076671;
        long jD5 = (d(key, 12) >> 8) & 1048575;
        long j10 = jD2 * 5;
        long j11 = jD3 * 5;
        long j12 = jD4 * 5;
        long j13 = jD5 * 5;
        byte[] bArr = new byte[17];
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i11 = 0;
        while (i11 < data.length) {
            b(bArr, data, i11);
            long jD6 = j18 + (d(bArr, 0) & 67108863);
            long jD7 = j14 + ((d(bArr, 3) >> 2) & 67108863);
            long jD8 = j15 + ((d(bArr, 6) >> 4) & 67108863);
            long jD9 = j16 + ((d(bArr, i10) >> 6) & 67108863);
            long j19 = jD;
            long jD10 = j17 + (((d(bArr, 12) >> 8) & 67108863) | ((long) (bArr[16] << 24)));
            long j20 = (jD10 * j10) + (jD9 * j11) + (jD8 * j12) + (jD7 * j13) + (jD6 * j19);
            long j21 = (jD10 * j11) + (jD9 * j12) + (jD8 * j13) + (jD7 * j19) + (jD6 * jD2);
            long j22 = (jD10 * j12) + (jD9 * j13) + (jD8 * j19) + (jD7 * jD2) + (jD6 * jD3);
            long j23 = (jD10 * j13) + (jD9 * j19) + (jD8 * jD2) + (jD7 * jD3) + (jD6 * jD4);
            long j24 = jD9 * jD2;
            long j25 = jD10 * j19;
            long j26 = j21 + (j20 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j23 + (j27 >> 26);
            long j29 = j25 + j24 + (jD8 * jD3) + (jD7 * jD4) + (jD6 * jD5) + (j28 >> 26);
            long j30 = j29 >> 26;
            j17 = j29 & 67108863;
            long j31 = (j30 * 5) + (j20 & 67108863);
            i11 += 16;
            j15 = j27 & 67108863;
            j16 = j28 & 67108863;
            j18 = j31 & 67108863;
            j14 = (j26 & 67108863) + (j31 >> 26);
            jD = j19;
            i10 = 9;
        }
        long j32 = j15 + (j14 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j16 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j17 + (j34 >> 26);
        long j37 = j36 & 67108863;
        long j38 = ((j36 >> 26) * 5) + j18;
        long j39 = j38 >> 26;
        long j40 = j38 & 67108863;
        long j41 = (j14 & 67108863) + j39;
        long j42 = j40 + 5;
        long j43 = j41 + (j42 >> 26);
        long j44 = j33 + (j43 >> 26);
        long j45 = j35 + (j44 >> 26);
        long j46 = (j37 + (j45 >> 26)) - 67108864;
        long j47 = j46 >> 63;
        long j48 = ~j47;
        long j49 = (j41 & j47) | (j43 & 67108863 & j48);
        long j50 = (j33 & j47) | (j44 & 67108863 & j48);
        long j51 = (j35 & j47) | (j45 & 67108863 & j48);
        long j52 = ((j40 & j47) | (j42 & 67108863 & j48) | (j49 << 26)) & 4294967295L;
        long j53 = ((j49 >> 6) | (j50 << 20)) & 4294967295L;
        long j54 = ((j50 >> 12) | (j51 << 14)) & 4294967295L;
        long j55 = ((((j37 & j47) | (j46 & j48)) << 8) | (j51 >> 18)) & 4294967295L;
        long jD11 = j52 + d(key, 16);
        long jD12 = j53 + d(key, 20) + (jD11 >> 32);
        long jD13 = j54 + d(key, 24) + (jD12 >> 32);
        long jD14 = (j55 + d(key, 28) + (jD13 >> 32)) & 4294967295L;
        byte[] bArr2 = new byte[16];
        e(bArr2, jD11 & 4294967295L, 0);
        e(bArr2, jD12 & 4294967295L, 4);
        e(bArr2, jD13 & 4294967295L, 8);
        e(bArr2, jD14, 12);
        return bArr2;
    }

    private static void b(byte[] output, byte[] in, int idx) {
        int iMin = Math.min(16, in.length - idx);
        System.arraycopy(in, idx, output, 0, iMin);
        output[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(output, iMin + 1, output.length, (byte) 0);
        }
    }

    private static long c(byte[] in, int idx, int shift) {
        return (d(in, idx) >> shift) & 67108863;
    }

    private static long d(byte[] in, int idx) {
        return ((long) (((in[idx + 3] & 255) << 24) | (in[idx] & 255) | ((in[idx + 1] & 255) << 8) | ((in[idx + 2] & 255) << 16))) & 4294967295L;
    }

    private static void e(byte[] output, long num, int idx) {
        int i10 = 0;
        while (i10 < 4) {
            output[idx + i10] = (byte) (255 & num);
            i10++;
            num >>= 8;
        }
    }

    public static void f(final byte[] key, byte[] data, byte[] mac) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(a(key, data), mac)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}