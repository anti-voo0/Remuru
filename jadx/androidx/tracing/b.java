package androidx.tracing;

import android.os.Build;
import android.os.Trace;
import androidx.annotation.o0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Trace.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f63386a = "Trace";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f63387b = 127;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f63388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f63389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f63390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f63391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f63392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f63393h;

    private b() {
    }

    public static void a(@o0 String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            d.a(m(str), i10);
        } else {
            b(m(str), i10);
        }
    }

    private static void b(@o0 String str, int i10) {
        try {
            if (f63390e == null) {
                f63390e = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f63390e.invoke(null, Long.valueOf(f63388c), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            h("asyncTraceBegin", e10);
        }
    }

    public static void c(@o0 String str) {
        Trace.beginSection(m(str));
    }

    public static void d(@o0 String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            d.b(m(str), i10);
        } else {
            e(m(str), i10);
        }
    }

    private static void e(@o0 String str, int i10) {
        try {
            if (f63391f == null) {
                f63391f = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f63391f.invoke(null, Long.valueOf(f63388c), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            h("asyncTraceEnd", e10);
        }
    }

    public static void f() {
        Trace.endSection();
    }

    public static void g() {
        if (Build.VERSION.SDK_INT < 31) {
            try {
                if (f63393h) {
                    return;
                }
                f63393h = true;
                Trace.class.getMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e10) {
                h("setAppTracingAllowed", e10);
            }
        }
    }

    private static void h(@o0 String str, @o0 Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 29 ? d.c() : j();
    }

    private static boolean j() {
        try {
            if (f63389d == null) {
                f63388c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f63389d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f63389d.invoke(null, Long.valueOf(f63388c))).booleanValue();
        } catch (Exception e10) {
            h("isTagEnabled", e10);
            return false;
        }
    }

    public static void k(@o0 String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            d.d(m(str), i10);
        } else {
            l(m(str), i10);
        }
    }

    private static void l(@o0 String str, int i10) {
        try {
            if (f63392g == null) {
                f63392g = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f63392g.invoke(null, Long.valueOf(f63388c), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            h("traceCounter", e10);
        }
    }

    @o0
    private static String m(@o0 String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}