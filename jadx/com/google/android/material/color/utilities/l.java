package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Hct.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f78906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f78907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f78908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78909d;

    private l(int i10) {
        i(i10);
    }

    public static l a(double d10, double d11, double d12) {
        return new l(m.r(d10, d11, d12));
    }

    public static l b(int i10) {
        return new l(i10);
    }

    private void i(int i10) {
        this.f78909d = i10;
        b bVarC = b.c(i10, v6.f78971k);
        this.f78906a = bVarC.l();
        this.f78907b = bVarC.k();
        this.f78908c = c.o(i10);
    }

    public double c() {
        return this.f78907b;
    }

    public double d() {
        return this.f78906a;
    }

    public double e() {
        return this.f78908c;
    }

    public l f(v6 v6Var) {
        int i10 = this.f78909d;
        v6 v6Var2 = v6.f78971k;
        double[] dArrT = b.c(i10, v6Var2).t(v6Var, null);
        b bVarH = b.h(dArrT[0], dArrT[1], dArrT[2], v6Var2);
        return a(bVarH.l(), bVarH.k(), c.p(dArrT[1]));
    }

    public void g(double d10) {
        i(m.r(this.f78906a, d10, this.f78908c));
    }

    public void h(double d10) {
        i(m.r(d10, this.f78907b, this.f78908c));
    }

    public void j(double d10) {
        i(m.r(this.f78906a, this.f78907b, d10));
    }

    public int k() {
        return this.f78909d;
    }
}