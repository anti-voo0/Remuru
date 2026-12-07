package com.amap.api.location;

/* JADX INFO: loaded from: classes3.dex */
public class CoordUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f71752a;

    public static native int convertToGcj(double[] dArr, double[] dArr2);

    public static boolean isLoadedSo() {
        return f71752a;
    }

    public static void setLoadedSo(boolean z10) {
        f71752a = z10;
    }
}