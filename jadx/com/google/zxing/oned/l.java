package com.google.zxing.oned;

import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: EAN8Writer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f90883b = 67;

    @Override // com.google.zxing.oned.s
    public boolean[] e(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + y.r(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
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
        boolean[] zArr = new boolean[67];
        int iC = s.c(zArr, 0, y.f91004f, true);
        for (int i10 = 0; i10 <= 3; i10++) {
            iC += s.c(zArr, iC, y.f91007i[Character.digit(str.charAt(i10), 10)], false);
        }
        int iC2 = iC + s.c(zArr, iC, y.f91005g, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            iC2 += s.c(zArr, iC2, y.f91007i[Character.digit(str.charAt(i11), 10)], true);
        }
        s.c(zArr, iC2, y.f91004f, true);
        return zArr;
    }

    @Override // com.google.zxing.oned.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.EAN_8);
    }
}