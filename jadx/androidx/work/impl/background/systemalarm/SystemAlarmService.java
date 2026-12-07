package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.lifecycle.LifecycleService;
import androidx.work.d0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.utils.p0;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class SystemAlarmService extends LifecycleService implements g.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f65104d = d0.i("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f65105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f65106c;

    @l0
    private void e() {
        g gVar = new g(this, null, null, null);
        this.f65105b = gVar;
        gVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.g.c
    @l0
    public void b() {
        this.f65106c = true;
        d0.e().getClass();
        p0.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f65106c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f65106c = true;
        this.f65105b.k();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        if (this.f65106c) {
            d0.e().getClass();
            this.f65105b.k();
            e();
            this.f65106c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f65105b.a(intent, startId);
        return 3;
    }
}