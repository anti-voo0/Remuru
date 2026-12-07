package com.loc;

import android.content.Context;
import androidx.compose.animation.core.s0;
import com.amap.api.location.DPoint;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OffsetUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static double f92479a = 3.141592653589793d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<DPoint> f92480b = new ArrayList(Arrays.asList(new DPoint(23.379947d, 119.757001d), new DPoint(24.983296d, 120.474496d), new DPoint(25.518722d, 121.359866d), new DPoint(25.41329d, 122.443582d), new DPoint(24.862708d, 122.288354d), new DPoint(24.461292d, 122.188319d), new DPoint(21.584761d, 120.968923d), new DPoint(21.830837d, 120.654445d)));

    private static double a(double d10) {
        return s0.a(f92479a / 180.0d, d10 * 3000.0d, 2.0E-5d);
    }

    private static double b(double d10) {
        return Math.cos((f92479a / 180.0d) * d10 * 3000.0d) * 3.0E-6d;
    }

    private static double c(double d10) {
        return new BigDecimal(d10).setScale(8, 4).doubleValue();
    }

    private static DPoint d(double d10, double d11) {
        DPoint dPoint = new DPoint();
        double d12 = (d11 * d11) + (d10 * d10);
        double dSqrt = ((Math.sqrt(d12) + a(d11)) * Math.cos(Math.atan2(d11, d10) + b(d10))) + 0.0065d;
        double dSqrt2 = ((Math.sqrt(d12) + a(d11)) * Math.sin(Math.atan2(d11, d10) + b(d10))) + 0.006d;
        dPoint.setLongitude(c(dSqrt));
        dPoint.setLatitude(c(dSqrt2));
        return dPoint;
    }

    private static boolean e(double d10, double d11) {
        return fv.a(new DPoint(d10, d11), f92480b);
    }

    private static DPoint f(double d10, double d11) {
        DPoint dPointG = g(d10, d11);
        return new DPoint((d10 * 2.0d) - dPointG.getLatitude(), (d11 * 2.0d) - dPointG.getLongitude());
    }

    private static DPoint g(double d10, double d11) {
        double d12 = d11 - 105.0d;
        double d13 = d10 - 35.0d;
        double dH = h(d12, d13);
        double dI = i(d12, d13);
        double d14 = (d10 / 180.0d) * f92479a;
        double dSin = Math.sin(d14);
        double d15 = 1.0d - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d15);
        return new DPoint(d10 + ((dH * 180.0d) / ((6335552.717000426d / (d15 * dSqrt)) * f92479a)), d11 + ((dI * 180.0d) / ((Math.cos(d14) * (6378245.0d / dSqrt)) * f92479a)));
    }

    private static double h(double d10, double d11) {
        double d12 = d10 * 2.0d;
        return ((((Math.sin((f92479a * d11) / 30.0d) * 320.0d) + s0.a(d11 / 12.0d, f92479a, 160.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d11 / 3.0d) * f92479a) * 40.0d) + s0.a(d11, f92479a, 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d12 * f92479a) * 20.0d) + s0.a(d10 * 6.0d, f92479a, 20.0d)) * 2.0d) / 3.0d) + (Math.sqrt(Math.abs(d10)) * 0.2d) + b0.g.a(d10, 0.1d, d11, b0.g.a(d11, 0.2d, d11, (d11 * 3.0d) + (-100.0d) + d12));
    }

    private static double i(double d10, double d11) {
        double d12 = d10 * 0.1d;
        double d13 = d12 * d10;
        double d14 = d12 * d11;
        return ((((Math.sin((d10 / 30.0d) * f92479a) * 300.0d) + s0.a(d10 / 12.0d, f92479a, 150.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d10 / 3.0d) * f92479a) * 40.0d) + s0.a(d10, f92479a, 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d10 * 2.0d) * f92479a) * 20.0d) + s0.a(d10 * 6.0d, f92479a, 20.0d)) * 2.0d) / 3.0d) + (Math.sqrt(Math.abs(d10)) * 0.1d) + d14 + d13 + (d11 * 2.0d) + d10 + 300.0d;
    }

    private static double b(double d10, double d11) {
        return ((d11 / 9000.0d) * Math.cos(d10 / 100000.0d)) + ((d10 / 18000.0d) * Math.sin(d11 / 100000.0d));
    }

    private static DPoint c(double d10, double d11) {
        double d12 = ((long) (d10 * 100000.0d)) % 36000000;
        double d13 = ((long) (d11 * 100000.0d)) % 36000000;
        double d14 = (int) ((-a(d12, d13)) + d12);
        double d15 = (int) ((-b(d12, d13)) + d13);
        double d16 = (int) ((-a(d14, d15)) + d12 + ((double) (d12 > 0.0d ? 1 : -1)));
        return new DPoint(((double) ((int) (((-b(d16, d15)) + d13) + ((double) (d13 > 0.0d ? 1 : -1))))) / 100000.0d, d16 / 100000.0d);
    }

    private static double a(double d10, double d11) {
        return ((d11 / 9000.0d) * Math.sin(d10 / 100000.0d)) + ((d10 / 18000.0d) * Math.cos(d11 / 100000.0d));
    }

    public static DPoint b(Context context, DPoint dPoint) {
        try {
            return !fv.a(dPoint.getLatitude(), dPoint.getLongitude()) ? dPoint : a(context, c(dPoint.getLongitude(), dPoint.getLatitude()));
        } catch (Throwable th) {
            fv.a(th, "OffsetUtil", "marbar2G");
            return dPoint;
        }
    }

    private static DPoint c(DPoint dPoint) {
        DPoint dPointA = null;
        double longitude = 0.006401062d;
        double latitude = 0.0060424805d;
        for (int i10 = 0; i10 < 2; i10++) {
            dPointA = a(dPoint.getLongitude(), dPoint.getLatitude(), longitude, latitude);
            longitude = dPoint.getLongitude() - dPointA.getLongitude();
            latitude = dPoint.getLatitude() - dPointA.getLatitude();
        }
        return dPointA;
    }

    private static DPoint a(double d10, double d11, double d12, double d13) {
        DPoint dPoint = new DPoint();
        double d14 = d10 - d12;
        double d15 = d11 - d13;
        DPoint dPointD = d(d14, d15);
        dPoint.setLongitude(c((d10 + d14) - dPointD.getLongitude()));
        dPoint.setLatitude(c((d11 + d15) - dPointD.getLatitude()));
        return dPoint;
    }

    private static DPoint b(DPoint dPoint) {
        try {
            if (!fv.a(dPoint.getLatitude(), dPoint.getLongitude())) {
                return dPoint;
            }
            double[] dArrA = ge.a(dPoint.getLongitude(), dPoint.getLatitude());
            return new DPoint(dArrA[1], dArrA[0]);
        } catch (Throwable th) {
            fv.a(th, "OffsetUtil", "cover part2");
            return dPoint;
        }
    }

    public static DPoint a(Context context, DPoint dPoint) {
        if (context == null) {
            return null;
        }
        return b(dPoint);
    }

    public static DPoint a(DPoint dPoint) {
        if (dPoint != null) {
            try {
                if (fv.a(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return c(dPoint);
                }
                if (!e(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return dPoint;
                }
                DPoint dPointC = c(dPoint);
                return f(dPointC.getLatitude(), dPointC.getLongitude());
            } catch (Throwable th) {
                fv.a(th, "OffsetUtil", "b2G");
            }
        }
        return dPoint;
    }
}