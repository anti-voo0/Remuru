package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import androidx.annotation.x0;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TraceCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43264a = "TraceCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f43265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f43266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f43267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f43268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f43269f;

    /* JADX INFO: compiled from: TraceCompat.java */
    @x0(29)
    static class a {
        private a() {
        }

        static void a(String str, int i10) {
            Trace.beginAsyncSection(str, i10);
        }

        static void b(String str, int i10) {
            Trace.endAsyncSection(str, i10);
        }

        static boolean c() {
            return Trace.isEnabled();
        }

        static void d(String str, long j10) {
            Trace.setCounter(str, j10);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f43265b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f43266c = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f43267d = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f43268e = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f43269f = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }

    private q0() {
    }

    public static void a(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(str, i10);
        } else {
            try {
                f43267d.invoke(null, Long.valueOf(f43265b), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    public static void b(String str) {
        Trace.beginSection(str);
    }

    public static void c(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.b(str, i10);
        } else {
            try {
                f43268e.invoke(null, Long.valueOf(f43265b), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    public static void d() {
        Trace.endSection();
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.c();
        }
        try {
            return ((Boolean) f43266c.invoke(null, Long.valueOf(f43265b))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void f(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.d(str, i10);
        } else {
            try {
                f43269f.invoke(null, Long.valueOf(f43265b), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }
}