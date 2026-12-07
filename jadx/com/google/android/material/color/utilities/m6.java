package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: SchemeVibrant.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class m6 extends k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final double[] f78919l = {0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final double[] f78920m = {18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final double[] f78921n = {35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public m6(l lVar, boolean z10, double d10) {
        u6 u6Var = u6.VIBRANT;
        r6 r6VarB = r6.b(lVar.d(), 200.0d);
        double[] dArr = f78919l;
        super(lVar, u6Var, z10, d10, r6VarB, r6.b(k.L(lVar, dArr, f78920m), 24.0d), r6.b(k.L(lVar, dArr, f78921n), 32.0d), r6.b(lVar.d(), 10.0d), r6.b(lVar.d(), 12.0d));
    }
}