package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f88429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<g> f88430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f88431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f88432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f88433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f88434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.firebase.crashlytics.internal.f f88435h;

    public b(String str, String str2, List<g> list, String str3, String str4, String str5, String str6, com.google.firebase.crashlytics.internal.f fVar) {
        this.f88428a = str;
        this.f88429b = str2;
        this.f88430c = list;
        this.f88431d = str3;
        this.f88432e = str4;
        this.f88433f = str5;
        this.f88434g = str6;
        this.f88435h = fVar;
    }

    public static b a(Context context, f0 f0Var, String str, String str2, List<g> list, com.google.firebase.crashlytics.internal.f fVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = f0Var.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strB = b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new b(str, str2, list, strG, packageName, strB, str3, fVar);
    }

    private static String b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}