package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: Ed25519.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f85900a = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f85901b = 32;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f85902c = 64;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f85903d = new a(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f85904e = new c(new d(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte[] f85905f = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    /* JADX INFO: compiled from: Ed25519.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f85906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f85907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long[] f85908c;

        a() {
            this(new long[10], new long[10], new long[10]);
        }

        void a(a other, int icopy) {
            com.google.crypto.tink.internal.d.a(this.f85906a, other.f85906a, icopy);
            com.google.crypto.tink.internal.d.a(this.f85907b, other.f85907b, icopy);
            com.google.crypto.tink.internal.d.a(this.f85908c, other.f85908c, icopy);
        }

        void b(long[] output, long[] in) {
            System.arraycopy(in, 0, output, 0, 10);
        }

        a(long[] yPlusX, long[] yMinusX, long[] t2d) {
            this.f85906a = yPlusX;
            this.f85907b = yMinusX;
            this.f85908c = t2d;
        }

        a(a other) {
            this.f85906a = Arrays.copyOf(other.f85906a, 10);
            this.f85907b = Arrays.copyOf(other.f85907b, 10);
            this.f85908c = Arrays.copyOf(other.f85908c, 10);
        }
    }

    /* JADX INFO: compiled from: Ed25519.java */
    private static class b extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f85909d;

        b() {
            this(new long[10], new long[10], new long[10], new long[10]);
        }

        @Override // com.google.crypto.tink.internal.e.a
        public void b(long[] output, long[] in) {
            i.f(output, in, this.f85909d);
        }

        b(C0910e xyzt) {
            this();
            long[] jArr = this.f85906a;
            d dVar = xyzt.f85915a;
            i.q(jArr, dVar.f85913b, dVar.f85912a);
            long[] jArr2 = this.f85907b;
            d dVar2 = xyzt.f85915a;
            i.o(jArr2, dVar2.f85913b, dVar2.f85912a);
            System.arraycopy(xyzt.f85915a.f85914c, 0, this.f85909d, 0, 10);
            i.f(this.f85908c, xyzt.f85916b, f.f85918b);
        }

        b(long[] yPlusX, long[] yMinusX, long[] z10, long[] t2d) {
            super(yPlusX, yMinusX, t2d);
            this.f85909d = z10;
        }
    }

    /* JADX INFO: compiled from: Ed25519.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f85910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f85911b;

        c() {
            this(new d(), new long[10]);
        }

        c(d xyz, long[] t10) {
            this.f85910a = xyz;
            this.f85911b = t10;
        }

        c(c other) {
            this.f85910a = new d(other.f85910a);
            this.f85911b = Arrays.copyOf(other.f85911b, 10);
        }
    }

    /* JADX INFO: compiled from: Ed25519.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f85912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f85913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long[] f85914c;

        d() {
            this(new long[10], new long[10], new long[10]);
        }

        @y5.a
        static d a(d out, c in) {
            i.f(out.f85912a, in.f85910a.f85912a, in.f85911b);
            long[] jArr = out.f85913b;
            d dVar = in.f85910a;
            i.f(jArr, dVar.f85913b, dVar.f85914c);
            i.f(out.f85914c, in.f85910a.f85914c, in.f85911b);
            return out;
        }

        boolean b() {
            long[] jArr = new long[10];
            i.l(jArr, this.f85912a);
            long[] jArr2 = new long[10];
            i.l(jArr2, this.f85913b);
            long[] jArr3 = new long[10];
            i.l(jArr3, this.f85914c);
            long[] jArr4 = new long[10];
            i.l(jArr4, jArr3);
            long[] jArr5 = new long[10];
            i.o(jArr5, jArr2, jArr);
            i.f(jArr5, jArr5, jArr3);
            long[] jArr6 = new long[10];
            i.f(jArr6, jArr, jArr2);
            i.f(jArr6, jArr6, f.f85917a);
            i.q(jArr6, jArr6, jArr4);
            i.h(jArr6, jArr6);
            return MessageDigest.isEqual(i.a(jArr5), i.a(jArr6));
        }

        byte[] c() {
            long[] jArr = new long[10];
            long[] jArr2 = new long[10];
            long[] jArr3 = new long[10];
            i.e(jArr, this.f85914c);
            i.f(jArr2, this.f85912a, jArr);
            i.f(jArr3, this.f85913b, jArr);
            byte[] bArrA = i.a(jArr3);
            bArrA[31] = (byte) ((e.k(jArr2) << 7) ^ bArrA[31]);
            return bArrA;
        }

        d(long[] x10, long[] y10, long[] z10) {
            this.f85912a = x10;
            this.f85913b = y10;
            this.f85914c = z10;
        }

        d(d xyz) {
            this.f85912a = Arrays.copyOf(xyz.f85912a, 10);
            this.f85913b = Arrays.copyOf(xyz.f85913b, 10);
            this.f85914c = Arrays.copyOf(xyz.f85914c, 10);
        }

        d(c partialXYZT) {
            this();
            a(this, partialXYZT);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.internal.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ed25519.java */
    private static class C0910e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f85915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f85916b;

        C0910e() {
            this(new d(), new long[10]);
        }

        static /* synthetic */ C0910e a(C0910e c0910e, c cVar) {
            d(c0910e, cVar);
            return c0910e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C0910e c(byte[] s10) throws GeneralSecurityException {
            long[] jArr = new long[10];
            long[] jArrC = i.c(s10);
            long[] jArr2 = new long[10];
            jArr2[0] = 1;
            long[] jArr3 = new long[10];
            long[] jArr4 = new long[10];
            long[] jArr5 = new long[10];
            long[] jArr6 = new long[10];
            long[] jArr7 = new long[10];
            i.l(jArr4, jArrC);
            i.f(jArr5, jArr4, f.f85917a);
            i.o(jArr4, jArr4, jArr2);
            i.q(jArr5, jArr5, jArr2);
            long[] jArr8 = new long[10];
            i.l(jArr8, jArr5);
            i.f(jArr8, jArr8, jArr5);
            i.l(jArr, jArr8);
            i.f(jArr, jArr, jArr5);
            i.f(jArr, jArr, jArr4);
            e.s(jArr, jArr);
            i.f(jArr, jArr, jArr8);
            i.f(jArr, jArr, jArr4);
            i.l(jArr6, jArr);
            i.f(jArr6, jArr6, jArr5);
            i.o(jArr7, jArr6, jArr4);
            if (e.m(jArr7)) {
                i.q(jArr7, jArr6, jArr4);
                if (e.m(jArr7)) {
                    throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                }
                i.f(jArr, jArr, f.f85919c);
            }
            if (!e.m(jArr) && ((s10[31] & 255) >> 7) != 0) {
                throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
            }
            if (e.k(jArr) == ((s10[31] & 255) >> 7)) {
                e.r(jArr, jArr);
            }
            i.f(jArr3, jArr, jArrC);
            return new C0910e(new d(jArr, jArrC, jArr2), jArr3);
        }

        @y5.a
        private static C0910e d(C0910e out, c in) {
            i.f(out.f85915a.f85912a, in.f85910a.f85912a, in.f85911b);
            long[] jArr = out.f85915a.f85913b;
            d dVar = in.f85910a;
            i.f(jArr, dVar.f85913b, dVar.f85914c);
            i.f(out.f85915a.f85914c, in.f85910a.f85914c, in.f85911b);
            long[] jArr2 = out.f85916b;
            d dVar2 = in.f85910a;
            i.f(jArr2, dVar2.f85912a, dVar2.f85913b);
            return out;
        }

        C0910e(d xyz, long[] t10) {
            this.f85915a = xyz;
            this.f85916b = t10;
        }

        C0910e(c partialXYZT) {
            this();
            d(this, partialXYZT);
        }
    }

    private e() {
    }

    public static boolean A(final byte[] message, final byte[] signature, final byte[] publicKey) throws GeneralSecurityException {
        if (signature.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(signature, 32, 64);
            if (n(bArrCopyOfRange)) {
                MessageDigest messageDigestA = com.google.crypto.tink.subtle.u.f88028e.a("SHA-512");
                messageDigestA.update(signature, 0, 32);
                messageDigestA.update(publicKey);
                messageDigestA.update(message);
                byte[] bArrDigest = messageDigestA.digest();
                t(bArrDigest);
                byte[] bArrC = f(bArrDigest, C0910e.c(publicKey), bArrCopyOfRange).c();
                for (int i10 = 0; i10 < 32; i10++) {
                    if (bArrC[i10] == signature[i10]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static void e(c partialXYZT, C0910e extended, a cached) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.f85910a.f85912a;
        d dVar = extended.f85915a;
        i.q(jArr2, dVar.f85913b, dVar.f85912a);
        long[] jArr3 = partialXYZT.f85910a.f85913b;
        d dVar2 = extended.f85915a;
        i.o(jArr3, dVar2.f85913b, dVar2.f85912a);
        long[] jArr4 = partialXYZT.f85910a.f85913b;
        i.f(jArr4, jArr4, cached.f85907b);
        d dVar3 = partialXYZT.f85910a;
        i.f(dVar3.f85914c, dVar3.f85912a, cached.f85906a);
        i.f(partialXYZT.f85911b, extended.f85916b, cached.f85908c);
        cached.b(partialXYZT.f85910a.f85912a, extended.f85915a.f85914c);
        long[] jArr5 = partialXYZT.f85910a.f85912a;
        i.q(jArr, jArr5, jArr5);
        d dVar4 = partialXYZT.f85910a;
        i.o(dVar4.f85912a, dVar4.f85914c, dVar4.f85913b);
        d dVar5 = partialXYZT.f85910a;
        long[] jArr6 = dVar5.f85913b;
        i.q(jArr6, dVar5.f85914c, jArr6);
        i.q(partialXYZT.f85910a.f85914c, jArr, partialXYZT.f85911b);
        long[] jArr7 = partialXYZT.f85911b;
        i.o(jArr7, jArr, jArr7);
    }

    private static d f(byte[] a10, C0910e pointA, byte[] b10) {
        b[] bVarArr = new b[8];
        bVarArr[0] = new b(pointA);
        c cVar = new c();
        g(cVar, pointA.f85915a);
        C0910e c0910e = new C0910e(cVar);
        for (int i10 = 1; i10 < 8; i10++) {
            e(cVar, c0910e, bVarArr[i10 - 1]);
            bVarArr[i10] = new b(new C0910e(cVar));
        }
        byte[] bArrY = y(a10);
        byte[] bArrY2 = y(b10);
        c cVar2 = new c(f85904e);
        C0910e c0910e2 = new C0910e();
        int i11 = 255;
        while (i11 >= 0 && bArrY[i11] == 0 && bArrY2[i11] == 0) {
            i11--;
        }
        while (i11 >= 0) {
            g(cVar2, new d(cVar2));
            byte b11 = bArrY[i11];
            if (b11 > 0) {
                C0910e.a(c0910e2, cVar2);
                e(cVar2, c0910e2, bVarArr[bArrY[i11] / 2]);
            } else if (b11 < 0) {
                C0910e.a(c0910e2, cVar2);
                z(cVar2, c0910e2, bVarArr[(-bArrY[i11]) / 2]);
            }
            byte b12 = bArrY2[i11];
            if (b12 > 0) {
                C0910e.a(c0910e2, cVar2);
                e(cVar2, c0910e2, f.f85921e[bArrY2[i11] / 2]);
            } else if (b12 < 0) {
                C0910e.a(c0910e2, cVar2);
                z(cVar2, c0910e2, f.f85921e[(-bArrY2[i11]) / 2]);
            }
            i11--;
        }
        return new d(cVar2);
    }

    private static void g(c partialXYZT, d p10) {
        long[] jArr = new long[10];
        i.l(partialXYZT.f85910a.f85912a, p10.f85912a);
        i.l(partialXYZT.f85910a.f85914c, p10.f85913b);
        i.l(partialXYZT.f85911b, p10.f85914c);
        long[] jArr2 = partialXYZT.f85911b;
        i.q(jArr2, jArr2, jArr2);
        i.q(partialXYZT.f85910a.f85913b, p10.f85912a, p10.f85913b);
        i.l(jArr, partialXYZT.f85910a.f85913b);
        d dVar = partialXYZT.f85910a;
        i.q(dVar.f85913b, dVar.f85914c, dVar.f85912a);
        d dVar2 = partialXYZT.f85910a;
        long[] jArr3 = dVar2.f85914c;
        i.o(jArr3, jArr3, dVar2.f85912a);
        d dVar3 = partialXYZT.f85910a;
        i.o(dVar3.f85912a, jArr, dVar3.f85913b);
        long[] jArr4 = partialXYZT.f85911b;
        i.o(jArr4, jArr4, partialXYZT.f85910a.f85914c);
    }

    private static void h(c partialXYZT, C0910e p10) {
        g(partialXYZT, p10.f85915a);
    }

    private static int i(int a10, int b10) {
        int i10 = (~(a10 ^ b10)) & 255;
        int i11 = i10 & (i10 << 4);
        int i12 = i11 & (i11 << 2);
        return ((i12 & (i12 << 1)) >> 7) & 1;
    }

    public static byte[] j(final byte[] privateKey) throws GeneralSecurityException {
        MessageDigest messageDigestA = com.google.crypto.tink.subtle.u.f88028e.a("SHA-512");
        messageDigestA.update(privateKey, 0, 32);
        byte[] bArrDigest = messageDigestA.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b10 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b10;
        bArrDigest[31] = (byte) (b10 | 64);
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(long[] in) {
        return i.a(in)[0] & 1;
    }

    public static void l() {
        if (f.f85917a == null) {
            throw new IllegalStateException("Could not initialize Ed25519.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(long[] in) {
        long[] jArr = new long[in.length + 1];
        System.arraycopy(in, 0, jArr, 0, in.length);
        i.i(jArr);
        byte[] bArrA = i.a(jArr);
        for (int i10 = 0; i10 < 32; i10++) {
            if (bArrA[i10] != 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean n(byte[] s10) {
        for (int i10 = 31; i10 >= 0; i10--) {
            int i11 = s10[i10] & 255;
            int i12 = f85905f[i10] & 255;
            if (i11 != i12) {
                return i11 < i12;
            }
        }
        return false;
    }

    private static long o(byte[] in, int idx) {
        return (((long) (in[idx + 2] & 255)) << 16) | (((long) in[idx]) & 255) | (((long) (in[idx + 1] & 255)) << 8);
    }

    private static long p(byte[] in, int idx) {
        return (((long) (in[idx + 3] & 255)) << 24) | o(in, idx);
    }

    private static void q(byte[] s10, byte[] a10, byte[] b10, byte[] c10) {
        long jO = o(a10, 0) & 2097151;
        long jP = (p(a10, 2) >> 5) & 2097151;
        long jO2 = (o(a10, 5) >> 2) & 2097151;
        long jP2 = (p(a10, 7) >> 7) & 2097151;
        long jP3 = (p(a10, 10) >> 4) & 2097151;
        long jO3 = (o(a10, 13) >> 1) & 2097151;
        long jP4 = (p(a10, 15) >> 6) & 2097151;
        long jO4 = (o(a10, 18) >> 3) & 2097151;
        long jO5 = o(a10, 21) & 2097151;
        long jP5 = (p(a10, 23) >> 5) & 2097151;
        long jO6 = (o(a10, 26) >> 2) & 2097151;
        long jP6 = p(a10, 28) >> 7;
        long jO7 = o(b10, 0) & 2097151;
        long jP7 = (p(b10, 2) >> 5) & 2097151;
        long jO8 = (o(b10, 5) >> 2) & 2097151;
        long jP8 = (p(b10, 7) >> 7) & 2097151;
        long jP9 = (p(b10, 10) >> 4) & 2097151;
        long jO9 = (o(b10, 13) >> 1) & 2097151;
        long jP10 = (p(b10, 15) >> 6) & 2097151;
        long jO10 = (o(b10, 18) >> 3) & 2097151;
        long jO11 = o(b10, 21) & 2097151;
        long jP11 = (p(b10, 23) >> 5) & 2097151;
        long jO12 = (o(b10, 26) >> 2) & 2097151;
        long jP12 = p(b10, 28) >> 7;
        long jO13 = o(c10, 0) & 2097151;
        long jP13 = (p(c10, 2) >> 5) & 2097151;
        long jO14 = (o(c10, 5) >> 2) & 2097151;
        long jP14 = (p(c10, 7) >> 7) & 2097151;
        long jP15 = (p(c10, 10) >> 4) & 2097151;
        long jO15 = (o(c10, 13) >> 1) & 2097151;
        long jP16 = (p(c10, 15) >> 6) & 2097151;
        long jO16 = (o(c10, 18) >> 3) & 2097151;
        long jO17 = o(c10, 21) & 2097151;
        long j10 = (jO * jO7) + jO13;
        long j11 = (jP * jO7) + (jO * jP7) + jP13;
        long j12 = (jO2 * jO7) + (jP * jP7) + (jO * jO8) + jO14;
        long j13 = (jP2 * jO7) + (jO2 * jP7) + (jP * jO8) + (jO * jP8) + jP14;
        long j14 = (jP3 * jO7) + (jP2 * jP7) + (jO2 * jO8) + (jP * jP8) + (jO * jP9) + jP15;
        long j15 = (jO3 * jO7) + (jP3 * jP7) + (jP2 * jO8) + (jO2 * jP8) + (jP * jP9) + (jO * jO9) + jO15;
        long j16 = (jP4 * jO7) + (jO3 * jP7) + (jP3 * jO8) + (jP2 * jP8) + (jO2 * jP9) + (jP * jO9) + (jO * jP10) + jP16;
        long j17 = (jO4 * jO7) + (jP4 * jP7) + (jO3 * jO8) + (jP3 * jP8) + (jP2 * jP9) + (jO2 * jO9) + (jP * jP10) + (jO * jO10) + jO16;
        long j18 = (jO5 * jO7) + (jO4 * jP7) + (jP4 * jO8) + (jO3 * jP8) + (jP3 * jP9) + (jP2 * jO9) + (jO2 * jP10) + (jP * jO10) + (jO * jO11) + jO17;
        long jP17 = (jP5 * jO7) + (jO5 * jP7) + (jO4 * jO8) + (jP4 * jP8) + (jO3 * jP9) + (jP3 * jO9) + (jP2 * jP10) + (jO2 * jO10) + (jP * jO11) + (jO * jP11) + ((p(c10, 23) >> 5) & 2097151);
        long jO18 = (jO6 * jO7) + (jP5 * jP7) + (jO5 * jO8) + (jO4 * jP8) + (jP4 * jP9) + (jO3 * jO9) + (jP3 * jP10) + (jP2 * jO10) + (jO2 * jO11) + (jP * jP11) + (jO * jO12) + ((o(c10, 26) >> 2) & 2097151);
        long j19 = jO7 * jP6;
        long jP18 = j19 + (jO6 * jP7) + (jP5 * jO8) + (jO5 * jP8) + (jO4 * jP9) + (jP4 * jO9) + (jO3 * jP10) + (jP3 * jO10) + (jP2 * jO11) + (jO2 * jP11) + (jP * jO12) + (jO * jP12) + (p(c10, 28) >> 7);
        long j20 = (jP7 * jP6) + (jO6 * jO8) + (jP5 * jP8) + (jO5 * jP9) + (jO4 * jO9) + (jP4 * jP10) + (jO3 * jO10) + (jP3 * jO11) + (jP2 * jP11) + (jO2 * jO12) + (jP * jP12);
        long j21 = jO8 * jP6;
        long j22 = j21 + (jO6 * jP8) + (jP5 * jP9) + (jO5 * jO9) + (jO4 * jP10) + (jP4 * jO10) + (jO3 * jO11) + (jP3 * jP11) + (jP2 * jO12) + (jO2 * jP12);
        long j23 = jP8 * jP6;
        long j24 = j23 + (jO6 * jP9) + (jP5 * jO9) + (jO5 * jP10) + (jO4 * jO10) + (jP4 * jO11) + (jO3 * jP11) + (jP3 * jO12) + (jP2 * jP12);
        long j25 = jP9 * jP6;
        long j26 = j25 + (jO6 * jO9) + (jP5 * jP10) + (jO5 * jO10) + (jO4 * jO11) + (jP4 * jP11) + (jO3 * jO12) + (jP3 * jP12);
        long j27 = jO9 * jP6;
        long j28 = j27 + (jO6 * jP10) + (jP5 * jO10) + (jO5 * jO11) + (jO4 * jP11) + (jP4 * jO12) + (jO3 * jP12);
        long j29 = jP10 * jP6;
        long j30 = j29 + (jO6 * jO10) + (jP5 * jO11) + (jO5 * jP11) + (jO4 * jO12) + (jP4 * jP12);
        long j31 = jO10 * jP6;
        long j32 = j31 + (jO6 * jO11) + (jP5 * jP11) + (jO5 * jO12) + (jO4 * jP12);
        long j33 = jO11 * jP6;
        long j34 = j33 + (jO6 * jP11) + (jP5 * jO12) + (jO5 * jP12);
        long j35 = (jP11 * jP6) + (jO6 * jO12) + (jP5 * jP12);
        long j36 = jO12 * jP6;
        long j37 = jP6 * jP12;
        long j38 = (j10 + 1048576) >> 21;
        long j39 = j11 + j38;
        long j40 = j10 - (j38 << 21);
        long j41 = (j12 + 1048576) >> 21;
        long j42 = j13 + j41;
        long j43 = j12 - (j41 << 21);
        long j44 = (j14 + 1048576) >> 21;
        long j45 = j15 + j44;
        long j46 = j14 - (j44 << 21);
        long j47 = (j16 + 1048576) >> 21;
        long j48 = j17 + j47;
        long j49 = j16 - (j47 << 21);
        long j50 = (j18 + 1048576) >> 21;
        long j51 = jP17 + j50;
        long j52 = j18 - (j50 << 21);
        long j53 = (jO18 + 1048576) >> 21;
        long j54 = jP18 + j53;
        long j55 = jO18 - (j53 << 21);
        long j56 = (j20 + 1048576) >> 21;
        long j57 = j22 + j56;
        long j58 = j20 - (j56 << 21);
        long j59 = (j24 + 1048576) >> 21;
        long j60 = j26 + j59;
        long j61 = j24 - (j59 << 21);
        long j62 = (j28 + 1048576) >> 21;
        long j63 = j30 + j62;
        long j64 = j28 - (j62 << 21);
        long j65 = (j32 + 1048576) >> 21;
        long j66 = j34 + j65;
        long j67 = j32 - (j65 << 21);
        long j68 = (j35 + 1048576) >> 21;
        long j69 = j36 + (jO6 * jP12) + j68;
        long j70 = j35 - (j68 << 21);
        long j71 = (j37 + 1048576) >> 21;
        long j72 = (j39 + 1048576) >> 21;
        long j73 = j43 + j72;
        long j74 = j39 - (j72 << 21);
        long j75 = (j42 + 1048576) >> 21;
        long j76 = j46 + j75;
        long j77 = j42 - (j75 << 21);
        long j78 = (j45 + 1048576) >> 21;
        long j79 = j49 + j78;
        long j80 = j45 - (j78 << 21);
        long j81 = (j48 + 1048576) >> 21;
        long j82 = j52 + j81;
        long j83 = j48 - (j81 << 21);
        long j84 = (j51 + 1048576) >> 21;
        long j85 = j55 + j84;
        long j86 = j51 - (j84 << 21);
        long j87 = (j54 + 1048576) >> 21;
        long j88 = j58 + j87;
        long j89 = j54 - (j87 << 21);
        long j90 = (j57 + 1048576) >> 21;
        long j91 = j61 + j90;
        long j92 = j57 - (j90 << 21);
        long j93 = (j60 + 1048576) >> 21;
        long j94 = j64 + j93;
        long j95 = j60 - (j93 << 21);
        long j96 = (j63 + 1048576) >> 21;
        long j97 = j67 + j96;
        long j98 = j63 - (j96 << 21);
        long j99 = (j66 + 1048576) >> 21;
        long j100 = j70 + j99;
        long j101 = j66 - (j99 << 21);
        long j102 = (j69 + 1048576) >> 21;
        long j103 = (j37 - (j71 << 21)) + j102;
        long j104 = j69 - (j102 << 21);
        long j105 = (j71 * 666643) + j89;
        long j106 = (j71 * 470296) + j88;
        long j107 = (j71 * 654183) + j92;
        long j108 = j91 - (j71 * 997805);
        long j109 = (j71 * 136657) + j95;
        long j110 = j94 - (j71 * 683901);
        long j111 = (j103 * 470296) + j105;
        long j112 = (j103 * 654183) + j106;
        long j113 = j109 - (j103 * 683901);
        long j114 = (j104 * 470296) + (j103 * 666643) + j85;
        long j115 = (j104 * 654183) + j111;
        long j116 = (j104 * 136657) + (j107 - (j103 * 997805));
        long j117 = ((j103 * 136657) + j108) - (j104 * 683901);
        long j118 = (j100 * 654183) + j114;
        long j119 = (j101 * 654183) + (j100 * 470296) + (j104 * 666643) + j86;
        long j120 = (j101 * 136657) + (j115 - (j100 * 997805));
        long j121 = ((j100 * 136657) + (j112 - (j104 * 997805))) - (j101 * 683901);
        long j122 = (j97 * 666643) + j79;
        long j123 = (j97 * 654183) + (j101 * 470296) + (j100 * 666643) + j82;
        long j124 = (j97 * 136657) + (j118 - (j101 * 997805));
        long j125 = (j122 + 1048576) >> 21;
        long j126 = (j97 * 470296) + (j101 * 666643) + j83 + j125;
        long j127 = j122 - (j125 << 21);
        long j128 = (j123 + 1048576) >> 21;
        long j129 = (j119 - (j97 * 997805)) + j128;
        long j130 = j123 - (j128 << 21);
        long j131 = (j124 + 1048576) >> 21;
        long j132 = (j120 - (j97 * 683901)) + j131;
        long j133 = j124 - (j131 << 21);
        long j134 = (j121 + 1048576) >> 21;
        long j135 = (j116 - (j100 * 683901)) + j134;
        long j136 = j121 - (j134 << 21);
        long j137 = (j117 + 1048576) >> 21;
        long j138 = j113 + j137;
        long j139 = j117 - (j137 << 21);
        long j140 = (j110 + 1048576) >> 21;
        long j141 = j98 + j140;
        long j142 = j110 - (j140 << 21);
        long j143 = (j126 + 1048576) >> 21;
        long j144 = j130 + j143;
        long j145 = j126 - (j143 << 21);
        long j146 = (j129 + 1048576) >> 21;
        long j147 = j133 + j146;
        long j148 = j129 - (j146 << 21);
        long j149 = (j132 + 1048576) >> 21;
        long j150 = j136 + j149;
        long j151 = j132 - (j149 << 21);
        long j152 = (j135 + 1048576) >> 21;
        long j153 = j139 + j152;
        long j154 = j135 - (j152 << 21);
        long j155 = (j138 + 1048576) >> 21;
        long j156 = j142 + j155;
        long j157 = j138 - (j155 << 21);
        long j158 = (j141 * 470296) + j127;
        long j159 = (j141 * 654183) + j145;
        long j160 = j144 - (j141 * 997805);
        long j161 = (j141 * 136657) + j148;
        long j162 = j147 - (j141 * 683901);
        long j163 = (j156 * 470296) + (j141 * 666643) + j80;
        long j164 = (j156 * 654183) + j158;
        long j165 = j159 - (j156 * 997805);
        long j166 = (j156 * 136657) + j160;
        long j167 = j161 - (j156 * 683901);
        long j168 = (j157 * 470296) + (j156 * 666643) + j76;
        long j169 = (j157 * 654183) + j163;
        long j170 = j164 - (j157 * 997805);
        long j171 = (j157 * 136657) + j165;
        long j172 = j166 - (j157 * 683901);
        long j173 = (j153 * 654183) + j168;
        long j174 = (j153 * 136657) + j170;
        long j175 = j171 - (j153 * 683901);
        long j176 = (j154 * 470296) + (j153 * 666643) + j73;
        long j177 = (j154 * 654183) + (j153 * 470296) + (j157 * 666643) + j77;
        long j178 = j173 - (j154 * 997805);
        long j179 = (j154 * 136657) + (j169 - (j153 * 997805));
        long j180 = j174 - (j154 * 683901);
        long j181 = (j150 * 666643) + j40;
        long j182 = (j150 * 654183) + j176;
        long j183 = (j150 * 136657) + j178;
        long j184 = (j181 + 1048576) >> 21;
        long j185 = (j150 * 470296) + (j154 * 666643) + j74 + j184;
        long j186 = j181 - (j184 << 21);
        long j187 = (j182 + 1048576) >> 21;
        long j188 = (j177 - (j150 * 997805)) + j187;
        long j189 = j182 - (j187 << 21);
        long j190 = (j183 + 1048576) >> 21;
        long j191 = (j179 - (j150 * 683901)) + j190;
        long j192 = j183 - (j190 << 21);
        long j193 = (j180 + 1048576) >> 21;
        long j194 = j175 + j193;
        long j195 = j180 - (j193 << 21);
        long j196 = (j172 + 1048576) >> 21;
        long j197 = j167 + j196;
        long j198 = j172 - (j196 << 21);
        long j199 = (j162 + 1048576) >> 21;
        long j200 = j151 + j199;
        long j201 = j162 - (j199 << 21);
        long j202 = (j185 + 1048576) >> 21;
        long j203 = j189 + j202;
        long j204 = j185 - (j202 << 21);
        long j205 = (j188 + 1048576) >> 21;
        long j206 = j192 + j205;
        long j207 = j188 - (j205 << 21);
        long j208 = (j191 + 1048576) >> 21;
        long j209 = j195 + j208;
        long j210 = j191 - (j208 << 21);
        long j211 = (j194 + 1048576) >> 21;
        long j212 = j198 + j211;
        long j213 = j194 - (j211 << 21);
        long j214 = (j197 + 1048576) >> 21;
        long j215 = j201 + j214;
        long j216 = j197 - (j214 << 21);
        long j217 = (j200 + 1048576) >> 21;
        long j218 = j200 - (j217 << 21);
        long j219 = (j217 * 666643) + j186;
        long j220 = (j217 * 470296) + j204;
        long j221 = (j217 * 654183) + j203;
        long j222 = j207 - (j217 * 997805);
        long j223 = (j217 * 136657) + j206;
        long j224 = j210 - (j217 * 683901);
        long j225 = j219 >> 21;
        long j226 = j220 + j225;
        long j227 = j219 - (j225 << 21);
        long j228 = j226 >> 21;
        long j229 = j221 + j228;
        long j230 = j226 - (j228 << 21);
        long j231 = j229 >> 21;
        long j232 = j222 + j231;
        long j233 = j229 - (j231 << 21);
        long j234 = j232 >> 21;
        long j235 = j223 + j234;
        long j236 = j232 - (j234 << 21);
        long j237 = j235 >> 21;
        long j238 = j224 + j237;
        long j239 = j235 - (j237 << 21);
        long j240 = j238 >> 21;
        long j241 = j209 + j240;
        long j242 = j238 - (j240 << 21);
        long j243 = j241 >> 21;
        long j244 = j213 + j243;
        long j245 = j241 - (j243 << 21);
        long j246 = j244 >> 21;
        long j247 = j212 + j246;
        long j248 = j244 - (j246 << 21);
        long j249 = j247 >> 21;
        long j250 = j216 + j249;
        long j251 = j247 - (j249 << 21);
        long j252 = j250 >> 21;
        long j253 = j215 + j252;
        long j254 = j250 - (j252 << 21);
        long j255 = j253 >> 21;
        long j256 = j218 + j255;
        long j257 = j253 - (j255 << 21);
        long j258 = j256 >> 21;
        long j259 = j256 - (j258 << 21);
        long j260 = (666643 * j258) + j227;
        long j261 = (470296 * j258) + j230;
        long j262 = (654183 * j258) + j233;
        long j263 = j236 - (997805 * j258);
        long j264 = (136657 * j258) + j239;
        long j265 = j242 - (j258 * 683901);
        long j266 = j260 >> 21;
        long j267 = j261 + j266;
        long j268 = j260 - (j266 << 21);
        long j269 = j267 >> 21;
        long j270 = j262 + j269;
        long j271 = j267 - (j269 << 21);
        long j272 = j270 >> 21;
        long j273 = j263 + j272;
        long j274 = j270 - (j272 << 21);
        long j275 = j273 >> 21;
        long j276 = j264 + j275;
        long j277 = j273 - (j275 << 21);
        long j278 = j276 >> 21;
        long j279 = j265 + j278;
        long j280 = j276 - (j278 << 21);
        long j281 = j279 >> 21;
        long j282 = j245 + j281;
        long j283 = j279 - (j281 << 21);
        long j284 = j282 >> 21;
        long j285 = j248 + j284;
        long j286 = j282 - (j284 << 21);
        long j287 = j285 >> 21;
        long j288 = j251 + j287;
        long j289 = j285 - (j287 << 21);
        long j290 = j288 >> 21;
        long j291 = j254 + j290;
        long j292 = j291 >> 21;
        long j293 = j257 + j292;
        long j294 = j291 - (j292 << 21);
        long j295 = j293 >> 21;
        long j296 = j259 + j295;
        long j297 = j293 - (j295 << 21);
        s10[0] = (byte) j268;
        s10[1] = (byte) (j268 >> 8);
        s10[2] = (byte) ((j268 >> 16) | (j271 << 5));
        s10[3] = (byte) (j271 >> 3);
        s10[4] = (byte) (j271 >> 11);
        s10[5] = (byte) ((j271 >> 19) | (j274 << 2));
        s10[6] = (byte) (j274 >> 6);
        s10[7] = (byte) ((j274 >> 14) | (j277 << 7));
        s10[8] = (byte) (j277 >> 1);
        s10[9] = (byte) (j277 >> 9);
        s10[10] = (byte) ((j277 >> 17) | (j280 << 4));
        s10[11] = (byte) (j280 >> 4);
        s10[12] = (byte) (j280 >> 12);
        s10[13] = (byte) ((j280 >> 20) | (j283 << 1));
        s10[14] = (byte) (j283 >> 7);
        s10[15] = (byte) ((j283 >> 15) | (j286 << 6));
        s10[16] = (byte) (j286 >> 2);
        s10[17] = (byte) (j286 >> 10);
        s10[18] = (byte) ((j286 >> 18) | (j289 << 3));
        s10[19] = (byte) (j289 >> 5);
        s10[20] = (byte) (j289 >> 13);
        s10[21] = (byte) (j288 - (j290 << 21));
        s10[22] = (byte) (r0 >> 8);
        s10[23] = (byte) ((r0 >> 16) | (j294 << 5));
        s10[24] = (byte) (j294 >> 3);
        s10[25] = (byte) (j294 >> 11);
        s10[26] = (byte) ((j294 >> 19) | (j297 << 2));
        s10[27] = (byte) (j297 >> 6);
        s10[28] = (byte) ((j297 >> 14) | (j296 << 7));
        s10[29] = (byte) (j296 >> 1);
        s10[30] = (byte) (j296 >> 9);
        s10[31] = (byte) (j296 >> 17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(long[] out, long[] in) {
        for (int i10 = 0; i10 < in.length; i10++) {
            out[i10] = -in[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(long[] out, long[] in) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        i.l(jArr, in);
        i.l(jArr2, jArr);
        i.l(jArr2, jArr2);
        i.f(jArr2, in, jArr2);
        i.f(jArr, jArr, jArr2);
        i.l(jArr, jArr);
        i.f(jArr, jArr2, jArr);
        i.l(jArr2, jArr);
        for (int i10 = 1; i10 < 5; i10++) {
            i.l(jArr2, jArr2);
        }
        i.f(jArr, jArr2, jArr);
        i.l(jArr2, jArr);
        for (int i11 = 1; i11 < 10; i11++) {
            i.l(jArr2, jArr2);
        }
        i.f(jArr2, jArr2, jArr);
        i.l(jArr3, jArr2);
        for (int i12 = 1; i12 < 20; i12++) {
            i.l(jArr3, jArr3);
        }
        i.f(jArr2, jArr3, jArr2);
        i.l(jArr2, jArr2);
        for (int i13 = 1; i13 < 10; i13++) {
            i.l(jArr2, jArr2);
        }
        i.f(jArr, jArr2, jArr);
        i.l(jArr2, jArr);
        for (int i14 = 1; i14 < 50; i14++) {
            i.l(jArr2, jArr2);
        }
        i.f(jArr2, jArr2, jArr);
        i.l(jArr3, jArr2);
        for (int i15 = 1; i15 < 100; i15++) {
            i.l(jArr3, jArr3);
        }
        i.f(jArr2, jArr3, jArr2);
        i.l(jArr2, jArr2);
        for (int i16 = 1; i16 < 50; i16++) {
            i.l(jArr2, jArr2);
        }
        i.f(jArr, jArr2, jArr);
        i.l(jArr, jArr);
        i.l(jArr, jArr);
        i.f(out, jArr, in);
    }

    private static void t(byte[] s10) {
        long jO = o(s10, 0) & 2097151;
        long jP = (p(s10, 2) >> 5) & 2097151;
        long jO2 = (o(s10, 5) >> 2) & 2097151;
        long jP2 = (p(s10, 7) >> 7) & 2097151;
        long jP3 = (p(s10, 10) >> 4) & 2097151;
        long jO3 = (o(s10, 13) >> 1) & 2097151;
        long jP4 = (p(s10, 15) >> 6) & 2097151;
        long jO4 = (o(s10, 18) >> 3) & 2097151;
        long jO5 = o(s10, 21) & 2097151;
        long jP5 = (p(s10, 23) >> 5) & 2097151;
        long jO6 = (o(s10, 26) >> 2) & 2097151;
        long jP6 = (p(s10, 28) >> 7) & 2097151;
        long jP7 = (p(s10, 31) >> 4) & 2097151;
        long jO7 = (o(s10, 34) >> 1) & 2097151;
        long jP8 = (p(s10, 36) >> 6) & 2097151;
        long jO8 = (o(s10, 39) >> 3) & 2097151;
        long jO9 = o(s10, 42) & 2097151;
        long jP9 = (p(s10, 44) >> 5) & 2097151;
        long jO10 = (o(s10, 47) >> 2) & 2097151;
        long jP10 = (p(s10, 49) >> 7) & 2097151;
        long jP11 = (p(s10, 52) >> 4) & 2097151;
        long jO11 = (o(s10, 55) >> 1) & 2097151;
        long jP12 = (p(s10, 57) >> 6) & 2097151;
        long jP13 = p(s10, 60) >> 3;
        long j10 = (jP13 * 666643) + jP6;
        long j11 = (jP13 * 470296) + jP7;
        long j12 = (jP13 * 654183) + jO7;
        long j13 = jP8 - (jP13 * 997805);
        long j14 = (jP13 * 136657) + jO8;
        long j15 = jO9 - (jP13 * 683901);
        long j16 = (jP12 * 666643) + jO6;
        long j17 = (jP12 * 470296) + j10;
        long j18 = (jP12 * 654183) + j11;
        long j19 = j12 - (jP12 * 997805);
        long j20 = (jP12 * 136657) + j13;
        long j21 = j14 - (jP12 * 683901);
        long j22 = (jO11 * 666643) + jP5;
        long j23 = (jO11 * 470296) + j16;
        long j24 = (jO11 * 654183) + j17;
        long j25 = j18 - (jO11 * 997805);
        long j26 = (jO11 * 136657) + j19;
        long j27 = j20 - (jO11 * 683901);
        long j28 = (jP11 * 666643) + jO5;
        long j29 = (jP11 * 470296) + j22;
        long j30 = (jP11 * 654183) + j23;
        long j31 = j24 - (jP11 * 997805);
        long j32 = (jP11 * 136657) + j25;
        long j33 = j26 - (jP11 * 683901);
        long j34 = (jP10 * 666643) + jO4;
        long j35 = (jP10 * 470296) + j28;
        long j36 = (jP10 * 654183) + j29;
        long j37 = j30 - (jP10 * 997805);
        long j38 = (jP10 * 136657) + j31;
        long j39 = j32 - (jP10 * 683901);
        long j40 = (jO10 * 666643) + jP4;
        long j41 = (jO10 * 470296) + j34;
        long j42 = (jO10 * 654183) + j35;
        long j43 = j36 - (jO10 * 997805);
        long j44 = (jO10 * 136657) + j37;
        long j45 = j38 - (jO10 * 683901);
        long j46 = (j40 + 1048576) >> 21;
        long j47 = j41 + j46;
        long j48 = j40 - (j46 << 21);
        long j49 = (j42 + 1048576) >> 21;
        long j50 = j43 + j49;
        long j51 = j42 - (j49 << 21);
        long j52 = (j44 + 1048576) >> 21;
        long j53 = j45 + j52;
        long j54 = j44 - (j52 << 21);
        long j55 = (j39 + 1048576) >> 21;
        long j56 = j33 + j55;
        long j57 = j39 - (j55 << 21);
        long j58 = (j27 + 1048576) >> 21;
        long j59 = j21 + j58;
        long j60 = j27 - (j58 << 21);
        long j61 = (j15 + 1048576) >> 21;
        long j62 = jP9 + j61;
        long j63 = j15 - (j61 << 21);
        long j64 = (j47 + 1048576) >> 21;
        long j65 = j51 + j64;
        long j66 = j47 - (j64 << 21);
        long j67 = (j50 + 1048576) >> 21;
        long j68 = j54 + j67;
        long j69 = j50 - (j67 << 21);
        long j70 = (j53 + 1048576) >> 21;
        long j71 = j57 + j70;
        long j72 = j53 - (j70 << 21);
        long j73 = (j56 + 1048576) >> 21;
        long j74 = j60 + j73;
        long j75 = j56 - (j73 << 21);
        long j76 = (j59 + 1048576) >> 21;
        long j77 = j63 + j76;
        long j78 = j59 - (j76 << 21);
        long j79 = (j62 * 666643) + jO3;
        long j80 = (j62 * 470296) + j48;
        long j81 = (j62 * 654183) + j66;
        long j82 = j65 - (j62 * 997805);
        long j83 = (j62 * 136657) + j69;
        long j84 = j68 - (j62 * 683901);
        long j85 = (j77 * 666643) + jP3;
        long j86 = (j77 * 470296) + j79;
        long j87 = (j77 * 654183) + j80;
        long j88 = j81 - (j77 * 997805);
        long j89 = (j77 * 136657) + j82;
        long j90 = j83 - (j77 * 683901);
        long j91 = (j78 * 666643) + jP2;
        long j92 = (j78 * 470296) + j85;
        long j93 = (j78 * 654183) + j86;
        long j94 = (j78 * 136657) + j88;
        long j95 = j89 - (j78 * 683901);
        long j96 = (j74 * 666643) + jO2;
        long j97 = (j74 * 470296) + j91;
        long j98 = (j74 * 654183) + j92;
        long j99 = (j74 * 136657) + (j87 - (j78 * 997805));
        long j100 = (j75 * 666643) + jP;
        long j101 = (j75 * 470296) + j96;
        long j102 = (j75 * 654183) + j97;
        long j103 = j98 - (j75 * 997805);
        long j104 = (j75 * 136657) + (j93 - (j74 * 997805));
        long j105 = j99 - (j75 * 683901);
        long j106 = (j71 * 666643) + jO;
        long j107 = (j71 * 470296) + j100;
        long j108 = (j71 * 654183) + j101;
        long j109 = j102 - (j71 * 997805);
        long j110 = (j71 * 136657) + j103;
        long j111 = j104 - (j71 * 683901);
        long j112 = (j106 + 1048576) >> 21;
        long j113 = j107 + j112;
        long j114 = j106 - (j112 << 21);
        long j115 = (j108 + 1048576) >> 21;
        long j116 = j109 + j115;
        long j117 = j108 - (j115 << 21);
        long j118 = (j110 + 1048576) >> 21;
        long j119 = j111 + j118;
        long j120 = j110 - (j118 << 21);
        long j121 = (j105 + 1048576) >> 21;
        long j122 = (j94 - (j74 * 683901)) + j121;
        long j123 = j105 - (j121 << 21);
        long j124 = (j95 + 1048576) >> 21;
        long j125 = j90 + j124;
        long j126 = j95 - (j124 << 21);
        long j127 = (j84 + 1048576) >> 21;
        long j128 = j72 + j127;
        long j129 = j84 - (j127 << 21);
        long j130 = (j113 + 1048576) >> 21;
        long j131 = j117 + j130;
        long j132 = j113 - (j130 << 21);
        long j133 = (j116 + 1048576) >> 21;
        long j134 = j120 + j133;
        long j135 = j116 - (j133 << 21);
        long j136 = (j119 + 1048576) >> 21;
        long j137 = j123 + j136;
        long j138 = j119 - (j136 << 21);
        long j139 = (j122 + 1048576) >> 21;
        long j140 = j126 + j139;
        long j141 = j122 - (j139 << 21);
        long j142 = (j125 + 1048576) >> 21;
        long j143 = j129 + j142;
        long j144 = j125 - (j142 << 21);
        long j145 = (j128 + 1048576) >> 21;
        long j146 = (j145 * 666643) + j114;
        long j147 = (j145 * 136657) + j134;
        long j148 = j146 >> 21;
        long j149 = (j145 * 470296) + j132 + j148;
        long j150 = j146 - (j148 << 21);
        long j151 = j149 >> 21;
        long j152 = (j145 * 654183) + j131 + j151;
        long j153 = j149 - (j151 << 21);
        long j154 = j152 >> 21;
        long j155 = (j135 - (j145 * 997805)) + j154;
        long j156 = j152 - (j154 << 21);
        long j157 = j155 >> 21;
        long j158 = j147 + j157;
        long j159 = j155 - (j157 << 21);
        long j160 = j158 >> 21;
        long j161 = (j138 - (j145 * 683901)) + j160;
        long j162 = j158 - (j160 << 21);
        long j163 = j161 >> 21;
        long j164 = j137 + j163;
        long j165 = j161 - (j163 << 21);
        long j166 = j164 >> 21;
        long j167 = j141 + j166;
        long j168 = j164 - (j166 << 21);
        long j169 = j167 >> 21;
        long j170 = j140 + j169;
        long j171 = j167 - (j169 << 21);
        long j172 = j170 >> 21;
        long j173 = j144 + j172;
        long j174 = j170 - (j172 << 21);
        long j175 = j173 >> 21;
        long j176 = j143 + j175;
        long j177 = j173 - (j175 << 21);
        long j178 = j176 >> 21;
        long j179 = (j128 - (j145 << 21)) + j178;
        long j180 = j176 - (j178 << 21);
        long j181 = j179 >> 21;
        long j182 = j179 - (j181 << 21);
        long j183 = (666643 * j181) + j150;
        long j184 = (654183 * j181) + j156;
        long j185 = j159 - (997805 * j181);
        long j186 = (136657 * j181) + j162;
        long j187 = j165 - (j181 * 683901);
        long j188 = j183 >> 21;
        long j189 = (470296 * j181) + j153 + j188;
        long j190 = j189 >> 21;
        long j191 = j184 + j190;
        long j192 = j189 - (j190 << 21);
        long j193 = j191 >> 21;
        long j194 = j185 + j193;
        long j195 = j191 - (j193 << 21);
        long j196 = j194 >> 21;
        long j197 = j186 + j196;
        long j198 = j194 - (j196 << 21);
        long j199 = j197 >> 21;
        long j200 = j187 + j199;
        long j201 = j197 - (j199 << 21);
        long j202 = j200 >> 21;
        long j203 = j168 + j202;
        long j204 = j200 - (j202 << 21);
        long j205 = j203 >> 21;
        long j206 = j171 + j205;
        long j207 = j203 - (j205 << 21);
        long j208 = j206 >> 21;
        long j209 = j174 + j208;
        long j210 = j206 - (j208 << 21);
        long j211 = j209 >> 21;
        long j212 = j177 + j211;
        long j213 = j212 >> 21;
        long j214 = j180 + j213;
        long j215 = j212 - (j213 << 21);
        long j216 = j214 >> 21;
        long j217 = j182 + j216;
        long j218 = j214 - (j216 << 21);
        s10[0] = (byte) (j183 - (j188 << 21));
        s10[1] = (byte) (r1 >> 8);
        s10[2] = (byte) ((r1 >> 16) | (j192 << 5));
        s10[3] = (byte) (j192 >> 3);
        s10[4] = (byte) (j192 >> 11);
        s10[5] = (byte) ((j192 >> 19) | (j195 << 2));
        s10[6] = (byte) (j195 >> 6);
        s10[7] = (byte) ((j195 >> 14) | (j198 << 7));
        s10[8] = (byte) (j198 >> 1);
        s10[9] = (byte) (j198 >> 9);
        s10[10] = (byte) ((j198 >> 17) | (j201 << 4));
        s10[11] = (byte) (j201 >> 4);
        s10[12] = (byte) (j201 >> 12);
        s10[13] = (byte) ((j201 >> 20) | (j204 << 1));
        s10[14] = (byte) (j204 >> 7);
        s10[15] = (byte) ((j204 >> 15) | (j207 << 6));
        s10[16] = (byte) (j207 >> 2);
        s10[17] = (byte) (j207 >> 10);
        s10[18] = (byte) ((j207 >> 18) | (j210 << 3));
        s10[19] = (byte) (j210 >> 5);
        s10[20] = (byte) (j210 >> 13);
        s10[21] = (byte) (j209 - (j211 << 21));
        s10[22] = (byte) (r6 >> 8);
        s10[23] = (byte) ((r6 >> 16) | (j215 << 5));
        s10[24] = (byte) (j215 >> 3);
        s10[25] = (byte) (j215 >> 11);
        s10[26] = (byte) ((j215 >> 19) | (j218 << 2));
        s10[27] = (byte) (j218 >> 6);
        s10[28] = (byte) ((j218 >> 14) | (j217 << 7));
        s10[29] = (byte) (j217 >> 1);
        s10[30] = (byte) (j217 >> 9);
        s10[31] = (byte) (j217 >> 17);
    }

    private static d u(byte[] a10) {
        int i10;
        byte[] bArr = new byte[64];
        int i11 = 0;
        while (true) {
            if (i11 >= 32) {
                break;
            }
            int i12 = i11 * 2;
            bArr[i12] = (byte) (a10[i11] & 15);
            bArr[i12 + 1] = (byte) (((a10[i11] & 255) >> 4) & 15);
            i11++;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < 63) {
            byte b10 = (byte) (bArr[i13] + i14);
            bArr[i13] = b10;
            int i15 = (b10 + 8) >> 4;
            bArr[i13] = (byte) (b10 - (i15 << 4));
            i13++;
            i14 = i15;
        }
        bArr[63] = (byte) (bArr[63] + i14);
        c cVar = new c(f85904e);
        C0910e c0910e = new C0910e();
        for (i10 = 1; i10 < 64; i10 += 2) {
            a aVar = new a(f85903d);
            w(aVar, i10 / 2, bArr[i10]);
            C0910e.a(c0910e, cVar);
            e(cVar, c0910e, aVar);
        }
        d dVar = new d();
        d.a(dVar, cVar);
        g(cVar, dVar);
        d.a(dVar, cVar);
        g(cVar, dVar);
        d.a(dVar, cVar);
        g(cVar, dVar);
        d.a(dVar, cVar);
        g(cVar, dVar);
        for (int i16 = 0; i16 < 64; i16 += 2) {
            a aVar2 = new a(f85903d);
            w(aVar2, i16 / 2, bArr[i16]);
            C0910e.a(c0910e, cVar);
            e(cVar, c0910e, aVar2);
        }
        d dVar2 = new d(cVar);
        if (dVar2.b()) {
            return dVar2;
        }
        throw new IllegalStateException("arithmetic error in scalar multiplication");
    }

    public static byte[] v(byte[] a10) {
        return u(a10).c();
    }

    private static void w(a t10, int pos, byte b10) {
        int i10 = (b10 & 255) >> 7;
        int i11 = b10 - (((-i10) & b10) << 1);
        a[][] aVarArr = f.f85920d;
        t10.a(aVarArr[pos][0], i(i11, 1));
        t10.a(aVarArr[pos][1], i(i11, 2));
        t10.a(aVarArr[pos][2], i(i11, 3));
        t10.a(aVarArr[pos][3], i(i11, 4));
        t10.a(aVarArr[pos][4], i(i11, 5));
        t10.a(aVarArr[pos][5], i(i11, 6));
        t10.a(aVarArr[pos][6], i(i11, 7));
        t10.a(aVarArr[pos][7], i(i11, 8));
        long[] jArrCopyOf = Arrays.copyOf(t10.f85907b, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(t10.f85906a, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(t10.f85908c, 10);
        r(jArrCopyOf3, jArrCopyOf3);
        t10.a(new a(jArrCopyOf, jArrCopyOf2, jArrCopyOf3), i10);
    }

    public static byte[] x(final byte[] message, final byte[] publicKey, final byte[] hashedPrivateKey) throws GeneralSecurityException {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(message, 0, message.length);
        MessageDigest messageDigestA = com.google.crypto.tink.subtle.u.f88028e.a("SHA-512");
        messageDigestA.update(hashedPrivateKey, 32, 32);
        messageDigestA.update(bArrCopyOfRange);
        byte[] bArrDigest = messageDigestA.digest();
        t(bArrDigest);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(u(bArrDigest).c(), 0, 32);
        messageDigestA.reset();
        messageDigestA.update(bArrCopyOfRange2);
        messageDigestA.update(publicKey);
        messageDigestA.update(bArrCopyOfRange);
        byte[] bArrDigest2 = messageDigestA.digest();
        t(bArrDigest2);
        byte[] bArr = new byte[32];
        q(bArr, bArrDigest2, hashedPrivateKey, bArrDigest);
        return com.google.crypto.tink.subtle.h.d(bArrCopyOfRange2, bArr);
    }

    private static byte[] y(byte[] a10) {
        int i10;
        byte[] bArr = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr[i11] = (byte) (1 & ((a10[i11 >> 3] & 255) >> (i11 & 7)));
        }
        for (int i12 = 0; i12 < 256; i12++) {
            if (bArr[i12] != 0) {
                for (int i13 = 1; i13 <= 6 && (i10 = i12 + i13) < 256; i13++) {
                    byte b10 = bArr[i10];
                    if (b10 != 0) {
                        byte b11 = bArr[i12];
                        if ((b10 << i13) + b11 <= 15) {
                            bArr[i12] = (byte) (b11 + (b10 << i13));
                            bArr[i10] = 0;
                        } else if (b11 - (b10 << i13) >= -15) {
                            bArr[i12] = (byte) (b11 - (b10 << i13));
                            while (true) {
                                if (i10 >= 256) {
                                    break;
                                }
                                if (bArr[i10] == 0) {
                                    bArr[i10] = 1;
                                    break;
                                }
                                bArr[i10] = 0;
                                i10++;
                            }
                        }
                    }
                }
            }
        }
        return bArr;
    }

    private static void z(c partialXYZT, C0910e extended, a cached) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.f85910a.f85912a;
        d dVar = extended.f85915a;
        i.q(jArr2, dVar.f85913b, dVar.f85912a);
        long[] jArr3 = partialXYZT.f85910a.f85913b;
        d dVar2 = extended.f85915a;
        i.o(jArr3, dVar2.f85913b, dVar2.f85912a);
        long[] jArr4 = partialXYZT.f85910a.f85913b;
        i.f(jArr4, jArr4, cached.f85906a);
        d dVar3 = partialXYZT.f85910a;
        i.f(dVar3.f85914c, dVar3.f85912a, cached.f85907b);
        i.f(partialXYZT.f85911b, extended.f85916b, cached.f85908c);
        cached.b(partialXYZT.f85910a.f85912a, extended.f85915a.f85914c);
        long[] jArr5 = partialXYZT.f85910a.f85912a;
        i.q(jArr, jArr5, jArr5);
        d dVar4 = partialXYZT.f85910a;
        i.o(dVar4.f85912a, dVar4.f85914c, dVar4.f85913b);
        d dVar5 = partialXYZT.f85910a;
        long[] jArr6 = dVar5.f85913b;
        i.q(jArr6, dVar5.f85914c, jArr6);
        i.o(partialXYZT.f85910a.f85914c, jArr, partialXYZT.f85911b);
        long[] jArr7 = partialXYZT.f85911b;
        i.q(jArr7, jArr, jArr7);
    }
}