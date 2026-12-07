package com.amap.api.col.s;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static long f71076l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f71065a = "/a/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f71066b = "b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f71067c = "c";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f71068d = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f71069e = "s";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f71070f = "g";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f71071g = "h";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f71072h = "e";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f71073i = "f";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f71074j = "j";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f71075k = "k";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Vector<t0> f71077m = new Vector<>();

    /* JADX INFO: compiled from: Log.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f71078a;

        a(Context context) {
            this.f71078a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                j1.k(this.f71078a);
                j1.m(this.f71078a);
                j1.l(this.f71078a);
                j2.b(this.f71078a);
                h2.b(this.f71078a);
            } catch (RejectedExecutionException unused) {
            } catch (Throwable th) {
                i1.o(th, "Lg", "proL");
            }
        }
    }

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    static List<t0> b() {
        Vector<t0> vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = f71077m;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return f71077m;
        }
    }

    public static void c(Context context) {
        try {
            if (System.currentTimeMillis() - f71076l < 60000) {
                return;
            }
            f71076l = System.currentTimeMillis();
            ExecutorService executorServiceN = i1.n();
            if (executorServiceN != null && !executorServiceN.isShutdown()) {
                executorServiceN.submit(new a(context));
            }
        } catch (Throwable th) {
            i1.o(th, "Lg", "proL");
        }
    }

    @TargetApi(9)
    public static void d(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void e(t0 t0Var) {
        try {
            synchronized (Looper.getMainLooper()) {
                try {
                    if (t0Var == null) {
                        return;
                    }
                    if (f71077m.contains(t0Var)) {
                        return;
                    }
                    f71077m.add(t0Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    static boolean f(String[] strArr, String str) {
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
                    if (h(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static void g(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    static boolean h(String[] strArr, String str) {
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

    public static String i(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        return android.support.v4.media.c.a(sb2, f71065a, str);
    }
}