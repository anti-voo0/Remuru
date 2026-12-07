package net.time4j.calendar.astro;

import androidx.camera.camera2.internal.y4;
import androidx.media3.common.z;
import net.time4j.d0;
import net.time4j.tz.p;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: AstronomicalSeason.java */
/* JADX INFO: loaded from: classes7.dex */
public enum b {
    VERNAL_EQUINOX,
    SUMMER_SOLSTICE,
    AUTUMNAL_EQUINOX,
    WINTER_SOLSTICE;

    private static final int[] A = {485, 203, 199, w.f117721q3, w.Q2, 136, 77, 74, 70, 58, 52, 50, 45, 44, 29, 18, 17, 16, 14, 12, 12, 12, 9, 8};
    private static final double[] B = {324.96d, 337.23d, 342.08d, 27.85d, 73.14d, 171.52d, 222.54d, 296.72d, 243.58d, 119.81d, 297.17d, 21.02d, 247.54d, 325.15d, 60.93d, 155.12d, 288.79d, 198.04d, 199.76d, 95.39d, 287.11d, 320.81d, 227.73d, 15.45d};
    private static final double[] C = {1934.136d, 32964.467d, 20.186d, 445267.112d, 45036.886d, 22518.443d, 65928.934d, 3034.906d, 9037.513d, 33718.147d, 150.678d, 2281.226d, 29929.562d, 31555.956d, 4443.417d, 67555.328d, 4562.452d, 62894.029d, 31436.921d, 14577.848d, 31931.756d, 34777.259d, 1222.114d, 16859.074d};

    /* JADX INFO: compiled from: AstronomicalSeason.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113010a;

        static {
            int[] iArr = new int[b.values().length];
            f113010a = iArr;
            try {
                iArr[b.VERNAL_EQUINOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113010a[b.SUMMER_SOLSTICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113010a[b.AUTUMNAL_EQUINOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113010a[b.WINTER_SOLSTICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static void a(int i10) {
        if (i10 < -2000 || i10 > 3000) {
            throw new IllegalArgumentException(y4.a("Year out of supported range: -2000 <= ", i10, " <= +3000"));
        }
    }

    private static double b(double d10) {
        return Math.cos((d10 * 3.141592653589793d) / 180.0d);
    }

    private double d(int i10) {
        double dE = e(i10);
        double d10 = (dE - 2451545.0d) / 36525.0d;
        double d11 = (35999.373d * d10) - 2.47d;
        return ((j(d10) * 1.0E-5d) / ((b(d11 * 2.0d) * 7.0E-4d) + ((b(d11) * 0.0334d) + 1.0d))) + dE;
    }

    private double e(int i10) {
        double d10;
        double d11;
        double d12;
        double d13;
        if (i10 < 1000) {
            double d14 = ((double) i10) / 1000.0d;
            int i11 = a.f113010a[ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    d12 = ((((((2.5E-4d * d14) + 0.00907d) * d14) - 0.05323d) * d14) + 365241.72562d) * d14;
                    d13 = 1721233.25401d;
                } else if (i11 == 3) {
                    d12 = ((((((7.4E-4d * d14) - 0.00297d) * d14) - 0.11677d) * d14) + 365242.49558d) * d14;
                    d13 = 1721325.70455d;
                } else {
                    if (i11 != 4) {
                        throw new AssertionError(this);
                    }
                    d10 = ((((((-0.00933d) - (6.0E-5d * d14)) * d14) - 0.00769d) * d14) + 365242.88257d) * d14;
                    d11 = 1721414.39987d;
                }
                return d12 + d13;
            }
            d10 = (((((0.00111d - (7.1E-4d * d14)) * d14) + 0.06134d) * d14) + 365242.1374d) * d14;
            d11 = 1721139.29189d;
            return d10 + d11;
        }
        double d15 = ((double) (i10 + z.U2)) / 1000.0d;
        int i12 = a.f113010a[ordinal()];
        if (i12 == 1) {
            d10 = ((((((-0.00411d) - (5.7E-4d * d15)) * d15) + 0.05169d) * d15) + 365242.37404d) * d15;
            d11 = 2451623.80984d;
        } else {
            if (i12 != 2) {
                if (i12 == 3) {
                    d12 = ((((((7.8E-4d * d15) + 0.00337d) * d15) - 0.11575d) * d15) + 365242.01767d) * d15;
                    d13 = 2451810.21715d;
                } else {
                    if (i12 != 4) {
                        throw new AssertionError(this);
                    }
                    d12 = ((((((3.2E-4d * d15) - 0.00823d) * d15) - 0.06223d) * d15) + 365242.74049d) * d15;
                    d13 = 2451900.05952d;
                }
                return d12 + d13;
            }
            d10 = (((((0.00888d - (3.0E-4d * d15)) * d15) + 0.00325d) * d15) + 365241.62603d) * d15;
            d11 = 2451716.56767d;
        }
        return d10 + d11;
    }

    public static b g(d0 d0Var) {
        int iL = d0Var.o1(p.f114398k).l();
        a(iL);
        b bVar = VERNAL_EQUINOX;
        if (d0Var.h(bVar.c(iL))) {
            return WINTER_SOLSTICE;
        }
        b bVar2 = SUMMER_SOLSTICE;
        if (d0Var.h(bVar2.c(iL))) {
            return bVar;
        }
        b bVar3 = AUTUMNAL_EQUINOX;
        if (d0Var.h(bVar3.c(iL))) {
            return bVar2;
        }
        b bVar4 = WINTER_SOLSTICE;
        return d0Var.h(bVar4.c(iL)) ? bVar3 : bVar4;
    }

    private static double j(double d10) {
        double dB = 0.0d;
        for (int i10 = 0; i10 < 24; i10++) {
            dB += ((double) A[i10]) * b((C[i10] * d10) + B[i10]);
        }
        return dB;
    }

    public d0 c(int i10) {
        double dB;
        net.time4j.scale.f fVar;
        a(i10);
        double d10 = (d(i10) - 2441317.5d) * 86400.0d;
        boolean zU0 = net.time4j.scale.d.v0().U0();
        if (!zU0 || i10 < 1972) {
            dB = d10 - net.time4j.scale.f.b(i10, (ordinal() + 1) * 3);
            fVar = net.time4j.scale.f.UT;
        } else {
            dB = d10 - 42.184d;
            fVar = net.time4j.scale.f.UTC;
        }
        long jFloor = (long) Math.floor(dB);
        int i11 = (int) ((dB - jFloor) * 1.0E9d);
        if (!zU0) {
            jFloor += 63072000;
            fVar = net.time4j.scale.f.POSIX;
        }
        return d0.a1(jFloor, i11, fVar);
    }

    public e f(int i10) {
        a(i10);
        return e.j(d(i10));
    }

    public b h() {
        return this;
    }

    public b i() {
        return values()[(ordinal() + 2) % 4];
    }
}