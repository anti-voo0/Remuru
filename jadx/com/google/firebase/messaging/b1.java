package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: ServiceStarter.java */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f89722e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @KeepForSdk
    public static final int f89723f = 500;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f89724g = 404;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f89725h = 401;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f89726i = 402;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f89727j = 403;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f89728k = "com.google.firebase.MESSAGING_EVENT";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f89729l = "wrapped_intent";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f89730m = "this should normally be included by the manifest merger, but may needed to be manually added to your manifest";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static b1 f89731n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("this")
    private String f89732a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f89733b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f89734c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<Intent> f89735d = new ArrayDeque();

    private b1() {
    }

    private int a(Context context, Intent intent) {
        String strF = f(context, intent);
        if (strF != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            intent.setClassName(context.getPackageName(), strF);
        }
        try {
            return (e(context) ? m1.j(context, intent) : context.startService(intent)) == null ? 404 : -1;
        } catch (IllegalStateException e10) {
            e10.toString();
            return 402;
        } catch (SecurityException unused) {
            return 401;
        }
    }

    static synchronized b1 b() {
        try {
            if (f89731n == null) {
                f89731n = new b1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f89731n;
    }

    @androidx.annotation.q0
    private synchronized String f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.f89732a;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        this.f89732a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f89732a = serviceInfo.name;
                    }
                    return this.f89732a;
                }
                return null;
            }
            return null;
        } finally {
        }
    }

    @androidx.annotation.m1
    public static void g(b1 b1Var) {
        f89731n = b1Var;
    }

    @androidx.annotation.l0
    Intent c() {
        return this.f89735d.poll();
    }

    boolean d(Context context) {
        if (this.f89734c == null) {
            this.f89734c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f89733b.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f89734c.booleanValue();
    }

    boolean e(Context context) {
        if (this.f89733b == null) {
            this.f89733b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f89733b.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f89733b.booleanValue();
    }

    @androidx.annotation.l0
    public int h(Context context, Intent intent) {
        Log.isLoggable("FirebaseMessaging", 3);
        this.f89735d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return a(context, intent2);
    }
}