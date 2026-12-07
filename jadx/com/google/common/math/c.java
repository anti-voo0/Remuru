package com.google.common.math;

import com.google.common.base.j0;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;

/* JADX INFO: compiled from: DoubleMath.java */
/* JADX INFO: loaded from: classes4.dex */
@e
@com.google.common.annotations.b(emulated = true)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f84289a = -2.147483648E9d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f84290b = 2.147483647E9d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f84291c = -9.223372036854776E18d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double f84292d = 9.223372036854776E18d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.e
    static final int f84294f = 170;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f84293e = Math.log(2.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @com.google.common.annotations.e
    static final double[] f84295g = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: compiled from: DoubleMath.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84296a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f84296a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84296a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84296a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84296a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84296a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f84296a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84296a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f84296a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private c() {
    }

    @com.google.common.annotations.c
    @y5.a
    private static double a(double argument) {
        j0.d(d.d(argument));
        return argument;
    }

    public static double b(int n10) {
        i.e("n", n10);
        if (n10 > 170) {
            return Double.POSITIVE_INFINITY;
        }
        double d10 = 1.0d;
        for (int i10 = (n10 & (-16)) + 1; i10 <= n10; i10++) {
            d10 *= (double) i10;
        }
        return d10 * f84295g[n10 >> 4];
    }

    public static int c(double a10, double b10, double tolerance) {
        if (d(a10, b10, tolerance)) {
            return 0;
        }
        if (a10 < b10) {
            return -1;
        }
        if (a10 > b10) {
            return 1;
        }
        return Boolean.compare(Double.isNaN(a10), Double.isNaN(b10));
    }

    public static boolean d(double a10, double b10, double tolerance) {
        i.d("tolerance", tolerance);
        if (Math.copySign(a10 - b10, 1.0d) <= tolerance || a10 == b10) {
            return true;
        }
        return Double.isNaN(a10) && Double.isNaN(b10);
    }

    @com.google.common.annotations.c
    public static boolean e(double x10) {
        if (d.d(x10)) {
            return x10 == 0.0d || 52 - Long.numberOfTrailingZeros(d.c(x10)) <= Math.getExponent(x10);
        }
        return false;
    }

    @com.google.common.annotations.c
    public static boolean f(double x10) {
        if (x10 > 0.0d && d.d(x10)) {
            long jC = d.c(x10);
            if ((jC & (jC - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    public static double g(double x10) {
        return Math.log(x10) / f84293e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @com.google.common.annotations.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int h(double x10, RoundingMode mode) {
        boolean zF;
        j0.e(x10 > 0.0d && d.d(x10), "x must be positive and finite");
        int exponent = Math.getExponent(x10);
        if (!d.e(x10)) {
            return h(x10 * 4.503599627370496E15d, mode) - 52;
        }
        switch (a.f84296a[mode.ordinal()]) {
            case 1:
                i.k(f(x10));
                return !z ? exponent + 1 : exponent;
            case 2:
                if (!z) {
                }
                break;
            case 3:
                z = !f(x10);
                if (!z) {
                }
                break;
            case 4:
                z = exponent < 0;
                zF = f(x10);
                z &= !zF;
                if (!z) {
                }
                break;
            case 5:
                z = exponent >= 0;
                zF = f(x10);
                z &= !zF;
                if (!z) {
                }
                break;
            case 6:
            case 7:
            case 8:
                double dG = d.g(x10);
                if (dG * dG > 2.0d) {
                    z = true;
                }
                if (!z) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }

    @com.google.common.annotations.c
    @Deprecated
    public static double i(Iterable<? extends Number> values) {
        return j(values.iterator());
    }

    @com.google.common.annotations.c
    @Deprecated
    public static double j(Iterator<? extends Number> values) {
        j0.e(values.hasNext(), "Cannot take mean of 0 values");
        double dDoubleValue = values.next().doubleValue();
        a(dDoubleValue);
        long j10 = 1;
        while (values.hasNext()) {
            double dDoubleValue2 = values.next().doubleValue();
            a(dDoubleValue2);
            j10++;
            dDoubleValue += (dDoubleValue2 - dDoubleValue) / j10;
        }
        return dDoubleValue;
    }

    @com.google.common.annotations.c
    @Deprecated
    public static double k(double... values) {
        j0.e(values.length > 0, "Cannot take mean of 0 values");
        double d10 = values[0];
        a(d10);
        long j10 = 1;
        for (int i10 = 1; i10 < values.length; i10++) {
            a(values[i10]);
            j10++;
            d10 += (values[i10] - d10) / j10;
        }
        return d10;
    }

    @Deprecated
    public static double l(int... values) {
        j0.e(values.length > 0, "Cannot take mean of 0 values");
        long j10 = 0;
        for (int i10 : values) {
            j10 += (long) i10;
        }
        return j10 / ((double) values.length);
    }

    @Deprecated
    public static double m(long... values) {
        j0.e(values.length > 0, "Cannot take mean of 0 values");
        double d10 = values[0];
        long j10 = 1;
        for (int i10 = 1; i10 < values.length; i10++) {
            j10++;
            d10 += (values[i10] - d10) / j10;
        }
        return d10;
    }

    @com.google.common.annotations.c
    static double n(double x10, RoundingMode mode) {
        if (!d.d(x10)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.f84296a[mode.ordinal()]) {
            case 1:
                i.k(e(x10));
                return x10;
            case 2:
                return (x10 >= 0.0d || e(x10)) ? x10 : ((long) x10) - 1;
            case 3:
                return (x10 <= 0.0d || e(x10)) ? x10 : ((long) x10) + 1;
            case 4:
                return x10;
            case 5:
                if (e(x10)) {
                    return x10;
                }
                return ((long) x10) + ((long) (x10 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(x10);
            case 7:
                double dRint = Math.rint(x10);
                return Math.abs(x10 - dRint) == 0.5d ? Math.copySign(0.5d, x10) + x10 : dRint;
            case 8:
                double dRint2 = Math.rint(x10);
                return Math.abs(x10 - dRint2) == 0.5d ? x10 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    @com.google.common.annotations.c
    public static BigInteger o(double x10, RoundingMode mode) {
        double dN = n(x10, mode);
        if ((f84291c - dN < 1.0d) && (dN < f84292d)) {
            return BigInteger.valueOf((long) dN);
        }
        BigInteger bigIntegerShiftLeft = BigInteger.valueOf(d.c(dN)).shiftLeft(Math.getExponent(dN) - 52);
        return dN < 0.0d ? bigIntegerShiftLeft.negate() : bigIntegerShiftLeft;
    }

    @com.google.common.annotations.c
    public static int p(double x10, RoundingMode mode) {
        double dN = n(x10, mode);
        i.a((dN > -2.147483649E9d) & (dN < 2.147483648E9d), x10, mode);
        return (int) dN;
    }

    @com.google.common.annotations.c
    public static long q(double x10, RoundingMode mode) {
        double dN = n(x10, mode);
        i.a((f84291c - dN < 1.0d) & (dN < f84292d), x10, mode);
        return (long) dN;
    }
}