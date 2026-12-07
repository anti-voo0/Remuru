package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89957c = "rawData";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89958d = "gcm.rawData64";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f89959e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private static r1 f89960f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f89962b;

    public m(Context context) {
        this.f89961a = context;
        this.f89962b = new androidx.media3.exoplayer.dash.offline.b();
    }

    public static /* synthetic */ Task a(Context context, Intent intent, boolean z10, Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? e(context, intent, z10).continueWith(new androidx.media3.exoplayer.dash.offline.b(), new i()) : task;
    }

    public static /* synthetic */ Integer c(Task task) {
        return -1;
    }

    public static /* synthetic */ Integer d(Task task) {
        return 403;
    }

    private static Task<Integer> e(Context context, Intent intent, boolean z10) {
        Log.isLoggable("FirebaseMessaging", 3);
        r1 r1VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return r1VarF.c(intent).continueWith(new androidx.media3.exoplayer.dash.offline.b(), new l());
        }
        if (b1.b().e(context)) {
            m1.h(context, r1VarF, intent);
        } else {
            r1VarF.c(intent);
        }
        return Tasks.forResult(-1);
    }

    private static r1 f(Context context, String str) {
        r1 r1Var;
        synchronized (f89959e) {
            try {
                if (f89960f == null) {
                    f89960f = new r1(context, str);
                }
                r1Var = f89960f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r1Var;
    }

    private static /* synthetic */ Integer g(Task task) throws Exception {
        return -1;
    }

    private static /* synthetic */ Integer h(Task task) throws Exception {
        return 403;
    }

    @androidx.annotation.m1
    public static void j() {
        synchronized (f89959e) {
            f89960f = null;
        }
    }

    @androidx.annotation.m1
    public static void k(r1 r1Var) {
        synchronized (f89959e) {
            f89960f = r1Var;
        }
    }

    @KeepForSdk
    public Task<Integer> i(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return l(this.f89961a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> l(final Context context, final Intent intent) {
        boolean z10 = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? Tasks.call(this.f89962b, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(b1.b().h(context, intent));
            }
        }).continueWithTask(this.f89962b, new Continuation() { // from class: com.google.firebase.messaging.k
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return m.a(context, intent, z11, task);
            }
        }) : e(context, intent, z11);
    }

    public m(Context context, ExecutorService executorService) {
        this.f89961a = context;
        this.f89962b = executorService;
    }
}