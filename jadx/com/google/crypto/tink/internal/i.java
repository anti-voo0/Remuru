package com.google.crypto.tink.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: Field25519.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f85952a = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f85953b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f85954c = 33554432;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f85955d = 67108864;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f85956e = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f85957f = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f85958g = {67108863, 33554431};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f85959h = {26, 25};

    private i() {
    }

    public static byte[] a(long[] inputLimbs) {
        int i10;
        long[] jArrCopyOf = Arrays.copyOf(inputLimbs, 10);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= 2) {
                break;
            }
            int i13 = 0;
            while (i13 < 9) {
                long j10 = jArrCopyOf[i13];
                int i14 = f85959h[i13 & 1];
                int i15 = -((int) (((j10 >> 31) & j10) >> i14));
                jArrCopyOf[i13] = j10 + ((long) (i15 << i14));
                i13++;
                jArrCopyOf[i13] = jArrCopyOf[i13] - ((long) i15);
            }
            long j11 = jArrCopyOf[9];
            int i16 = -((int) (((j11 >> 31) & j11) >> 25));
            jArrCopyOf[9] = j11 + ((long) (i16 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i16) * 19);
            i12++;
        }
        long j12 = jArrCopyOf[0];
        int i17 = -((int) (((j12 >> 31) & j12) >> 26));
        jArrCopyOf[0] = j12 + ((long) (i17 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i17);
        int i18 = 0;
        while (i18 < 2) {
            int i19 = i11;
            while (i19 < 9) {
                long j13 = jArrCopyOf[i19];
                int i20 = i19 & 1;
                int i21 = i11;
                int i22 = (int) (j13 >> f85959h[i20]);
                jArrCopyOf[i19] = j13 & ((long) f85958g[i20]);
                i19++;
                jArrCopyOf[i19] = jArrCopyOf[i19] + ((long) i22);
                i11 = i21;
                i18 = i18;
            }
            i18++;
        }
        int i23 = i11;
        long j14 = jArrCopyOf[9];
        jArrCopyOf[9] = j14 & 33554431;
        long j15 = (((long) ((int) (j14 >> 25))) * 19) + jArrCopyOf[i23];
        jArrCopyOf[i23] = j15;
        int iD = d((int) j15, 67108845);
        for (int i24 = 1; i24 < 10; i24++) {
            iD &= b((int) jArrCopyOf[i24], f85958g[i24 & 1]);
        }
        jArrCopyOf[i23] = jArrCopyOf[i23] - ((long) (67108845 & iD));
        long j16 = 33554431 & iD;
        jArrCopyOf[1] = jArrCopyOf[1] - j16;
        for (i10 = 2; i10 < 10; i10 += 2) {
            jArrCopyOf[i10] = jArrCopyOf[i10] - ((long) (67108863 & iD));
            int i25 = i10 + 1;
            jArrCopyOf[i25] = jArrCopyOf[i25] - j16;
        }
        for (int i26 = i23; i26 < 10; i26++) {
            jArrCopyOf[i26] = jArrCopyOf[i26] << f85957f[i26];
        }
        byte[] bArr = new byte[32];
        for (int i27 = i23; i27 < 10; i27++) {
            int i28 = f85956e[i27];
            long j17 = bArr[i28];
            long j18 = jArrCopyOf[i27];
            bArr[i28] = (byte) (j17 | (j18 & 255));
            bArr[i28 + 1] = (byte) (((long) bArr[r5]) | ((j18 >> 8) & 255));
            bArr[i28 + 2] = (byte) (((long) bArr[r5]) | ((j18 >> 16) & 255));
            bArr[i28 + 3] = (byte) (((long) bArr[r4]) | ((j18 >> 24) & 255));
        }
        return bArr;
    }

    private static int b(int a10, int b10) {
        int i10 = ~(a10 ^ b10);
        int i11 = i10 & (i10 << 16);
        int i12 = i11 & (i11 << 8);
        int i13 = i12 & (i12 << 4);
        int i14 = i13 & (i13 << 2);
        return (i14 & (i14 << 1)) >> 31;
    }

    static long[] c(byte[] input) {
        long[] jArr = new long[10];
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = f85956e[i10];
            jArr[i10] = ((((((long) (input[i11] & 255)) | (((long) (input[i11 + 1] & 255)) << 8)) | (((long) (input[i11 + 2] & 255)) << 16)) | (((long) (input[i11 + 3] & 255)) << 24)) >> f85957f[i10]) & ((long) f85958g[i10 & 1]);
        }
        return jArr;
    }

    private static int d(int a10, int b10) {
        return ~((a10 - b10) >> 31);
    }

    static void e(long[] out, long[] z10) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        l(jArr, z10);
        l(jArr10, jArr);
        l(jArr9, jArr10);
        f(jArr2, jArr9, z10);
        f(jArr3, jArr2, jArr);
        l(jArr9, jArr3);
        f(jArr4, jArr9, jArr2);
        l(jArr9, jArr4);
        l(jArr10, jArr9);
        l(jArr9, jArr10);
        l(jArr10, jArr9);
        l(jArr9, jArr10);
        f(jArr5, jArr9, jArr4);
        l(jArr9, jArr5);
        l(jArr10, jArr9);
        for (int i10 = 2; i10 < 10; i10 += 2) {
            l(jArr9, jArr10);
            l(jArr10, jArr9);
        }
        f(jArr6, jArr10, jArr5);
        l(jArr9, jArr6);
        l(jArr10, jArr9);
        for (int i11 = 2; i11 < 20; i11 += 2) {
            l(jArr9, jArr10);
            l(jArr10, jArr9);
        }
        f(jArr9, jArr10, jArr6);
        l(jArr10, jArr9);
        l(jArr9, jArr10);
        for (int i12 = 2; i12 < 10; i12 += 2) {
            l(jArr10, jArr9);
            l(jArr9, jArr10);
        }
        f(jArr7, jArr9, jArr5);
        l(jArr9, jArr7);
        l(jArr10, jArr9);
        for (int i13 = 2; i13 < 50; i13 += 2) {
            l(jArr9, jArr10);
            l(jArr10, jArr9);
        }
        f(jArr8, jArr10, jArr7);
        l(jArr10, jArr8);
        l(jArr9, jArr10);
        for (int i14 = 2; i14 < 100; i14 += 2) {
            l(jArr10, jArr9);
            l(jArr9, jArr10);
        }
        f(jArr10, jArr9, jArr8);
        l(jArr9, jArr10);
        l(jArr10, jArr9);
        for (int i15 = 2; i15 < 50; i15 += 2) {
            l(jArr9, jArr10);
            l(jArr10, jArr9);
        }
        f(jArr9, jArr10, jArr7);
        l(jArr10, jArr9);
        l(jArr9, jArr10);
        l(jArr10, jArr9);
        l(jArr9, jArr10);
        l(jArr10, jArr9);
        f(out, jArr10, jArr3);
    }

    static void f(long[] output, long[] in, long[] in2) {
        long[] jArr = new long[19];
        g(jArr, in, in2);
        h(jArr, output);
    }

    static void g(long[] out, long[] in2, long[] in) {
        out[0] = in2[0] * in[0];
        long j10 = in2[0];
        long j11 = in[1] * j10;
        long j12 = in2[1];
        long j13 = in[0];
        out[1] = (j12 * j13) + j11;
        long j14 = in2[1];
        long j15 = in[1];
        out[2] = (in2[2] * j13) + (in[2] * j10) + (j14 * 2 * j15);
        long j16 = in[2];
        long j17 = in2[2];
        out[3] = (in2[3] * j13) + (in[3] * j10) + (j17 * j15) + (j14 * j16);
        long j18 = in[3];
        long j19 = in2[3];
        out[4] = (in2[4] * j13) + (in[4] * j10) + (((j19 * j15) + (j14 * j18)) * 2) + (j17 * j16);
        long j20 = in[4];
        long j21 = (j14 * j20) + (j19 * j16) + (j17 * j18);
        long j22 = in2[4];
        out[5] = (in2[5] * j13) + (in[5] * j10) + (j22 * j15) + j21;
        long j23 = in[5];
        long j24 = in2[5];
        out[6] = (in2[6] * j13) + (in[6] * j10) + (j22 * j16) + (j17 * j20) + (((j24 * j15) + (j14 * j23) + (j19 * j18)) * 2);
        long j25 = (j24 * j16) + (j17 * j23) + (j22 * j18) + (j19 * j20);
        long j26 = in[6];
        long j27 = (j14 * j26) + j25;
        long j28 = in2[6];
        out[7] = (in2[7] * j13) + (in[7] * j10) + (j28 * j15) + j27;
        long j29 = in[7];
        long j30 = (j14 * j29) + (j24 * j18) + (j19 * j23);
        long j31 = in2[7];
        long j32 = (((j31 * j15) + j30) * 2) + (j22 * j20);
        out[8] = (in2[8] * j13) + (in[8] * j10) + (j28 * j16) + (j17 * j26) + j32;
        long j33 = (j31 * j16) + (j17 * j29) + (j28 * j18) + (j19 * j26) + (j24 * j20) + (j22 * j23);
        long j34 = in[8];
        long j35 = (j14 * j34) + j33;
        long j36 = in2[8];
        out[9] = (in2[9] * j13) + (j10 * in[9]) + (j36 * j15) + j35;
        long j37 = (j31 * j18) + (j19 * j29) + (j24 * j23);
        long j38 = in[9];
        long j39 = in2[9];
        long j40 = j22 * j26;
        out[10] = (j36 * j16) + (j17 * j34) + (j28 * j20) + j40 + (((j15 * j39) + (j14 * j38) + j37) * 2);
        long j41 = j17 * j38;
        long j42 = j16 * j39;
        out[11] = j42 + j41 + (j36 * j18) + (j19 * j34) + (j31 * j20) + (j22 * j29) + (j28 * j23) + (j24 * j26);
        long j43 = j19 * j38;
        long j44 = j18 * j39;
        long j45 = j36 * j20;
        out[12] = j45 + (j22 * j34) + ((j44 + j43 + (j31 * j23) + (j24 * j29)) * 2) + (j28 * j26);
        long j46 = j22 * j38;
        long j47 = j20 * j39;
        out[13] = j47 + j46 + (j36 * j23) + (j24 * j34) + (j31 * j26) + (j28 * j29);
        long j48 = j23 * j39;
        long j49 = j36 * j26;
        out[14] = j49 + (j28 * j34) + ((j48 + (j24 * j38) + (j31 * j29)) * 2);
        long j50 = j28 * j38;
        long j51 = j26 * j39;
        out[15] = j51 + j50 + (j36 * j29) + (j31 * j34);
        out[16] = (((j29 * j39) + (j31 * j38)) * 2) + (j36 * j34);
        out[17] = (j34 * j39) + (j36 * j38);
        out[18] = j39 * 2 * j38;
    }

    static void h(long[] input, long[] output) {
        if (input.length != 19) {
            long[] jArr = new long[19];
            System.arraycopy(input, 0, jArr, 0, input.length);
            input = jArr;
        }
        j(input);
        i(input);
        System.arraycopy(input, 0, output, 0, 10);
    }

    static void i(long[] output) {
        output[10] = 0;
        int i10 = 0;
        while (i10 < 10) {
            long j10 = output[i10];
            long j11 = j10 / f85955d;
            output[i10] = j10 - (j11 << 26);
            int i11 = i10 + 1;
            long j12 = output[i11] + j11;
            output[i11] = j12;
            long j13 = j12 / f85954c;
            output[i11] = j12 - (j13 << 25);
            i10 += 2;
            output[i10] = output[i10] + j13;
        }
        long j14 = output[0];
        long j15 = output[10];
        long j16 = j14 + (j15 << 4);
        output[0] = j16;
        long j17 = j16 + (j15 << 1);
        output[0] = j17;
        long j18 = j17 + j15;
        output[0] = j18;
        output[10] = 0;
        long j19 = j18 / f85955d;
        output[0] = j18 - (j19 << 26);
        output[1] = output[1] + j19;
    }

    static void j(long[] output) {
        long j10 = output[8];
        long j11 = output[18];
        long j12 = j10 + (j11 << 4);
        output[8] = j12;
        long j13 = j12 + (j11 << 1);
        output[8] = j13;
        output[8] = j13 + j11;
        long j14 = output[7];
        long j15 = output[17];
        long j16 = j14 + (j15 << 4);
        output[7] = j16;
        long j17 = j16 + (j15 << 1);
        output[7] = j17;
        output[7] = j17 + j15;
        long j18 = output[6];
        long j19 = output[16];
        long j20 = j18 + (j19 << 4);
        output[6] = j20;
        long j21 = j20 + (j19 << 1);
        output[6] = j21;
        output[6] = j21 + j19;
        long j22 = output[5];
        long j23 = output[15];
        long j24 = j22 + (j23 << 4);
        output[5] = j24;
        long j25 = j24 + (j23 << 1);
        output[5] = j25;
        output[5] = j25 + j23;
        long j26 = output[4];
        long j27 = output[14];
        long j28 = j26 + (j27 << 4);
        output[4] = j28;
        long j29 = j28 + (j27 << 1);
        output[4] = j29;
        output[4] = j29 + j27;
        long j30 = output[3];
        long j31 = output[13];
        long j32 = j30 + (j31 << 4);
        output[3] = j32;
        long j33 = j32 + (j31 << 1);
        output[3] = j33;
        output[3] = j33 + j31;
        long j34 = output[2];
        long j35 = output[12];
        long j36 = j34 + (j35 << 4);
        output[2] = j36;
        long j37 = j36 + (j35 << 1);
        output[2] = j37;
        output[2] = j37 + j35;
        long j38 = output[1];
        long j39 = output[11];
        long j40 = j38 + (j39 << 4);
        output[1] = j40;
        long j41 = j40 + (j39 << 1);
        output[1] = j41;
        output[1] = j41 + j39;
        long j42 = output[0];
        long j43 = output[10];
        long j44 = j42 + (j43 << 4);
        output[0] = j44;
        long j45 = j44 + (j43 << 1);
        output[0] = j45;
        output[0] = j45 + j43;
    }

    static void k(long[] output, long[] in, long scalar) {
        for (int i10 = 0; i10 < 10; i10++) {
            output[i10] = in[i10] * scalar;
        }
    }

    static void l(long[] output, long[] in) {
        long[] jArr = new long[19];
        m(jArr, in);
        h(jArr, output);
    }

    private static void m(long[] out, long[] in) {
        long j10 = in[0];
        out[0] = j10 * j10;
        long j11 = in[0];
        out[1] = j11 * 2 * in[1];
        long j12 = in[1];
        out[2] = ((in[2] * j11) + (j12 * j12)) * 2;
        long j13 = in[2];
        out[3] = ((in[3] * j11) + (j12 * j13)) * 2;
        long j14 = in[3];
        out[4] = (j11 * 2 * in[4]) + (j12 * 4 * j14) + (j13 * j13);
        long j15 = in[4];
        long j16 = in[5] * j11;
        out[5] = (j16 + (j12 * j15) + (j13 * j14)) * 2;
        long j17 = in[6] * j11;
        long j18 = in[5];
        out[6] = ((j12 * 2 * j18) + j17 + (j13 * j15) + (j14 * j14)) * 2;
        long j19 = in[6];
        out[7] = ((in[7] * j11) + (j12 * j19) + (j13 * j18) + (j14 * j15)) * 2;
        long j20 = (in[8] * j11) + (j13 * j19);
        long j21 = in[7];
        out[8] = (((((j14 * j18) + (j12 * j21)) * 2) + j20) * 2) + (j15 * j15);
        long j22 = in[8];
        long j23 = j12 * j22;
        out[9] = ((j11 * in[9]) + j23 + (j13 * j21) + (j14 * j19) + (j15 * j18)) * 2;
        long j24 = in[9];
        out[10] = ((((j12 * j24) + (j14 * j21)) * 2) + (j13 * j22) + (j15 * j19) + (j18 * j18)) * 2;
        long j25 = j13 * j24;
        out[11] = (j25 + (j14 * j22) + (j15 * j21) + (j18 * j19)) * 2;
        out[12] = (((((j14 * j24) + (j18 * j21)) * 2) + (j15 * j22)) * 2) + (j19 * j19);
        long j26 = j15 * j24;
        out[13] = (j26 + (j18 * j22) + (j19 * j21)) * 2;
        long j27 = j18 * 2 * j24;
        out[14] = (j27 + (j19 * j22) + (j21 * j21)) * 2;
        out[15] = ((j19 * j24) + (j21 * j22)) * 2;
        out[16] = (j21 * 4 * j24) + (j22 * j22);
        out[17] = j22 * 2 * j24;
        out[18] = 2 * j24 * j24;
    }

    static void n(long[] output, long[] in) {
        o(output, in, output);
    }

    static void o(long[] output, long[] in1, long[] in2) {
        for (int i10 = 0; i10 < 10; i10++) {
            output[i10] = in1[i10] - in2[i10];
        }
    }

    static void p(long[] output, long[] in) {
        q(output, output, in);
    }

    static void q(long[] output, long[] in1, long[] in2) {
        for (int i10 = 0; i10 < 10; i10++) {
            output[i10] = in1[i10] + in2[i10];
        }
    }
}