package com.google.firebase.crashlytics.internal;

import android.content.Context;
import androidx.annotation.q0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88656c = "Unity";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88657d = "Flutter";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f88658e = "com.google.firebase.crashlytics.unity_version";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f88659f = "flutter_assets/NOTICES.Z";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private b f88661b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private final String f88662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private final String f88663b;

        private b() {
            int iQ = com.google.firebase.crashlytics.internal.common.k.q(f.this.f88660a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iQ != 0) {
                this.f88662a = "Unity";
                String string = f.this.f88660a.getResources().getString(iQ);
                this.f88663b = string;
                g.f88666d.k("Unity Editor version is: " + string);
                return;
            }
            if (!f.this.c("flutter_assets/NOTICES.Z")) {
                this.f88662a = null;
                this.f88663b = null;
            } else {
                this.f88662a = "Flutter";
                this.f88663b = null;
                g.f88666d.k("Development platform is: Flutter");
            }
        }
    }

    public f(Context context) {
        this.f88660a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.f88660a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f88660a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f88661b == null) {
            this.f88661b = new b();
        }
        return this.f88661b;
    }

    public static boolean g(Context context) {
        return com.google.firebase.crashlytics.internal.common.k.q(context, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }

    @q0
    public String d() {
        return f().f88662a;
    }

    @q0
    public String e() {
        return f().f88663b;
    }
}