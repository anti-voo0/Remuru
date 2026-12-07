package com.google.crypto.tink.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: BigIntegerEncoding.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private a() {
    }

    public static BigInteger a(byte[] bytes) {
        return new BigInteger(1, bytes);
    }

    public static byte[] b(BigInteger n10) {
        if (n10.signum() != -1) {
            return n10.toByteArray();
        }
        throw new IllegalArgumentException("n must not be negative");
    }

    public static byte[] c(BigInteger n10, int length) throws GeneralSecurityException {
        if (n10.signum() == -1) {
            throw new IllegalArgumentException("integer must be nonnegative");
        }
        byte[] byteArray = n10.toByteArray();
        if (byteArray.length == length) {
            return byteArray;
        }
        int i10 = length + 1;
        if (byteArray.length > i10) {
            throw new GeneralSecurityException("integer too large");
        }
        if (byteArray.length == i10) {
            if (byteArray[0] == 0) {
                return Arrays.copyOfRange(byteArray, 1, byteArray.length);
            }
            throw new GeneralSecurityException("integer too large");
        }
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 0, bArr, length - byteArray.length, byteArray.length);
        return bArr;
    }

    public static byte[] d(BigInteger n10) {
        if (n10.signum() == -1) {
            throw new IllegalArgumentException("n must not be negative");
        }
        byte[] byteArray = n10.toByteArray();
        return byteArray[0] == 0 ? Arrays.copyOfRange(byteArray, 1, byteArray.length) : byteArray;
    }
}