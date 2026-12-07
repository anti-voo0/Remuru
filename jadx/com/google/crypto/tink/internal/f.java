package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.e;
import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: compiled from: Ed25519Constants.java */
/* JADX INFO: loaded from: classes5.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long[] f85917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long[] f85918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long[] f85919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final e.a[][] f85920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final e.a[] f85921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigInteger f85922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f85923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final BigInteger f85924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final BigInteger f85925i;

    /* JADX INFO: compiled from: Ed25519Constants.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigInteger f85926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f85927b;

        private b() {
        }

        b(a aVar) {
        }
    }

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f85922f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f85923g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f85924h = bigIntegerMod2;
        BigInteger bigIntegerModPow = BigInteger.valueOf(2L).modPow(bigIntegerSubtract.subtract(BigInteger.ONE).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        f85925i = bigIntegerModPow;
        b bVar = new b();
        bVar.f85927b = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        bVar.f85926a = c(bVar.f85927b);
        f85917a = i.c(d(bigIntegerMod));
        f85918b = i.c(d(bigIntegerMod2));
        f85919c = i.c(d(bigIntegerModPow));
        f85920d = (e.a[][]) Array.newInstance((Class<?>) e.a.class, 32, 8);
        b bVarA = bVar;
        for (int i10 = 0; i10 < 32; i10++) {
            b bVarA2 = bVarA;
            for (int i11 = 0; i11 < 8; i11++) {
                f85920d[i10][i11] = b(bVarA2);
                bVarA2 = a(bVarA2, bVarA);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                bVarA = a(bVarA, bVarA);
            }
        }
        b bVarA3 = a(bVar, bVar);
        f85921e = new e.a[8];
        for (int i13 = 0; i13 < 8; i13++) {
            f85921e[i13] = b(bVar);
            bVar = a(bVar, bVarA3);
        }
    }

    private f() {
    }

    private static b a(b a10, b b10) {
        b bVar = new b();
        BigInteger bigIntegerMultiply = f85923g.multiply(a10.f85926a.multiply(b10.f85926a).multiply(a10.f85927b).multiply(b10.f85927b));
        BigInteger bigInteger = f85922f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = a10.f85926a.multiply(b10.f85927b).add(b10.f85926a.multiply(a10.f85927b));
        BigInteger bigInteger2 = BigInteger.ONE;
        bVar.f85926a = bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        bVar.f85927b = a10.f85927b.multiply(b10.f85927b).add(a10.f85926a.multiply(b10.f85926a)).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        return bVar;
    }

    private static e.a b(b p10) {
        BigInteger bigIntegerAdd = p10.f85927b.add(p10.f85926a);
        BigInteger bigInteger = f85922f;
        return new e.a(i.c(d(bigIntegerAdd.mod(bigInteger))), i.c(d(p10.f85927b.subtract(p10.f85926a).mod(bigInteger))), i.c(d(f85924h.multiply(p10.f85926a).multiply(p10.f85927b).mod(bigInteger))));
    }

    private static BigInteger c(BigInteger y10) {
        BigInteger bigIntegerPow = y10.pow(2);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerPow.subtract(bigInteger);
        BigInteger bigIntegerAdd = f85923g.multiply(y10.pow(2)).add(bigInteger);
        BigInteger bigInteger2 = f85922f;
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigIntegerAdd.modInverse(bigInteger2));
        BigInteger bigIntegerModPow = bigIntegerMultiply.modPow(bigInteger2.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigInteger2);
        if (!bigIntegerModPow.pow(2).subtract(bigIntegerMultiply).mod(bigInteger2).equals(BigInteger.ZERO)) {
            bigIntegerModPow = bigIntegerModPow.multiply(f85925i).mod(bigInteger2);
        }
        return bigIntegerModPow.testBit(0) ? bigInteger2.subtract(bigIntegerModPow) : bigIntegerModPow;
    }

    private static byte[] d(BigInteger n10) {
        byte[] bArr = new byte[32];
        byte[] byteArray = n10.toByteArray();
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = bArr[i10];
            int i11 = 31 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
        return bArr;
    }
}