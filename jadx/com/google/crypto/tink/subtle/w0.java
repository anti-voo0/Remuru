package com.google.crypto.tink.subtle;

import java.security.InvalidKeyException;
import java.util.Arrays;
import okio.h1;

/* JADX INFO: compiled from: X25519.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
public final class w0 {
    private w0() {
    }

    public static byte[] a(byte[] privateKey, byte[] peersPublicValue) throws InvalidKeyException {
        if (privateKey.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] jArr = new long[11];
        byte[] bArrCopyOf = Arrays.copyOf(privateKey, 32);
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        byte b10 = (byte) (bArrCopyOf[31] & 127);
        bArrCopyOf[31] = b10;
        bArrCopyOf[31] = (byte) (b10 | com.google.common.primitives.t.f84657a);
        com.google.crypto.tink.internal.d.b(jArr, bArrCopyOf, peersPublicValue);
        return com.google.crypto.tink.internal.i.a(jArr);
    }

    public static byte[] b() {
        byte[] bArrD = com.google.crypto.tink.internal.s0.d(32);
        bArrD[0] = (byte) (bArrD[0] | 7);
        byte b10 = (byte) (bArrD[31] & h1.f115764a);
        bArrD[31] = b10;
        bArrD[31] = (byte) (b10 | 128);
        return bArrD;
    }

    public static byte[] c(byte[] privateKey) throws InvalidKeyException {
        if (privateKey.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] bArr = new byte[32];
        bArr[0] = 9;
        return a(privateKey, bArr);
    }
}