package net.time4j.calendar.astro;

/* JADX INFO: compiled from: AstroUtils.java */
/* JADX INFO: loaded from: classes7.dex */
class a {
    a() {
    }

    static double a(double d10) {
        return (1.02d / Math.tan(Math.toRadians((10.3d / (5.11d + d10)) + d10))) + 0.0019279d;
    }

    static double b(double d10) {
        double dFloor = Math.floor(d10);
        double d11 = (d10 - dFloor) * 86400.0d;
        double d12 = (d10 - 51544.5d) / 36525.0d;
        double d13 = ((((0.093104d - (6.2E-6d * d12)) * d12) * d12) + ((d11 * 1.0027379093d) + ((((dFloor - 51544.5d) / 36525.0d) * 8640184.812866d) + 24110.54841d))) / 86400.0d;
        return (d13 - Math.floor(d13)) * 2.0d * 3.141592653589793d;
    }

    static int c(double d10) {
        long jDoubleToLongBits = Double.doubleToLongBits(d10);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    static double d(int i10) {
        return Math.pow(1.0d - ((((double) i10) * 0.0065d) / 288.15d), 4.255d);
    }

    static double e(double d10) {
        while (Double.compare(0.0d, d10) > 0) {
            d10 += 360.0d;
        }
        while (Double.compare(d10, 360.0d) >= 0) {
            d10 -= 360.0d;
        }
        return d10;
    }
}