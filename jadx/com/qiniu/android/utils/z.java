package com.qiniu.android.utils;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes5.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f94443a;

    private z() {
    }

    public static Long a(Long l10, Long l11) {
        if (l10 == null || l10.longValue() < 0 || l11 == null || l11.longValue() == 0) {
            return null;
        }
        return Long.valueOf((l10.longValue() * 1000) / l11.longValue());
    }

    public static long b() {
        return c() / 1000;
    }

    public static long c() {
        return new Date().getTime();
    }

    public static long d(Date date, Date date2) {
        if (date == null || date2 == null) {
            return 0L;
        }
        return date2.getTime() - date.getTime();
    }

    private static String e(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (lowerCase.startsWith("unknown") || lowerCase.startsWith("alps") || lowerCase.startsWith("android") || lowerCase.startsWith("sprd") || lowerCase.startsWith("spreadtrum") || lowerCase.startsWith("rockchip") || lowerCase.startsWith("wondermedia") || lowerCase.startsWith("mtk") || lowerCase.startsWith("mt65") || lowerCase.startsWith("nvidia") || lowerCase.startsWith("brcm") || lowerCase.startsWith("marvell") || str2.toLowerCase(Locale.getDefault()).contains(lowerCase)) {
            return null;
        }
        return str;
    }

    public static String f(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static String g() {
        Context contextA = g.a();
        return contextA == null ? "" : a.d(contextA);
    }

    public static Integer h() {
        return Integer.valueOf(Process.myPid());
    }

    @Deprecated
    public static Integer i() {
        return null;
    }

    public static Long j() {
        return Long.valueOf(Thread.currentThread().getId());
    }

    private static String k(String str, String str2) {
        String str3;
        if (str2 == null) {
            str2 = "";
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 4) {
            str3 = Integer.parseInt(strArrSplit[0]) + "-" + Integer.parseInt(strArrSplit[1]);
        } else {
            str3 = null;
        }
        return androidx.camera.core.impl.utils.i.a(str2, "-", str3);
    }

    private static String l(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        String[] strArrSplit = str.split(":");
        String[] strArr = new String[8];
        strArr[0] = "0000";
        strArr[1] = "0000";
        strArr[2] = "0000";
        strArr[3] = "0000";
        strArr[4] = "0000";
        strArr[5] = "0000";
        strArr[6] = "0000";
        int i10 = 7;
        strArr[7] = "0000";
        String[] strArr2 = {"0000", "000", "00", "0", ""};
        int i11 = 0;
        while (i11 < strArrSplit.length) {
            String str3 = strArrSplit[i11];
            if (str3.length() <= 0) {
                break;
            }
            strArr[i11] = android.support.v4.media.c.a(new StringBuilder(), strArr2[str3.length()], str3);
            i11++;
        }
        int length = strArrSplit.length - 1;
        while (i11 < length) {
            String str4 = strArrSplit[length];
            if (str4.length() <= 0) {
                break;
            }
            strArr[i10] = android.support.v4.media.c.a(new StringBuilder(), strArr2[str4.length()], str4);
            length--;
            i10--;
        }
        return androidx.camera.core.impl.utils.i.a(str2, "-ipv6-", w.e((String[]) Arrays.copyOfRange(strArr, 0, 4), "-"));
    }

    @Deprecated
    public static String m(String str, String str2) {
        if (str != null && str.length() != 0) {
            if (str.contains(":")) {
                return l(str, str2);
            }
            if (str.contains(".")) {
                return k(str, str2);
            }
        }
        return str2;
    }

    public static String n(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        if (str2 == null || str2.length() == 0) {
            return androidx.camera.core.impl.utils.i.a(str, "-", str3);
        }
        if (str2.contains(":")) {
            str3 = l(str2, str3);
        } else if (str2.contains(".")) {
            str3 = k(str2, str3);
        }
        return androidx.camera.core.impl.utils.i.a(str, "-", str3);
    }

    public static boolean o() {
        Boolean bool = f94443a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context contextA = g.a();
        if (contextA == null) {
            return false;
        }
        try {
            Boolean boolValueOf = Boolean.valueOf((contextA.getApplicationInfo().flags & 2) != 0);
            f94443a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean p(String str) {
        if (w.d(str)) {
            return false;
        }
        return m.d(str);
    }

    public static String q() {
        Context contextA = g.a();
        if (contextA == null) {
            return null;
        }
        return contextA.getCacheDir().getAbsolutePath() + "/qiniu";
    }

    public static String r() {
        return "Android";
    }

    public static String s() {
        return "8.8.0";
    }

    public static String t() {
        try {
            String str = Build.MODEL;
            String strTrim = str != null ? str.trim() : "";
            String strE = e(Build.MANUFACTURER.trim(), strTrim);
            if (TextUtils.isEmpty(strE)) {
                strE = e(Build.BRAND.trim(), strTrim);
            }
            String str2 = Build.VERSION.SDK;
            return strE + "/" + strTrim + "/" + (str2 != null ? str2 : "");
        } catch (Throwable unused) {
            return "-";
        }
    }

    public static String u() {
        try {
            String str = Build.VERSION.RELEASE;
            return str == null ? "-" : w.i(str.trim());
        } catch (Throwable unused) {
            return "-";
        }
    }
}