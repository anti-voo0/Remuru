package com.loc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes5.dex */
public final class au {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static long f91602l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f91591a = "/a/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f91592b = "b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f91593c = "c";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f91594d = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f91595e = "s";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f91596f = "g";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f91597g = "h";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f91598h = "e";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f91599i = "f";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f91600j = "j";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f91601k = "k";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Vector<x> f91603m = new Vector<>();

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    public static void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static String c(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        return android.support.v4.media.c.a(sb2, f91591a, str);
    }

    static List<x> a() {
        Vector<x> vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = f91603m;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return f91603m;
        }
    }

    static boolean b(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        if (str.contains(str2 + ".") && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static void a(final Context context) {
        try {
            if (System.currentTimeMillis() - f91602l < 60000) {
                return;
            }
            f91602l = System.currentTimeMillis();
            ct.a().b(new cu() { // from class: com.loc.au.1
                @Override // com.loc.cu
                public final void a() {
                    try {
                        ax.b(context);
                        ax.d(context);
                        ax.c(context);
                        cc.a(context);
                        ca.a(context);
                    } catch (RejectedExecutionException unused) {
                    } catch (Throwable th) {
                        aw.b(th, "Lg", "proL");
                    }
                }
            });
        } catch (Throwable th) {
            aw.b(th, "Lg", "proL");
        }
    }

    @TargetApi(9)
    public static void a(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void a(x xVar) {
        try {
            synchronized (Looper.getMainLooper()) {
                if (xVar != null) {
                    try {
                        if (!f91603m.contains(xVar)) {
                            f91603m.add(xVar);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    static boolean a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                String[] strArrSplit = str.split("\n");
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!TextUtils.isEmpty(strTrim) && strTrim.startsWith("at ") && strTrim.contains("uncaughtException")) {
                        return false;
                    }
                }
                for (String str3 : strArrSplit) {
                    if (b(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }
}