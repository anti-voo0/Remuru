package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: ChaCha20Util.java */
/* JADX INFO: loaded from: classes5.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f85302a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f85303b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f85304c = 64;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f85305d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f85306e = h(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    private b0() {
    }

    static byte[] a(final byte[] key, final byte[] nonce) {
        return g(b(h(key), h(nonce)));
    }

    static int[] b(final int[] key, final int[] nonce) {
        int[] iArr = new int[16];
        e(iArr, key);
        iArr[12] = nonce[0];
        iArr[13] = nonce[1];
        iArr[14] = nonce[2];
        iArr[15] = nonce[3];
        f(iArr);
        iArr[4] = iArr[12];
        iArr[5] = iArr[13];
        iArr[6] = iArr[14];
        iArr[7] = iArr[15];
        return Arrays.copyOf(iArr, 8);
    }

    static void c(int[] x10, int a10, int b10, int c10, int d10) {
        int i10 = x10[a10] + x10[b10];
        x10[a10] = i10;
        int iD = d(i10 ^ x10[d10], 16);
        x10[d10] = iD;
        int i11 = x10[c10] + iD;
        x10[c10] = i11;
        int iD2 = d(x10[b10] ^ i11, 12);
        x10[b10] = iD2;
        int i12 = x10[a10] + iD2;
        x10[a10] = i12;
        int iD3 = d(x10[d10] ^ i12, 8);
        x10[d10] = iD3;
        int i13 = x10[c10] + iD3;
        x10[c10] = i13;
        x10[b10] = d(x10[b10] ^ i13, 7);
    }

    private static int d(int x10, int y10) {
        return (x10 >>> (-y10)) | (x10 << y10);
    }

    static void e(int[] state, final int[] key) {
        int[] iArr = f85306e;
        System.arraycopy(iArr, 0, state, 0, iArr.length);
        System.arraycopy(key, 0, state, iArr.length, 8);
    }

    static void f(final int[] state) {
        for (int i10 = 0; i10 < 10; i10++) {
            c(state, 0, 4, 8, 12);
            c(state, 1, 5, 9, 13);
            c(state, 2, 6, 10, 14);
            c(state, 3, 7, 11, 15);
            c(state, 0, 5, 10, 15);
            c(state, 1, 6, 11, 12);
            c(state, 2, 7, 8, 13);
            c(state, 3, 4, 9, 14);
        }
    }

    static byte[] g(final int[] input) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(input.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(input);
        return byteBufferOrder.array();
    }

    static int[] h(final byte[] input) {
        if (input.length % 4 != 0) {
            throw new IllegalArgumentException("invalid input length");
        }
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(input).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}