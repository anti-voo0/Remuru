package com.google.zxing.oned.rss;

import com.google.zxing.NotFoundException;
import com.google.zxing.oned.r;

/* JADX INFO: compiled from: AbstractRSSReader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f90905g = 0.2f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f90906h = 0.45f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f90907i = 0.7916667f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f90908j = 0.89285713f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f90910b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f90913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f90914f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f90909a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f90911c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f90912d = new float[4];

    protected a() {
        int[] iArr = new int[8];
        this.f90910b = iArr;
        this.f90913e = new int[iArr.length / 2];
        this.f90914f = new int[iArr.length / 2];
    }

    @Deprecated
    protected static int h(int[] iArr) {
        return h7.a.d(iArr);
    }

    protected static void i(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 < f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] - 1;
    }

    protected static void p(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 > f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] + 1;
    }

    protected static boolean q(int[] iArr) {
        float f10 = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f10 >= f90907i && f10 <= f90908j) {
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MIN_VALUE;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
                if (i12 < i10) {
                    i10 = i12;
                }
            }
            if (i11 < i10 * 10) {
                return true;
            }
        }
        return false;
    }

    protected static int r(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            if (r.e(iArr, iArr2[i10], f90906h) < 0.2f) {
                return i10;
            }
        }
        throw NotFoundException.a();
    }

    protected final int[] j() {
        return this.f90910b;
    }

    protected final int[] k() {
        return this.f90909a;
    }

    protected final int[] l() {
        return this.f90914f;
    }

    protected final float[] m() {
        return this.f90912d;
    }

    protected final int[] n() {
        return this.f90913e;
    }

    protected final float[] o() {
        return this.f90911c;
    }
}