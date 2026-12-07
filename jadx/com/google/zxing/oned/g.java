package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.Map;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Code93Reader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f90873c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f90874d = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f90875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f90876f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f90877a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f90878b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, HttpStatus.SC_NOT_FOUND, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, HttpStatus.SC_NOT_ACCEPTABLE, HttpStatus.SC_GONE, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f90875e = iArr;
        f90876f = iArr[47];
    }

    private static void h(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        i(charSequence, length - 2, 20);
        i(charSequence, length - 1, 15);
    }

    private static void i(CharSequence charSequence, int i10, int i11) throws ChecksumException {
        int iIndexOf = 0;
        int i12 = 1;
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i13)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        if (charSequence.charAt(i10) != f90874d[iIndexOf % 47]) {
            throw ChecksumException.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String j(CharSequence charSequence) throws FormatException {
        int i10;
        char c10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i11 >= length - 1) {
                    throw FormatException.a();
                }
                i11++;
                char cCharAt2 = charSequence.charAt(i11);
                switch (cCharAt) {
                    case org.objectweb.asm.w.J1 /* 97 */:
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw FormatException.a();
                        }
                        i10 = cCharAt2 - '@';
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case org.objectweb.asm.w.K1 /* 98 */:
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i10 = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i10 = cCharAt2 - 11;
                        } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                            i10 = cCharAt2 + 16;
                        } else if (cCharAt2 < 'P' || cCharAt2 > 'T') {
                            if (cCharAt2 == 'U') {
                                c10 = 0;
                            } else if (cCharAt2 == 'V') {
                                c10 = '@';
                            } else if (cCharAt2 == 'W') {
                                c10 = '`';
                            } else {
                                if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                    throw FormatException.a();
                                }
                                c10 = com.google.common.base.c.N;
                            }
                            sb2.append(c10);
                        } else {
                            i10 = cCharAt2 + '+';
                        }
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                    case org.objectweb.asm.w.L1 /* 99 */:
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i10 = cCharAt2 - ' ';
                            c10 = (char) i10;
                            sb2.append(c10);
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw FormatException.a();
                            }
                            c10 = ':';
                            sb2.append(c10);
                        }
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw FormatException.a();
                        }
                        i10 = cCharAt2 + StringUtil.SPACE;
                        c10 = (char) i10;
                        sb2.append(c10);
                        break;
                }
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }

    private int[] k(com.google.zxing.common.a aVar) throws NotFoundException {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        Arrays.fill(this.f90878b, 0);
        int[] iArr = this.f90878b;
        int length = iArr.length;
        boolean z10 = false;
        int i10 = 0;
        int i11 = iJ;
        while (iJ < iL) {
            if (aVar.h(iJ) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else {
                    if (m(iArr) == f90876f) {
                        return new int[]{i11, iJ};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i12 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i10] = 0;
                    i10--;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            iJ++;
        }
        throw NotFoundException.a();
    }

    private static char l(int i10) throws NotFoundException {
        int i11 = 0;
        while (true) {
            int[] iArr = f90875e;
            if (i11 >= iArr.length) {
                throw NotFoundException.a();
            }
            if (iArr[i11] == i10) {
                return f90874d[i11];
            }
            i11++;
        }
    }

    private static int m(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int iRound = Math.round((iArr[i13] * 9.0f) / i10);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i13 & 1) == 0) {
                for (int i14 = 0; i14 < iRound; i14++) {
                    i12 = (i12 << 1) | 1;
                }
            } else {
                i12 <<= iRound;
            }
        }
        return i12;
    }

    @Override // com.google.zxing.oned.r
    public com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int iJ = aVar.j(k(aVar)[1]);
        int iL = aVar.l();
        int[] iArr = this.f90878b;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f90877a;
        sb2.setLength(0);
        while (true) {
            r.f(aVar, iJ, iArr);
            int iM = m(iArr);
            if (iM < 0) {
                throw NotFoundException.a();
            }
            char cL = l(iM);
            sb2.append(cL);
            int i11 = iJ;
            for (int i12 : iArr) {
                i11 += i12;
            }
            int iJ2 = aVar.j(i11);
            if (cL == '*') {
                sb2.deleteCharAt(sb2.length() - 1);
                int i13 = 0;
                for (int i14 : iArr) {
                    i13 += i14;
                }
                if (iJ2 == iL || !aVar.h(iJ2)) {
                    throw NotFoundException.a();
                }
                if (sb2.length() < 2) {
                    throw NotFoundException.a();
                }
                h(sb2);
                sb2.setLength(sb2.length() - 2);
                float f10 = i10;
                return new com.google.zxing.n(j(sb2), null, new com.google.zxing.p[]{new com.google.zxing.p((r14[1] + r14[0]) / 2.0f, f10), new com.google.zxing.p((i13 / 2.0f) + iJ, f10)}, com.google.zxing.a.CODE_93);
            }
            iJ = iJ2;
        }
    }
}