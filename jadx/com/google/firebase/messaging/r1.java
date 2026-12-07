package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.r1;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WithinAppServiceConnection.java */
/* JADX INFO: loaded from: classes5.dex */
class r1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f90011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f90012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f90013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<a> f90014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private o1 f90015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private boolean f90016f;

    /* JADX INFO: compiled from: WithinAppServiceConnection.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f90017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskCompletionSource<Void> f90018b = new TaskCompletionSource<>();

        a(Intent intent) {
            this.f90017a = intent;
        }

        public static /* synthetic */ void b(a aVar) {
            aVar.f90017a.getAction();
            aVar.d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.p1
                @Override // java.lang.Runnable
                public final void run() {
                    r1.a.b(this.f90005a);
                }
            }, 20L, TimeUnit.SECONDS);
            e().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.q1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f90018b.trySetResult(null);
        }

        Task<Void> e() {
            return this.f90018b.getTask();
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    r1(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    @androidx.annotation.b0("this")
    private void a() {
        while (!this.f90014d.isEmpty()) {
            this.f90014d.poll().d();
        }
    }

    private synchronized void b() {
        try {
            Log.isLoggable("FirebaseMessaging", 3);
            while (!this.f90014d.isEmpty()) {
                Log.isLoggable("FirebaseMessaging", 3);
                o1 o1Var = this.f90015e;
                if (o1Var == null || !o1Var.isBinderAlive()) {
                    d();
                    return;
                } else {
                    Log.isLoggable("FirebaseMessaging", 3);
                    this.f90015e.b(this.f90014d.poll());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @androidx.annotation.b0("this")
    private void d() {
        Log.isLoggable("FirebaseMessaging", 3);
        if (this.f90016f) {
            return;
        }
        this.f90016f = true;
        try {
            if (ConnectionTracker.getInstance().bindService(this.f90011a, this.f90012b, this, 65)) {
                return;
            }
        } catch (SecurityException unused) {
        }
        this.f90016f = false;
        a();
    }

    @y5.a
    synchronized Task<Void> c(Intent intent) {
        a aVar;
        Log.isLoggable("FirebaseMessaging", 3);
        aVar = new a(intent);
        aVar.c(this.f90013c);
        this.f90014d.add(aVar);
        b();
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f90016f = false;
            if (iBinder instanceof o1) {
                this.f90015e = (o1) iBinder;
                b();
            } else {
                Objects.toString(iBinder);
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        b();
    }

    @androidx.annotation.m1
    r1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f90014d = new ArrayDeque();
        this.f90016f = false;
        Context applicationContext = context.getApplicationContext();
        this.f90011a = applicationContext;
        this.f90012b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f90013c = scheduledExecutorService;
    }
}