package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANExtension5Support.java */
/* JADX INFO: loaded from: classes5.dex */
final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f90996c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f90997a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f90998b = new StringBuilder();

    w() {
    }

    private int a(com.google.zxing.common.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f90997a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 5 && iK < iL; i11++) {
            int iJ = y.j(aVar, iArr2, iK, y.f91008j);
            sb2.append((char) ((iJ % 10) + 48));
            for (int i12 : iArr2) {
                iK += i12;
            }
            if (iJ >= 10) {
                i10 |= 1 << (4 - i11);
            }
            if (i11 != 4) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb2.length() != 5) {
            throw NotFoundException.a();
        }
        if (d(sb2.toString()) == c(i10)) {
            return iK;
        }
        throw NotFoundException.a();
    }

    private static int c(int i10) throws NotFoundException {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f90996c[i11]) {
                return i11;
            }
        }
        throw NotFoundException.a();
    }

    private static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i10 = length - 2; i10 >= 0; i10 -= 2) {
            iCharAt += charSequence.charAt(i10) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            iCharAt2 += charSequence.charAt(i11) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static String e(String str) {
        String str2;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str) {
                    case "90000":
                        return null;
                    case "99990":
                        return "Used";
                    case "99991":
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i10 = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i10 / 100);
        int i11 = i10 % 100;
        return str2 + strValueOf + org.apache.commons.io.j.f116242a + (i11 < 10 ? "0".concat(String.valueOf(i11)) : String.valueOf(i11));
    }

    private static Map<com.google.zxing.o, Object> f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.o.class);
        enumMap.put(com.google.zxing.o.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f90998b;
        sb2.setLength(0);
        int iA = a(aVar, iArr, sb2);
        String string = sb2.toString();
        Map<com.google.zxing.o, Object> mapF = f(string);
        float f10 = i10;
        com.google.zxing.n nVar = new com.google.zxing.n(string, null, new com.google.zxing.p[]{new com.google.zxing.p((iArr[0] + iArr[1]) / 2.0f, f10), new com.google.zxing.p(iA, f10)}, com.google.zxing.a.UPC_EAN_EXTENSION);
        if (mapF != null) {
            nVar.i(mapF);
        }
        return nVar;
    }
}