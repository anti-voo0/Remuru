package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.media3.common.util.i0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: NetworkTypeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private static i0 f48899f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f48900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<d> f48901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f48902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private int f48903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private boolean f48904e;

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    @androidx.annotation.x0(31)
    private static final class b {

        /* JADX INFO: compiled from: NetworkTypeObserver.java */
        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final i0 f48905a;

            public a(i0 i0Var) {
                this.f48905a = i0Var;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f48905a.o(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        private b() {
        }

        public static void a(Context context, i0 i0Var) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                telephonyManager.getClass();
                a aVar = new a(i0Var);
                telephonyManager.registerTelephonyCallback(i0Var.f48900a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                i0Var.o(5);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    public interface c {
        void a(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f48906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f48907b;

        public d(c cVar, Executor executor) {
            this.f48906a = new WeakReference<>(cVar);
            this.f48907b = executor;
        }

        public static /* synthetic */ void a(d dVar) {
            c cVar = dVar.f48906a.get();
            if (cVar != null) {
                cVar.a(i0.this.g());
            }
        }

        public void b() {
            this.f48907b.execute(new Runnable() { // from class: androidx.media3.common.util.m0
                @Override // java.lang.Runnable
                public final void run() {
                    i0.d.a(this.f48948a);
                }
            });
        }

        public boolean c() {
            return this.f48906a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NetworkTypeObserver.java */
    final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            i0.this.f48900a.execute(new Runnable() { // from class: androidx.media3.common.util.n0
                @Override // java.lang.Runnable
                public final void run() {
                    i0.this.i(context);
                }
            });
        }
    }

    private i0(final Context context) {
        Executor executorA = androidx.media3.common.util.c.a();
        this.f48900a = executorA;
        this.f48901b = new CopyOnWriteArrayList<>();
        this.f48902c = new Object();
        this.f48903d = 0;
        executorA.execute(new Runnable() { // from class: androidx.media3.common.util.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f48897a.j(context);
            }
        });
    }

    public static synchronized i0 e(Context context) {
        try {
            if (f48899f == null) {
                f48899f = new i0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f48899f;
    }

    private static int f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Build.VERSION.SDK_INT >= 29 ? 9 : 0;
        }
    }

    private static int h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Context context) {
        int iH = h(context);
        if (Build.VERSION.SDK_INT < 31 || iH != 5) {
            o(iH);
        } else {
            b.a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UnprotectedReceiver"})
    public void j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    private void m() {
        for (d dVar : this.f48901b) {
            if (dVar.c()) {
                this.f48901b.remove(dVar);
            }
        }
    }

    @androidx.annotation.m1
    public static synchronized void n() {
        f48899f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i10) {
        m();
        synchronized (this.f48902c) {
            try {
                if (this.f48904e && this.f48903d == i10) {
                    return;
                }
                this.f48904e = true;
                this.f48903d = i10;
                Iterator<d> it = this.f48901b.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int g() {
        int i10;
        synchronized (this.f48902c) {
            i10 = this.f48903d;
        }
        return i10;
    }

    @y5.l(imports = {"android.os.Handler", "android.os.Looper"}, replacement = "this.register(listener, new Handler(Looper.getMainLooper())::post)")
    @Deprecated
    public void k(c cVar) {
        l(cVar, new androidx.emoji2.text.a(new Handler(Looper.getMainLooper())));
    }

    public void l(c cVar, Executor executor) {
        boolean z10;
        m();
        d dVar = new d(cVar, executor);
        synchronized (this.f48902c) {
            this.f48901b.add(dVar);
            z10 = this.f48904e;
        }
        if (z10) {
            dVar.b();
        }
    }
}