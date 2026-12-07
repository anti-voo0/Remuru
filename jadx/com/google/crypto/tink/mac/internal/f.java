package com.google.crypto.tink.mac.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: AesUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f86406a = 16;

    private f() {
    }

    public static byte[] a(final byte[] x10) {
        if (x10.length >= 16) {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
        byte[] bArrCopyOf = Arrays.copyOf(x10, 16);
        bArrCopyOf[x10.length] = -128;
        return bArrCopyOf;
    }

    public static byte[] b(final byte[] value) {
        if (value.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = (byte) ((value[i10] << 1) & 254);
            bArr[i10] = b10;
            if (i10 < 15) {
                bArr[i10] = (byte) (((byte) ((value[i10 + 1] >> 7) & 1)) | b10);
            }
        }
        bArr[15] = (byte) (((byte) ((value[0] >> 7) & 135)) ^ bArr[15]);
        return bArr;
    }
}