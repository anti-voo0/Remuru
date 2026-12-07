package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WakeLockHolder.java */
/* JADX INFO: loaded from: classes5.dex */
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f89969a = "com.google.firebase.iid.WakeLockHolder.wakefulintent";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f89970b = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f89971c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("WakeLockHolder.syncObject")
    private static WakeLock f89972d;

    m1() {
    }

    @y5.t(allowedOnPath = ".*firebase(-|_)(iid|messaging)/.*", explanation = "To be used for testing purpose only", link = "")
    static void b(Intent intent, long j10) {
        synchronized (f89971c) {
            try {
                if (f89972d != null) {
                    i(intent, true);
                    f89972d.acquire(j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.b0("WakeLockHolder.syncObject")
    private static void c(Context context) {
        if (f89972d == null) {
            WakeLock wakeLock = new WakeLock(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f89972d = wakeLock;
            wakeLock.setReferenceCounted(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(@androidx.annotation.o0 Intent intent) {
        synchronized (f89971c) {
            try {
                if (f89972d != null && f(intent)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f89972d.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @y5.t(allowedOnPath = ".*firebase(-|_)(iid|messaging)/.*", explanation = "To be used for testing purpose only", link = "")
    static void e(Context context) {
        synchronized (f89971c) {
            c(context);
        }
    }

    @androidx.annotation.m1
    static boolean f(@androidx.annotation.o0 Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @y5.t(allowedOnPath = ".*firebase(-|_)(iid|messaging)/.*", explanation = "To be used for testing purpose only", link = "")
    static void g() {
        synchronized (f89971c) {
            f89972d = null;
        }
    }

    @SuppressLint({"TaskMainThread"})
    static void h(Context context, r1 r1Var, final Intent intent) {
        synchronized (f89971c) {
            try {
                c(context);
                boolean zF = f(intent);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                if (!zF) {
                    f89972d.acquire(f89970b);
                }
                r1Var.c(intent).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.messaging.l1
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        m1.d(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void i(@androidx.annotation.o0 Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    static ComponentName j(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Intent intent) {
        synchronized (f89971c) {
            try {
                c(context);
                boolean zF = f(intent);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zF) {
                    f89972d.acquire(f89970b);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}