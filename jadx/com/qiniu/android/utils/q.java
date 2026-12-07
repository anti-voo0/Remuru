package com.qiniu.android.utils;

import android.util.Log;
import androidx.fragment.app.v0;
import java.util.Date;

/* JADX INFO: compiled from: LogUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f94425a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f94426b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f94427c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f94428d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f94429e;

    private q() {
    }

    public static int a(String str) {
        return n(3, null, str, null);
    }

    public static int b(String str, String str2) {
        return n(3, str, str2, null);
    }

    public static int c(String str, String str2, Throwable th) {
        return n(3, str, str2, th);
    }

    public static int d(String str) {
        return n(6, null, str, null);
    }

    public static int e(String str, String str2) {
        return n(6, str, str2, null);
    }

    public static int f(String str, String str2, Throwable th) {
        return n(6, str, str2, th);
    }

    public static void g(boolean z10) {
        f94427c = z10;
    }

    public static void h(boolean z10) {
        f94428d = z10;
    }

    public static void i(boolean z10) {
        f94429e = z10;
    }

    public static void j(boolean z10) {
        f94425a = z10;
    }

    public static int k(String str) {
        return n(4, null, str, null);
    }

    public static int l(String str, String str2) {
        return n(4, str, str2, null);
    }

    public static int m(String str, String str2, Throwable th) {
        return n(4, str, str2, th);
    }

    private static int n(int i10, String str, String str2, Throwable th) {
        if (!r(i10, str, str2, th)) {
            return -10000;
        }
        if (i10 == 2) {
            if (th == null) {
                String strP = p(str);
                if (str2 == null) {
                    str2 = "";
                }
                return Log.v(strP, str2);
            }
            String strP2 = p(str);
            if (str2 == null) {
                str2 = "";
            }
            return Log.v(strP2, str2, th);
        }
        if (i10 == 3) {
            if (th == null) {
                String strP3 = p(str);
                if (str2 == null) {
                    str2 = "";
                }
                return Log.d(strP3, str2);
            }
            String strP4 = p(str);
            if (str2 == null) {
                str2 = "";
            }
            return Log.d(strP4, str2, th);
        }
        if (i10 == 4) {
            if (th == null) {
                String strP5 = p(str);
                if (str2 == null) {
                    str2 = "";
                }
                return Log.i(strP5, str2);
            }
            String strP6 = p(str);
            if (str2 == null) {
                str2 = "";
            }
            return Log.i(strP6, str2, th);
        }
        if (i10 == 5) {
            if (th == null) {
                String strP7 = p(str);
                if (str2 == null) {
                    str2 = "";
                }
                return Log.w(strP7, str2);
            }
            String strP8 = p(str);
            if (str2 == null) {
                str2 = "";
            }
            return Log.w(strP8, str2, th);
        }
        if (i10 != 6) {
            return -10001;
        }
        if (th == null) {
            String strP9 = p(str);
            if (str2 == null) {
                str2 = "";
            }
            return Log.e(strP9, str2);
        }
        String strP10 = p(str);
        if (str2 == null) {
            str2 = "";
        }
        return Log.e(strP10, str2, th);
    }

    private static String o(String str) {
        return str != null ? str : "";
    }

    private static String p(String str) {
        String str2;
        StackTraceElement stackTraceElement;
        String str3 = "";
        String strConcat = str != null ? str.concat(":") : "";
        if (f94427c) {
            str2 = "" + new Date();
        } else {
            str2 = "";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String str4 = w.k(threadCurrentThread.getName()) + ":" + w.k(Long.valueOf(threadCurrentThread.getId())) + " ";
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        if (stackTrace.length <= 5 || (stackTraceElement = stackTrace[5]) == null) {
            return str2 + "[QiNiu:" + str4 + strConcat + "]";
        }
        String strK = f94428d ? w.k(stackTraceElement.getFileName()) : "";
        if (f94429e) {
            str3 = "->" + w.k(stackTraceElement.getMethodName());
        }
        String str5 = "->" + stackTraceElement.getLineNumber();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("[QiNiu:");
        sb2.append(str4);
        sb2.append(strConcat);
        sb2.append(strK);
        return v0.a(sb2, str3, str5, "]");
    }

    public static void q(int i10) {
        f94426b = i10;
    }

    private static boolean r(int i10, String str, String str2, Throwable th) {
        if (!f94425a || i10 < f94426b) {
            return false;
        }
        return ((str2 == null || str2.length() == 0) && th == null) ? false : true;
    }

    public static int s(String str) {
        return n(2, null, str, null);
    }

    public static int t(String str, String str2) {
        return n(2, str, str2, null);
    }

    public static int u(String str, String str2, Throwable th) {
        return n(2, str, str2, th);
    }

    public static int v(String str) {
        return n(5, null, str, null);
    }

    public static int w(String str, String str2) {
        return n(5, str, str2, null);
    }

    public static int x(String str, String str2, Throwable th) {
        return n(5, str, str2, th);
    }

    public static int y(String str, Throwable th) {
        return n(5, str, null, th);
    }
}