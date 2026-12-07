package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: VolleyLog.java */
/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f72610a = "Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f72611b = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f72612c = t.class.getName();

    /* JADX INFO: compiled from: VolleyLog.java */
    static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final boolean f72613c = t.f72611b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f72614d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0726a> f72615a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f72616b = false;

        /* JADX INFO: renamed from: com.android.volley.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VolleyLog.java */
        private static class C0726a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f72617a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f72618b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f72619c;

            public C0726a(String str, long j10, long j11) {
                this.f72617a = str;
                this.f72618b = j10;
                this.f72619c = j11;
            }
        }

        a() {
        }

        private long c() {
            if (this.f72615a.size() == 0) {
                return 0L;
            }
            return ((C0726a) androidx.appcompat.view.menu.d.a(this.f72615a, 1)).f72619c - this.f72615a.get(0).f72619c;
        }

        public synchronized void a(String str, long j10) {
            if (this.f72616b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f72615a.add(new C0726a(str, j10, SystemClock.elapsedRealtime()));
        }

        public synchronized void b(String str) {
            this.f72616b = true;
            long jC = c();
            if (jC <= 0) {
                return;
            }
            long j10 = this.f72615a.get(0).f72619c;
            t.b("(%-4d ms) %s", Long.valueOf(jC), str);
            for (C0726a c0726a : this.f72615a) {
                long j11 = c0726a.f72619c;
                t.b("(+%-4d) [%2d] %s", Long.valueOf(j11 - j10), Long.valueOf(c0726a.f72618b), c0726a.f72617a);
                j10 = j11;
            }
        }

        protected void finalize() throws Throwable {
            if (this.f72616b) {
                return;
            }
            b("Request on the loose");
            t.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    private static String a(String str, Object... objArr) {
        String string;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i10 = 2;
        while (true) {
            if (i10 >= stackTrace.length) {
                string = "<unknown>";
                break;
            }
            if (!stackTrace[i10].getClassName().equals(f72612c)) {
                String className = stackTrace[i10].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder sbA = androidx.camera.core.processing.util.e.a(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), ".");
                sbA.append(stackTrace[i10].getMethodName());
                string = sbA.toString();
                break;
            }
            i10++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), string, str);
    }

    public static void b(String str, Object... objArr) {
        a(str, objArr);
    }

    public static void c(String str, Object... objArr) {
        a(str, objArr);
    }

    public static void d(Throwable th, String str, Object... objArr) {
        a(str, objArr);
    }

    public static void e(String str) {
        a("Changing log tag to %s", str);
        f72610a = str;
        f72611b = Log.isLoggable(str, 2);
    }

    public static void f(String str, Object... objArr) {
        if (f72611b) {
            a(str, objArr);
        }
    }

    public static void g(String str, Object... objArr) {
        Log.wtf(f72610a, a(str, objArr));
    }

    public static void h(Throwable th, String str, Object... objArr) {
        Log.wtf(f72610a, a(str, objArr), th);
    }
}