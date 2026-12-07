package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: SchemeExpressive.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class f6 extends k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final double[] f78872l = {0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final double[] f78873m = {45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final double[] f78874n = {120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public f6(l lVar, boolean z10, double d10) {
        u6 u6Var = u6.EXPRESSIVE;
        r6 r6VarB = r6.b(u5.g(lVar.d() + 240.0d), 40.0d);
        double[] dArr = f78872l;
        super(lVar, u6Var, z10, d10, r6VarB, r6.b(k.L(lVar, dArr, f78873m), 24.0d), r6.b(k.L(lVar, dArr, f78874n), 32.0d), r6.b(u5.g(lVar.d() + 15.0d), 8.0d), r6.b(u5.g(lVar.d() + 15.0d), 12.0d));
    }
}