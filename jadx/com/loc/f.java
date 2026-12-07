package com.loc;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;

/* JADX INFO: compiled from: ApsServiceCore.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f92229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f92230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Messenger f92231c = null;

    public f(Context context) {
        this.f92229a = null;
        this.f92230b = null;
        Context applicationContext = context.getApplicationContext();
        this.f92230b = applicationContext;
        this.f92229a = new e(applicationContext);
    }

    public final IBinder a(Intent intent) {
        this.f92229a.b(intent);
        this.f92229a.a(intent);
        Messenger messenger = new Messenger(this.f92229a.b());
        this.f92231c = messenger;
        return messenger.getBinder();
    }

    public final int b() {
        e eVar = this.f92229a;
        return (eVar == null || eVar.f92023n.isSelfStartServiceEnable()) ? 3 : 2;
    }

    public final void c() {
        try {
            e eVar = this.f92229a;
            if (eVar != null) {
                eVar.b().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onDestroy");
        }
    }

    public final void a() {
        try {
            e.e();
            this.f92229a.f92019j = gd.b();
            this.f92229a.f92020k = gd.a();
            this.f92229a.a();
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onCreate");
        }
    }
}