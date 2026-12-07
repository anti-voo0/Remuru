package com.amap.api.location;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.loc.f;
import com.loc.fv;

/* JADX INFO: loaded from: classes3.dex */
public class APSService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f71749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f71750b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f71751c = false;

    private void a(Context context) {
        try {
            if (this.f71749a == null) {
                this.f71749a = new f(context);
            }
            this.f71749a.a();
        } catch (Throwable th) {
            fv.a(th, "APSService", "onCreate");
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            return this.f71749a.a(intent);
        } catch (Throwable th) {
            fv.a(th, "APSService", "onBind");
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        a(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.f71749a.c();
            if (this.f71751c) {
                stopForeground(true);
            }
        } catch (Throwable th) {
            fv.a(th, "APSService", "onDestroy");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        int i12;
        if (intent != null) {
            try {
                int intExtra = intent.getIntExtra("g", 0);
                if (intExtra == 1) {
                    int intExtra2 = intent.getIntExtra("i", 0);
                    Notification notification = (Notification) intent.getParcelableExtra("h");
                    if (intExtra2 != 0 && notification != null) {
                        startForeground(intExtra2, notification);
                        this.f71751c = true;
                        this.f71750b++;
                    }
                } else if (intExtra == 2) {
                    if (intent.getBooleanExtra("j", true) && (i12 = this.f71750b) > 0) {
                        this.f71750b = i12 - 1;
                    }
                    if (this.f71750b <= 0) {
                        stopForeground(true);
                        this.f71751c = false;
                    } else {
                        stopForeground(false);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        try {
            return this.f71749a.b();
        } catch (Throwable th) {
            fv.a(th, "APSService", "onStartCommand");
            return super.onStartCommand(intent, i10, i11);
        }
    }
}