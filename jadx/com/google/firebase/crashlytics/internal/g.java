package com.google.firebase.crashlytics.internal;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f88665c = "FirebaseCrashlytics";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f88666d = new g("FirebaseCrashlytics");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88668b = 4;

    public g(String str) {
        this.f88667a = str;
    }

    private boolean a(int i10) {
        return this.f88668b <= i10 || Log.isLoggable(this.f88667a, i10);
    }

    public static g f() {
        return f88666d;
    }

    public void b(String str) {
        c(str, null);
    }

    public void c(String str, Throwable th) {
        a(3);
    }

    public void d(String str) {
        e(str, null);
    }

    public void e(String str, Throwable th) {
        a(6);
    }

    public void g(String str) {
        h(str, null);
    }

    public void h(String str, Throwable th) {
        a(4);
    }

    public void i(int i10, String str) {
        j(i10, str, false);
    }

    public void j(int i10, String str, boolean z10) {
        if (z10 || a(i10)) {
            Log.println(i10, this.f88667a, str);
        }
    }

    public void k(String str) {
        l(str, null);
    }

    public void l(String str, Throwable th) {
        a(2);
    }

    public void m(String str) {
        n(str, null);
    }

    public void n(String str, Throwable th) {
        a(5);
    }
}