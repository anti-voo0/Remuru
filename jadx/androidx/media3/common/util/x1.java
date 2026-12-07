package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49084f = "WakeLockManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f49085g = "ExoPlayer:WakeLockManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f49086h = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f49088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f49089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f49090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f49091e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WakeLockManager.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f49092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PowerManager.WakeLock f49093b;

        public a(Context context) {
            this.f49092a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: androidx.media3.common.util.w1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49081a.e(atomicBoolean);
                    }
                }, "ExoPlayer:WakeLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void e(AtomicBoolean atomicBoolean) {
            PowerManager.WakeLock wakeLock;
            if (atomicBoolean.get() && (wakeLock = this.f49093b) != null) {
                wakeLock.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"WakelockTimeout"})
        public synchronized void f(boolean z10, boolean z11) {
            if (z10) {
                if (this.f49093b == null) {
                    if (this.f49092a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        c0.n("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) this.f49092a.getSystemService("power");
                    if (powerManager == null) {
                        c0.n("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        this.f49093b = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            if (this.f49093b == null) {
                return;
            }
            if (x1.h(z10, z11)) {
                this.f49093b.acquire();
            } else {
                this.f49093b.release();
            }
        }
    }

    public x1(Context context, Looper looper, k kVar) {
        this.f49087a = new a(context.getApplicationContext());
        this.f49088b = kVar.c(looper, null);
        this.f49089c = kVar.c(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(x1 x1Var, AtomicBoolean atomicBoolean, boolean z10, boolean z11) {
        x1Var.getClass();
        atomicBoolean.set(false);
        x1Var.f49087a.f(z10, z11);
    }

    private void e(final boolean z10, final boolean z11) {
        if (h(z10, z11)) {
            this.f49088b.l(new Runnable() { // from class: androidx.media3.common.util.t1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49033a.f49087a.f(z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f49089c.m(new Runnable() { // from class: androidx.media3.common.util.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f49043a.f49087a.d(atomicBoolean);
            }
        }, 1000L);
        this.f49088b.l(new Runnable() { // from class: androidx.media3.common.util.v1
            @Override // java.lang.Runnable
            public final void run() {
                x1.a(this.f49070a, atomicBoolean, z10, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(boolean z10, boolean z11) {
        return z10 && z11;
    }

    public void f(boolean z10) {
        if (this.f49090d == z10) {
            return;
        }
        this.f49090d = z10;
        e(z10, this.f49091e);
    }

    public void g(boolean z10) {
        if (this.f49091e == z10) {
            return;
        }
        this.f49091e = z10;
        if (this.f49090d) {
            e(true, z10);
        }
    }
}