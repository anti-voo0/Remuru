package com.amap.api.col.s;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: MD5.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s0 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return u0.B(e(str));
    }

    public static String b(byte[] bArr) {
        return u0.B(c(bArr, u0.u("ETUQ1")));
    }

    private static byte[] c(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            f1.e(th, "MD5", "gmb");
            return null;
        }
    }

    public static String d(String str) {
        return u0.C(f(str));
    }

    private static byte[] e(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            f1.e(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    private static byte[] f(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    private static byte[] g(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(u0.u("ETUQ1"));
        messageDigest.update(u0.p(str));
        return messageDigest.digest();
    }
}