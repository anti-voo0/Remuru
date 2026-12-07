package androidx.media3.common.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: WifiLockManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48862f = "WifiLockManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f48863g = "ExoPlayer:WifiLockManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f48864h = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f48865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f48866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f48867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f48868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48869e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WifiLockManager.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f48870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiManager.WifiLock f48871b;

        public a(Context context) {
            this.f48870a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: androidx.media3.common.util.b2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48842a.d(atomicBoolean);
                    }
                }, "ExoPlayer:WifiLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void d(AtomicBoolean atomicBoolean) {
            WifiManager.WifiLock wifiLock;
            if (atomicBoolean.get() && (wifiLock = this.f48871b) != null) {
                wifiLock.release();
            }
        }

        public void e(boolean z10, boolean z11) {
            if (z10 && this.f48871b == null) {
                if (this.f48870a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    c0.n("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) this.f48870a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    c0.n("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f48871b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            if (this.f48871b == null) {
                return;
            }
            if (c2.h(z10, z11)) {
                this.f48871b.acquire();
            } else {
                this.f48871b.release();
            }
        }
    }

    public c2(Context context, Looper looper, k kVar) {
        this.f48865a = new a(context.getApplicationContext());
        this.f48866b = kVar.c(looper, null);
        this.f48867c = kVar.c(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(c2 c2Var, AtomicBoolean atomicBoolean, boolean z10, boolean z11) {
        c2Var.getClass();
        atomicBoolean.set(false);
        c2Var.f48865a.e(z10, z11);
    }

    private void e(final boolean z10, final boolean z11) {
        if (h(z10, z11)) {
            this.f48866b.l(new Runnable() { // from class: androidx.media3.common.util.y1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49142a.f48865a.e(z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f48867c.m(new Runnable() { // from class: androidx.media3.common.util.z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f49146a.f48865a.c(atomicBoolean);
            }
        }, 1000L);
        this.f48866b.l(new Runnable() { // from class: androidx.media3.common.util.a2
            @Override // java.lang.Runnable
            public final void run() {
                c2.a(this.f48813a, atomicBoolean, z10, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(boolean z10, boolean z11) {
        return z10 && z11;
    }

    public void f(boolean z10) {
        if (this.f48868d == z10) {
            return;
        }
        this.f48868d = z10;
        e(z10, this.f48869e);
    }

    public void g(boolean z10) {
        if (this.f48869e == z10) {
            return;
        }
        this.f48869e = z10;
        if (this.f48868d) {
            e(true, z10);
        }
    }
}