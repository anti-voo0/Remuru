package androidx.media3.exoplayer.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.scheduler.a;

/* JADX INFO: compiled from: RequirementsWatcher.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f52839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f52840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Requirements f52841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f52842d = r1.L();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private b f52843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private d f52845g;

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            a.this.e();
        }
    }

    /* JADX INFO: compiled from: RequirementsWatcher.java */
    public interface c {
        void a(a aVar, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RequirementsWatcher.java */
    @x0(24)
    final class d extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f52847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f52848b;

        private d() {
        }

        public static /* synthetic */ void a(d dVar) {
            if (a.this.f52845g != null) {
                a.this.g();
            }
        }

        public static /* synthetic */ void b(d dVar) {
            if (a.this.f52845g != null) {
                a.this.e();
            }
        }

        private void c() {
            a.this.f52842d.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.d.b(this.f52850a);
                }
            });
        }

        private void d() {
            a.this.f52842d.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.d.a(this.f52851a);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            c();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z10) {
            if (z10) {
                return;
            }
            d();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f52847a && this.f52848b == zHasCapability) {
                if (zHasCapability) {
                    d();
                }
            } else {
                this.f52847a = true;
                this.f52848b = zHasCapability;
                c();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            c();
        }
    }

    public a(Context context, c cVar, Requirements requirements) {
        this.f52839a = context.getApplicationContext();
        this.f52840b = cVar;
        this.f52841c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int iD = this.f52841c.d(this.f52839a);
        if (this.f52844f != iD) {
            this.f52844f = iD;
            this.f52840b.a(this, iD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if ((this.f52844f & 3) == 0) {
            return;
        }
        e();
    }

    @x0(24)
    private void h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f52839a.getSystemService("connectivity");
        connectivityManager.getClass();
        d dVar = new d();
        this.f52845g = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    @x0(24)
    private void k() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f52839a.getSystemService("connectivity");
        connectivityManager.getClass();
        d dVar = this.f52845g;
        dVar.getClass();
        connectivityManager.unregisterNetworkCallback(dVar);
        this.f52845g = null;
    }

    public Requirements f() {
        return this.f52841c;
    }

    public int i() {
        this.f52844f = this.f52841c.d(this.f52839a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f52841c.k()) {
            h();
        }
        if (this.f52841c.f()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f52841c.i()) {
            intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        if (this.f52841c.m()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        b bVar = new b();
        this.f52843e = bVar;
        this.f52839a.registerReceiver(bVar, intentFilter, null, this.f52842d);
        return this.f52844f;
    }

    public void j() {
        Context context = this.f52839a;
        b bVar = this.f52843e;
        bVar.getClass();
        context.unregisterReceiver(bVar);
        this.f52843e = null;
        if (this.f52845g != null) {
            k();
        }
    }
}