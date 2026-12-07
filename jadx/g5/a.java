package g5;

import android.util.Log;
import androidx.camera.camera2.internal.q2;
import androidx.camera.core.k;

/* JADX INFO: compiled from: Logging.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f96940a = "TRuntime.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f96941b = 23;

    private a() {
    }

    private static String a(String str, String str2) {
        String strA = k.a(str, str2);
        return strA.length() > 23 ? strA.substring(0, 23) : strA;
    }

    public static void b(String str, String str2) {
        Log.isLoggable(g(str), 3);
    }

    public static void c(String str, String str2, Object obj) {
        if (Log.isLoggable(g(str), 3)) {
            String.format(str2, obj);
        }
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        if (Log.isLoggable(g(str), 3)) {
            String.format(str2, obj, obj2);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (Log.isLoggable(g(str), 3)) {
            String.format(str2, objArr);
        }
    }

    public static void f(String str, String str2, Throwable th) {
        Log.isLoggable(g(str), 6);
    }

    private static String g(String str) {
        return q2.a("TRuntime.", str);
    }

    public static void h(String str, String str2, Object obj) {
        if (Log.isLoggable(g(str), 4)) {
            String.format(str2, obj);
        }
    }

    public static void i(String str, String str2, Object obj) {
        if (Log.isLoggable(g(str), 5)) {
            String.format(str2, obj);
        }
    }
}