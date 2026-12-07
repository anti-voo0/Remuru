package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Blend.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class a {
    private a() {
    }

    public static int a(int i10, int i11, double d10) {
        v6 v6Var = v6.f78971k;
        b bVarC = b.c(i10, v6Var);
        b bVarC2 = b.c(i11, v6Var);
        double dN = bVarC.n();
        double dI = bVarC.i();
        double dJ = bVarC.j();
        return b.g(b0.f.a(bVarC2.n(), dN, d10, dN), b0.f.a(bVarC2.i(), dI, d10, dI), b0.f.a(bVarC2.j(), dJ, d10, dJ), v6Var).s(v6Var);
    }

    public static int b(int i10, int i11) {
        l lVarB = l.b(i10);
        l lVarB2 = l.b(i11);
        double dMin = Math.min(u5.c(lVarB.d(), lVarB2.d()) * 0.5d, 15.0d);
        return l.a(u5.g((u5.f(lVarB.d(), lVarB2.d()) * dMin) + lVarB.d()), lVarB.c(), lVarB.e()).k();
    }

    public static int c(int i10, int i11, double d10) {
        int iA = a(i10, i11, d10);
        v6 v6Var = v6.f78971k;
        return l.a(b.c(iA, v6Var).l(), b.c(i10, v6Var).k(), c.o(i10)).k();
    }
}