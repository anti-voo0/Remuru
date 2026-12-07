package com.loc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f92637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f92638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f92639c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f92640d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f92641e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f92642f = "";

    public static String a(Context context) {
        try {
            return h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f92642f;
        }
    }

    public static String b(Context context) {
        try {
        } catch (Throwable th) {
            at.a(th, "AI", "gAN");
        }
        if (!"".equals(f92639c)) {
            return f92639c;
        }
        PackageManager packageManager = context.getPackageManager();
        f92639c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f92639c;
    }

    public static String c(Context context) {
        String str;
        try {
            str = f92640d;
        } catch (Throwable th) {
            at.a(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return f92640d;
        }
        String packageName = context.getPackageName();
        f92640d = packageName;
        if (!b(packageName)) {
            f92640d = context.getPackageName();
        }
        return f92640d;
    }

    public static String d(Context context) {
        try {
        } catch (Throwable th) {
            at.a(th, "AI", "gAV");
        }
        if (!"".equals(f92641e)) {
            return f92641e;
        }
        f92641e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f92641e;
        return str == null ? "" : str;
    }

    public static String e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(y.c("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String upperCase = Integer.toHexString(b10 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String strC = packageInfo.packageName;
            if (b(strC)) {
                strC = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f92640d)) {
                strC = c(context);
            }
            stringBuffer.append(strC);
            String string = stringBuffer.toString();
            f92637a = string;
            return string;
        } catch (Throwable th) {
            at.a(th, "AI", "gsp");
            return f92637a;
        }
    }

    public static String f(Context context) {
        try {
            n.a(context);
        } catch (Throwable unused) {
        }
        try {
            return h(context);
        } catch (Throwable th) {
            at.a(th, "AI", "gKy");
            return f92642f;
        }
    }

    private static String g(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(au.c(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strA = y.a(bArr);
                String str = strA.length() == 32 ? strA : "";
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
                    at.a(th, "AI", "gKe");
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

    private static String h(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        String str = f92642f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return f92642f;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            f92642f = string;
            if (string == null) {
                f92642f = g(context);
            }
        }
        return f92642f;
    }

    static void a(final Context context, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f92642f = str;
        if (context != null) {
            ct.a().b(new cu() { // from class: com.loc.m.1
                @Override // com.loc.cu
                public final void a() {
                    FileOutputStream fileOutputStream;
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        File file = new File(au.c(context, "k.store"));
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        fileOutputStream.write(y.a(str));
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        try {
                            at.a(th, "AI", "stf");
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th4) {
                                    th4.printStackTrace();
                                }
                            }
                        } catch (Throwable th5) {
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th6) {
                                    th6.printStackTrace();
                                }
                            }
                            throw th5;
                        }
                    }
                }
            });
        }
    }

    private static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c10 : str.toCharArray()) {
            if (('A' > c10 || c10 > 'z') && (('0' > c10 || c10 > ':') && c10 != '.')) {
                try {
                    aw.b(y.a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    public static void a(String str) {
        f92640d = str;
    }

    static boolean a() {
        if (f92638b) {
            return true;
        }
        if (b(f92637a)) {
            f92638b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f92637a)) {
            f92638b = false;
            f92637a = null;
            return false;
        }
        if (b(f92640d)) {
            f92638b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f92640d)) {
            f92638b = false;
            f92640d = null;
            return false;
        }
        return true;
    }
}