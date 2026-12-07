package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.w;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;

/* JADX INFO: compiled from: SubtleUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 {

    /* JADX INFO: compiled from: SubtleUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f88036a;

        static {
            int[] iArr = new int[w.a.values().length];
            f88036a = iArr;
            try {
                iArr[w.a.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88036a[w.a.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88036a[w.a.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88036a[w.a.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f88036a[w.a.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private u0() {
    }

    @Deprecated
    public static int a() {
        Integer numC = com.google.crypto.tink.internal.w0.c();
        if (numC != null) {
            return numC.intValue();
        }
        return -1;
    }

    public static BigInteger b(byte[] bs) {
        return com.google.crypto.tink.internal.a.a(bs);
    }

    public static byte[] c(BigInteger num, int intendedLength) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.a.c(num, intendedLength);
    }

    public static boolean d() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    public static byte[] e(byte[] mgfSeed, int maskLen, w.a mgfHash) throws GeneralSecurityException {
        MessageDigest messageDigestA = u.f88028e.a(g(mgfHash));
        int digestLength = messageDigestA.getDigestLength();
        byte[] bArr = new byte[maskLen];
        int length = 0;
        for (int i10 = 0; i10 <= (maskLen - 1) / digestLength; i10++) {
            messageDigestA.reset();
            messageDigestA.update(mgfSeed);
            messageDigestA.update(com.google.crypto.tink.internal.a.c(BigInteger.valueOf(i10), 4));
            byte[] bArrDigest = messageDigestA.digest();
            System.arraycopy(bArrDigest, 0, bArr, length, Math.min(bArrDigest.length, maskLen - length));
            length += bArrDigest.length;
        }
        return bArr;
    }

    public static void f(ByteBuffer buffer, long value) throws GeneralSecurityException {
        if (0 > value || value >= 4294967296L) {
            throw new GeneralSecurityException("Index out of range");
        }
        buffer.putInt((int) value);
    }

    public static String g(w.a hash) throws GeneralSecurityException {
        int i10 = a.f88036a[hash.ordinal()];
        if (i10 == 1) {
            return "SHA-1";
        }
        if (i10 == 2) {
            return "SHA-224";
        }
        if (i10 == 3) {
            return "SHA-256";
        }
        if (i10 == 4) {
            return "SHA-384";
        }
        if (i10 == 5) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash " + hash);
    }

    public static String h(w.a hash) throws GeneralSecurityException {
        v0.h(hash);
        return hash + "withECDSA";
    }

    public static String i(w.a hash) throws GeneralSecurityException {
        v0.h(hash);
        return hash + "withRSA";
    }
}