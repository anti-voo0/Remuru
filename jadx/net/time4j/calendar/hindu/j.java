package net.time4j.calendar.hindu;

import androidx.compose.ui.graphics.colorspace.k0;
import com.amap.api.services.core.AMapException;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.StringTokenizer;
import net.time4j.calendar.astro.k;
import net.time4j.d0;
import net.time4j.engine.b0;
import net.time4j.engine.q0;
import net.time4j.l0;

/* JADX INFO: compiled from: HinduVariant.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements q0, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final double f113270g = 18184.4d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113272i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f113273j = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f113276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient f f113277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient boolean f113278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient double f113279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient net.time4j.calendar.astro.d f113280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final net.time4j.calendar.astro.d f113269f = new b(23.15d, 75.76833333333333d, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final i[] f113271h = i.values();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final j f113274k = new j(net.time4j.calendar.hindu.b.SOLAR);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final j f113275l = new j(net.time4j.calendar.hindu.b.LUNAR);

    /* JADX INFO: compiled from: HinduVariant.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f113282b;

        static {
            int[] iArr = new int[f.values().length];
            f113282b = iArr;
            try {
                iArr[f.SAKA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113282b[f.KOLLAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[i.values().length];
            f113281a = iArr2;
            try {
                iArr2[i.AMANTA_ASHADHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113281a[i.AMANTA_KARTIKA.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113281a[i.MADRAS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113281a[i.MALAYALI.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113281a[i.TAMIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113281a[i.ORISSA.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113281a[i.AMANTA.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f113281a[i.PURNIMANTA.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: HinduVariant.java */
    private static class b implements net.time4j.calendar.astro.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f113283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f113284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f113285c;

        b(double d10, double d11, int i10) {
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                throw new IllegalArgumentException(k0.a("Latitude must be a finite value: ", d10));
            }
            if (Double.isNaN(d11) || Double.isInfinite(d11)) {
                throw new IllegalArgumentException(k0.a("Longitude must be a finite value: ", d11));
            }
            if (Double.compare(d10, 90.0d) > 0 || Double.compare(d10, -90.0d) < 0) {
                throw new IllegalArgumentException(k0.a("Degrees out of range -90.0 <= latitude <= +90.0: ", d10));
            }
            if (Double.compare(d11, 180.0d) >= 0 || Double.compare(d11, -180.0d) < 0) {
                throw new IllegalArgumentException(k0.a("Degrees out of range -180.0 <= longitude < +180.0: ", d11));
            }
            if (i10 < 0 || i10 >= 11000) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Meters out of range 0 <= altitude < +11,000: ", i10));
            }
            this.f113283a = d10;
            this.f113284b = d11;
            this.f113285c = i10;
        }

        @Override // net.time4j.calendar.astro.d
        public int a() {
            return this.f113285c;
        }

        @Override // net.time4j.calendar.astro.d
        public double getLatitude() {
            return this.f113283a;
        }

        @Override // net.time4j.calendar.astro.d
        public double getLongitude() {
            return this.f113284b;
        }
    }

    /* JADX INFO: compiled from: HinduVariant.java */
    private interface c {
        double a(long j10);
    }

    /* JADX INFO: compiled from: HinduVariant.java */
    static class d extends net.time4j.calendar.hindu.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f113286e = 1200;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f113287f = 5999;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final boolean f113288g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final double f113289h = 365.2587564814815d;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final double f113290i = 336.1360765905204d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final double f113291j = 27.321674162683866d;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final double f113292k = 29.53058794607172d;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final double f113294m = -7.14403429586E11d;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final double f113295n = 365.25878920258134d;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final double f113296o = 27.554597974680476d;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final double f113297p = 365.25636d;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final double f113298q = 29.530588861d;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final /* synthetic */ boolean f113300s = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile long f113301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile long f113302d;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final double f113293l = Math.pow(2.0d, -1000.0d);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final double[] f113299r = {0.9277777777777778d, 0.9972222222222222d, 1.075d, 1.075d, 0.9972222222222222d, 0.9277777777777778d};

        /* JADX INFO: compiled from: HinduVariant.java */
        static class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f113303a;

            a(j jVar) {
                this.f113303a = jVar;
            }

            @Override // net.time4j.calendar.hindu.j.c
            public double a(long j10) {
                return d.U(j10 + 1, this.f113303a);
            }
        }

        /* JADX INFO: compiled from: HinduVariant.java */
        static class b implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f113304a;

            b(j jVar) {
                this.f113304a = jVar;
            }

            @Override // net.time4j.calendar.hindu.j.c
            public double a(long j10) {
                return d.V(j10, this.f113304a);
            }
        }

        /* JADX INFO: compiled from: HinduVariant.java */
        static class c implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f113305a;

            c(j jVar) {
                this.f113305a = jVar;
            }

            @Override // net.time4j.calendar.hindu.j.c
            public double a(long j10) {
                return d.T(j10 + 0.55d, this.f113305a);
            }
        }

        /* JADX INFO: renamed from: net.time4j.calendar.hindu.j$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HinduVariant.java */
        static class C1230d implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f113306a;

            C1230d(j jVar) {
                this.f113306a = jVar;
            }

            @Override // net.time4j.calendar.hindu.j.c
            public double a(long j10) {
                return d.T(j10 + 1, this.f113306a);
            }
        }

        d(j jVar) {
            super(jVar);
            this.f113301c = Long.MIN_VALUE;
            this.f113302d = Long.MAX_VALUE;
        }

        private static double A(double d10) {
            double dI = I(d10, f113295n);
            double dAbs = 0.03888888888888889d - (Math.abs(O(dI)) * 9.25925925925926E-4d);
            double dFloor = Math.floor(dI / 3.75d);
            return (1.0d - (((P(dFloor + 1.0d) - P(dFloor)) * 15.28d) * dAbs)) * 0.9856026545889308d;
        }

        private static double B(double d10) {
            double dO = O(I(d10, f113295n));
            return (((0.03888888888888889d - (Math.abs(dO) / 1080.0d)) * (57.3d * dO)) / 360.0d) * (A(d10) / 360.0d) * f113289h;
        }

        private static long C(int i10, g gVar, e eVar, j jVar) {
            double d10;
            double dR;
            int iC = gVar.h().c();
            if (jVar.s()) {
                d10 = (((((double) (iC - 1)) / 12.0d) + ((double) i10)) * f113297p) - 1132959.0d;
                dR = M(d10);
            } else {
                d10 = (((((double) (iC - 1)) / 12.0d) + ((double) i10)) * f113289h) - 1132959.0d;
                dR = R(d10);
            }
            long jFloor = (long) Math.floor(d10 - ((net.time4j.calendar.hindu.c.n(((dR / 360.0d) - (((double) (iC - 1)) / 12.0d)) + 0.5d, 1.0d) - 0.5d) * f113289h));
            int iE = E(jFloor + 0.25d, jVar);
            int iC2 = eVar.c();
            if (iE <= 3 || iE >= 27) {
                net.time4j.calendar.hindu.d dVarF = F(b0.UTC.h(jFloor - 15, b0.RATA_DIE), jVar);
                iE = (dVarF.E0().h() != gVar.h() || (dVarF.E0().a() && !gVar.a())) ? ((int) net.time4j.calendar.hindu.c.n(iE + 15, 30.0d)) - 15 : ((int) net.time4j.calendar.hindu.c.n(iE - 15, 30.0d)) + 15;
            }
            long jN = (14 + ((jFloor + ((long) iC2)) - ((long) iE))) - ((long) ((int) net.time4j.calendar.hindu.c.n((E(r0 + 0.25d, jVar) - iC2) + 15, 30.0d)));
            while (true) {
                int iE2 = E(U(jN, jVar), jVar);
                int iN = (int) net.time4j.calendar.hindu.c.n(iC2 + 1, 30.0d);
                if (iN == 0) {
                    iN = 30;
                }
                if (iE2 == iC2 || iE2 == iN) {
                    break;
                }
                jN++;
            }
            if (eVar.a()) {
                jN++;
            }
            return b0.UTC.h(jN, b0.RATA_DIE);
        }

        private static long D(int i10, g gVar, e eVar, j jVar) {
            int iF = gVar.f();
            c cVarZ = z(jVar);
            long jFloor = ((long) Math.floor(((((double) (iF - 1)) / 12.0d) + ((double) i10)) * (jVar.s() ? f113297p : f113289h))) - 1132962;
            if (jVar.s()) {
                while (N(cVarZ.a(jFloor)) != iF) {
                    jFloor++;
                }
            } else {
                while (Y(cVarZ.a(jFloor)) != iF) {
                    jFloor++;
                }
            }
            return b0.UTC.h(((long) (eVar.c() - 1)) + jFloor, b0.RATA_DIE);
        }

        private static int E(double d10, j jVar) {
            double dH;
            if (jVar.s()) {
                double dE = b0(d10).e();
                k kVar = k.CC;
                dH = net.time4j.calendar.hindu.c.n(kVar.f(dE, "lunar-longitude") - kVar.f(dE, "solar-longitude"), 360.0d);
                double dN = net.time4j.calendar.hindu.c.n((d10 - Z((int) Math.round((d10 - Z(0)) / f113298q))) / f113298q, 1.0d) * 360.0d;
                if (Math.abs(dH - dN) > 180.0d) {
                    dH = dN;
                }
            } else {
                dH = H(d10);
            }
            return (int) (Math.floor(dH / 12.0d) + 1.0d);
        }

        private static net.time4j.calendar.hindu.d F(long j10, j jVar) {
            int iY;
            int iY2;
            double dH = b0.RATA_DIE.h(j10, b0.UTC);
            double dU = U(dH, jVar);
            int iE = E(dU, jVar);
            e eVarE = e.e(iE);
            if (E(U(r2 - 1, jVar), jVar) == iE) {
                eVarE = eVarE.f();
            }
            if (jVar.s()) {
                d0 d0VarS = b0(dU).s();
                net.time4j.calendar.astro.g gVar = net.time4j.calendar.astro.g.NEW_MOON;
                double dC0 = c0(gVar.d(d0VarS));
                double dC02 = c0(gVar.c(d0VarS));
                iY = N(dC0);
                iY2 = N(dC02);
            } else {
                double dJ = J(dU);
                double dJ2 = J(Math.floor(dJ) + 35.0d);
                iY = Y(dJ);
                iY2 = Y(dJ2);
            }
            int i10 = iY == 12 ? 1 : iY + 1;
            g gVarJ = g.j(i10);
            if (iY2 == iY) {
                gVarJ = gVarJ.m();
            }
            if (i10 <= 2) {
                dH += 180.0d;
            }
            return new net.time4j.calendar.hindu.d(jVar, y(dH, jVar), gVarJ, eVarE, j10);
        }

        private static double G(double d10) {
            return X(d10, f113291j, 0.08888888888888889d, f113296o, 0.010416666666666666d);
        }

        private static double H(double d10) {
            return net.time4j.calendar.hindu.c.n(G(d10) - R(d10), 360.0d);
        }

        private static double I(double d10, double d11) {
            return net.time4j.calendar.hindu.c.n((d10 - f113294m) / d11, 1.0d) * 360.0d;
        }

        private static double J(double d10) {
            double dH = d10 - ((H(d10) * f113292k) / 360.0d);
            return t(dH - 1.0d, Math.min(d10, dH + 1.0d));
        }

        static double K(double d10) {
            double dB = b0(d10).b();
            double dN = net.time4j.calendar.hindu.c.n(((((1.6666666666666667E-8d * dB) - 9.172222222222223E-6d) * dB) + 0.01305636111111111d) * dB, 360.0d);
            double dN2 = net.time4j.calendar.hindu.c.n((((9.822222222222223E-6d * dB) - 0.24161358333333333d) * dB) + 174.876384d, 360.0d);
            return net.time4j.calendar.hindu.c.n((net.time4j.calendar.hindu.c.n(((((((((double) (-1)) * 6.0E-6d) / 3600.0d) * dB) + 3.0864722222222223E-4d) * dB) + 1.3969712777777776d) * dB, 360.0d) + dN2) - Math.toDegrees(Math.atan2(Math.sin(Math.toRadians(dN2)) * Math.cos(Math.toRadians(dN)), Math.cos(Math.toRadians(dN2)))), 360.0d);
        }

        private static double L(double d10) {
            return f113299r[(int) net.time4j.calendar.hindu.c.n((int) Math.floor(W(d10) / 30.0d), 6.0d)];
        }

        private static double M(double d10) {
            return net.time4j.calendar.hindu.c.n((k.CC.f(b0(d10).e(), "solar-longitude") - K(d10)) + f113290i, 360.0d);
        }

        private static int N(double d10) {
            return (int) (Math.floor(M(d10) / 30.0d) + 1.0d);
        }

        private static double O(double d10) {
            double d11 = d10 / 3.75d;
            double dN = net.time4j.calendar.hindu.c.n(d11, 1.0d);
            return ((1.0d - dN) * P(Math.floor(d11))) + (P(Math.ceil(d11)) * dN);
        }

        private static double P(double d10) {
            double dSin = Math.sin(Math.toRadians(d10 * 3.75d)) * 3438.0d;
            return Math.floor(((Math.signum(Math.abs(dSin) - 1716.0d) * (Math.signum(dSin) * 0.215d)) + dSin) + 0.5d) / 3438.0d;
        }

        private static net.time4j.calendar.hindu.d Q(long j10, j jVar) {
            int iY;
            long jN;
            c cVarZ = z(jVar);
            long jH = b0.RATA_DIE.h(j10, b0.UTC);
            double dA = cVarZ.a(jH);
            int iY2 = y(dA, jVar);
            if (jVar.s()) {
                iY = N(dA);
                jN = (jH - 3) - ((long) ((int) net.time4j.calendar.hindu.c.n(Math.floor(M(dA)), 30.0d)));
                while (N(cVarZ.a(jN)) != iY) {
                    jN++;
                }
            } else {
                iY = Y(dA);
                jN = (jH - 3) - ((long) ((int) net.time4j.calendar.hindu.c.n(Math.floor(R(dA)), 30.0d)));
                while (Y(cVarZ.a(jN)) != iY) {
                    jN++;
                }
            }
            return new net.time4j.calendar.hindu.d(jVar, iY2, g.k(iY), e.e((int) ((jH - jN) + 1)), j10);
        }

        static double R(double d10) {
            return X(d10, f113289h, 0.03888888888888889d, f113295n, 0.023809523809523808d);
        }

        private static double S(double d10) {
            return A(d10) * L(d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static double T(double d10, j jVar) {
            double dU;
            double dV;
            double d11;
            double dFloor = Math.floor(d10);
            double d12 = d10 - dFloor;
            int iFloor = (int) Math.floor(4.0d * d12);
            if (iFloor == 0) {
                dU = V(dFloor - 1.0d, jVar);
                dV = U(dFloor, jVar);
                d11 = -0.25d;
            } else if (iFloor == 3) {
                dU = V(dFloor, jVar);
                dV = U(dFloor + 1.0d, jVar);
                d11 = 0.75d;
            } else {
                dU = U(dFloor, jVar);
                dV = V(dFloor, jVar);
                d11 = 0.25d;
            }
            double d13 = dU;
            return b0.f.a(d12, d11, (dV - d13) * 2.0d, d13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static double U(double d10, j jVar) {
            if (jVar.s()) {
                net.time4j.calendar.astro.d dVarI = jVar.i();
                long jFloor = (long) Math.floor(d10);
                b0 b0Var = b0.RATA_DIE;
                double dJ = (k.CC.a(l0.C1(jFloor, b0Var), dVarI.getLatitude(), dVarI.getLongitude(), jVar.f113279d + 90.0d).j() + j.f113270g) / 86400.0d;
                return (b0Var.h((long) Math.floor(dJ), b0.UNIX) + dJ) - Math.floor(dJ);
            }
            return (((S(d10) * 0.25d) + x(d10, jVar.i())) * 0.002770193582919304d) + ((((j.f113269f.getLongitude() - jVar.i().getLongitude()) / 360.0d) + (d10 + 0.25d)) - B(d10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static double V(double d10, j jVar) {
            if (jVar.s()) {
                net.time4j.calendar.astro.d dVarI = jVar.i();
                long jFloor = (long) Math.floor(d10);
                b0 b0Var = b0.RATA_DIE;
                double dJ = (k.CC.d(l0.C1(jFloor, b0Var), dVarI.getLatitude(), dVarI.getLongitude(), jVar.f113279d + 90.0d).j() + j.f113270g) / 86400.0d;
                return (b0Var.h((long) Math.floor(dJ), b0.UNIX) + dJ) - Math.floor(dJ);
            }
            return (((S(d10) * 0.75d) - x(d10, jVar.i())) * 0.002770193582919304d) + ((((j.f113269f.getLongitude() - jVar.i().getLongitude()) / 360.0d) + (d10 + 0.75d)) - B(d10));
        }

        private static double W(double d10) {
            return net.time4j.calendar.hindu.c.n(R(d10) - (27.0d - Math.abs((net.time4j.calendar.hindu.c.n((((d10 - (-1132959.0d)) * 3.80247937727211E-7d) - 0.25d) + 0.5d, 1.0d) - 0.5d) * 108.0d)), 360.0d);
        }

        private static double X(double d10, double d11, double d12, double d13, double d14) {
            double dI = I(d10, d11);
            double dO = O(I(d10, d13));
            return net.time4j.calendar.hindu.c.n(dI - w((d12 - ((Math.abs(dO) * d14) * d12)) * dO), 360.0d);
        }

        private static int Y(double d10) {
            return (int) (Math.floor(R(d10) / 30.0d) + 1.0d);
        }

        private static double Z(int i10) {
            return c0(net.time4j.calendar.astro.g.NEW_MOON.b(i10 - 24724));
        }

        private static g a0(g gVar, int i10) {
            int iC = gVar.h().c() - i10;
            if (iC <= 0) {
                iC += 12;
            }
            return g.j(iC);
        }

        private static net.time4j.calendar.astro.e b0(double d10) {
            return net.time4j.calendar.astro.e.k(d0.b1(Math.round(((d10 + 1721424.0d) - 2440587.0d) * 86400.0d), net.time4j.scale.f.POSIX));
        }

        private static double c0(d0 d0Var) {
            return ((d0Var.j() / 86400.0d) + 2440587.0d) - 1721424.0d;
        }

        private static double t(double d10, double d11) {
            double d12 = (d10 + d11) / 2.0d;
            return (Y(d10) == Y(d11) || d11 - d10 < f113293l) ? d12 : H(d12) < 180.0d ? t(d10, d12) : t(d12, d11);
        }

        private net.time4j.calendar.hindu.d u(int i10) {
            return i(i10, g.i(net.time4j.calendar.b0.AGRAHAYANA), e.e(1)).e1();
        }

        private i v() {
            return this.f113241a.j();
        }

        private static double w(double d10) {
            if (d10 < 0.0d) {
                return -w(-d10);
            }
            int i10 = 0;
            while (true) {
                double d11 = i10;
                if (d10 <= P(d11)) {
                    double d12 = i10 - 1;
                    double dP = P(d12);
                    return (((d10 - dP) / (P(d11) - dP)) + d12) * 3.75d;
                }
                i10++;
            }
        }

        private static double x(double d10, net.time4j.calendar.astro.d dVar) {
            double dO = O(W(d10)) * 0.4063408958696917d;
            double latitude = dVar.getLatitude();
            return w((((O(latitude) / O(latitude + 90.0d)) * dO) * (-1.0d)) / O(w(dO) + 90.0d));
        }

        private static int y(double d10, j jVar) {
            return (int) (jVar.s() ? Math.floor((((d10 - (-1132959.0d)) / f113297p) + 0.5d) - (M(d10) / 360.0d)) : Math.floor((((d10 - (-1132959.0d)) / f113289h) + 0.5d) - (R(d10) / 360.0d)));
        }

        private static c z(j jVar) {
            int i10 = a.f113281a[jVar.j().ordinal()];
            if (i10 == 3) {
                return new C1230d(jVar);
            }
            if (i10 == 4) {
                return new c(jVar);
            }
            if (i10 == 5) {
                return new b(jVar);
            }
            if (i10 == 6) {
                return new a(jVar);
            }
            throw new UnsupportedOperationException("Not yet implemented.");
        }

        @Override // net.time4j.engine.l
        public long e() {
            if (this.f113302d == Long.MAX_VALUE) {
                net.time4j.calendar.hindu.d dVarU = u(6000);
                if (this.f113241a.n()) {
                    dVarU = dVarU.c1();
                }
                this.f113302d = dVarU.d() - 1;
            }
            return this.f113302d;
        }

        @Override // net.time4j.engine.l
        public long g() {
            if (this.f113301c == Long.MIN_VALUE) {
                this.f113301c = (this.f113241a.n() ? u(AMapException.f71868e3).c1() : u(1200)).d();
            }
            return this.f113301c;
        }

        @Override // net.time4j.calendar.hindu.c
        net.time4j.calendar.hindu.d i(int i10, g gVar, e eVar) {
            long jD;
            j jVar = this.f113241a;
            switch (a.f113281a[jVar.j().ordinal()]) {
                case 1:
                case 2:
                    return new net.time4j.calendar.hindu.d(jVar, i10, gVar, eVar, jVar.r().i(gVar.h().c() < jVar.h() ? i10 + 1 : i10, gVar, eVar).d());
                case 3:
                case 4:
                case 5:
                case 6:
                    jD = D(i10, gVar, eVar, jVar);
                    break;
                case 7:
                    jD = C(i10, gVar, eVar, jVar);
                    break;
                case 8:
                    jD = C(i10, (gVar.a() || eVar.c() <= 15) ? gVar : this.f113241a.r().k(i10, a0(gVar, 1)) ? a0(gVar, 2) : a0(gVar, 1), eVar, jVar);
                    break;
                default:
                    throw new UnsupportedOperationException(this.f113241a.j().name());
            }
            return new net.time4j.calendar.hindu.d(jVar, i10, gVar, eVar, jD);
        }

        @Override // net.time4j.calendar.hindu.c
        net.time4j.calendar.hindu.d j(long j10) {
            j jVar = this.f113241a;
            switch (a.f113281a[jVar.j().ordinal()]) {
                case 1:
                case 2:
                    net.time4j.calendar.hindu.d dVarJ = jVar.r().j(j10);
                    int iD0 = dVarJ.D0();
                    if (dVarJ.E0().h().c() < jVar.h()) {
                        iD0--;
                    }
                    return new net.time4j.calendar.hindu.d(jVar, iD0, dVarJ.E0(), dVarJ.z0(), j10);
                case 3:
                case 4:
                case 5:
                case 6:
                    return Q(j10, jVar);
                case 7:
                    return F(j10, jVar);
                case 8:
                    net.time4j.calendar.hindu.c cVarR = jVar.r();
                    net.time4j.calendar.hindu.d dVarJ2 = cVarR.j(j10);
                    g gVarJ = g.j(dVarJ2.z0().c() >= 16 ? cVarR.j(20 + j10).E0().h().c() : dVarJ2.E0().h().c());
                    if (dVarJ2.E0().a()) {
                        gVarJ = gVarJ.m();
                    }
                    return new net.time4j.calendar.hindu.d(jVar, dVarJ2.D0(), gVarJ, dVarJ2.z0(), j10);
                default:
                    throw new UnsupportedOperationException(this.f113241a.j().name());
            }
        }

        @Override // net.time4j.calendar.hindu.c
        boolean m(int i10, g gVar, e eVar) {
            net.time4j.calendar.hindu.c cVarR;
            if (i10 < 1200 || i10 > f113287f || gVar == null || eVar == null) {
                return false;
            }
            if (this.f113241a.o() && (gVar.a() || eVar.a())) {
                return false;
            }
            if (this.f113241a.l() && eVar.c() > 30) {
                return false;
            }
            i iVarJ = this.f113241a.j();
            if (iVarJ == i.AMANTA_ASHADHA || iVarJ == i.AMANTA_KARTIKA) {
                if (gVar.h().c() < this.f113241a.h()) {
                    i10++;
                }
                cVarR = this.f113241a.r();
            } else {
                cVarR = this;
            }
            return !cVarR.l(i10, gVar, eVar);
        }
    }

    j(i iVar, f fVar) {
        this(iVar.ordinal(), fVar, u(fVar, iVar), Double.NaN, f113269f);
    }

    private static boolean d(double d10, double d11) {
        return Double.isNaN(d10) ? Double.isNaN(d11) : !Double.isNaN(d11) && d10 == d11;
    }

    public static j e(String str) {
        if (str.startsWith("AryaSiddhanta@")) {
            try {
                return net.time4j.calendar.hindu.b.valueOf(str.substring(14)) == net.time4j.calendar.hindu.b.SOLAR ? f113274k : f113275l;
            } catch (IndexOutOfBoundsException e10) {
                throw new IllegalArgumentException("Invalid variant: ".concat(str), e10);
            }
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "|");
        net.time4j.calendar.astro.d dVar = f113269f;
        double latitude = dVar.getLatitude();
        double longitude = dVar.getLongitude();
        int iA = dVar.a();
        double d10 = latitude;
        double d11 = longitude;
        int i10 = 0;
        boolean z10 = true;
        boolean zEquals = true;
        int iIntValue = Integer.MIN_VALUE;
        f fVarValueOf = null;
        double dDoubleValue = Double.NaN;
        while (stringTokenizer.hasMoreTokens()) {
            i10++;
            String strNextToken = stringTokenizer.nextToken();
            switch (i10) {
                case 1:
                    iIntValue = Integer.valueOf(strNextToken).intValue();
                    break;
                case 2:
                    fVarValueOf = f.valueOf(strNextToken);
                    break;
                case 3:
                    zEquals = strNextToken.equals("elapsed");
                    break;
                case 4:
                    if (!strNextToken.equals("oldstyle") && !strNextToken.equals("alt") && !strNextToken.equals("std")) {
                        dDoubleValue = Double.valueOf(strNextToken).doubleValue();
                    }
                    break;
                case 5:
                    double dDoubleValue2 = Double.valueOf(strNextToken).doubleValue();
                    d10 = dDoubleValue2;
                    z10 = dDoubleValue2 == f113269f.getLatitude();
                    break;
                case 6:
                    double dDoubleValue3 = Double.valueOf(strNextToken).doubleValue();
                    z10 = z10 && dDoubleValue3 == f113269f.getLongitude();
                    d11 = dDoubleValue3;
                    break;
                case 7:
                    int iIntValue2 = Integer.valueOf(strNextToken).intValue();
                    z10 = z10 && iIntValue2 == 0;
                    iA = iIntValue2;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid variant: ".concat(str));
            }
        }
        if (iIntValue < 0) {
            throw new IllegalArgumentException("Invalid variant: ".concat(str));
        }
        try {
            return new j(iIntValue, fVarValueOf, zEquals, dDoubleValue, z10 ? f113269f : new b(d10, d11, iA));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Invalid variant: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i j() {
        return f113271h[this.f113276a];
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s() {
        return !Double.isNaN(this.f113279d);
    }

    private static boolean u(f fVar, i iVar) {
        int i10 = a.f113282b[fVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2;
        }
        int i11 = a.f113281a[iVar.ordinal()];
        return (i11 == 3 || i11 == 4 || i11 == 5) ? false : true;
    }

    private Object writeReplace() {
        return new SPX(this, 21);
    }

    public j A(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException("Depression angle must be a finite number.");
        }
        return m() ? this : new j(this.f113276a, this.f113277b, this.f113278c, d10, this.f113280e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f113276a == jVar.f113276a && this.f113277b == jVar.f113277b && this.f113278c == jVar.f113278c && d(this.f113279d, jVar.f113279d) && this.f113280e.getLatitude() == jVar.f113280e.getLatitude() && this.f113280e.getLongitude() == jVar.f113280e.getLongitude() && this.f113280e.a() == jVar.f113280e.a();
    }

    net.time4j.calendar.hindu.c f() {
        int i10 = this.f113276a;
        return i10 != -2 ? i10 != -1 ? new d(this) : net.time4j.calendar.hindu.b.SOLAR.a() : net.time4j.calendar.hindu.b.LUNAR.a();
    }

    public f g() {
        return this.f113277b;
    }

    int h() {
        if (m()) {
            return 1;
        }
        int i10 = a.f113281a[j().ordinal()];
        return (i10 != 1 ? i10 != 2 ? net.time4j.calendar.b0.CHAITRA : net.time4j.calendar.b0.KARTIKA : net.time4j.calendar.b0.ASHADHA).c();
    }

    public int hashCode() {
        return (this.f113277b.hashCode() * 17) + this.f113276a + (this.f113278c ? 1 : 0) + (Double.isNaN(this.f113279d) ? 100 : 100 * ((int) this.f113279d));
    }

    public net.time4j.calendar.astro.d i() {
        return this.f113280e;
    }

    public boolean k() {
        int i10 = this.f113276a;
        if (i10 == -2) {
            return true;
        }
        return i10 >= i.AMANTA.ordinal() && this.f113276a < i.PURNIMANTA.ordinal();
    }

    public boolean l() {
        return k() || n();
    }

    public boolean m() {
        return this.f113276a < 0;
    }

    public boolean n() {
        return this.f113276a == i.PURNIMANTA.ordinal();
    }

    public boolean o() {
        return !l();
    }

    public boolean p() {
        return this.f113278c;
    }

    boolean q() {
        return this.f113276a == i.MADRAS.ordinal() || this.f113276a == i.MALAYALI.ordinal();
    }

    net.time4j.calendar.hindu.c r() {
        return new j(i.AMANTA.ordinal(), this.f113277b, this.f113278c, this.f113279d, this.f113280e).f();
    }

    @Override // net.time4j.engine.q0
    public String t() {
        if (m()) {
            return "AryaSiddhanta@" + (this.f113276a == -1 ? net.time4j.calendar.hindu.b.SOLAR : net.time4j.calendar.hindu.b.LUNAR).name();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f113276a);
        sb2.append('|');
        sb2.append(this.f113277b.name());
        sb2.append('|');
        sb2.append(this.f113278c ? "elapsed" : "current");
        sb2.append('|');
        sb2.append(Double.isNaN(this.f113279d) ? "oldstyle" : Double.valueOf(this.f113279d));
        if (this.f113280e != f113269f) {
            sb2.append('|');
            sb2.append(this.f113280e.getLatitude());
            sb2.append('|');
            sb2.append(this.f113280e.getLongitude());
            int iA = this.f113280e.a();
            if (iA != 0) {
                sb2.append('|');
                sb2.append(iA);
            }
        }
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Hindu-variant=[");
        int i10 = this.f113276a;
        if (i10 == -2) {
            sb2.append("OLD-LUNAR");
        } else if (i10 != -1) {
            sb2.append(j().name());
        } else {
            sb2.append("OLD-SOLAR");
        }
        if (!m()) {
            sb2.append("|default-era=");
            sb2.append(this.f113277b.name());
            sb2.append('|');
            sb2.append(this.f113278c ? "elapsed-year-mode" : "current-year-mode");
            if (!Double.isNaN(this.f113279d)) {
                sb2.append("|depression-angle=");
                sb2.append(this.f113279d);
            }
            if (this.f113280e != f113269f) {
                sb2.append("|lat=");
                sb2.append(this.f113280e.getLatitude());
                sb2.append(",lng=");
                sb2.append(this.f113280e.getLongitude());
                int iA = this.f113280e.a();
                if (iA != 0) {
                    sb2.append(",alt=");
                    sb2.append(iA);
                }
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public j v(f fVar) {
        return (m() || this.f113277b.equals(fVar)) ? this : new j(this.f113276a, fVar, this.f113278c, this.f113279d, this.f113280e);
    }

    @Deprecated
    public j w() {
        return this;
    }

    public j x(net.time4j.calendar.astro.d dVar) {
        if (Math.abs(dVar.getLatitude()) <= 60.0d) {
            return (m() || (dVar.getLatitude() == this.f113280e.getLatitude() && dVar.getLongitude() == this.f113280e.getLongitude() && dVar.a() == this.f113280e.a())) ? this : new j(this.f113276a, this.f113277b, this.f113278c, this.f113279d, dVar);
        }
        throw new IllegalArgumentException("Latitudes beyond +/-60° degrees not supported.");
    }

    public j y() {
        return (m() || !this.f113278c) ? this : new j(this.f113276a, this.f113277b, false, this.f113279d, this.f113280e);
    }

    public j z() {
        return (m() || this.f113278c) ? this : new j(this.f113276a, this.f113277b, true, this.f113279d, this.f113280e);
    }

    private j(net.time4j.calendar.hindu.b bVar) {
        this(bVar == net.time4j.calendar.hindu.b.SOLAR ? -1 : -2, f.KALI_YUGA, true, Double.NaN, f113269f);
    }

    private j(int i10, f fVar, boolean z10, double d10, net.time4j.calendar.astro.d dVar) {
        if (i10 < -2 || i10 >= i.values().length) {
            throw new IllegalArgumentException("Undefined Hindu rule.");
        }
        if (fVar == null) {
            throw new NullPointerException("Missing default Hindu era.");
        }
        if (dVar != null) {
            if (!Double.isInfinite(d10)) {
                if (!Double.isNaN(d10) && Math.abs(d10) > 10.0d) {
                    throw new IllegalArgumentException(k0.a("Depression angle is too big: ", d10));
                }
                this.f113276a = i10;
                this.f113277b = fVar;
                this.f113278c = z10;
                this.f113279d = d10;
                this.f113280e = dVar;
                return;
            }
            throw new IllegalArgumentException("Infinite depression angle.");
        }
        throw new NullPointerException("Missing geographical location.");
    }
}