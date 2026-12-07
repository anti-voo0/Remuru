package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.help.Tip;
import com.amap.api.services.help.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: InputtipsSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements t4.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f70969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.InterfaceC0717a f70970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f70971c = n3.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.amap.api.services.help.b f70972d;

    /* JADX INFO: compiled from: InputtipsSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.obj = d0.this.f70970b;
            messageObtainMessage.arg1 = 5;
            try {
                try {
                    d0 d0Var = d0.this;
                    ArrayList<? extends Parcelable> arrayListJ = d0Var.j(d0Var.f70972d);
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList("result", arrayListJ);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.what = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.what = e10.b();
                }
            } finally {
                d0.this.f70971c.sendMessage(messageObtainMessage);
            }
        }
    }

    public d0(Context context, a.InterfaceC0717a interfaceC0717a) {
        this.f70969a = context.getApplicationContext();
        this.f70970b = interfaceC0717a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<Tip> j(com.amap.api.services.help.b bVar) throws AMapException {
        try {
            l3.d(this.f70969a);
            if (bVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (bVar.c() == null || bVar.c().equals("")) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return (ArrayList) new j3(this.f70969a, (Object) bVar).H();
        } catch (Throwable th) {
            d3.h(th, "Inputtips", "requestInputtips");
            if (th instanceof AMapException) {
                throw th;
            }
            return null;
        }
    }

    @Override // t4.g
    public final com.amap.api.services.help.b a() {
        return this.f70972d;
    }

    @Override // t4.g
    public final void b(String str, String str2) throws AMapException {
        c(str, str2, null);
    }

    @Override // t4.g
    public final void c(String str, String str2, String str3) throws AMapException {
        if (str == null || str.equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        com.amap.api.services.help.b bVar = new com.amap.api.services.help.b(str, str2);
        this.f70972d = bVar;
        bVar.h(str3);
        g();
    }

    @Override // t4.g
    public final ArrayList<Tip> d() throws AMapException {
        return j(this.f70972d);
    }

    @Override // t4.g
    public final void e(a.InterfaceC0717a interfaceC0717a) {
        this.f70970b = interfaceC0717a;
    }

    @Override // t4.g
    public final void f(com.amap.api.services.help.b bVar) {
        this.f70972d = bVar;
    }

    @Override // t4.g
    public final void g() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            d3.h(th, "Inputtips", "requestInputtipsAsynThrowable");
        }
    }

    public d0(Context context, com.amap.api.services.help.b bVar) {
        this.f70969a = context.getApplicationContext();
        this.f70972d = bVar;
    }
}