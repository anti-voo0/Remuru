package net.time4j.calendar.astro;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;
import net.time4j.calendar.astro.j;
import net.time4j.d0;
import net.time4j.engine.b0;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import net.time4j.tz.p;
import org.objectweb.asm.w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StdSolarCalculator.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k implements j.p {
    private static final /* synthetic */ k[] $VALUES;
    public static final k CC;
    private static final int[] DG_X;
    private static final double[] DG_Y;
    private static final double[] DG_Z;
    private static final double EQUATORIAL_RADIUS = 6378137.0d;
    private static final int MEAN_EARTH_RADIUS = 6372000;
    public static final k NOAA;
    private static final double POLAR_RADIUS = 6356752.3d;
    public static final k SIMPLE;
    private static final double[][] TABLE_22A;
    public static final k TIME4J;

    /* JADX INFO: compiled from: StdSolarCalculator.java */
    enum a extends k {
        a(String str, int i10) {
            super(str, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private d0 p(net.time4j.engine.h hVar, double d10, double d11, double d12, boolean z10) {
            l0 l0VarS = j.S(hVar);
            double d13 = d11 / 15.0d;
            double dJ1 = ((((double) (z10 ? 6 : 18)) - d13) / 24.0d) + ((double) l0VarS.j1());
            double dR = r(dJ1);
            double dE = net.time4j.calendar.astro.a.e(Math.toDegrees(Math.atan(Math.tan(Math.toRadians(dR)) * 0.91764d)));
            double dFloor = (((Math.floor(dR / 90.0d) * 90.0d) - (Math.floor(dE / 90.0d) * 90.0d)) + dE) / 15.0d;
            double dSin = Math.sin(Math.toRadians(dR)) * 0.39782d;
            double dCos = Math.cos(Math.asin(dSin));
            double radians = Math.toRadians(d10);
            double dCos2 = (Math.cos(Math.toRadians(d12)) - (Math.sin(radians) * dSin)) / (Math.cos(radians) * dCos);
            if (Double.compare(dCos2, 1.0d) > 0 || Double.compare(dCos2, -1.0d) < 0) {
                return null;
            }
            double degrees = Math.toDegrees(Math.acos(dCos2));
            if (z10) {
                degrees = 360.0d - degrees;
            }
            double d14 = (((degrees / 15.0d) + dFloor) - (dJ1 * 0.06571d)) - 6.622d;
            if (Double.compare(0.0d, d14) > 0) {
                d14 += 24.0d;
            } else if (Double.compare(24.0d, d14) <= 0) {
                d14 -= 24.0d;
            }
            long jLongValue = (((Long) l0VarS.v(b0.UTC)).longValue() * 86400) + ((long) ((int) Math.floor((d14 - d13) * 3600.0d)));
            net.time4j.scale.f fVar = net.time4j.scale.f.UT;
            if (!net.time4j.scale.d.v0().U0()) {
                jLongValue += 63072000;
                fVar = net.time4j.scale.f.POSIX;
            }
            return (d0) d0.b1(Math.round(jLongValue / 60.0d) * 60, fVar).J(d0.f113425v, TimeUnit.MINUTES);
        }

        private double q(double d10) {
            n0 n0VarO1 = e.j(d10).s().o1(p.f114398k);
            return (((double) ((Integer) n0VarO1.k0().v(m0.C)).intValue()) / 86400.0d) + ((double) n0VarO1.i0().j1());
        }

        private double r(double d10) {
            double d11 = (d10 * 0.9856d) - 3.289d;
            return net.time4j.calendar.astro.a.e((Math.sin(Math.toRadians(d11) * 2.0d) * 0.02d) + (Math.sin(Math.toRadians(d11)) * 1.916d) + d11 + 282.634d);
        }

        @Override // net.time4j.calendar.astro.j.p
        public d0 a(net.time4j.engine.h hVar, double d10, double d11, double d12) {
            return p(hVar, d10, d11, d12, true);
        }

        @Override // net.time4j.calendar.astro.j.p
        public double b(double d10, int i10) {
            return 0.0d;
        }

        @Override // net.time4j.calendar.astro.j.p
        public double c(double d10) {
            double dQ = q(d10);
            return ((Math.sin(Math.toRadians((0.9856d * dQ) - 3.8d)) * (-7.66d)) - (Math.sin(Math.toRadians((dQ * 1.9712d) + 17.96d)) * 9.78d)) * 60.0d;
        }

        @Override // net.time4j.calendar.astro.j.p
        public d0 d(net.time4j.engine.h hVar, double d10, double d11, double d12) {
            return p(hVar, d10, d11, d12, false);
        }

        @Override // net.time4j.calendar.astro.j.p
        public double e(double d10, int i10) {
            return 90.83333333333333d;
        }

        @Override // net.time4j.calendar.astro.k
        public double k(double d10) {
            return Math.toDegrees(Math.asin(Math.sin(Math.toRadians(r(q(d10)))) * 0.39782d));
        }

        @Override // net.time4j.calendar.astro.k
        public double n(double d10) {
            double dR = r(q(d10));
            double dE = net.time4j.calendar.astro.a.e(Math.toDegrees(Math.atan(Math.tan(Math.toRadians(dR)) * 0.91764d)));
            double dFloor = Math.floor(dR / 90.0d) * 90.0d;
            return (dE + dFloor) - (Math.floor(dE / 90.0d) * 90.0d);
        }
    }

    static {
        a aVar = new a("SIMPLE", 0);
        SIMPLE = aVar;
        k kVar = new k("NOAA", 1) { // from class: net.time4j.calendar.astro.k.b
            private double p(double d10) {
                return Math.asin(Math.sin(Math.toRadians(y(d10))) * Math.sin(Math.toRadians(x(d10))));
            }

            private double q(double d10) {
                double radians = Math.toRadians(v(d10));
                return (Math.sin(radians * 3.0d) * 2.89E-4d) + ((0.019993d - (d10 * 1.01E-4d)) * Math.sin(2.0d * radians)) + ((1.914602d - (((1.4E-5d * d10) + 0.004817d) * d10)) * Math.sin(radians));
            }

            /* JADX WARN: Multi-variable type inference failed */
            private d0 r(boolean z10, net.time4j.engine.h hVar, double d10, double d11, double d12) {
                d0 d0VarT = j.t(hVar, 12, d11, name());
                double dF = e.f(d0VarT, net.time4j.scale.f.TT);
                double dU = u(z10, dF, d10, d12);
                if (Double.isNaN(dU)) {
                    return null;
                }
                double dU2 = u(z10, (dU / 86400.0d) + dF, d10, d12);
                if (Double.isNaN(dU2)) {
                    return null;
                }
                long jFloor = (long) Math.floor(dU2);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return (d0) d0VarT.S(jFloor, timeUnit).S((int) ((dU2 - jFloor) * 1.0E9d), TimeUnit.NANOSECONDS).J(d0.f113425v, timeUnit);
            }

            private double s(double d10) {
                return 0.016708634d - (((1.267E-7d * d10) + 4.2037E-5d) * d10);
            }

            private double t(double d10, double d11, double d12) {
                double radians = Math.toRadians(d11);
                double dP = p(d10);
                double dCos = (Math.cos(Math.toRadians(d12)) - (Math.sin(radians) * Math.sin(dP))) / (Math.cos(radians) * Math.cos(dP));
                if (Double.compare(dCos, 1.0d) > 0 || Double.compare(dCos, -1.0d) < 0) {
                    return Double.NaN;
                }
                return Math.toDegrees(Math.acos(dCos)) * 240.0d;
            }

            private double u(boolean z10, double d10, double d11, double d12) {
                double dT = t(k.o(d10), d11, d12);
                if (Double.isNaN(dT)) {
                    return Double.NaN;
                }
                return z10 ? -dT : dT;
            }

            private double v(double d10) {
                return ((35999.05029d - (1.537E-4d * d10)) * d10) + 357.52911d;
            }

            private double w(double d10) {
                return ((((3.032E-4d * d10) + 36000.76983d) * d10) + 280.46646d) % 360.0d;
            }

            private double x(double d10) {
                return (Math.cos(Math.toRadians(125.04d - (d10 * 1934.136d))) * 0.00256d) + (((((((0.001813d * d10) - 5.9E-4d) * d10) - 46.815d) * d10) + 21.448d) / 3600.0d) + 23.433333333333334d;
            }

            private double y(double d10) {
                return ((w(d10) + q(d10)) - 0.00569d) - (Math.sin(Math.toRadians(125.04d - (d10 * 1934.136d))) * 0.00478d);
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 a(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return r(true, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double b(double d10, int i10) {
                return 0.0d;
            }

            @Override // net.time4j.calendar.astro.j.p
            public double c(double d10) {
                double dO = k.o(d10);
                double dTan = Math.tan(Math.toRadians(x(dO) / 2.0d));
                double d11 = dTan * dTan;
                double radians = Math.toRadians(w(dO) * 2.0d);
                double dS = s(dO);
                double radians2 = Math.toRadians(v(dO));
                double dSin = Math.sin(radians2);
                return Math.toDegrees((((Math.cos(radians) * (((dS * 4.0d) * d11) * dSin)) + ((Math.sin(radians) * d11) - ((dS * 2.0d) * dSin))) - ((Math.sin(radians * 2.0d) * (d11 * d11)) / 2.0d)) - ((Math.sin(radians2 * 2.0d) * ((5.0d * dS) * dS)) / 4.0d)) * 240.0d;
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 d(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return r(false, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double e(double d10, int i10) {
                return 90.83333333333333d;
            }

            @Override // net.time4j.calendar.astro.k
            public double k(double d10) {
                return Math.toDegrees(p(k.o(d10)));
            }

            @Override // net.time4j.calendar.astro.k
            public double n(double d10) {
                double dO = k.o(d10);
                double radians = Math.toRadians(y(dO));
                return net.time4j.calendar.astro.a.e(Math.toDegrees(Math.atan2(Math.sin(radians) * Math.cos(Math.toRadians(x(dO))), Math.cos(radians))));
            }
        };
        NOAA = kVar;
        k kVar2 = new k("CC", 2) { // from class: net.time4j.calendar.astro.k.c
            private double p(double d10, double d11, double d12, double d13, boolean z10) {
                double d14;
                long jFloor = (long) Math.floor(d10);
                double dY = y(d10 - d12, d11, d13);
                if (d13 >= 0.0d) {
                    d14 = z10 ? jFloor : 1 + jFloor;
                } else {
                    d14 = jFloor + 0.5d;
                }
                if (Math.abs(dY) > 1.0d) {
                    dY = y(d14 - d12, d11, d13);
                }
                if (Math.abs(dY) > 1.0d) {
                    return Double.NaN;
                }
                double degrees = (((((Math.toDegrees(Math.asin(dY)) / 360.0d) + 0.5d) % 1.0d) - 0.25d) * ((double) (z10 ? -1 : 1))) + jFloor + 0.5d;
                return degrees - (c(degrees - d12) / 86400.0d);
            }

            private double q(double d10) {
                return Math.asin(Math.sin(Math.toRadians(k.j(d10, w(d10)))) * Math.sin(Math.toRadians(x(d10))));
            }

            /* JADX WARN: Multi-variable type inference failed */
            private d0 r(boolean z10, net.time4j.engine.h hVar, double d10, double d11, double d12) {
                double dH = b0.JULIAN_DAY_NUMBER.h(hVar.d(), b0.UTC) + (z10 ? 0.25d : 0.75d);
                double dM = (((double) p.e(new BigDecimal(d11)).m()) - (net.time4j.scale.f.c(j.S(hVar)) - 43200.0d)) / 86400.0d;
                double dV = v(dH, d10, dM, d12 - 90.0d, z10);
                if (Double.isNaN(dV)) {
                    return null;
                }
                return (d0) e.j(dV - dM).s().J(d0.f113425v, TimeUnit.SECONDS);
            }

            private double s(double d10) {
                return 0.016708617d - (((1.236E-7d * d10) + 4.2037E-5d) * d10);
            }

            private double t(double d10) {
                return (((((4.8E-7d * d10) - 1.559E-4d) * d10) + 35999.0503d) * d10) + 357.5291d;
            }

            private double u(double d10) {
                return ((((3.032E-4d * d10) + 36000.76983d) * d10) + 280.46645d) % 360.0d;
            }

            private double v(double d10, double d11, double d12, double d13, boolean z10) {
                double dP = p(d10, d11, d12, d13, z10);
                if (Double.isNaN(dP)) {
                    return Double.NaN;
                }
                return Math.abs(d10 - dP) * 86400.0d < 30.0d ? dP : v(dP, d11, d12, d13, z10);
            }

            private double w(double d10) {
                return (Math.sin(Math.toRadians((((0.002063d * d10) - 1934.134d) * d10) + 124.9d)) * (-0.004778d)) - (Math.sin(Math.toRadians((((5.7E-4d * d10) + 72001.5377d) * d10) + 201.11d)) * 3.667E-4d);
            }

            private double x(double d10) {
                return (((((((0.001813d * d10) - 5.9E-4d) * d10) - 46.815d) * d10) + 21.448d) / 3600.0d) + 23.433333333333334d;
            }

            private double y(double d10, double d11, double d12) {
                double dO = k.o(d10);
                double radians = Math.toRadians(d11);
                double dQ = q(dO);
                return (Math.sin(Math.toRadians(d12)) / (Math.cos(radians) * Math.cos(dQ))) + (Math.tan(dQ) * Math.tan(radians));
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 a(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return r(true, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double b(double d10, int i10) {
                if (i10 == 0) {
                    return 0.0d;
                }
                double d11 = i10;
                return (Math.sqrt(d11) * 0.005277777777777778d) + Math.toDegrees(Math.acos(6372000.0d / (d11 + 6372000.0d)));
            }

            @Override // net.time4j.calendar.astro.j.p
            public double c(double d10) {
                double dO = k.o(d10);
                double dTan = Math.tan(Math.toRadians(x(dO) / 2.0d));
                double d11 = dTan * dTan;
                double radians = Math.toRadians(u(dO) * 2.0d);
                double dS = s(dO);
                double radians2 = Math.toRadians(t(dO));
                double dSin = Math.sin(radians2);
                return Math.toDegrees((((Math.cos(radians) * (((dS * 4.0d) * d11) * dSin)) + ((Math.sin(radians) * d11) - ((dS * 2.0d) * dSin))) - ((Math.sin(radians * 2.0d) * (d11 * d11)) / 2.0d)) - ((Math.sin(radians2 * 2.0d) * ((5.0d * dS) * dS)) / 4.0d)) * 240.0d;
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 d(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return r(false, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double e(double d10, int i10) {
                return b(d10, i10) + 90.83333333333333d;
            }

            @Override // net.time4j.calendar.astro.k, net.time4j.calendar.astro.j.p
            public double f(double d10, String str) {
                double dO = k.o(d10);
                if (str.equals("declination")) {
                    return Math.toDegrees(q(dO));
                }
                if (!str.equals("right-ascension")) {
                    return str.equals("nutation") ? w(dO) : str.equals("obliquity") ? x(dO) : str.equals("mean-anomaly") ? t(dO) : str.equals("solar-longitude") ? k.j(dO, w(dO)) : str.equals("solar-latitude") ? 0.0d : Double.NaN;
                }
                double radians = Math.toRadians(k.j(dO, w(dO)));
                return net.time4j.calendar.astro.a.e(Math.toDegrees(Math.atan2(Math.sin(radians) * Math.cos(Math.toRadians(x(dO))), Math.cos(radians))));
            }

            @Override // net.time4j.calendar.astro.k
            public double k(double d10) {
                return f(d10, "declination");
            }

            @Override // net.time4j.calendar.astro.k
            public double n(double d10) {
                return f(d10, "right-ascension");
            }
        };
        CC = kVar2;
        k kVar3 = new k("TIME4J", 3) { // from class: net.time4j.calendar.astro.k.d
            private double p(double d10) {
                double[] dArr = new double[2];
                k.m(d10, dArr);
                return Math.asin(Math.sin(Math.toRadians(k.j(d10, dArr[0]))) * Math.sin(Math.toRadians(k.l(d10) + dArr[1])));
            }

            /* JADX WARN: Multi-variable type inference failed */
            private d0 q(boolean z10, net.time4j.engine.h hVar, double d10, double d11, double d12) {
                d0 d0VarT = j.t(hVar, 12, d11, name());
                double dF = e.f(d0VarT, net.time4j.scale.f.TT);
                double d13 = 0.0d;
                while (true) {
                    double dS = s(z10, (d13 / 86400.0d) + dF, d10, d12);
                    if (Double.isNaN(dS)) {
                        return null;
                    }
                    if (Math.abs(dS - d13) < 15.0d) {
                        long jFloor = (long) Math.floor(dS);
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        return (d0) d0VarT.S(jFloor, timeUnit).S((int) ((dS - jFloor) * 1.0E9d), TimeUnit.NANOSECONDS).J(d0.f113425v, timeUnit);
                    }
                    d13 = dS;
                }
            }

            private double r(double d10) {
                return 0.016708634d - (((1.267E-7d * d10) + 4.2037E-5d) * d10);
            }

            private double s(boolean z10, double d10, double d11, double d12) {
                double dO = k.o(d10);
                double radians = Math.toRadians(d11);
                double dP = p(dO);
                double dCos = (Math.cos(Math.toRadians(d12)) - (Math.sin(radians) * Math.sin(dP))) / (Math.cos(radians) * Math.cos(dP));
                if (Double.compare(dCos, 1.0d) > 0 || Double.compare(dCos, -1.0d) < 0) {
                    return Double.NaN;
                }
                double degrees = Math.toDegrees(Math.acos(dCos)) * 240.0d;
                return z10 ? -degrees : degrees;
            }

            private double t(double d10) {
                return ((35999.05029d - (1.537E-4d * d10)) * d10) + 357.52911d;
            }

            private double u(double d10) {
                return ((((3.032E-4d * d10) + 36000.76983d) * d10) + 280.46646d) % 360.0d;
            }

            private double v(double d10) {
                return (Math.cos(Math.toRadians(125.04d - (d10 * 1934.136d))) * 0.00256d) + k.l(d10);
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 a(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return q(true, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double b(double d10, int i10) {
                if (i10 == 0) {
                    return 0.0d;
                }
                double radians = Math.toRadians(d10);
                double dCos = Math.cos(radians) * k.EQUATORIAL_RADIUS;
                double dSin = Math.sin(radians) * k.POLAR_RADIUS;
                double dSqrt = 4.0680631590769E13d / Math.sqrt((dSin * dSin) + (dCos * dCos));
                return Math.toDegrees(Math.acos(dSqrt / (((double) i10) + dSqrt)));
            }

            @Override // net.time4j.calendar.astro.j.p
            public double c(double d10) {
                double dO = k.o(d10);
                double dTan = Math.tan(Math.toRadians(v(dO) / 2.0d));
                double d11 = dTan * dTan;
                double radians = Math.toRadians(u(dO) * 2.0d);
                double dR = r(dO);
                double radians2 = Math.toRadians(t(dO));
                double dSin = Math.sin(radians2);
                return Math.toDegrees((((Math.cos(radians) * (((dR * 4.0d) * d11) * dSin)) + ((Math.sin(radians) * d11) - ((dR * 2.0d) * dSin))) - ((Math.sin(radians * 2.0d) * (d11 * d11)) / 2.0d)) - ((Math.sin(radians2 * 2.0d) * ((5.0d * dR) * dR)) / 4.0d)) * 240.0d;
            }

            @Override // net.time4j.calendar.astro.j.p
            public d0 d(net.time4j.engine.h hVar, double d10, double d11, double d12) {
                return q(false, hVar, d10, d11, d12);
            }

            @Override // net.time4j.calendar.astro.j.p
            public double e(double d10, int i10) {
                if (i10 == 0) {
                    return 90.83333333333333d;
                }
                return (((net.time4j.calendar.astro.a.d(i10) * 34.0d) + 16.0d) / 60.0d) + b(d10, i10) + 90.0d;
            }

            @Override // net.time4j.calendar.astro.k, net.time4j.calendar.astro.j.p
            public double f(double d10, String str) {
                double dO = k.o(d10);
                if (str.equals("declination")) {
                    return Math.toDegrees(p(dO));
                }
                if (str.equals("right-ascension")) {
                    double[] dArr = new double[2];
                    k.m(dO, dArr);
                    double radians = Math.toRadians(k.j(dO, dArr[0]));
                    return net.time4j.calendar.astro.a.e(Math.toDegrees(Math.atan2(Math.sin(radians) * Math.cos(Math.toRadians(k.l(dO) + dArr[1])), Math.cos(radians))));
                }
                if (str.equals("nutation")) {
                    double[] dArr2 = new double[2];
                    k.m(dO, dArr2);
                    return dArr2[0];
                }
                if (str.equals("obliquity")) {
                    double[] dArr3 = new double[2];
                    k.m(dO, dArr3);
                    return k.l(dO) + dArr3[1];
                }
                if (str.equals("mean-anomaly")) {
                    return t(dO);
                }
                if (!str.equals("solar-longitude")) {
                    return str.equals("solar-latitude") ? 0.0d : Double.NaN;
                }
                double[] dArr4 = new double[2];
                k.m(dO, dArr4);
                return k.j(dO, dArr4[0]);
            }

            @Override // net.time4j.calendar.astro.k
            public double k(double d10) {
                return f(d10, "declination");
            }

            @Override // net.time4j.calendar.astro.k
            public double n(double d10) {
                return f(d10, "right-ascension");
            }
        };
        TIME4J = kVar3;
        $VALUES = new k[]{aVar, kVar, kVar2, kVar3};
        DG_X = new int[]{403406, 195207, 119433, 112392, 3891, 2819, 1721, 660, 350, 334, 314, 268, 242, 234, w.S2, 132, 129, w.f117640a2, 99, 93, 86, 78, 72, 68, 64, 46, 38, 37, 32, 29, 28, 27, 27, 25, 24, 21, 21, 20, 18, 17, 14, 13, 13, 13, 12, 10, 10, 10, 10};
        DG_Y = new double[]{270.54861d, 340.19128d, 63.91854d, 331.2622d, 317.843d, 86.631d, 240.052d, 310.26d, 247.23d, 260.87d, 297.82d, 343.14d, 166.79d, 81.53d, 3.5d, 132.75d, 182.95d, 162.03d, 29.8d, 266.4d, 249.2d, 157.6d, 257.8d, 185.1d, 69.9d, 8.0d, 197.1d, 250.4d, 65.3d, 162.7d, 341.5d, 291.6d, 98.5d, 146.7d, 110.0d, 5.2d, 342.6d, 230.9d, 256.1d, 45.3d, 242.9d, 115.2d, 151.8d, 285.3d, 53.3d, 126.6d, 205.7d, 85.9d, 146.1d};
        DG_Z = new double[]{0.9287892d, 35999.1376958d, 35999.4089666d, 35998.7287385d, 71998.20261d, 71998.4403d, 36000.35726d, 71997.4812d, 32964.4678d, -19.441d, 445267.1117d, 45036.884d, 3.1008d, 22518.4434d, -19.9739d, 65928.9345d, 9038.0293d, 3034.7684d, 33718.148d, 3034.448d, -2280.773d, 29929.992d, 31556.493d, 149.588d, 9037.75d, 107997.405d, -4444.176d, 151.771d, 67555.316d, 31556.08d, -4561.54d, 107996.706d, 1221.655d, 62894.167d, 31437.369d, 14578.298d, -31931.757d, 34777.243d, 1221.999d, 62894.511d, -4442.039d, 107997.909d, 119.066d, 16859.071d, -4.578d, 26895.292d, -39.127d, 12297.536d, 90073.778d};
        TABLE_22A = new double[][]{new double[]{0.0d, 0.0d, 0.0d, 0.0d, 1.0d, -171996.0d, -174.2d, 92025.0d, 8.9d}, new double[]{-2.0d, 0.0d, 0.0d, 2.0d, 2.0d, -13187.0d, -1.6d, 5736.0d, -3.1d}, new double[]{0.0d, 0.0d, 0.0d, 2.0d, 2.0d, -2274.0d, -0.2d, 977.0d, -0.5d}, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 2.0d, 2062.0d, 0.2d, -895.0d, 0.5d}, new double[]{0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1426.0d, -3.4d, 54.0d, -0.1d}, new double[]{0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 712.0d, 0.1d, -7.0d, 0.0d}, new double[]{-2.0d, 1.0d, 0.0d, 2.0d, 2.0d, -517.0d, 1.2d, 224.0d, -0.6d}, new double[]{0.0d, 0.0d, 0.0d, 2.0d, 1.0d, -386.0d, -0.4d, 200.0d, 0.0d}, new double[]{0.0d, 0.0d, 1.0d, 2.0d, 2.0d, -301.0d, 0.0d, 129.0d, -0.1d}, new double[]{-2.0d, -1.0d, 0.0d, 2.0d, 2.0d, 217.0d, -0.5d, -95.0d, 0.3d}, new double[]{-2.0d, 0.0d, 1.0d, 0.0d, 0.0d, -158.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 0.0d, 0.0d, 2.0d, 1.0d, 129.0d, 0.1d, -70.0d, 0.0d}, new double[]{0.0d, 0.0d, -1.0d, 2.0d, 2.0d, 123.0d, 0.0d, -53.0d, 0.0d}, new double[]{2.0d, 0.0d, 0.0d, 0.0d, 0.0d, 63.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, 1.0d, 0.0d, 1.0d, 63.0d, 0.1d, -33.0d, 0.0d}, new double[]{2.0d, 0.0d, -1.0d, 2.0d, 2.0d, -59.0d, 0.0d, 26.0d, 0.0d}, new double[]{0.0d, 0.0d, -1.0d, 0.0d, 1.0d, -58.0d, -0.1d, 32.0d, 0.0d}, new double[]{0.0d, 0.0d, 1.0d, 2.0d, 1.0d, -51.0d, 0.0d, 27.0d, 0.0d}, new double[]{-2.0d, 0.0d, 2.0d, 0.0d, 0.0d, 48.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, -2.0d, 2.0d, 1.0d, 46.0d, 0.0d, -24.0d, 0.0d}, new double[]{2.0d, 0.0d, 0.0d, 2.0d, 2.0d, -38.0d, 0.0d, 16.0d, 0.0d}, new double[]{0.0d, 0.0d, 2.0d, 2.0d, 2.0d, -31.0d, 0.0d, 13.0d, 0.0d}, new double[]{0.0d, 0.0d, 2.0d, 0.0d, 0.0d, 29.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 0.0d, 1.0d, 2.0d, 2.0d, 29.0d, 0.0d, -12.0d, 0.0d}, new double[]{0.0d, 0.0d, 0.0d, 2.0d, 0.0d, 26.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 0.0d, 0.0d, 2.0d, 0.0d, -22.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, -1.0d, 2.0d, 1.0d, 21.0d, 0.0d, -10.0d, 0.0d}, new double[]{0.0d, 2.0d, 0.0d, 0.0d, 0.0d, 17.0d, -0.1d, 0.0d, 0.0d}, new double[]{2.0d, 0.0d, -1.0d, 0.0d, 1.0d, 16.0d, 0.0d, -8.0d, 0.0d}, new double[]{-2.0d, 2.0d, 0.0d, 2.0d, 2.0d, -16.0d, 0.1d, 7.0d, 0.0d}, new double[]{0.0d, 1.0d, 0.0d, 0.0d, 1.0d, -15.0d, 0.0d, 9.0d, 0.0d}, new double[]{-2.0d, 0.0d, 1.0d, 0.0d, 1.0d, -13.0d, 0.0d, 7.0d, 0.0d}, new double[]{0.0d, -1.0d, 0.0d, 0.0d, 1.0d, -12.0d, 0.0d, 6.0d, 0.0d}, new double[]{0.0d, 0.0d, 2.0d, -2.0d, 0.0d, 11.0d, 0.0d, 0.0d, 0.0d}, new double[]{2.0d, 0.0d, -1.0d, 2.0d, 1.0d, -10.0d, 0.0d, 5.0d, 0.0d}, new double[]{2.0d, 0.0d, 1.0d, 2.0d, 2.0d, -8.0d, 0.0d, 3.0d, 0.0d}, new double[]{0.0d, 1.0d, 0.0d, 2.0d, 2.0d, 7.0d, 0.0d, -3.0d, 0.0d}, new double[]{-2.0d, 1.0d, 1.0d, 0.0d, 0.0d, -7.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, -1.0d, 0.0d, 2.0d, 2.0d, -7.0d, 0.0d, 3.0d, 0.0d}, new double[]{2.0d, 0.0d, 0.0d, 2.0d, 1.0d, -7.0d, 0.0d, 3.0d, 0.0d}, new double[]{2.0d, 0.0d, 1.0d, 0.0d, 0.0d, 6.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 0.0d, 2.0d, 2.0d, 2.0d, 6.0d, 0.0d, -3.0d, 0.0d}, new double[]{-2.0d, 0.0d, 1.0d, 2.0d, 1.0d, 6.0d, 0.0d, -3.0d, 0.0d}, new double[]{2.0d, 0.0d, -2.0d, 0.0d, 1.0d, -6.0d, 0.0d, 3.0d, 0.0d}, new double[]{2.0d, 0.0d, 0.0d, 0.0d, 1.0d, -6.0d, 0.0d, 3.0d, 0.0d}, new double[]{0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 5.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, -1.0d, 0.0d, 2.0d, 1.0d, -5.0d, 0.0d, 3.0d, 0.0d}, new double[]{-2.0d, 0.0d, 0.0d, 0.0d, 1.0d, -5.0d, 0.0d, 3.0d, 0.0d}, new double[]{0.0d, 0.0d, 2.0d, 2.0d, 1.0d, -5.0d, 0.0d, 3.0d, 0.0d}, new double[]{-2.0d, 0.0d, 2.0d, 0.0d, 1.0d, 4.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 1.0d, 0.0d, 2.0d, 1.0d, 4.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, 1.0d, -2.0d, 0.0d, 4.0d, 0.0d, 0.0d, 0.0d}, new double[]{-1.0d, 0.0d, 1.0d, 0.0d, 0.0d, -4.0d, 0.0d, 0.0d, 0.0d}, new double[]{-2.0d, 1.0d, 0.0d, 0.0d, 0.0d, -4.0d, 0.0d, 0.0d, 0.0d}, new double[]{1.0d, 0.0d, 0.0d, 0.0d, 0.0d, -4.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, 1.0d, 2.0d, 0.0d, 3.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, -2.0d, 2.0d, 2.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{-1.0d, -1.0d, 1.0d, 0.0d, 0.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 1.0d, 1.0d, 0.0d, 0.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, -1.0d, 1.0d, 2.0d, 2.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{2.0d, -1.0d, -1.0d, 2.0d, 2.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{0.0d, 0.0d, 3.0d, 2.0d, 2.0d, -3.0d, 0.0d, 0.0d, 0.0d}, new double[]{2.0d, -1.0d, 0.0d, 2.0d, 2.0d, -3.0d, 0.0d, 0.0d, 0.0d}};
    }

    private k(String str, int i10) {
    }

    private static double g(double d10) {
        return (Math.cos(Math.toRadians((d10 * 35999.01848d) + 177.63d)) * 9.74E-5d) - 0.005575d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double j(double d10, double d11) {
        double dSin = 0.0d;
        for (int length = DG_X.length - 1; length >= 0; length--) {
            dSin += Math.sin(Math.toRadians((DG_Z[length] * d10) + DG_Y[length])) * ((double) DG_X[length]);
        }
        double dG = (((((dSin * 5.729577951308232d) / 1000000.0d) + ((36000.76953744d * d10) + 282.7771834d)) + g(d10)) + d11) / 360.0d;
        return (dG - Math.floor(dG)) * 360.0d;
    }

    static double l(double d10) {
        return (((((((0.001813d * d10) - 5.9E-4d) * d10) - 46.815d) * d10) + 21.448d) / 3600.0d) + 23.433333333333334d;
    }

    static void m(double d10, double[] dArr) {
        double radians = Math.toRadians((((((5.277768981496142E-6d * d10) - 0.0019142d) * d10) + 445267.11148d) * d10) + 297.85036d);
        double radians2 = Math.toRadians(((((((-3.3333333333333333E-6d) * d10) - 1.603E-4d) * d10) + 35999.05034d) * d10) + 357.52772d);
        double radians3 = Math.toRadians((((((1.7777777777777779E-4d * d10) + 0.0086972d) * d10) + 477198.867398d) * d10) + 134.96298d);
        double radians4 = Math.toRadians((((((3.0555810187307116E-6d * d10) - 0.0036825d) * d10) + 483202.017538d) * d10) + 93.27191d);
        double radians5 = Math.toRadians((((((2.222222222222222E-6d * d10) + 0.0020708d) * d10) - 1934.136261d) * d10) + 125.04452d);
        double dSin = 0.0d;
        double dCos = 0.0d;
        for (int length = TABLE_22A.length - 1; length >= 0; length--) {
            double[] dArr2 = TABLE_22A[length];
            double d11 = (dArr2[4] * radians5) + (dArr2[3] * radians4) + (dArr2[2] * radians3) + (dArr2[1] * radians2) + (dArr2[0] * radians);
            dSin = (((dArr2[6] * d10) + dArr2[5]) * Math.sin(d11)) + dSin;
            dCos = (((dArr2[8] * d10) + dArr2[7]) * Math.cos(d11)) + dCos;
        }
        dArr[0] = (dSin * 1.0E-4d) / 3600.0d;
        dArr[1] = (dCos * 1.0E-4d) / 3600.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double o(double d10) {
        return (d10 - 2451545.0d) / 36525.0d;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    @Override // net.time4j.calendar.astro.j.p
    public double f(double d10, String str) {
        if (str.equals("declination")) {
            return k(d10);
        }
        if (str.equals("right-ascension")) {
            return n(d10);
        }
        return Double.NaN;
    }

    public double k(double d10) {
        throw new AbstractMethodError();
    }

    public double n(double d10) {
        throw new AbstractMethodError();
    }

    k(String str, int i10, a aVar) {
    }
}