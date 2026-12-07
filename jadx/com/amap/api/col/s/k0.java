package com.amap.api.col.s;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f71194a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f71195b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f71196c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f71197d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f71198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static boolean f71199f;

    public static String a(Context context) {
        try {
            return k(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f71197d;
        }
    }

    static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f71197d = str;
    }

    static boolean c() {
        if (f71199f) {
            return true;
        }
        if (e(f71198e)) {
            f71199f = true;
            return true;
        }
        if (!TextUtils.isEmpty(f71198e)) {
            f71199f = false;
            f71198e = null;
            return false;
        }
        if (e(f71195b)) {
            f71199f = true;
            return true;
        }
        if (!TextUtils.isEmpty(f71195b)) {
            f71199f = false;
            f71195b = null;
            return false;
        }
        return true;
    }

    public static String d(Context context) {
        try {
        } catch (Throwable th) {
            f1.e(th, "AI", "gAN");
        }
        if (!"".equals(f71194a)) {
            return f71194a;
        }
        PackageManager packageManager = context.getPackageManager();
        f71194a = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f71194a;
    }

    private static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c10 : str.toCharArray()) {
            if (('A' > c10 || c10 > 'z') && (('0' > c10 || c10 > ':') && c10 != '.')) {
                try {
                    i1.l(u0.a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    public static String f(Context context) {
        String str;
        try {
            str = f71195b;
        } catch (Throwable th) {
            f1.e(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return f71195b;
        }
        String packageName = context.getPackageName();
        f71195b = packageName;
        if (!e(packageName)) {
            f71195b = context.getPackageName();
        }
        return f71195b;
    }

    public static String g(Context context) {
        try {
        } catch (Throwable th) {
            f1.e(th, "AI", "gAV");
        }
        if (!"".equals(f71196c)) {
            return f71196c;
        }
        f71196c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f71196c;
        return str == null ? "" : str;
    }

    public static String h(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(u0.u("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String upperCase = Integer.toHexString(b10 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String strF = packageInfo.packageName;
            if (e(strF)) {
                strF = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f71195b)) {
                strF = f(context);
            }
            stringBuffer.append(strF);
            String string = stringBuffer.toString();
            f71198e = string;
            return string;
        } catch (Throwable th) {
            f1.e(th, "AI", "gsp");
            return f71198e;
        }
    }

    public static String i(Context context) {
        try {
            l0.c(context);
        } catch (Throwable unused) {
        }
        try {
            return k(context);
        } catch (Throwable th) {
            f1.e(th, "AI", "gKy");
            return f71197d;
        }
    }

    private static String j(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(g1.i(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strG = u0.g(bArr);
                String str = strG.length() == 32 ? strG : "";
                try {
                    fileInputStream.close();
                    return str;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return str;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    f1.e(th, "AI", "gKe");
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    return "";
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            fileInputStream = null;
            th = th6;
        }
    }

    private static String k(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        String str = f71197d;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return f71197d;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            f71197d = string;
            if (string == null) {
                f71197d = j(context);
            }
        }
        return f71197d;
    }
}