package com.amap.api.col.s;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: SecurityUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f70974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f70975b = {"kp6SsA", "cHE4dQ", "JKekrA", "XBxOHQ", "CSnpKw", "VwcThw", "wkp6Sg", "1cHE4Q"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int[] f70976c = null;

    private static int a(int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 >> 1) | Integer.MIN_VALUE;
        }
        return (i10 << i11) | ((i10 & i12) >>> (32 - i11));
    }

    public static String b() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(u0.u("EQUVT"));
            keyGenerator.init(128, secureRandom);
            return x0.a(keyGenerator.generateKey().getEncoded());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String c(int i10) {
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

    public static String d(String str) {
        return s0.a(str);
    }

    private static String e(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        if (iArr != null) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                sb2.append(c(a(g(iArr[i10]), i10)));
            }
        }
        return sb2.toString();
    }

    private static byte[] f(byte[] bArr) {
        try {
            if (f70974a == null) {
                f70974a = u0.u("YAAAAAAAAAAAAAAAAAAAAAA").getBytes();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f70974a);
            SecretKeySpec secretKeySpec = new SecretKeySpec(e(i()).getBytes("UTF-8"), u0.u("EQUVT"));
            Cipher cipher = Cipher.getInstance(u0.u("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static int g(int i10) {
        int i11 = 1;
        for (int i12 = 0; i12 < 15; i12++) {
            i11 = (i11 << 2) | 1;
        }
        return ((i10 & i11) << 1) | (((i11 << 1) & i10) >>> 1);
    }

    public static String h(String str) {
        try {
            return x0.a(f(str.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int[] i() {
        int[] iArr = f70976c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[8];
        int i10 = 0;
        while (true) {
            String[] strArr = f70975b;
            if (i10 >= strArr.length) {
                return iArr2;
            }
            byte[] bArrG = p0.g(strArr[i10]);
            iArr2[i10] = ((bArrG[0] & 255) << 24) | (bArrG[3] & 255) | ((bArrG[2] & 255) << 8) | ((bArrG[1] & 255) << 16);
            i10++;
        }
    }
}