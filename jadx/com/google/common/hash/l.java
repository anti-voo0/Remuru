package com.google.common.hash;

import androidx.datastore.preferences.protobuf.n2;

/* JADX INFO: compiled from: FarmHashFingerprint64.java */
/* JADX INFO: loaded from: classes4.dex */
@k
final class l extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final q f84112a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f84113b = -4348849565147123417L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f84114c = -5435081209227447693L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f84115d = -7286425919675154353L;

    l() {
    }

    @com.google.common.annotations.e
    static long l(byte[] bytes, int offset, int length) {
        return length <= 32 ? length <= 16 ? m(bytes, offset, length) : o(bytes, offset, length) : length <= 64 ? p(bytes, offset, length) : q(bytes, offset, length);
    }

    private static long m(byte[] bytes, int offset, int length) {
        if (length >= 8) {
            long j10 = (((long) length) * 2) + f84115d;
            long jB = y.b(bytes, offset) + f84115d;
            long jB2 = y.b(bytes, (offset + length) - 8);
            return n((Long.rotateRight(jB2, 37) * j10) + jB, (Long.rotateRight(jB, 25) + jB2) * j10, j10);
        }
        if (length >= 4) {
            return n(((long) length) + ((((long) y.a(bytes, offset)) & 4294967295L) << 3), ((long) y.a(bytes, (offset + length) - 4)) & 4294967295L, ((long) (length * 2)) + f84115d);
        }
        if (length <= 0) {
            return f84115d;
        }
        return r((((long) ((bytes[offset] & 255) + ((bytes[(length >> 1) + offset] & 255) << 8))) * f84115d) ^ (((long) (length + ((bytes[(length - 1) + offset] & 255) << 2))) * f84113b)) * f84115d;
    }

    private static long n(long u10, long v10, long mul) {
        long j10 = (u10 ^ v10) * mul;
        long j11 = ((j10 ^ (j10 >>> 47)) ^ v10) * mul;
        return (j11 ^ (j11 >>> 47)) * mul;
    }

    private static long o(byte[] bytes, int offset, int length) {
        long j10 = (((long) length) * 2) + f84115d;
        long jB = y.b(bytes, offset) * f84114c;
        long jB2 = y.b(bytes, offset + 8);
        int i10 = offset + length;
        long jB3 = y.b(bytes, i10 - 8) * j10;
        return n(Long.rotateRight(jB3, 30) + Long.rotateRight(jB + jB2, 43) + (y.b(bytes, i10 - 16) * f84115d), jB3 + Long.rotateRight(jB2 + f84115d, 18) + jB, j10);
    }

    private static long p(byte[] bytes, int offset, int length) {
        long j10 = (((long) length) * 2) + f84115d;
        long jB = y.b(bytes, offset) * f84115d;
        long jB2 = y.b(bytes, offset + 8);
        int i10 = offset + length;
        long jB3 = y.b(bytes, i10 - 8) * j10;
        long jRotateRight = Long.rotateRight(jB3, 30) + Long.rotateRight(jB + jB2, 43) + (y.b(bytes, i10 - 16) * f84115d);
        long jN = n(jRotateRight, jB3 + Long.rotateRight(jB2 + f84115d, 18) + jB, j10);
        long jB4 = y.b(bytes, offset + 16) * j10;
        long jB5 = y.b(bytes, offset + 24);
        long jB6 = (jRotateRight + y.b(bytes, i10 - 32)) * j10;
        return n(Long.rotateRight(jB6, 30) + Long.rotateRight(jB4 + jB5, 43) + ((jN + y.b(bytes, i10 - 24)) * j10), Long.rotateRight(jB5 + jB, 18) + jB4 + jB6, j10);
    }

    private static long q(byte[] bytes, int offset, int length) {
        byte[] bArr = bytes;
        long j10 = 81;
        long j11 = f84114c;
        long j12 = (j10 * f84114c) + 113;
        long jR = r((j12 * f84115d) + 113) * f84115d;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jB = (j10 * f84115d) + y.b(bytes, offset);
        char c10 = 1;
        int i10 = length - 1;
        char c11 = '@';
        int iA = n2.a(i10, 64, 64, offset);
        int i11 = i10 & 63;
        int i12 = iA + i11;
        int i13 = i12 - 63;
        long j13 = jR;
        long jB2 = j12;
        long j14 = jB;
        int i14 = offset;
        while (true) {
            long jRotateRight = Long.rotateRight(j14 + jB2 + jArr[0] + y.b(bArr, i14 + 8), 37) * j11;
            long jRotateRight2 = Long.rotateRight(jB2 + jArr[c10] + y.b(bArr, i14 + 48), 42) * j11;
            long j15 = jRotateRight ^ jArr2[c10];
            jB2 = jRotateRight2 + jArr[0] + y.b(bArr, i14 + 40);
            long jRotateRight3 = Long.rotateRight(j13 + jArr2[0], 33) * j11;
            long j16 = j11;
            char c12 = c11;
            int i15 = i11;
            char c13 = c10;
            s(bArr, i14, jArr[c10] * j11, j15 + jArr2[0], jArr);
            int i16 = i14;
            long[] jArr3 = jArr;
            s(bArr, i16 + 32, jRotateRight3 + jArr2[c13], y.b(bArr, i16 + 16) + jB2, jArr2);
            i14 = i16 + 64;
            if (i14 == iA) {
                long j17 = ((j15 & 255) << c13) + j16;
                long j18 = jArr2[0] + ((long) i15);
                jArr2[0] = j18;
                long j19 = jArr3[0] + j18;
                jArr3[0] = j19;
                jArr2[0] = jArr2[0] + j19;
                long jRotateRight4 = Long.rotateRight(jRotateRight3 + jB2 + jArr3[0] + y.b(bArr, i12 - 55), 37) * j17;
                long jRotateRight5 = Long.rotateRight(jB2 + jArr3[c13] + y.b(bArr, i12 - 15), 42) * j17;
                long j20 = jRotateRight4 ^ (jArr2[c13] * 9);
                long jB3 = (jArr3[0] * 9) + y.b(bArr, i12 - 23) + jRotateRight5;
                long jRotateRight6 = Long.rotateRight(j15 + jArr2[0], 33) * j17;
                s(bArr, i13, jArr3[c13] * j17, jArr2[0] + j20, jArr3);
                s(bArr, i12 - 31, jArr2[c13] + jRotateRight6, y.b(bArr, i12 - 47) + jB3, jArr2);
                return n((r(jB3) * f84113b) + n(jArr3[0], jArr2[0], j17) + j20, n(jArr3[c13], jArr2[c13], j17) + jRotateRight6, j17);
            }
            bArr = bytes;
            c11 = c12;
            i11 = i15;
            j14 = jRotateRight3;
            j13 = j15;
            c10 = c13;
            jArr = jArr3;
            j11 = j16;
        }
    }

    private static long r(long val) {
        return val ^ (val >>> 47);
    }

    private static void s(byte[] bytes, int offset, long seedA, long seedB, long[] output) {
        long jB = y.b(bytes, offset);
        long jB2 = y.b(bytes, offset + 8);
        long jB3 = y.b(bytes, offset + 16);
        long jB4 = y.b(bytes, offset + 24);
        long j10 = seedA + jB;
        long j11 = jB2 + j10 + jB3;
        long jRotateRight = Long.rotateRight(j11, 44) + Long.rotateRight(seedB + j10 + jB4, 21);
        output[0] = j11 + jB4;
        output[1] = jRotateRight + j10;
    }

    @Override // com.google.common.hash.q
    public int h() {
        return 64;
    }

    @Override // com.google.common.hash.e, com.google.common.hash.c, com.google.common.hash.q
    public p k(byte[] input, int off, int len) {
        com.google.common.base.j0.f0(off, off + len, input.length);
        return p.j(l(input, off, len));
    }

    public String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}