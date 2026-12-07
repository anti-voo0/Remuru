package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private h() {
    }

    public static int a(byte[] bytes) {
        return c(bytes, 0, bytes.length);
    }

    public static int b(byte[] bytes, int length) {
        return c(bytes, 0, length);
    }

    public static int c(byte[] bytes, int offset, int length) {
        if (length > 4 || length < 0) {
            throw new IllegalArgumentException("length must be between 0 and 4");
        }
        if (offset < 0 || offset + length > bytes.length) {
            throw new IllegalArgumentException("offset and length are out of bounds");
        }
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += (bytes[i11 + offset] & 255) << (i11 * 8);
        }
        return i10;
    }

    public static byte[] d(byte[]... chunks) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr : chunks) {
            if (length > Integer.MAX_VALUE - bArr.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            length += bArr.length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (byte[] bArr3 : chunks) {
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        return bArr2;
    }

    public static final boolean e(final byte[] x10, final byte[] y10) {
        return MessageDigest.isEqual(x10, y10);
    }

    public static byte[] f(int capacity, int value) {
        if (capacity > 4 || capacity < 0) {
            throw new IllegalArgumentException("capacity must be between 0 and 4");
        }
        if (value < 0 || (capacity < 4 && value >= (1 << (capacity * 8)))) {
            throw new IllegalArgumentException("value too large");
        }
        byte[] bArr = new byte[capacity];
        for (int i10 = 0; i10 < capacity; i10++) {
            bArr[i10] = (byte) ((value >> (i10 * 8)) & 255);
        }
        return bArr;
    }

    public static final void g(ByteBuffer output, ByteBuffer x10, ByteBuffer y10, int len) {
        if (len < 0 || x10.remaining() < len || y10.remaining() < len || output.remaining() < len) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < len; i10++) {
            output.put((byte) (x10.get() ^ y10.get()));
        }
    }

    public static final byte[] h(final byte[] x10, int offsetX, final byte[] y10, int offsetY, int len) {
        if (len < 0 || x10.length - len < offsetX || y10.length - len < offsetY) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr = new byte[len];
        for (int i10 = 0; i10 < len; i10++) {
            bArr[i10] = (byte) (x10[i10 + offsetX] ^ y10[i10 + offsetY]);
        }
        return bArr;
    }

    public static final byte[] i(final byte[] x10, final byte[] y10) {
        if (x10.length == y10.length) {
            return h(x10, 0, y10, 0, x10.length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final byte[] j(final byte[] a10, final byte[] b10) {
        if (a10.length < b10.length) {
            throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
        }
        int length = a10.length - b10.length;
        byte[] bArrCopyOf = Arrays.copyOf(a10, a10.length);
        for (int i10 = 0; i10 < b10.length; i10++) {
            int i11 = length + i10;
            bArrCopyOf[i11] = (byte) (bArrCopyOf[i11] ^ b10[i10]);
        }
        return bArrCopyOf;
    }
}