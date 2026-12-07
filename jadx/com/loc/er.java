package com.loc;

/* JADX INFO: compiled from: GeoUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class er {
    public static double a(double d10, double d11, double d12, double d13) {
        double d14 = (((90.0d - d11) * 21412.0d) / 90.0d) + 6356725.0d;
        double dCos = ((d12 * 0.01745329238474369d) - (d10 * 0.01745329238474369d)) * Math.cos((3.1415927410125732d * d11) / 180.0d) * d14;
        double d15 = ((d13 * 0.01745329238474369d) - (d11 * 0.01745329238474369d)) * d14;
        return Math.pow((d15 * d15) + (dCos * dCos), 0.5d);
    }
}