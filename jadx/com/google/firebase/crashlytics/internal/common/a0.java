package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f88418i = "firebase_crashlytics_collection_enabled";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f88419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.g f88420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f88421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TaskCompletionSource<Void> f88422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f88423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f88424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Boolean f88425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TaskCompletionSource<Void> f88426h;

    public a0(com.google.firebase.g gVar) {
        Object obj = new Object();
        this.f88421c = obj;
        this.f88422d = new TaskCompletionSource<>();
        this.f88423e = false;
        this.f88424f = false;
        this.f88426h = new TaskCompletionSource<>();
        Context contextN = gVar.n();
        this.f88420b = gVar;
        this.f88419a = k.r(contextN);
        Boolean boolB = b();
        this.f88425g = boolB == null ? a(contextN) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.f88422d.trySetResult(null);
                    this.f88423e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.q0
    private Boolean a(Context context) {
        Boolean boolG = g(context);
        if (boolG == null) {
            this.f88424f = false;
            return null;
        }
        this.f88424f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolG));
    }

    @androidx.annotation.q0
    private Boolean b() {
        if (!this.f88419a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f88424f = false;
        return Boolean.valueOf(this.f88419a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private boolean e() {
        try {
            return this.f88420b.A();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private void f(boolean z10) {
        com.google.firebase.crashlytics.internal.g.f().b(String.format("Crashlytics automatic data collection %s by %s.", z10 ? "ENABLED" : "DISABLED", this.f88425g == null ? "global Firebase setting" : this.f88424f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    @androidx.annotation.q0
    private static Boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Could not read data collection permission from manifest", e10);
            return null;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static void i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    public void c(boolean z10) {
        if (!z10) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f88426h.trySetResult(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f88425g;
            zBooleanValue = bool != null ? bool.booleanValue() : e();
            f(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public synchronized void h(@androidx.annotation.q0 Boolean bool) {
        if (bool != null) {
            try {
                this.f88424f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f88425g = bool != null ? bool : a(this.f88420b.n());
        i(this.f88419a, bool);
        synchronized (this.f88421c) {
            try {
                if (d()) {
                    if (!this.f88423e) {
                        this.f88422d.trySetResult(null);
                        this.f88423e = true;
                    }
                } else if (this.f88423e) {
                    this.f88422d = new TaskCompletionSource<>();
                    this.f88423e = false;
                }
            } finally {
            }
        }
    }

    public Task<Void> j() {
        Task<Void> task;
        synchronized (this.f88421c) {
            task = this.f88422d.getTask();
        }
        return task;
    }

    public Task<Void> k(Executor executor) {
        return c1.j(executor, this.f88426h.getTask(), j());
    }
}