package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.y;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.d;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: classes5.dex */
class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f89860d = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f89861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f89862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0 f89863c;

    public f(Context context, p0 p0Var, ExecutorService executorService) {
        this.f89861a = executorService;
        this.f89862b = context;
        this.f89863c = p0Var;
    }

    private boolean b() {
        if (((KeyguardManager) this.f89862b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f89862b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(d.a aVar) {
        Log.isLoggable("FirebaseMessaging", 3);
        ((NotificationManager) this.f89862b.getSystemService("notification")).notify(aVar.f89753b, aVar.f89754c, aVar.f89752a.h());
    }

    @androidx.annotation.q0
    private k0 d() {
        k0 k0VarD = k0.d(this.f89863c.p("gcm.n.image"));
        if (k0VarD != null) {
            k0VarD.f(this.f89861a);
        }
        return k0VarD;
    }

    private void e(y.n nVar, @androidx.annotation.q0 k0 k0Var) {
        if (k0Var == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(k0Var.e(), 5L, TimeUnit.SECONDS);
            nVar.b0(bitmap);
            y.k kVar = new y.k();
            kVar.D(bitmap);
            kVar.B(null);
            nVar.z0(kVar);
        } catch (InterruptedException unused) {
            k0Var.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Objects.toString(e10.getCause());
        } catch (TimeoutException unused2) {
            k0Var.close();
        }
    }

    boolean a() {
        if (this.f89863c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        k0 k0VarD = d();
        d.a aVarE = d.e(this.f89862b, this.f89863c);
        e(aVarE.f89752a, k0VarD);
        c(aVarE);
        return true;
    }
}