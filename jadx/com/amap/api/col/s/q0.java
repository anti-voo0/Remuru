package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: HttpsDecisionUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile b f71387a = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k1 f71388b = new k1("HttpsDecisionUtil");

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static q0 f71389a = new q0();
    }

    public static q0 a() {
        return a.f71389a;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("https")) {
            return str;
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.scheme("https");
            return builderBuildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void f(Context context) {
        g(context, true);
    }

    private static void g(Context context, boolean z10) {
        SharedPreferences.Editor editorB = k1.b(context, "open_common");
        k1.j(editorB, "a3", z10);
        k1.e(editorB);
    }

    public final void c(Context context) {
        if (this.f71387a == null) {
            this.f71387a = new b((byte) 0);
        }
        this.f71387a.f71391b = k1.k(context, "open_common", "a3", true);
        this.f71387a.a(context);
    }

    final void d(Context context, boolean z10) {
        if (this.f71387a == null) {
            this.f71387a = new b((byte) 0);
        }
        g(context, z10);
        this.f71387a.f71391b = z10;
    }

    public final void e(boolean z10) {
        if (this.f71387a == null) {
            this.f71387a = new b((byte) 0);
        }
        this.f71387a.d(z10);
    }

    public final boolean h(boolean z10) {
        if (z10) {
            return true;
        }
        byte b10 = 0;
        if (this.f71387a == null) {
            this.f71387a = new b(b10);
        }
        return this.f71387a.c();
    }

    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f71390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f71391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f71392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f71393d;

        private b() {
            this.f71390a = 0;
            this.f71391b = true;
            this.f71392c = true;
            this.f71393d = false;
        }

        public final void a(Context context) {
            if (context != null && this.f71390a <= 0) {
                this.f71390a = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        public final void b(boolean z10) {
            this.f71391b = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x002d A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean c() {
            boolean z10;
            if (!this.f71393d) {
                boolean z11 = Build.VERSION.SDK_INT >= 28;
                if (this.f71391b) {
                    int i10 = this.f71390a;
                    if (i10 <= 0) {
                        i10 = 28;
                    }
                    if (!(i10 >= 28)) {
                        z10 = false;
                    }
                    if (z11) {
                        if (!z11 && z10) {
                        }
                    }
                } else {
                    z10 = true;
                    if (!z11 && z10) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final void d(boolean z10) {
            this.f71393d = z10;
        }

        /* synthetic */ b(byte b10) {
            this();
        }
    }
}