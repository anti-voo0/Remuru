package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: StatisticsUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static i2 f71283a;

    private static String a(String str, long j10, boolean z10) {
        try {
            return "{\"RequestPath\":\"" + str + "\",\"ResponseTime\":" + j10 + ",\"Success\":" + z10 + "}";
        } catch (Throwable th) {
            d3.h(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    private static String b(String str, boolean z10) {
        String strSubstring;
        try {
            strSubstring = "";
            int iIndexOf = str.indexOf("?");
            int length = str.length();
            if (iIndexOf > 0) {
                String strSubstring2 = str.substring(0, iIndexOf);
                int i10 = iIndexOf + 1;
                strSubstring = i10 < length ? str.substring(i10) : "";
                str = strSubstring2;
            }
            return "{\"RequestPath\":\"" + str + "\",\"RequestParm\":\"" + strSubstring + "\",\"IsCacheRequest\":" + z10 + "}";
        } catch (Throwable th) {
            d3.h(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static void c(Context context, String str, long j10, boolean z10) {
        try {
            String strA = a(str, j10, z10);
            if (strA != null && strA.length() > 0) {
                if (f71283a == null) {
                    f71283a = new i2(context, "sea", "7.9.0", "O002");
                }
                f71283a.a(strA);
                j2.d(f71283a, context);
            }
        } catch (Throwable th) {
            d3.h(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    public static void d(Context context, String str, boolean z10) {
        try {
            String strB = b(str, z10);
            if (strB != null && strB.length() > 0) {
                i2 i2Var = new i2(context, "sea", "7.9.0", "O006");
                i2Var.a(strB);
                j2.d(i2Var, context);
            }
        } catch (Throwable th) {
            d3.h(th, "StatisticsUtil", "recordResponseAction");
        }
    }
}