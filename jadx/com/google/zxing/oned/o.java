package com.google.zxing.oned;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: ITFWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f90898d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f90899e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f90896b = {1, 1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f90897c = {3, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[][] f90900f = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // com.google.zxing.oned.s
    public boolean[] e(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        s.d(str);
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iC = s.c(zArr, 0, f90896b, true);
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iDigit = Character.digit(str.charAt(i10), 10);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 10);
            int[] iArr = new int[10];
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = i11 * 2;
                int[][] iArr2 = f90900f;
                iArr[i12] = iArr2[iDigit][i11];
                iArr[i12 + 1] = iArr2[iDigit2][i11];
            }
            iC += s.c(zArr, iC, iArr, true);
        }
        s.c(zArr, iC, f90897c, true);
        return zArr;
    }

    @Override // com.google.zxing.oned.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.ITF);
    }
}