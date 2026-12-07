package net.time4j.scale;

import androidx.media3.common.z;

/* JADX INFO: compiled from: TimeScale.java */
/* JADX INFO: loaded from: classes7.dex */
public enum f {
    POSIX,
    UTC,
    TAI,
    GPS,
    TT,
    UT;

    private static double a(int i10, double d10) {
        double d11;
        double d12;
        if (i10 < -2000 || i10 > 3000) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year out of range: ", i10));
        }
        if (i10 > 2050) {
            double d13 = (d10 - 1820.0d) / 100.0d;
            return b0.g.a(d13, 32.0d, d13, -20.0d);
        }
        if (i10 >= 2018) {
            double d14 = d10 - 2000.0d;
            d11 = ((0.012125d * d14) + 0.0533d) * d14;
            d12 = 64.16d;
        } else if (i10 >= 2005) {
            double d15 = d10 - 2000.0d;
            d11 = ((((((4.2060317E-5d * d15) - 0.00112745d) * d15) + 0.014201d) * d15) + 0.171417d) * d15;
            d12 = 63.5934d;
        } else if (i10 >= 1986) {
            double d16 = d10 - 2000.0d;
            d11 = ((((((((2.373599E-5d * d16) + 6.51814E-4d) * d16) + 0.0017275d) * d16) - 0.060374d) * d16) + 0.3345d) * d16;
            d12 = 63.86d;
        } else {
            if (i10 >= 1961) {
                double d17 = d10 - 1975.0d;
                return ((((0.0d - (d17 / 718.0d)) * d17) + 1.067d) * d17) + 45.45d;
            }
            if (i10 >= 1941) {
                double d18 = d10 - 1950.0d;
                d11 = ((((d18 / 2547.0d) + 0.0d) * d18) + 0.407d) * d18;
                d12 = 29.07d;
            } else if (i10 >= 1920) {
                double d19 = d10 - 1920.0d;
                d11 = ((((0.0020936d * d19) - 0.0761d) * d19) + 0.84493d) * d19;
                d12 = 21.2d;
            } else {
                if (i10 >= 1900) {
                    double d20 = d10 - 1900.0d;
                    return ((((((0.0061966d - (1.97E-4d * d20)) * d20) - 0.0598939d) * d20) + 1.494119d) * d20) - 2.79d;
                }
                if (i10 >= 1860) {
                    double d21 = d10 - 1860.0d;
                    d11 = ((((((((d21 / 233174.0d) - 4.473624E-4d) * d21) + 0.01680668d) * d21) - 0.251754d) * d21) + 0.5737d) * d21;
                    d12 = 7.62d;
                } else if (i10 >= 1800) {
                    d11 = ((((((((((((8.75E-10d * r12) - 1.699E-7d) * r12) + 1.21272E-5d) * r12) - 3.7436E-4d) * r12) + 0.0041116d) * r12) + 0.0068612d) * r12) - 0.332447d) * (d10 - 1800.0d);
                    d12 = 13.72d;
                } else if (i10 >= 1700) {
                    double d22 = d10 - 1700.0d;
                    d11 = ((((((d22 / 1174000.0d) + 1.3336E-4d) * d22) - 0.0059285d) * d22) + 0.1603d) * d22;
                    d12 = 8.83d;
                } else if (i10 >= 1600) {
                    d11 = ((((r12 / 7129.0d) - 0.01532d) * r12) - 0.9808d) * (d10 - 1600.0d);
                    d12 = 120.0d;
                } else if (i10 >= 500) {
                    d11 = ((((((((((0.0083572073d * r12) - 0.005050998d) * r12) - 0.8503463d) * r12) + 0.319781d) * r12) + 71.23472d) * r12) - 556.01d) * ((d10 - 1000.0d) / 100.0d);
                    d12 = 1574.2d;
                } else {
                    if (i10 < -500) {
                        double d23 = (d10 - 1820.0d) / 100.0d;
                        return b0.g.a(d23, 32.0d, d23, -20.0d);
                    }
                    d11 = ((((((((((0.0090316521d * r12) + 0.022174192d) * r12) - 0.1798452d) * r12) - 5.952053d) * r12) + 33.78311d) * r12) - 1014.41d) * (d10 / 100.0d);
                    d12 = 10583.6d;
                }
            }
        }
        return d11 + d12;
    }

    public static double b(int i10, int i11) {
        if (i11 < 1 || i11 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Month out of range: ", i11));
        }
        return a(i10, ((((double) i11) - 0.5d) / 12.0d) + ((double) i10));
    }

    public static double c(net.time4j.base.a aVar) {
        int iL = aVar.l();
        int i10 = net.time4j.base.b.e(iL) ? 366 : 365;
        int iU = aVar.u();
        int i11 = 1;
        int iD = 0;
        for (int i12 = 1; i12 < iU; i12++) {
            iD += net.time4j.base.b.d(iL, i12);
        }
        int iW = aVar.w() + iD;
        if (iW > i10) {
            throw new IllegalArgumentException(aVar.toString());
        }
        if (iL == -2001 && iW == 365) {
            iL = z.U2;
        } else {
            i11 = iW;
        }
        return a(iL, ((((double) i11) - 1.0d) / ((double) i10)) + ((double) iL));
    }
}