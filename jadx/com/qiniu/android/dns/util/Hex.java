package com.qiniu.android.dns.util;

import com.google.common.base.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class Hex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f93666a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f93667b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static class HexDecodeException extends IOException {
        public HexDecodeException(String str) {
            super(str);
        }
    }

    public static byte[] a(char[] cArr) throws HexDecodeException {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new HexDecodeException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i10 + 1;
            int iF = (f(cArr[i10], i10) << 4) | f(cArr[i12], i12);
            i10 += 2;
            bArr[i11] = (byte) (iF & 255);
            i11++;
        }
        return bArr;
    }

    public static char[] b(byte[] bArr) {
        return c(bArr, true);
    }

    public static char[] c(byte[] bArr, boolean z10) {
        return d(bArr, z10 ? f93666a : f93667b);
    }

    private static char[] d(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & 240) >>> 4];
            i10 += 2;
            cArr2[i11] = cArr[b10 & c.f81826q];
        }
        return cArr2;
    }

    public static String e(byte[] bArr) {
        return new String(c(bArr, true));
    }

    protected static int f(char c10, int i10) throws HexDecodeException {
        int iDigit = Character.digit(c10, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new HexDecodeException("Illegal hexadecimal character " + c10 + " at index " + i10);
    }
}