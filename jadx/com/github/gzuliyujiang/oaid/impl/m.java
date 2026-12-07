package com.github.gzuliyujiang.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.github.gzuliyujiang.oaid.OAIDException;

/* JADX INFO: compiled from: OAIDService.java */
/* JADX INFO: loaded from: classes3.dex */
class m implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.github.gzuliyujiang.oaid.e f77191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f77192c;

    /* JADX INFO: compiled from: OAIDService.java */
    @FunctionalInterface
    public interface a {
        String a(IBinder binder) throws OAIDException, RemoteException;
    }

    private m(Context context, com.github.gzuliyujiang.oaid.e getter, a caller) {
        if (context instanceof Application) {
            this.f77190a = context;
        } else {
            this.f77190a = context.getApplicationContext();
        }
        this.f77191b = getter;
        this.f77192c = caller;
    }

    public static void a(Context context, Intent intent, com.github.gzuliyujiang.oaid.e getter, a caller) {
        new m(context, getter, caller).b(intent);
    }

    private void b(Intent intent) {
        try {
            if (!this.f77190a.bindService(intent, this, 1)) {
                throw new OAIDException("Service binding failed");
            }
            com.github.gzuliyujiang.oaid.g.b("Service has been bound: " + intent);
        } catch (Exception e10) {
            this.f77191b.b(e10);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        com.github.gzuliyujiang.oaid.g.b("Service has been connected: " + name.getClassName());
        try {
            try {
                try {
                    String strA = this.f77192c.a(service);
                    if (strA == null || strA.length() == 0) {
                        throw new OAIDException("OAID/AAID acquire failed");
                    }
                    com.github.gzuliyujiang.oaid.g.b("OAID/AAID acquire success: ".concat(strA));
                    this.f77191b.a(strA);
                    this.f77190a.unbindService(this);
                    com.github.gzuliyujiang.oaid.g.b("Service has been unbound: " + name.getClassName());
                } catch (Throwable th) {
                    try {
                        this.f77190a.unbindService(this);
                        com.github.gzuliyujiang.oaid.g.b("Service has been unbound: " + name.getClassName());
                    } catch (Exception e10) {
                        com.github.gzuliyujiang.oaid.g.b(e10);
                    }
                    throw th;
                }
            } catch (Exception e11) {
                com.github.gzuliyujiang.oaid.g.b(e11);
                this.f77191b.b(e11);
                this.f77190a.unbindService(this);
                com.github.gzuliyujiang.oaid.g.b("Service has been unbound: " + name.getClassName());
            }
        } catch (Exception e12) {
            com.github.gzuliyujiang.oaid.g.b(e12);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        com.github.gzuliyujiang.oaid.g.b("Service has been disconnected: " + name.getClassName());
    }
}