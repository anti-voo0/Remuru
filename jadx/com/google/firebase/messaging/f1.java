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
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SyncTask.java */
/* JADX INFO: loaded from: classes5.dex */
class f1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f89866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseMessaging f89867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"ThreadPoolCreation"})
    @androidx.annotation.m1
    ExecutorService f89868d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    /* JADX INFO: compiled from: SyncTask.java */
    @androidx.annotation.m1
    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private f1 f89869a;

        public a(f1 f1Var) {
            this.f89869a = f1Var;
        }

        public void a() {
            f1.c();
            this.f89869a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f1 f1Var = this.f89869a;
            if (f1Var != null && f1Var.d()) {
                f1.c();
                this.f89869a.f89867c.w(this.f89869a, 0L);
                this.f89869a.b().unregisterReceiver(this);
                this.f89869a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    @androidx.annotation.m1
    public f1(FirebaseMessaging firebaseMessaging, long j10) {
        this.f89867c = firebaseMessaging;
        this.f89865a = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f89866b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.f89867c.x();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @androidx.annotation.m1
    boolean e() throws IOException {
        try {
            if (this.f89867c.r() == null) {
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e10) {
            if (i0.i(e10.getMessage())) {
                e10.getMessage();
                return false;
            }
            if (e10.getMessage() == null) {
                return false;
            }
            throw e10;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (b1.b().e(b())) {
            this.f89866b.acquire();
        }
        try {
            try {
                this.f89867c.R(true);
                if (!this.f89867c.J()) {
                    this.f89867c.R(false);
                    if (!b1.b().e(b())) {
                        return;
                    }
                } else if (!b1.b().d(b()) || d()) {
                    if (e()) {
                        this.f89867c.R(false);
                    } else {
                        this.f89867c.W(this.f89865a);
                    }
                    if (!b1.b().e(b())) {
                        return;
                    }
                } else {
                    new a(this).a();
                    if (!b1.b().e(b())) {
                        return;
                    }
                }
                this.f89866b.release();
            } catch (IOException e10) {
                e10.getMessage();
                this.f89867c.R(false);
                if (b1.b().e(b())) {
                    this.f89866b.release();
                }
            }
        } catch (Throwable th) {
            if (b1.b().e(b())) {
                this.f89866b.release();
            }
            throw th;
        }
    }
}