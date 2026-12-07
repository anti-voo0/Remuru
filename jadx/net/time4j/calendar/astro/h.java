package net.time4j.calendar.astro;

import androidx.appcompat.app.x;
import androidx.constraintlayout.core.motion.utils.v;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import net.time4j.calendar.astro.n;
import net.time4j.d0;
import net.time4j.l0;
import net.time4j.tz.p;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: MoonPosition.java */
/* JADX INFO: loaded from: classes7.dex */
public class h implements c, Serializable {
    private static final long serialVersionUID = 5736859564589473324L;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f113051v = 1000000;
    private final double azimuth;
    private final double declination;
    private final double distance;
    private final double elevation;
    private final double rightAscension;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f113030a = {0, 2, 2, 0, 0, 0, 2, 2, 2, 2, 0, 1, 0, 2, 0, 0, 4, 0, 4, 2, 2, 1, 1, 2, 2, 4, 2, 0, 2, 2, 1, 2, 0, 0, 2, 2, 2, 4, 0, 3, 2, 4, 0, 2, 2, 2, 4, 0, 4, 1, 2, 0, 1, 3, 4, 2, 0, 1, 2, 2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f113031b = {0, 0, 0, 0, 1, 0, 0, -1, 0, -1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, -1, 0, 0, 0, 1, 0, -1, 0, -2, 1, 2, -2, 0, 0, -1, 0, 0, 1, -1, 2, 2, 1, -1, 0, 0, -1, 0, 1, 0, 1, 0, 0, -1, 2, 1, 0, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f113032c = {1, -1, 0, 2, 0, 0, -2, -1, 1, 0, -1, 0, 1, 0, 1, 1, -1, 3, -2, -1, 0, -1, 0, 1, 2, 0, -3, -2, -1, -2, 1, 0, 2, 0, -1, 1, 0, -1, 2, -1, 1, -2, -1, -1, -2, 0, 1, 4, 0, -2, 0, 2, 1, -2, -3, 2, 1, -1, 3, -1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f113033d = {0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, -2, 2, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, -2, 2, 0, 2, 0, 0, 0, 0, 0, 0, -2, 0, 0, 0, 0, -2, -2, 0, 0, 0, 0, 0, 0, 0, -2};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f113034e = {6288774, 1274027, 658314, 213618, -185116, -114332, 58793, 57066, 53322, 45758, -40923, -34720, -30383, 15327, -12528, 10980, 10675, 10034, 8548, -7888, -6766, -5163, 4987, 4036, 3994, 3861, 3665, -2689, -2602, 2390, -2348, 2236, -2120, -2069, 2048, -1773, -1595, 1215, -1110, -892, -810, 759, -713, -700, 691, 596, 549, 537, 520, -487, -399, -381, 351, -340, 330, 327, -323, 299, 294, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f113035f = {-20905355, -3699111, -2955968, -569925, 48888, -3149, 246158, -152138, -170733, -204586, -129620, 108743, 104755, 10321, 0, 79661, -34782, -23210, -21636, 24208, 30824, -8379, -16675, -12831, -10445, -11650, 14403, -7003, 0, 10056, 6322, -9884, 5751, 0, -4950, 4130, 0, -3958, 0, 3258, 2616, -1897, -2117, 2354, 0, 0, -1423, -1117, -1571, -1739, 0, -4421, 0, 0, 0, 0, 1165, 0, 0, 8752};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f113036g = {0, 0, 0, 2, 2, 2, 2, 0, 2, 0, 2, 2, 2, 2, 2, 2, 2, 0, 4, 0, 0, 0, 1, 0, 0, 0, 1, 0, 4, 4, 0, 4, 2, 2, 2, 2, 0, 2, 2, 2, 2, 4, 2, 2, 0, 2, 1, 1, 0, 2, 1, 2, 0, 4, 4, 1, 4, 1, 4, 2};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f113037h = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, -1, -1, -1, 1, 0, 1, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 1, 1, 0, -1, -2, 0, 1, 1, 1, 1, 1, 0, -1, 1, 0, -1, 0, 0, 0, -1, -2};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f113038i = {0, 1, 1, 0, -1, -1, 0, 2, 1, 2, 0, -2, 1, 0, -1, 0, -1, -1, -1, 0, 0, -1, 0, 1, 1, 0, 0, 3, 0, -1, 1, -2, 0, 2, 1, -2, 3, 2, -3, -1, 0, 0, 1, 0, 1, 1, 0, 0, -2, -1, 1, -2, 2, -2, -1, 1, 1, -1, 0, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f113039j = {1, 1, -1, -1, 1, -1, 1, 1, -1, -1, -1, -1, 1, -1, 1, 1, -1, -1, -1, 1, 3, 1, 1, 1, -1, -1, -1, 1, -1, 1, -3, 1, -3, -1, -1, 1, -1, 1, -1, 1, 1, 1, 1, -1, 3, -1, -1, 1, -1, -1, 1, -1, 1, -1, -1, -1, -1, -1, -1, 1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f113040k = {5128122, 280602, 277693, 173237, 55413, 46271, 32573, 17198, 9266, 8822, 8216, 4324, 4200, -3359, 2463, 2211, 2065, -1870, 1828, -1794, -1749, -1565, -1491, -1475, -1410, -1344, -1335, 1107, 1021, 833, 777, 671, v.e.f39444w, 596, 491, -451, 439, 422, 421, -366, -351, 331, 315, 302, -283, -229, 223, 223, -220, -220, -185, w.f117716p3, -177, 176, w.f117641a3, -164, 132, -119, w.f117645b2, w.T1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f113041l = {2, 4, 6, 8, 2, 0, 10, 4, 6, 12, 1, 8, 14, 0, 3, 10, 16, 12, 5, 2, 18, 14, 7, 2, 20, 1, 16, 4, 9, 4, 2, 4, 6, 22, 18, 6, 11, 8, 4, 6, 3, 5, 13, 20, 3, 4, 1, 22, 0, 6, 2, 0, 0, 2, 0, 2, 24, 4, 2, 1};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f113042m = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, -2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, -2, -2, 0, 2, 4, 2, -2, 0, -4, 0, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f113043n = {0, 0, 0, 0, -1, 1, 0, -1, -1, 0, 0, -1, 0, 0, 0, -1, 0, -1, 0, 0, 0, -1, 0, 1, 0, 1, -1, 1, 0, 0, -2, -2, -2, 0, -1, 1, 0, 1, 0, 0, 1, 1, 0, -1, 2, -2, 2, -1, 0, 0, 1, 2, -1, 0, -2, 2, 0, 0, 2, -1};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final double[] f113044o = {-1.6769d, 0.4589d, -0.1856d, 0.0883d, -0.0773d, 0.0502d, -0.046d, 0.0422d, -0.0256d, 0.0253d, 0.0237d, 0.0162d, -0.0145d, 0.0129d, -0.0112d, -0.0104d, 0.0086d, 0.0069d, 0.0066d, -0.0053d, -0.0052d, -0.0046d, -0.0041d, 0.004d, 0.0032d, -0.0032d, 0.0031d, -0.0029d, 0.0027d, 0.0027d, -0.0027d, 0.0024d, -0.0021d, -0.0021d, -0.0021d, 0.0019d, -0.0018d, -0.0014d, -0.0014d, -0.0014d, 0.0014d, -0.0014d, 0.0013d, 0.0013d, 0.0011d, -0.0011d, -0.001d, -9.0E-4d, -8.0E-4d, 8.0E-4d, 8.0E-4d, 7.0E-4d, 7.0E-4d, 7.0E-4d, -6.0E-4d, -6.0E-4d, 6.0E-4d, 5.0E-4d, 5.0E-4d, -4.0E-4d};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final double[] f113045p = {0.0d, 0.0d, 0.0d, 0.0d, 1.9E-4d, -1.3E-4d, 0.0d, -1.1E-4d};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f113046q = {2, 4, 0, 2, 0, 1, 6, 4, 2, 1, 8, 6, 2, 2, 3, 4, 8, 4, 10, 3, 0, 2, 2, 6, 6, 10, 5, 4, 0, 12, 2, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f113047r = {0, 0, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, -2, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, -2, 2, 0, 2, 0};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f113048s = {0, 0, 1, -1, 0, 0, 0, -1, 0, 1, 0, -1, 0, -2, 0, 0, -1, -2, 0, 1, 2, 1, 2, 0, -2, -1, 0, 0, 1, 0, -1, -1};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final double[] f113049t = {0.4392d, 0.0684d, 0.0456d, 0.0426d, 0.0212d, -0.0189d, 0.0144d, 0.0113d, 0.0047d, 0.0036d, 0.0035d, 0.0034d, -0.0034d, 0.0022d, -0.0017d, 0.0013d, 0.0011d, 0.001d, 9.0E-4d, 7.0E-4d, 6.0E-4d, 5.0E-4d, 5.0E-4d, 4.0E-4d, 4.0E-4d, 4.0E-4d, -4.0E-4d, -4.0E-4d, 3.0E-4d, 3.0E-4d, 3.0E-4d, -3.0E-4d};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final double[] f113050u = {0.0d, 0.0d, -1.1E-4d, -1.1E-4d};

    private h(double d10, double d11, double d12, double d13, double d14) {
        this.rightAscension = d10;
        this.declination = d11;
        this.azimuth = d12;
        this.elevation = d13;
        this.distance = d14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d0 c(d0 d0Var, boolean z10) {
        d0 d0Var2 = (d0) d0Var.J(d0.f113425v, TimeUnit.MINUTES);
        l0 l0VarK0 = d0Var2.o1(p.f114398k).K0();
        int iFloor = (int) Math.floor((((l0VarK0.j1() / ((double) l0VarK0.s1())) + ((double) l0VarK0.l())) - 1999.97d) * 13.2555d);
        d0 d0VarF = f(iFloor, z10);
        while (!d0VarF.n(d0Var2)) {
            iFloor++;
            d0VarF = f(iFloor, z10);
        }
        return d0VarF;
    }

    public static h d(d0 d0Var, d dVar) {
        double[] dArrE = e(e.k(d0Var).b());
        double radians = Math.toRadians(dArrE[2]);
        double radians2 = Math.toRadians(dArrE[3]);
        double d10 = dArrE[4];
        double radians3 = Math.toRadians(dVar.getLatitude());
        double radians4 = Math.toRadians(dVar.getLongitude());
        double dCos = Math.cos(radians3);
        double dSin = Math.sin(radians3);
        int iA = dVar.a();
        double dC = e.n(d0Var).c();
        double dCos2 = Math.cos(Math.toRadians(dArrE[1])) * dArrE[0];
        double radians5 = ((Math.toRadians(dCos2) + a.b(dC)) + radians4) - radians;
        double degrees = Math.toDegrees(Math.asin((Math.cos(radians5) * Math.cos(radians2) * dCos) + (Math.sin(radians2) * dSin)));
        if (degrees >= (-0.5d) - k.TIME4J.b(dVar.getLatitude(), iA)) {
            double degrees2 = Math.toDegrees(Math.asin(6378.14d / d10));
            degrees = (degrees - degrees2) + ((a.d(iA) * a.a(degrees)) / 60.0d);
        }
        double d11 = degrees;
        return new h(dArrE[2], dArrE[3], Math.toDegrees(Math.atan2(Math.sin(radians5), (Math.cos(radians5) * dSin) - (Math.tan(radians2) * dCos))) + 180.0d, d11, d10);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static double[] e(double d10) {
        double d11;
        double d12;
        double dN = n(d10);
        double dM = m(d10);
        double dK = k(d10);
        double dJ = j(d10);
        double dL = l(d10);
        double d13 = 1.0d - (((7.4E-6d * d10) + 0.002516d) * d10);
        double d14 = d13 * d13;
        int length = f113030a.length - 1;
        double dSin = 0.0d;
        double dA = 0.0d;
        double dCos = 0.0d;
        while (length >= 0) {
            int i10 = f113031b[length];
            double d15 = dN;
            if (i10 == -2) {
                d12 = d14;
            } else if (i10 == -1 || i10 == 1) {
                d12 = d13;
            } else if (i10 != 2) {
                d12 = 1.0d;
            }
            double d16 = d12;
            double radians = Math.toRadians((((double) f113033d[length]) * dL) + (((double) f113032c[length]) * dJ) + (((double) i10) * dK) + (((double) f113030a[length]) * dM));
            dA = x.a(radians, ((double) f113034e[length]) * d16, dA);
            dCos = (Math.cos(radians) * ((double) f113035f[length]) * d16) + dCos;
            length--;
            dN = d15;
        }
        double d17 = dN;
        int i11 = 1;
        int length2 = f113036g.length - 1;
        while (length2 >= 0) {
            int i12 = f113037h[length2];
            if (i12 != -2) {
                if (i12 == -1 || i12 == i11) {
                    d11 = d13;
                } else if (i12 != 2) {
                    d11 = 1.0d;
                }
                int i13 = length2;
                dSin = (Math.sin(Math.toRadians((((double) f113039j[i13]) * dL) + (((double) f113038i[i13]) * dJ) + (((double) i12) * dK) + (((double) f113036g[length2]) * dM))) * ((double) f113040k[i13]) * d11) + dSin;
                length2 = i13 - 1;
                i11 = 1;
            }
            d11 = d14;
            int i132 = length2;
            dSin = (Math.sin(Math.toRadians((((double) f113039j[i132]) * dL) + (((double) f113038i[i132]) * dJ) + (((double) i12) * dK) + (((double) f113036g[length2]) * dM))) * ((double) f113040k[i132]) * d11) + dSin;
            length2 = i132 - 1;
            i11 = 1;
        }
        double d18 = (131.849d * d10) + 119.75d;
        double dSin2 = (Math.sin(Math.toRadians((479264.29d * d10) + 53.09d)) * 318.0d) + (Math.sin(Math.toRadians(d17 - dL)) * 1962.0d) + (Math.sin(Math.toRadians(d18)) * 3958.0d) + dA;
        double dSin3 = (((Math.sin(Math.toRadians(d17 - dJ)) * 127.0d) + ((Math.sin(Math.toRadians(d18 + dL)) * 175.0d) + ((Math.sin(Math.toRadians(d18 - dL)) * 175.0d) + ((Math.sin(Math.toRadians((481266.484d * d10) + 313.45d)) * 382.0d) + (Math.sin(Math.toRadians(d17)) * (-2235.0d)))))) - (Math.sin(Math.toRadians(d17 + dJ)) * 115.0d)) + dSin;
        double[] dArr = {0.0d, dL, a.e(Math.toDegrees(dAtan2)), Math.toDegrees(dAsin), (dCos / 1000.0d) + 385000.56d};
        k.m(d10, dArr);
        double dL2 = k.l(d10) + dArr[1];
        double radians2 = Math.toRadians(dL2);
        double radians3 = Math.toRadians((dSin2 / 1000000.0d) + d17 + dArr[0]);
        double radians4 = Math.toRadians(dSin3 / 1000000.0d);
        double dAtan2 = Math.atan2((Math.cos(radians2) * Math.sin(radians3)) - (Math.sin(radians2) * Math.tan(radians4)), Math.cos(radians3));
        double dAsin = Math.asin(x.a(radians3, Math.sin(radians2) * Math.cos(radians4), Math.cos(radians2) * Math.sin(radians4)));
        return dArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d0 f(int i10, boolean z10) {
        double d10 = ((double) i10) + (z10 ? -0.5d : 0.0d);
        double d11 = d10 / 1325.55d;
        double d12 = d11 * d11;
        double d13 = (((((5.2E-9d * d11) - 1.098E-6d) * d11) - 6.691E-4d) * d12) + (27.55454989d * d10) + 2451534.6698d;
        double dU = u((((((5.5E-8d * d11) - 1.156E-5d) * d11) - 0.0100383d) * d12) + (335.9106046d * d10) + 171.9179d);
        double dU2 = u((((-8.13E-4d) - (1.0E-6d * d11)) * d12) + (27.1577721d * d10) + 347.3477d);
        double dU3 = u((((-0.0125053d) - (1.48E-5d * d11)) * d12) + (d10 * 364.5287911d) + 316.6109d);
        int[] iArr = z10 ? f113046q : f113041l;
        int[] iArr2 = z10 ? f113048s : f113043n;
        int[] iArr3 = z10 ? f113047r : f113042m;
        double[] dArr = z10 ? f113049t : f113044o;
        double[] dArr2 = z10 ? f113050u : f113045p;
        int length = iArr.length - 1;
        double dSin = 0.0d;
        while (length >= 0) {
            double d14 = dU3;
            double d15 = (((double) iArr3[length]) * d14) + (((double) iArr2[length]) * dU2) + (((double) iArr[length]) * dU);
            double d16 = dArr[length];
            if (length < dArr2.length) {
                d16 = (dArr2[length] * d11) + d16;
            }
            dSin = (Math.sin(Math.toRadians(d15)) * d16) + dSin;
            length--;
            dU3 = d14;
        }
        return (d0) e.j(d13 + dSin).s().J(d0.f113425v, TimeUnit.MINUTES);
    }

    static double j(double d10) {
        return u(((((((1.4347408140719379E-5d - (6.797172376291463E-8d * d10)) * d10) + 0.0087414d) * d10) + 477198.8675055d) * d10) + 134.9633964d);
    }

    static double k(double d10) {
        return u((((((4.083299305839118E-8d * d10) - 1.536E-4d) * d10) + 35999.0502909d) * d10) + 357.5291092d);
    }

    static double l(double d10) {
        return u((((((((1.1583324645839848E-9d * d10) - 2.8360748723766307E-7d) * d10) - 0.0036539d) * d10) + 483202.0175233d) * d10) + 93.272095d);
    }

    static double m(double d10) {
        return u(((((((1.8319447192361523E-6d - (8.844469995135542E-9d * d10)) * d10) - 0.0018819d) * d10) + 445267.1114034d) * d10) + 297.8501921d);
    }

    static double n(double d10) {
        return u(((((((((-1.5338834862103876E-8d) * d10) + 1.855835023689734E-6d) * d10) - 0.0015786d) * d10) + 481267.88123421d) * d10) + 218.3164477d);
    }

    private static int o(double d10) {
        long jDoubleToLongBits = Double.doubleToLongBits(d10);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public static n.a p(n nVar) {
        return n.a.g('L', nVar);
    }

    public static d0 q(d0 d0Var) {
        return c(d0Var, true);
    }

    public static d0 r(d0 d0Var) {
        return c(d0Var, false);
    }

    public static n.a s(n nVar) {
        return n.a.h('L', nVar);
    }

    static double t(double d10) {
        double d11;
        double d12 = (d10 - 2451545.0d) / 36525.0d;
        double dN = n(d12);
        double dM = m(d12);
        double dK = k(d12);
        double dJ = j(d12);
        double dL = l(d12);
        double d13 = 1.0d - (((7.4E-6d * d12) + 0.002516d) * d12);
        double d14 = d13 * d13;
        int length = f113030a.length - 1;
        double dA = 0.0d;
        while (length >= 0) {
            int i10 = f113031b[length];
            double d15 = dN;
            if (i10 != -2) {
                if (i10 == -1 || i10 == 1) {
                    d11 = d13;
                } else if (i10 != 2) {
                    d11 = 1.0d;
                }
                dA = x.a(Math.toRadians((((double) f113033d[length]) * dL) + (((double) f113032c[length]) * dJ) + (((double) i10) * dK) + (((double) f113030a[length]) * dM)), ((double) f113034e[length]) * d11, dA);
                length--;
                dN = d15;
            }
            d11 = d14;
            dA = x.a(Math.toRadians((((double) f113033d[length]) * dL) + (((double) f113032c[length]) * dJ) + (((double) i10) * dK) + (((double) f113030a[length]) * dM)), ((double) f113034e[length]) * d11, dA);
            length--;
            dN = d15;
        }
        double d16 = dN;
        double dSin = (Math.sin(Math.toRadians((479264.29d * d12) + 53.09d)) * 318.0d) + (Math.sin(Math.toRadians(d16 - dL)) * 1962.0d) + (Math.sin(Math.toRadians((131.849d * d12) + 119.75d)) * 3958.0d) + dA;
        double[] dArr = new double[5];
        k.m(d12, dArr);
        return a.e((dSin / 1000000.0d) + d16 + dArr[0]);
    }

    private static double u(double d10) {
        return d10 - (Math.floor(d10 / 360.0d) * 360.0d);
    }

    @Override // net.time4j.calendar.astro.c
    public double a() {
        return this.rightAscension;
    }

    @Override // net.time4j.calendar.astro.c
    public double b() {
        return this.declination;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.rightAscension == hVar.rightAscension && this.declination == hVar.declination && this.azimuth == hVar.azimuth && this.elevation == hVar.elevation && this.distance == hVar.distance) {
                return true;
            }
        }
        return false;
    }

    public double g() {
        return this.azimuth;
    }

    public double h() {
        return this.distance;
    }

    public int hashCode() {
        return (o(this.distance) * 37) + (o(this.declination) * 31) + o(this.rightAscension);
    }

    public double i() {
        return this.elevation;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(100, "moon-position[ra=");
        sbA.append(this.rightAscension);
        sbA.append(",decl=");
        sbA.append(this.declination);
        sbA.append(",azimuth=");
        sbA.append(this.azimuth);
        sbA.append(",elevation=");
        sbA.append(this.elevation);
        sbA.append(",distance=");
        sbA.append(this.distance);
        sbA.append(']');
        return sbA.toString();
    }
}