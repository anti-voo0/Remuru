package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.b1;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.lifecycle.LifecycleService;
import androidx.work.d0;
import androidx.work.impl.foreground.b;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class SystemForegroundService extends LifecycleService implements b.InterfaceC0653b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f65326e = d0.i("SystemFgService");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private static SystemForegroundService f65327f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f65328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    androidx.work.impl.foreground.b f65329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    NotificationManager f65330d;

    @x0(29)
    static class a {
        private a() {
        }

        static void a(Service service, int id2, Notification notification, int foregroundServiceType) {
            service.startForeground(id2, notification, foregroundServiceType);
        }
    }

    @x0(31)
    static class b {
        private b() {
        }

        static void a(Service service, int id2, Notification notification, int foregroundServiceType) {
            try {
                service.startForeground(id2, notification, foregroundServiceType);
            } catch (ForegroundServiceStartNotAllowedException unused) {
                d0 d0VarE = d0.e();
                String unused2 = SystemForegroundService.f65326e;
                d0VarE.getClass();
            } catch (SecurityException unused3) {
                d0 d0VarE2 = d0.e();
                String unused4 = SystemForegroundService.f65326e;
                d0VarE2.getClass();
            }
        }
    }

    @q0
    public static SystemForegroundService f() {
        return f65327f;
    }

    @l0
    private void g() {
        this.f65330d = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.b bVar = new androidx.work.impl.foreground.b(getApplicationContext());
        this.f65329c = bVar;
        bVar.p(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0653b
    @b1("android.permission.POST_NOTIFICATIONS")
    @l0
    public void a(final int notificationId, @o0 final Notification notification) {
        this.f65330d.notify(notificationId, notification);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0653b
    @l0
    public void c(final int notificationId, final int notificationType, @o0 final Notification notification) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            b.a(this, notificationId, notification, notificationType);
        } else if (i10 >= 29) {
            a.a(this, notificationId, notification, notificationType);
        } else {
            startForeground(notificationId, notification);
        }
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0653b
    @l0
    public void d(final int notificationId) {
        this.f65330d.cancel(notificationId);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        f65327f = this;
        g();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f65329c.m();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(@q0 Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        if (this.f65328b) {
            d0.e().getClass();
            this.f65329c.m();
            g();
            this.f65328b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f65329c.n(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int startId) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f65329c.o(startId, 2048);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0653b
    @l0
    public void stop() {
        this.f65328b = true;
        d0.e().getClass();
        stopForeground(true);
        f65327f = null;
        stopSelf();
    }

    public void onTimeout(int startId, int fgsType) {
        this.f65329c.o(startId, fgsType);
    }
}