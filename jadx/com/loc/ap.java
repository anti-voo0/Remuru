package com.loc;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: SecurityUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f91563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f91564b = {"kp6SsA", "cHE4dQ", "JKekrA", "XBxOHQ", "CSnpKw", "VwcThw", "wkp6Sg", "1cHE4Q"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int[] f91565c = null;

    private static int a(int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 >> 1) | Integer.MIN_VALUE;
        }
        return (i10 << i11) | ((i10 & i12) >>> (32 - i11));
    }

    private static int b(int i10) {
        int i11 = 1;
        for (int i12 = 0; i12 < 15; i12++) {
            i11 = (i11 << 2) | 1;
        }
        return ((i10 & i11) << 1) | (((i11 << 1) & i10) >>> 1);
    }

    public static String a() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(y.c("EQUVT"));
            keyGenerator.init(128, secureRandom);
            return ak.a(keyGenerator.generateKey().getEncoded());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(String str) {
        try {
            return ak.a(a(str.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String a(int i10) {
        char[] cArr = new char[4];
        for (int i11 = 0; i11 < 4; i11++) {
            char c10 = (char) ((i10 >>> (i11 * 8)) & 255);
            cArr[3 - i11] = c10;
            String str = " ";
            for (int i12 = 0; i12 < 32; i12++) {
                str = str + (((Integer.MIN_VALUE >>> i12) & c10) >>> (31 - i12));
            }
        }
        return new String(cArr);
    }

    private static int[] b() {
        int[] iArr = f91565c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[8];
        int i10 = 0;
        while (true) {
            String[] strArr = f91564b;
            if (i10 >= strArr.length) {
                return iArr2;
            }
            byte[] bArrB = q.b(strArr[i10]);
            iArr2[i10] = ((bArrB[0] & 255) << 24) | (bArrB[3] & 255) | ((bArrB[2] & 255) << 8) | ((bArrB[1] & 255) << 16);
            i10++;
        }
    }

    public static String a(String str) {
        return t.a(str);
    }

    private static String a(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        if (iArr != null) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                sb2.append(a(a(b(iArr[i10]), i10)));
            }
        }
        return sb2.toString();
    }

    private static byte[] a(byte[] bArr) {
        try {
            if (f91563a == null) {
                f91563a = y.c("YAAAAAAAAAAAAAAAAAAAAAA").getBytes();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f91563a);
            SecretKeySpec secretKeySpec = new SecretKeySpec(a(b()).getBytes("UTF-8"), y.c("EQUVT"));
            Cipher cipher = Cipher.getInstance(y.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}