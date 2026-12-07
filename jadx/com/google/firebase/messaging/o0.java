package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes5.dex */
class o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89984f = "com.google.android.c2dm.permission.SEND";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f89985g = "com.google.android.gms";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89986h = "com.google.iid.TOKEN_REQUEST";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89987i = "com.google.android.c2dm.intent.REGISTER";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f89988j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f89989k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f89990l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private String f89992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private String f89993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private int f89994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private int f89995e = 0;

    o0(Context context) {
        this.f89991a = context;
    }

    static String c(com.google.firebase.g gVar) {
        String strM = gVar.s().m();
        if (strM != null) {
            return strM;
        }
        String strJ = gVar.s().j();
        if (!strJ.startsWith("1:")) {
            return strJ;
        }
        String[] strArrSplit = strJ.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f89991a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f89991a.getPackageName());
        if (packageInfoF != null) {
            this.f89992b = Integer.toString(packageInfoF.versionCode);
            this.f89993c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f89992b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f89992b;
    }

    synchronized String b() {
        try {
            if (this.f89993c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f89993c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f89994d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f89994d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f89994d;
    }

    synchronized int e() {
        int i10 = this.f89995e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f89991a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f89995e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f89995e = 2;
            return 2;
        }
        if (PlatformVersion.isAtLeastO()) {
            this.f89995e = 2;
        } else {
            this.f89995e = 1;
        }
        return this.f89995e;
    }

    boolean g() {
        return e() != 0;
    }
}