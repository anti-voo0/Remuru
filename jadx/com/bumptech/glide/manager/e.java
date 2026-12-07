package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.o0;
import com.bumptech.glide.manager.c;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes3.dex */
final class e implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75886f = "ConnectivityMonitor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c.a f75888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f75889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f75891e = new a();

    /* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@o0 Context context, Intent intent) {
            e eVar = e.this;
            boolean z10 = eVar.f75889c;
            eVar.f75889c = eVar.a(context);
            if (z10 != e.this.f75889c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    boolean z11 = e.this.f75889c;
                }
                e eVar2 = e.this;
                eVar2.f75888b.a(eVar2.f75889c);
            }
        }
    }

    e(@o0 Context context, @o0 c.a aVar) {
        this.f75887a = context.getApplicationContext();
        this.f75888b = aVar;
    }

    private void b() {
        if (this.f75890d) {
            return;
        }
        this.f75889c = a(this.f75887a);
        try {
            this.f75887a.registerReceiver(this.f75891e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f75890d = true;
        } catch (SecurityException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
        }
    }

    private void c() {
        if (this.f75890d) {
            this.f75887a.unregisterReceiver(this.f75891e);
            this.f75890d = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    boolean a(@o0 Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        com.bumptech.glide.util.k.e(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
        b();
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
        c();
    }
}