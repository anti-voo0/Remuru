package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: SPUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static byte[] f71200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static byte[] f71201c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71202a;

    public k1(String str) {
        this.f71202a = s0.a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public static int a(Context context, String str, String str2, int i10) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i10);
        } catch (Throwable th) {
            i1.o(th, "csp", "giv");
            return i10;
        }
    }

    public static SharedPreferences.Editor b(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return context.getSharedPreferences(str, 0).edit();
                }
            } catch (Throwable th) {
                f1.e(th, "sp", "ge");
            }
        }
        return null;
    }

    public static String c(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return u0.g(q(context, u0.y(context.getSharedPreferences(str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void d(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString(str2, u0.E(m(context, u0.p(str3))));
            e(editorEdit);
        } catch (Throwable unused) {
        }
    }

    public static void e(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.apply();
        } catch (Throwable th) {
            f1.e(th, "sp", "cm");
        }
    }

    public static void f(SharedPreferences.Editor editor, String str) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                editor.remove(str);
            } catch (Throwable th) {
                f1.e(th, "sp", "rk");
            }
        }
    }

    public static void g(SharedPreferences.Editor editor, String str, int i10) {
        try {
            editor.putInt(str, i10);
        } catch (Throwable th) {
            i1.o(th, "csp", "putPrefsInt");
        }
    }

    public static void h(SharedPreferences.Editor editor, String str, long j10) {
        if (editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            editor.putLong(str, j10);
        } catch (Throwable th) {
            i1.o(th, "csp", "plv");
        }
    }

    public static void i(SharedPreferences.Editor editor, String str, String str2) {
        if (editor != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    editor.putString(str, str2);
                }
            } catch (Throwable th) {
                f1.e(th, "sp", "ps");
            }
        }
    }

    public static void j(SharedPreferences.Editor editor, String str, boolean z10) {
        try {
            editor.putBoolean(str, z10);
        } catch (Throwable th) {
            i1.o(th, "csp", "setPrefsStr");
        }
    }

    public static boolean k(Context context, String str, String str2, boolean z10) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z10);
        } catch (Throwable th) {
            i1.o(th, "csp", "gbv");
            return z10;
        }
    }

    private static byte[] l(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = f71200b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = k0.i(context).getBytes();
        f71200b = bytes;
        return bytes;
    }

    private static byte[] m(Context context, byte[] bArr) {
        try {
            return p0.h(l(context), bArr, p(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static long n(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, 0L);
        } catch (Throwable th) {
            i1.o(th, "csp", "glv");
            return 0L;
        }
    }

    public static String o(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            i1.o(th, "csp", "gsv");
            return str3;
        }
    }

    private static byte[] p(Context context) {
        byte[] bArr = f71201c;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(l(context), 0, l(context).length / 2);
        f71201c = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    private static byte[] q(Context context, byte[] bArr) {
        try {
            return p0.e(l(context), bArr, p(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}