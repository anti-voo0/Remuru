package androidx.media3.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f48845a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f48846b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48847c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48848d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48849e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private static int f48851g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private static boolean f48852h = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f48850f = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private static b f48853i = b.f48854a;

    /* JADX INFO: compiled from: Log.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Log.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48854a = new a();

        /* JADX INFO: compiled from: Log.java */
        class a implements b {
            a() {
            }

            @Override // androidx.media3.common.util.c0.b
            public void a(String str, String str2, @androidx.annotation.q0 Throwable th) {
                c0.a(str2, th);
            }

            @Override // androidx.media3.common.util.c0.b
            public void b(String str, String str2, @androidx.annotation.q0 Throwable th) {
                c0.a(str2, th);
            }

            @Override // androidx.media3.common.util.c0.b
            public void c(String str, String str2, @androidx.annotation.q0 Throwable th) {
                c0.a(str2, th);
            }

            @Override // androidx.media3.common.util.c0.b
            public void d(String str, String str2, @androidx.annotation.q0 Throwable th) {
                c0.a(str2, th);
            }
        }

        void a(String str, String str2, @androidx.annotation.q0 Throwable th);

        void b(String str, String str2, @androidx.annotation.q0 Throwable th);

        void c(String str, String str2, @androidx.annotation.q0 Throwable th);

        void d(String str, String str2, @androidx.annotation.q0 Throwable th);
    }

    private c0() {
    }

    @md.d
    public static String a(String str, @androidx.annotation.q0 Throwable th) {
        String strG = g(th);
        if (TextUtils.isEmpty(strG)) {
            return str;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, "\n  ");
        sbA.append(strG.replace("\n", "\n  "));
        sbA.append('\n');
        return sbA.toString();
    }

    @md.d
    public static void b(@androidx.annotation.e1(max = 23) String str, String str2) {
        synchronized (f48850f) {
            try {
                if (f48851g == 0) {
                    f48853i.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @md.d
    public static void c(@androidx.annotation.e1(max = 23) String str, String str2, @androidx.annotation.q0 Throwable th) {
        synchronized (f48850f) {
            try {
                if (f48851g == 0) {
                    f48853i.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @md.d
    public static void d(@androidx.annotation.e1(max = 23) String str, String str2) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 3) {
                    f48853i.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @md.d
    public static void e(@androidx.annotation.e1(max = 23) String str, String str2, @androidx.annotation.q0 Throwable th) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 3) {
                    f48853i.c(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @md.d
    public static int f() {
        int i10;
        synchronized (f48850f) {
            i10 = f48851g;
        }
        return i10;
    }

    @androidx.annotation.q0
    @md.d
    public static String g(@androidx.annotation.q0 Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f48850f) {
            try {
                if (j(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f48852h) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @md.d
    public static void h(@androidx.annotation.e1(max = 23) String str, String str2) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 1) {
                    f48853i.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @md.d
    public static void i(@androidx.annotation.e1(max = 23) String str, String str2, @androidx.annotation.q0 Throwable th) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 1) {
                    f48853i.d(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @md.d
    private static boolean j(@androidx.annotation.q0 Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void k(int i10) {
        synchronized (f48850f) {
            f48851g = i10;
        }
    }

    public static void l(boolean z10) {
        synchronized (f48850f) {
            f48852h = z10;
        }
    }

    public static void m(b bVar) {
        synchronized (f48850f) {
            f48853i = bVar;
        }
    }

    @md.d
    public static void n(@androidx.annotation.e1(max = 23) String str, String str2) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 2) {
                    f48853i.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @md.d
    public static void o(@androidx.annotation.e1(max = 23) String str, String str2, @androidx.annotation.q0 Throwable th) {
        synchronized (f48850f) {
            try {
                if (f48851g <= 2) {
                    f48853i.a(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}