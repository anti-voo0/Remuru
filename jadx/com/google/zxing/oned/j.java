package com.google.zxing.oned;

import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: EAN13Writer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f90881b = 95;

    @Override // com.google.zxing.oned.s
    public boolean[] e(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + y.r(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!y.i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        s.d(str);
        int i10 = i.f90879l[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iC = s.c(zArr, 0, y.f91004f, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit += 10;
            }
            iC += s.c(zArr, iC, y.f91008j[iDigit], false);
        }
        int iC2 = iC + s.c(zArr, iC, y.f91005g, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            iC2 += s.c(zArr, iC2, y.f91007i[Character.digit(str.charAt(i12), 10)], true);
        }
        s.c(zArr, iC2, y.f91004f, true);
        return zArr;
    }

    @Override // com.google.zxing.oned.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.EAN_13);
    }
}