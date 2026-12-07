package com.github.gzuliyujiang.oaid;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: DeviceIdentifier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f77160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f77161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile String f77162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile String f77163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f77164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f77165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile String f77166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f77167h;

    /* JADX INFO: compiled from: DeviceIdentifier.java */
    static class a implements e {
        a() {
        }

        @Override // com.github.gzuliyujiang.oaid.e
        public void a(String result) {
            String unused = d.f77163d = result;
        }

        @Override // com.github.gzuliyujiang.oaid.e
        public void b(Exception error) {
            String unused = d.f77163d = "";
        }
    }

    private d() {
    }

    public static String b(Context context) {
        if (f77164e == null) {
            synchronized (d.class) {
                try {
                    if (f77164e == null) {
                        f77164e = c.d(context);
                    }
                } finally {
                }
            }
        }
        if (f77164e == null) {
            f77164e = "";
        }
        return f77164e;
    }

    public static String c() {
        if (TextUtils.isEmpty(f77161b)) {
            synchronized (d.class) {
                try {
                    if (TextUtils.isEmpty(f77161b)) {
                        f77161b = c.f();
                    }
                } finally {
                }
            }
        }
        if (f77161b == null) {
            f77161b = "";
        }
        return f77161b;
    }

    public static String d(Context context) {
        if (f77167h == null) {
            synchronized (d.class) {
                try {
                    if (f77167h == null) {
                        f77167h = c.h(context);
                    }
                } finally {
                }
            }
        }
        if (f77167h == null) {
            f77167h = "";
        }
        return f77167h;
    }

    public static String e(Context context) {
        if (f77162c == null) {
            synchronized (d.class) {
                try {
                    if (f77162c == null) {
                        f77162c = c.n(context);
                    }
                } finally {
                }
            }
        }
        if (f77162c == null) {
            f77162c = "";
        }
        return f77162c;
    }

    public static String f(Context context) {
        if (TextUtils.isEmpty(f77163d)) {
            synchronized (d.class) {
                try {
                    if (TextUtils.isEmpty(f77163d)) {
                        f77163d = c.k();
                        if (f77163d == null || f77163d.length() == 0) {
                            c.l(context, new a());
                        }
                    }
                } finally {
                }
            }
        }
        if (f77163d == null) {
            f77163d = "";
        }
        return f77163d;
    }

    public static String g() {
        if (f77166g == null) {
            synchronized (d.class) {
                try {
                    if (f77166g == null) {
                        f77166g = c.m();
                    }
                } finally {
                }
            }
        }
        if (f77166g == null) {
            f77166g = "";
        }
        return f77166g;
    }

    public static String h() {
        if (f77165f == null) {
            synchronized (d.class) {
                try {
                    if (f77165f == null) {
                        f77165f = c.r();
                    }
                } finally {
                }
            }
        }
        if (f77165f == null) {
            f77165f = "";
        }
        return f77165f;
    }

    public static void i(Application application) {
        if (f77160a) {
            return;
        }
        synchronized (d.class) {
            try {
                if (!f77160a) {
                    c.s(application);
                    f77160a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}