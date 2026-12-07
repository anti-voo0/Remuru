package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: TopicsSyncTask.java */
/* JADX INFO: loaded from: classes5.dex */
class k1 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f89946f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("TOPIC_SYNC_TASK_LOCK")
    private static Boolean f89947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("TOPIC_SYNC_TASK_LOCK")
    private static Boolean f89948h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f89950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f89951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j1 f89952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f89953e;

    /* JADX INFO: compiled from: TopicsSyncTask.java */
    @androidx.annotation.m1
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.annotation.b0("this")
        private k1 f89954a;

        public a(k1 k1Var) {
            this.f89954a = k1Var;
        }

        public void a() {
            k1.j();
            k1.this.f89949a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            k1 k1Var = this.f89954a;
            if (k1Var == null) {
                return;
            }
            if (k1Var.i()) {
                k1.j();
                this.f89954a.f89952d.m(this.f89954a, 0L);
                context.unregisterReceiver(this);
                this.f89954a = null;
            }
        }
    }

    k1(j1 j1Var, Context context, o0 o0Var, long j10) {
        this.f89952d = j1Var;
        this.f89949a = context;
        this.f89953e = j10;
        this.f89950b = o0Var;
        this.f89951c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return android.support.v4.media.d.a("Missing Permission: ", str, ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f89946f) {
            try {
                Boolean bool = f89948h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f89948h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            e(str);
        }
        return z10;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f89946f) {
            try {
                Boolean bool = f89947g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f89947g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean i() {
        boolean z10;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f89949a.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                z10 = activeNetworkInfo.isConnected();
            }
        } catch (Throwable th) {
            throw th;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (h(this.f89949a)) {
            this.f89951c.acquire(e.f89766c);
        }
        try {
            try {
                try {
                    this.f89952d.o(true);
                    if (!this.f89950b.g()) {
                        this.f89952d.o(false);
                        if (!h(this.f89949a)) {
                            return;
                        }
                    } else if (!f(this.f89949a) || i()) {
                        if (this.f89952d.s()) {
                            this.f89952d.o(false);
                        } else {
                            this.f89952d.t(this.f89953e);
                        }
                        if (!h(this.f89949a)) {
                            return;
                        }
                    } else {
                        new a(this).a();
                        if (!h(this.f89949a)) {
                            return;
                        }
                    }
                    this.f89951c.release();
                } catch (Throwable th) {
                    if (h(this.f89949a)) {
                        try {
                            this.f89951c.release();
                        } catch (RuntimeException unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e10.getMessage();
                this.f89952d.o(false);
                if (h(this.f89949a)) {
                    this.f89951c.release();
                }
            }
        } catch (RuntimeException unused2) {
        }
    }
}