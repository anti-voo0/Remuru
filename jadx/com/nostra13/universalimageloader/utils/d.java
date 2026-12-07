package com.nostra13.universalimageloader.utils;

import android.util.Log;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f93376a = "%1$s\n%2$s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f93377b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f93378c = true;

    private d() {
    }

    public static void a(String str, Object... objArr) {
        if (f93377b) {
            h(3, null, str, objArr);
        }
    }

    @Deprecated
    public static void b() {
        f93378c = false;
    }

    public static void c(String str, Object... objArr) {
        h(6, null, str, objArr);
    }

    public static void d(Throwable th) {
        h(6, th, null, new Object[0]);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        h(6, th, str, objArr);
    }

    @Deprecated
    public static void f() {
        f93378c = true;
    }

    public static void g(String str, Object... objArr) {
        h(4, null, str, objArr);
    }

    private static void h(int i10, Throwable th, String str, Object... objArr) {
        if (f93378c) {
            if (objArr.length > 0) {
                str = String.format(str, objArr);
            }
            if (th != null) {
                if (str == null) {
                    str = th.getMessage();
                }
                str = String.format("%1$s\n%2$s", str, Log.getStackTraceString(th));
            }
            Log.println(i10, com.nostra13.universalimageloader.core.d.f93188d, str);
        }
    }

    public static void i(String str, Object... objArr) {
        h(5, null, str, objArr);
    }

    public static void j(boolean z10) {
        f93377b = z10;
    }

    public static void k(boolean z10) {
        f93378c = z10;
    }
}