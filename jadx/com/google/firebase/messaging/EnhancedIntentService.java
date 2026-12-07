package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.o1;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class EnhancedIntentService extends Service {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long f89605f = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89606g = "EnhancedIntentService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Binder f89608b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89610d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.m1
    final ExecutorService f89607a = n.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f89609c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89611e = 0;

    class a implements o1.a {
        a() {
        }

        @Override // com.google.firebase.messaging.o1.a
        @KeepForSdk
        public Task<Void> a(Intent intent) {
            return EnhancedIntentService.this.h(intent);
        }
    }

    public static /* synthetic */ void a(EnhancedIntentService enhancedIntentService, Intent intent, TaskCompletionSource taskCompletionSource) {
        enhancedIntentService.getClass();
        try {
            enhancedIntentService.f(intent);
        } finally {
            taskCompletionSource.setResult(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        if (intent != null) {
            m1.d(intent);
        }
        synchronized (this.f89609c) {
            try {
                int i10 = this.f89611e - 1;
                this.f89611e = i10;
                if (i10 == 0) {
                    i(this.f89610d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.l0
    public Task<Void> h(final Intent intent) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f89607a.execute(new Runnable() { // from class: com.google.firebase.messaging.h
            @Override // java.lang.Runnable
            public final void run() {
                EnhancedIntentService.a(this.f89880a, intent, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    protected Intent e(Intent intent) {
        return intent;
    }

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    boolean i(int i10) {
        return stopSelfResult(i10);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            Log.isLoggable("EnhancedIntentService", 3);
            if (this.f89608b == null) {
                this.f89608b = new o1(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f89608b;
    }

    @Override // android.app.Service
    @androidx.annotation.i
    public void onDestroy() {
        this.f89607a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, int i11) {
        synchronized (this.f89609c) {
            this.f89610d = i11;
            this.f89611e++;
        }
        Intent intentE = e(intent);
        if (intentE == null) {
            d(intent);
            return 2;
        }
        Task<Void> taskH = h(intentE);
        if (taskH.isComplete()) {
            d(intent);
            return 2;
        }
        taskH.addOnCompleteListener(new androidx.media3.exoplayer.dash.offline.b(), new OnCompleteListener() { // from class: com.google.firebase.messaging.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f89870a.d(intent);
            }
        });
        return 3;
    }
}