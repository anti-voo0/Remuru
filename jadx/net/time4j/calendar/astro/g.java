package net.time4j.calendar.astro;

import java.util.concurrent.TimeUnit;
import net.time4j.d0;
import net.time4j.n0;
import net.time4j.tz.p;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: MoonPhase.java */
/* JADX INFO: loaded from: classes7.dex */
public enum g {
    NEW_MOON(0),
    FIRST_QUARTER(90),
    FULL_MOON(w.f117711o3),
    LAST_QUARTER(270);

    private static final double MEAN_SYNODIC_MONTH = 29.530588861d;
    private final transient int phase;
    private static final int[] FACTORS = {100, 1000, 10000, 100000};
    private static final d0 ZERO_REF = n0.D0(2000, 1, 6, 18, 13, 42).b0(p.f114398k);
    private static final int[] W_NEW_FULL = {0, 1, 0, 0, 1, 1, 2, 0, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private static final int[] W_QUARTER = {0, 1, 1, 0, 0, 1, 2, 0, 0, 0, 1, 1, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private static final int[] X_NEW_FULL = {0, 1, 0, 0, -1, 1, 2, 0, 0, 1, 0, 1, 1, -1, 2, 0, 3, 1, 0, 1, -1, -1, 1, 0};
    private static final int[] X_QUARTER = {0, 1, 1, 0, 0, -1, 2, 0, 0, 0, -1, 1, 1, 2, 1, -1, 0, 1, -2, 1, 3, 0, -1, 1};
    private static final int[] Y_NEW_FULL = {1, 0, 2, 0, 1, 1, 0, 1, 1, 2, 3, 0, 0, 2, 1, 2, 0, 1, 2, 1, 1, 1, 3, 4};
    private static final int[] Y_QUARTER = {1, 0, 1, 2, 0, 1, 0, 1, 1, 3, 2, 0, 0, 1, 2, 1, 2, 1, 1, 1, 0, 2, 1, 3};
    private static final int[] Z_NEW_FULL = {0, 0, 0, 2, 0, 0, 0, -2, 2, 0, 0, 2, -2, 0, 0, -2, 0, -2, 2, 2, 2, -2, 0, 0};
    private static final int[] Z_QUARTER = {0, 0, 0, 0, 2, 0, 0, -2, 2, 0, 0, 2, -2, 0, 0, -2, 2, 2, 0, -2, 0, -2, 2, 0};
    private static final double[] V_NEW = {-0.4072d, 0.17241d, 0.01608d, 0.01039d, 0.00739d, -0.00514d, 0.00208d, -0.00111d, -5.7E-4d, 5.6E-4d, -4.2E-4d, 4.2E-4d, 3.8E-4d, -2.4E-4d, -7.0E-5d, 4.0E-5d, 4.0E-5d, 3.0E-5d, 3.0E-5d, -3.0E-5d, 3.0E-5d, -2.0E-5d, -2.0E-5d, 2.0E-5d};
    private static final double[] V_FULL = {-0.40614d, 0.17302d, 0.01614d, 0.01043d, 0.00734d, -0.00515d, 0.00209d, -0.00111d, -5.7E-4d, 5.6E-4d, -4.2E-4d, 4.2E-4d, 3.8E-4d, -2.4E-4d, -7.0E-5d, 4.0E-5d, 4.0E-5d, 3.0E-5d, 3.0E-5d, -3.0E-5d, 3.0E-5d, -2.0E-5d, -2.0E-5d, 2.0E-5d};
    private static final double[] V_QUARTER = {-0.62801d, 0.17172d, -0.01183d, 0.00862d, 0.00804d, 0.00454d, 0.00204d, -0.0018d, -7.0E-4d, -4.0E-4d, -3.4E-4d, 3.2E-4d, 3.2E-4d, -2.8E-4d, 2.7E-4d, -5.0E-5d, 4.0E-5d, -4.0E-5d, 4.0E-5d, 3.0E-5d, 3.0E-5d, 2.0E-5d, 2.0E-5d, -2.0E-5d};

    g(int i10) {
        this.phase = i10;
    }

    private static double e(double d10, double d11, double d12, double d13) {
        return (f(d13 * 2.0d) * 2.0E-5d) + (f(d12 + d11) * 2.0E-5d) + (((f(d12) * 2.6E-4d) + (0.00306d - ((d10 * 3.8E-4d) * f(d11)))) - (f(d12 - d11) * 2.0E-5d));
    }

    private static double f(double d10) {
        return Math.cos((d10 * 3.141592653589793d) / 180.0d);
    }

    private int g(d0 d0Var) {
        return net.time4j.base.c.g(Math.round((ZERO_REF.U(d0Var, TimeUnit.DAYS) / MEAN_SYNODIC_MONTH) - (((double) this.phase) / 360.0d)));
    }

    public static double h(d0 d0Var) {
        return i(d0Var, 0);
    }

    public static double i(d0 d0Var, int i10) {
        double dB = e.k(d0Var).b();
        double dM = h.m(dB);
        double dK = h.k(dB);
        double dJ = h.j(dB);
        double d10 = dM * 2.0d;
        double dF = (f((((((m(dK) * 2.1d) + ((180.0d - dM) - (m(dJ) * 6.289d))) - (m(d10 - dJ) * 1.274d)) - (m(d10) * 0.658d)) - (m(dJ * 2.0d) * 0.214d)) - (m(dM) * 0.11d)) + 1.0d) / 2.0d;
        double d11 = FACTORS[i10];
        double d12 = dF * d11;
        if (d11 - d12 <= 0.5d) {
            return 1.0d;
        }
        return Math.floor(d12) / d11;
    }

    public static int j() {
        return 12379;
    }

    public static int k() {
        return -49473;
    }

    private double l(double d10, double d11, double d12, double d13) {
        g gVar = NEW_MOON;
        double[] dArr = this == gVar ? V_NEW : this == FULL_MOON ? V_FULL : V_QUARTER;
        int[] iArr = (this == gVar || this == FULL_MOON) ? W_NEW_FULL : W_QUARTER;
        int[] iArr2 = (this == gVar || this == FULL_MOON) ? X_NEW_FULL : X_QUARTER;
        int[] iArr3 = (this == gVar || this == FULL_MOON) ? Y_NEW_FULL : Y_QUARTER;
        int[] iArr4 = (this == gVar || this == FULL_MOON) ? Z_NEW_FULL : Z_QUARTER;
        double dM = 0.0d;
        for (int i10 = 23; i10 >= 0; i10--) {
            double d14 = dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                d14 *= d10;
            } else if (i11 == 2) {
                d14 *= d10;
                d14 *= d10;
            }
            dM += d14 * m((((double) iArr4[i10]) * d13) + (((double) iArr3[i10]) * d12) + (((double) iArr2[i10]) * d11));
        }
        return dM;
    }

    private static double m(double d10) {
        return Math.sin((d10 * 3.141592653589793d) / 180.0d);
    }

    public d0 a(d0 d0Var) {
        int iG = g(d0Var);
        d0 d0VarB = b(iG);
        int i10 = iG;
        while (!d0VarB.n(d0Var)) {
            i10++;
            d0VarB = b(i10);
        }
        if (i10 <= iG) {
            while (true) {
                i10--;
                d0 d0VarB2 = b(i10);
                if (!d0VarB2.n(d0Var)) {
                    break;
                }
                d0VarB = d0VarB2;
            }
        }
        return d0VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d0 b(int i10) {
        double d10 = (((double) this.phase) / 360.0d) + ((double) i10);
        double d11 = d10 / 1236.85d;
        double d12 = d11 * d11;
        double d13 = 1.0d - (((7.4E-6d * d11) + 0.002516d) * d11);
        double d14 = ((29.1053567d * d10) + 2.5534d) - (((1.1E-7d * d11) + 1.4E-6d) * d12);
        double d15 = ((((1.238E-5d - (5.8E-8d * d11)) * d11) + 0.0107582d) * d12) + (385.81693528d * d10) + 201.5643d;
        double d16 = (((((1.1E-8d * d11) - 2.27E-6d) * d11) - 0.0016118d) * d12) + (390.67050284d * d10) + 160.7108d;
        double dSin = (((((((7.3E-10d * d11) - 1.5E-7d) * d11) + 1.5437E-4d) * d12) + ((MEAN_SYNODIC_MONTH * d10) + 2451550.09766d)) - (Math.sin(Math.toRadians((((2.15E-6d * d11) + 0.0020672d) * d12) + (124.7746d - (1.56375588d * d10)))) * 1.7E-4d)) + l(d13, d14, d15, d16);
        if (this == FIRST_QUARTER) {
            dSin += e(d13, d14, d15, d16);
        } else if (this == LAST_QUARTER) {
            dSin -= e(d13, d14, d15, d16);
        }
        double[] dArr = {((0.107408d * d10) + 299.77d) - (d12 * 0.009173d), 3.25E-4d, (0.016321d * d10) + 251.88d, 1.65E-4d, (26.651886d * d10) + 251.83d, 1.64E-4d, (36.412478d * d10) + 349.42d, 1.26E-4d, (18.206239d * d10) + 84.66d, 1.1E-4d, (53.303771d * d10) + 141.74d, 6.2E-5d, (2.453732d * d10) + 207.14d, 6.0E-5d, (7.30686d * d10) + 154.84d, 5.6E-5d, (27.261239d * d10) + 34.52d, 4.7E-5d, (0.121824d * d10) + 207.19d, 4.2E-5d, (1.844379d * d10) + 291.34d, 4.0E-5d, (24.198154d * d10) + 161.72d, 3.7E-5d, (25.513099d * d10) + 239.56d, 3.5E-5d, (d10 * 3.592518d) + 331.55d, 2.3E-5d};
        for (int i11 = 0; i11 < 28; i11 += 2) {
            dSin = (Math.sin(Math.toRadians(dArr[i11])) * dArr[i11 + 1]) + dSin;
        }
        return (d0) e.j(dSin).s().J(d0.f113425v, TimeUnit.SECONDS);
    }

    public d0 c(d0 d0Var) {
        int iG = g(d0Var);
        d0 d0VarB = b(iG);
        int i10 = iG;
        while (d0VarB.h(d0Var)) {
            i10++;
            d0VarB = b(i10);
        }
        if (i10 <= iG) {
            while (true) {
                i10--;
                d0 d0VarB2 = b(i10);
                if (d0VarB2.h(d0Var)) {
                    break;
                }
                d0VarB = d0VarB2;
            }
        }
        return d0VarB;
    }

    public d0 d(d0 d0Var) {
        int iG = g(d0Var);
        d0 d0VarB = b(iG);
        int i10 = iG;
        while (!d0VarB.h(d0Var)) {
            i10--;
            d0VarB = b(i10);
        }
        if (i10 >= iG) {
            while (d0VarB.S(29L, TimeUnit.DAYS).h(d0Var)) {
                i10++;
                d0 d0VarB2 = b(i10);
                if (!d0VarB2.h(d0Var)) {
                    break;
                }
                d0VarB = d0VarB2;
            }
        }
        return d0VarB;
    }
}