package com.google.zxing.oned;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: Code128Writer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f90850b = 103;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f90851c = 104;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f90852d = 105;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f90853e = 101;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f90854f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f90855g = 99;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f90856h = 106;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f90857i = 241;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char f90858j = 242;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final char f90859k = 243;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char f90860l = 244;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f90861m = 102;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f90862n = 97;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f90863o = 96;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f90864p = 101;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f90865q = 100;

    /* JADX INFO: compiled from: Code128Writer.java */
    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int i(CharSequence charSequence, int i10, int i11) {
        a aVarJ;
        a aVarJ2;
        char cCharAt;
        a aVarJ3 = j(charSequence, i10);
        a aVar = a.ONE_DIGIT;
        if (aVarJ3 == aVar) {
            return i11 == 101 ? 101 : 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarJ3 == aVar2) {
            return (i10 >= charSequence.length() || ((cCharAt = charSequence.charAt(i10)) >= ' ' && (i11 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
        }
        if (i11 == 101 && aVarJ3 == a.FNC_1) {
            return 101;
        }
        if (i11 == 99) {
            return 99;
        }
        if (i11 != 100) {
            if (aVarJ3 == a.FNC_1) {
                aVarJ3 = j(charSequence, i10 + 1);
            }
            return aVarJ3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarJ3 == aVar3 || (aVarJ = j(charSequence, i10 + 2)) == aVar2 || aVarJ == aVar) {
            return 100;
        }
        if (aVarJ == aVar3) {
            return j(charSequence, i10 + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i12 = i10 + 4;
        while (true) {
            aVarJ2 = j(charSequence, i12);
            if (aVarJ2 != a.TWO_DIGITS) {
                break;
            }
            i12 += 2;
        }
        return aVarJ2 == a.ONE_DIGIT ? 100 : 99;
    }

    private static a j(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        if (i10 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i11 = i10 + 1;
        if (i11 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i11);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // com.google.zxing.oned.s
    public boolean[] e(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iC = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
                    break;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int i15 = 103;
            if (i11 >= length) {
                int[][] iArr = c.f90834a;
                arrayList.add(iArr[i12 % 103]);
                arrayList.add(iArr[106]);
                int size = arrayList.size();
                int i16 = 0;
                int i17 = 0;
                while (i17 < size) {
                    Object obj = arrayList.get(i17);
                    i17++;
                    for (int i18 : (int[]) obj) {
                        i16 += i18;
                    }
                }
                boolean[] zArr = new boolean[i16];
                int size2 = arrayList.size();
                int i19 = 0;
                while (i19 < size2) {
                    Object obj2 = arrayList.get(i19);
                    i19++;
                    iC += s.c(zArr, iC, (int[]) obj2, true);
                }
                return zArr;
            }
            int i20 = i(str, i11, i13);
            int iCharAt = 100;
            if (i20 == i13) {
                switch (str.charAt(i11)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i13 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i13 == 100) {
                            iCharAt = str.charAt(i11) - ' ';
                        } else if (i13 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i11, i11 + 2));
                            i11++;
                        } else {
                            char cCharAt2 = str.charAt(i11);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + '@';
                            }
                        }
                        break;
                }
                i11++;
            } else {
                if (i13 != 0) {
                    i15 = i20;
                } else if (i20 == 100) {
                    i15 = 104;
                } else if (i20 != 101) {
                    i15 = 105;
                }
                iCharAt = i15;
                i13 = i20;
            }
            arrayList.add(c.f90834a[iCharAt]);
            i12 += iCharAt * i14;
            if (i11 != 0) {
                i14++;
            }
        }
    }

    @Override // com.google.zxing.oned.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.CODE_128);
    }
}