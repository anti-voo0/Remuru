package com.loc;

import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: DataTypeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f92126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f92127b;

    public static String a(byte[] bArr, String str) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String hexString = Integer.toHexString(bArr[i10] & 255);
            if (hexString.length() < 2) {
                sb2.append("0");
            }
            sb2.append(hexString);
            if (str.length() > 0 && i10 < bArr.length - 1) {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    public static byte[] a(long j10) {
        byte[] bArr = new byte[6];
        for (int i10 = 0; i10 < 6; i10++) {
            bArr[i10] = (byte) ((j10 >> ((5 - i10) * 8)) & 255);
        }
        return bArr;
    }
}