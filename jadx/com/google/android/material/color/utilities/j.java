package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: DynamicColor.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function<k, r6> f78884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function<k, Double> f78885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f78886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function<k, j> f78887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function<k, j> f78888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f78889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function<k, s6> f78890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function<k, Double> f78891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap<k, l> f78892j;

    public j(@androidx.annotation.o0 String str, @androidx.annotation.o0 Function<k, r6> function, @androidx.annotation.o0 Function<k, Double> function2, boolean z10, @androidx.annotation.q0 Function<k, j> function3, @androidx.annotation.q0 Function<k, j> function4, @androidx.annotation.q0 e eVar, @androidx.annotation.q0 Function<k, s6> function5) {
        this.f78892j = new HashMap<>();
        this.f78883a = str;
        this.f78884b = function;
        this.f78885c = function2;
        this.f78886d = z10;
        this.f78887e = function3;
        this.f78888f = function4;
        this.f78889g = eVar;
        this.f78890h = function5;
        this.f78891i = null;
    }

    public static /* synthetic */ r6 b(r6 r6Var, k kVar) {
        return r6Var;
    }

    public static double c(double d10) {
        if (!l(d10) || k(d10)) {
            return d10;
        }
        return 49.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double d(double d10, double d11) {
        double d12 = d.d(d10, d11);
        double dB = d.b(d10, d11);
        double dE = d.e(d12, d10);
        double dE2 = d.e(dB, d10);
        if (l(d10)) {
            return (dE >= d11 || dE >= dE2 || ((Math.abs(dE - dE2) > 0.1d ? 1 : (Math.abs(dE - dE2) == 0.1d ? 0 : -1)) < 0 && (dE > d11 ? 1 : (dE == d11 ? 0 : -1)) < 0 && (dE2 > d11 ? 1 : (dE2 == d11 ? 0 : -1)) < 0)) ? d12 : dB;
        }
        if (dE2 >= d11 || dE2 >= dE) {
        }
    }

    @androidx.annotation.o0
    public static j e(@androidx.annotation.o0 String str, int i10) {
        final l lVarB = l.b(i10);
        final r6 r6VarC = r6.c(i10);
        return f(str, new Function() { // from class: com.google.android.material.color.utilities.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return r6VarC;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(lVarB.e());
            }
        });
    }

    @androidx.annotation.o0
    public static j f(@androidx.annotation.o0 String str, @androidx.annotation.o0 Function<k, r6> function, @androidx.annotation.o0 Function<k, Double> function2) {
        return new j(str, function, function2, false, null, null, null, null);
    }

    @androidx.annotation.o0
    public static j g(@androidx.annotation.o0 String str, @androidx.annotation.o0 Function<k, r6> function, @androidx.annotation.o0 Function<k, Double> function2, boolean z10) {
        return new j(str, function, function2, z10, null, null, null, null);
    }

    public static boolean k(double d10) {
        return Math.round(d10) <= 49;
    }

    public static boolean l(double d10) {
        return Math.round(d10) < 60;
    }

    public int h(@androidx.annotation.o0 k kVar) {
        int iK = i(kVar).k();
        Function<k, Double> function = this.f78891i;
        if (function == null) {
            return iK;
        }
        return (u5.b(0, 255, (int) Math.round(function.apply(kVar).doubleValue() * 255.0d)) << 24) | (iK & 16777215);
    }

    @androidx.annotation.o0
    public l i(@androidx.annotation.o0 k kVar) {
        l lVar = this.f78892j.get(kVar);
        if (lVar != null) {
            return lVar;
        }
        l lVarE = this.f78884b.apply(kVar).e(j(kVar));
        if (this.f78892j.size() > 4) {
            this.f78892j.clear();
        }
        this.f78892j.put(kVar, lVarE);
        return lVarE;
    }

    public double j(@androidx.annotation.o0 k kVar) {
        double d10;
        double dMax;
        double dMin;
        boolean z10 = false;
        boolean z11 = kVar.f78897e < 0.0d;
        Function<k, s6> function = this.f78890h;
        if (function == null) {
            boolean z12 = z11;
            double dDoubleValue = this.f78885c.apply(kVar).doubleValue();
            Function<k, j> function2 = this.f78887e;
            if (function2 == null) {
                return dDoubleValue;
            }
            double dJ = function2.apply(kVar).j(kVar);
            double dA = this.f78889g.a(kVar.f78897e);
            if (d.e(dJ, dDoubleValue) < dA) {
                dDoubleValue = d(dJ, dA);
            }
            if (z12) {
                dDoubleValue = d(dJ, dA);
            }
            if (!this.f78886d || 50.0d > dDoubleValue || dDoubleValue >= 60.0d) {
                d10 = dDoubleValue;
            } else {
                d10 = 49.0d;
                if (d.e(49.0d, dJ) < dA) {
                    d10 = 60.0d;
                }
            }
            if (this.f78888f != null) {
                double dJ2 = this.f78887e.apply(kVar).j(kVar);
                double dJ3 = this.f78888f.apply(kVar).j(kVar);
                double dMax2 = Math.max(dJ2, dJ3);
                double dMin2 = Math.min(dJ2, dJ3);
                if (d.e(dMax2, d10) < dA || d.e(dMin2, d10) < dA) {
                    double dC = d.c(dMax2, dA);
                    double dA2 = d.a(dMin2, dA);
                    ArrayList arrayList = new ArrayList();
                    if (dC != -1.0d) {
                        arrayList.add(Double.valueOf(dC));
                    }
                    if (dA2 != -1.0d) {
                        arrayList.add(Double.valueOf(dA2));
                    }
                    if (l(dJ2) || l(dJ3)) {
                        if (dC == -1.0d) {
                            return 100.0d;
                        }
                        return dC;
                    }
                    if (arrayList.size() == 1) {
                        return ((Double) arrayList.get(0)).doubleValue();
                    }
                    if (dA2 == -1.0d) {
                        return 0.0d;
                    }
                    return dA2;
                }
            }
            return d10;
        }
        s6 s6VarApply = function.apply(kVar);
        j jVarC = s6VarApply.c();
        j jVarD = s6VarApply.d();
        double dA3 = s6VarApply.a();
        t6 t6VarB = s6VarApply.b();
        boolean zE = s6VarApply.e();
        double dJ4 = this.f78887e.apply(kVar).j(kVar);
        if (t6VarB == t6.NEARER || ((t6VarB == t6.LIGHTER && !kVar.f78896d) || (t6VarB == t6.DARKER && kVar.f78896d))) {
            z10 = true;
        }
        j jVar = z10 ? jVarC : jVarD;
        j jVar2 = z10 ? jVarD : jVarC;
        boolean zEquals = this.f78883a.equals(jVar.f78883a);
        double d11 = kVar.f78896d ? 1.0d : -1.0d;
        double dA4 = jVar.f78889g.a(kVar.f78897e);
        double dA5 = jVar2.f78889g.a(kVar.f78897e);
        double dDoubleValue2 = jVar.f78885c.apply(kVar).doubleValue();
        if (d.e(dJ4, dDoubleValue2) < dA4) {
            dDoubleValue2 = d(dJ4, dA4);
        }
        boolean z13 = z11;
        double dDoubleValue3 = jVar2.f78885c.apply(kVar).doubleValue();
        if (d.e(dJ4, dDoubleValue3) < dA5) {
            dDoubleValue3 = d(dJ4, dA5);
        }
        if (z13) {
            dDoubleValue2 = d(dJ4, dA4);
            dDoubleValue3 = d(dJ4, dA5);
        }
        if ((dDoubleValue3 - dDoubleValue2) * d11 < dA3) {
            double d12 = dA3 * d11;
            double dA6 = u5.a(0.0d, 100.0d, dDoubleValue2 + d12);
            if ((dA6 - dDoubleValue2) * d11 < dA3) {
                dDoubleValue2 = u5.a(0.0d, 100.0d, dA6 - d12);
            }
            dDoubleValue3 = dA6;
        }
        if (50.0d > dDoubleValue2 || dDoubleValue2 >= 60.0d) {
            if (50.0d > dDoubleValue3 || dDoubleValue3 >= 60.0d) {
                dMax = dDoubleValue3;
            } else if (!zE) {
                dMax = d11 > 0.0d ? 60.0d : 49.0d;
            } else if (d11 > 0.0d) {
                dMax = Math.max(dDoubleValue3, (dA3 * d11) + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dMin = Math.min(dDoubleValue3, (dA3 * d11) + 49.0d);
                dMax = dMin;
                dDoubleValue2 = 49.0d;
            }
        } else if (d11 > 0.0d) {
            dMax = Math.max(dDoubleValue3, (dA3 * d11) + 60.0d);
            dDoubleValue2 = 60.0d;
        } else {
            dMin = Math.min(dDoubleValue3, (dA3 * d11) + 49.0d);
            dMax = dMin;
            dDoubleValue2 = 49.0d;
        }
        return zEquals ? dDoubleValue2 : dMax;
    }

    public j(@androidx.annotation.o0 String str, @androidx.annotation.o0 Function<k, r6> function, @androidx.annotation.o0 Function<k, Double> function2, boolean z10, @androidx.annotation.q0 Function<k, j> function3, @androidx.annotation.q0 Function<k, j> function4, @androidx.annotation.q0 e eVar, @androidx.annotation.q0 Function<k, s6> function5, @androidx.annotation.q0 Function<k, Double> function6) {
        this.f78892j = new HashMap<>();
        this.f78883a = str;
        this.f78884b = function;
        this.f78885c = function2;
        this.f78886d = z10;
        this.f78887e = function3;
        this.f78888f = function4;
        this.f78889g = eVar;
        this.f78890h = function5;
        this.f78891i = function6;
    }
}