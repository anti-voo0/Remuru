package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: PointProviderLab.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class w5 implements v5 {
    @Override // com.google.android.material.color.utilities.v5
    public int a(double[] dArr) {
        return c.b(dArr[0], dArr[1], dArr[2]);
    }

    @Override // com.google.android.material.color.utilities.v5
    public double b(double[] dArr, double[] dArr2) {
        double d10 = dArr[0] - dArr2[0];
        double d11 = dArr[1] - dArr2[1];
        double d12 = dArr[2] - dArr2[2];
        return (d12 * d12) + (d11 * d11) + (d10 * d10);
    }

    @Override // com.google.android.material.color.utilities.v5
    public double[] c(int i10) {
        double[] dArrL = c.l(i10);
        return new double[]{dArrL[0], dArrL[1], dArrL[2]};
    }
}