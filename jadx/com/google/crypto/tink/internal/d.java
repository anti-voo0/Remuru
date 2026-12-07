package com.google.crypto.tink.internal;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: Curve25519.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[][] f85899a = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    private d() {
    }

    static void a(long[] a10, long[] b10, int icopy) {
        int i10 = -icopy;
        for (int i11 = 0; i11 < 10; i11++) {
            long j10 = a10[i11];
            a10[i11] = ((int) j10) ^ ((((int) j10) ^ ((int) b10[i11])) & i10);
        }
    }

    public static void b(long[] resultx, byte[] n10, byte[] qBytes) throws InvalidKeyException {
        long[] jArrC = i.c(f(qBytes));
        long[] jArr = new long[19];
        long[] jArr2 = new long[19];
        jArr2[0] = 1;
        long[] jArr3 = new long[19];
        jArr3[0] = 1;
        long[] jArr4 = new long[19];
        long[] jArr5 = new long[19];
        long[] jArr6 = new long[19];
        jArr6[0] = 1;
        long[] jArr7 = new long[19];
        long[] jArr8 = new long[19];
        jArr8[0] = 1;
        System.arraycopy(jArrC, 0, jArr, 0, 10);
        int i10 = 0;
        while (i10 < 32) {
            int i11 = n10[31 - i10] & 255;
            long[] jArr9 = jArr5;
            long[] jArr10 = jArr6;
            long[] jArr11 = jArr;
            long[] jArr12 = jArr2;
            long[] jArr13 = jArr7;
            long[] jArr14 = jArr8;
            int i12 = 0;
            while (i12 < 8) {
                int i13 = (i11 >> (7 - i12)) & 1;
                e(jArr3, jArr11, i13);
                e(jArr4, jArr12, i13);
                d(jArr13, jArr14, jArr9, jArr10, jArr3, jArr4, jArr11, jArr12, jArrC);
                e(jArr13, jArr9, i13);
                e(jArr14, jArr10, i13);
                i12++;
                long[] jArr15 = jArr3;
                jArr3 = jArr13;
                jArr13 = jArr15;
                long[] jArr16 = jArr4;
                jArr4 = jArr14;
                jArr14 = jArr16;
                long[] jArr17 = jArr11;
                jArr11 = jArr9;
                jArr9 = jArr17;
                long[] jArr18 = jArr12;
                jArr12 = jArr10;
                jArr10 = jArr18;
            }
            i10++;
            jArr7 = jArr13;
            jArr8 = jArr14;
            jArr = jArr11;
            jArr2 = jArr12;
            jArr5 = jArr9;
            jArr6 = jArr10;
        }
        long[] jArr19 = new long[10];
        i.e(jArr19, jArr4);
        i.f(resultx, jArr3, jArr19);
        if (c(jArrC, resultx, jArr, jArr2)) {
            return;
        }
        throw new IllegalStateException("Arithmetic error in curve multiplication with the public key: " + com.google.crypto.tink.subtle.x.b(qBytes));
    }

    private static boolean c(long[] x12, long[] x22, long[] x32, long[] z32) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[11];
        long[] jArr4 = new long[11];
        long[] jArr5 = new long[11];
        i.f(jArr, x12, x22);
        i.q(jArr2, x12, x22);
        long[] jArr6 = new long[10];
        jArr6[0] = 486662;
        i.q(jArr4, jArr2, jArr6);
        i.f(jArr4, jArr4, z32);
        i.q(jArr4, jArr4, x32);
        i.f(jArr4, jArr4, jArr);
        i.f(jArr4, jArr4, x32);
        i.k(jArr3, jArr4, 4L);
        i.i(jArr3);
        i.f(jArr4, jArr, z32);
        i.o(jArr4, jArr4, z32);
        i.f(jArr5, jArr2, x32);
        i.q(jArr4, jArr4, jArr5);
        i.l(jArr4, jArr4);
        return MessageDigest.isEqual(i.a(jArr3), i.a(jArr4));
    }

    private static void d(long[] x22, long[] z22, long[] x32, long[] z32, long[] x10, long[] z10, long[] xprime, long[] zprime, long[] qmqp) {
        long[] jArrCopyOf = Arrays.copyOf(x10, 10);
        long[] jArr = new long[19];
        long[] jArr2 = new long[19];
        long[] jArr3 = new long[19];
        long[] jArr4 = new long[19];
        long[] jArr5 = new long[19];
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        i.q(x10, x10, z10);
        i.o(z10, jArrCopyOf, z10);
        long[] jArrCopyOf2 = Arrays.copyOf(xprime, 10);
        i.q(xprime, xprime, zprime);
        i.o(zprime, jArrCopyOf2, zprime);
        i.g(jArr4, xprime, z10);
        i.g(jArr5, x10, zprime);
        i.j(jArr4);
        i.i(jArr4);
        i.j(jArr5);
        i.i(jArr5);
        System.arraycopy(jArr4, 0, jArrCopyOf2, 0, 10);
        i.q(jArr4, jArr4, jArr5);
        i.o(jArr5, jArrCopyOf2, jArr5);
        i.l(jArr7, jArr4);
        i.l(jArr6, jArr5);
        i.g(jArr5, jArr6, qmqp);
        i.j(jArr5);
        i.i(jArr5);
        System.arraycopy(jArr7, 0, x32, 0, 10);
        System.arraycopy(jArr5, 0, z32, 0, 10);
        i.l(jArr2, x10);
        i.l(jArr3, z10);
        i.g(x22, jArr2, jArr3);
        i.j(x22);
        i.i(x22);
        i.o(jArr3, jArr2, jArr3);
        Arrays.fill(jArr, 10, 18, 0L);
        i.k(jArr, jArr3, 121665L);
        i.i(jArr);
        i.q(jArr, jArr, jArr2);
        i.g(z22, jArr3, jArr);
        i.j(z22);
        i.i(z22);
    }

    static void e(long[] a10, long[] b10, int iswap) {
        int i10 = -iswap;
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = (((int) a10[i11]) ^ ((int) b10[i11])) & i10;
            a10[i11] = ((int) r1) ^ i12;
            b10[i11] = ((int) b10[i11]) ^ i12;
        }
    }

    private static byte[] f(byte[] pubKey) throws InvalidKeyException {
        if (pubKey.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf = Arrays.copyOf(pubKey, pubKey.length);
        bArrCopyOf[31] = (byte) (bArrCopyOf[31] & 127);
        int i10 = 0;
        while (true) {
            byte[][] bArr = f85899a;
            if (i10 >= bArr.length) {
                return bArrCopyOf;
            }
            if (MessageDigest.isEqual(bArr[i10], bArrCopyOf)) {
                throw new InvalidKeyException("Banned public key: " + com.google.crypto.tink.subtle.x.b(bArr[i10]));
            }
            i10++;
        }
    }
}