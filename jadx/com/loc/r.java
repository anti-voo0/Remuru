package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: HttpsDecisionUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile b f92770a = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private be f92771b = new be("HttpsDecisionUtil");

    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static r f92772a = new r();
    }

    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f92773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f92774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f92775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f92776d;

        private b() {
            this.f92774b = 0;
            this.f92773a = true;
            this.f92775c = true;
            this.f92776d = false;
        }

        public final void a(Context context) {
            if (context != null && this.f92774b <= 0) {
                this.f92774b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* synthetic */ b(byte b10) {
            this();
        }

        public final void a(boolean z10) {
            this.f92773a = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x002d A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean a() {
            boolean z10;
            if (!this.f92776d) {
                boolean z11 = Build.VERSION.SDK_INT >= 28;
                if (this.f92773a) {
                    int i10 = this.f92774b;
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
    }

    public static r a() {
        return a.f92772a;
    }

    public static void b(Context context) {
        b(context, true);
    }

    private static boolean c() {
        return false;
    }

    public static String a(String str) {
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

    private static void b(Context context, boolean z10) {
        SharedPreferences.Editor editorA = be.a(context, "open_common");
        be.a(editorA, "a3", z10);
        be.a(editorA);
    }

    public final void a(Context context) {
        if (this.f92770a == null) {
            this.f92770a = new b((byte) 0);
        }
        this.f92770a.a(be.a(context, "open_common", "a3", true));
        this.f92770a.a(context);
        ai.a(context).a();
    }

    public final boolean b() {
        if (this.f92770a == null) {
            this.f92770a = new b((byte) 0);
        }
        return this.f92770a.a();
    }

    final void a(Context context, boolean z10) {
        if (this.f92770a == null) {
            this.f92770a = new b((byte) 0);
        }
        b(context, z10);
        this.f92770a.a(z10);
    }

    public final boolean a(boolean z10) {
        if (c()) {
            return false;
        }
        return z10 || b();
    }
}