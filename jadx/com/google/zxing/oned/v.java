package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANExtension2Support.java */
/* JADX INFO: loaded from: classes5.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f90994a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f90995b = new StringBuilder();

    v() {
    }

    private int a(com.google.zxing.common.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f90994a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 2 && iK < iL; i11++) {
            int iJ = y.j(aVar, iArr2, iK, y.f91008j);
            sb2.append((char) ((iJ % 10) + 48));
            for (int i12 : iArr2) {
                iK += i12;
            }
            if (iJ >= 10) {
                i10 |= 1 << (1 - i11);
            }
            if (i11 != 1) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb2.length() != 2) {
            throw NotFoundException.a();
        }
        if (Integer.parseInt(sb2.toString()) % 4 == i10) {
            return iK;
        }
        throw NotFoundException.a();
    }

    private static Map<com.google.zxing.o, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.o.class);
        enumMap.put(com.google.zxing.o.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f90995b;
        sb2.setLength(0);
        int iA = a(aVar, iArr, sb2);
        String string = sb2.toString();
        Map<com.google.zxing.o, Object> mapC = c(string);
        float f10 = i10;
        com.google.zxing.n nVar = new com.google.zxing.n(string, null, new com.google.zxing.p[]{new com.google.zxing.p((iArr[0] + iArr[1]) / 2.0f, f10), new com.google.zxing.p(iA, f10)}, com.google.zxing.a.UPC_EAN_EXTENSION);
        if (mapC != null) {
            nVar.i(mapC);
        }
        return nVar;
    }
}