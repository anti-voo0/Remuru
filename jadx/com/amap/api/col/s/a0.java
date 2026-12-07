package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.c;
import java.util.List;

/* JADX INFO: compiled from: GeocodeSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements t4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f70903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c.a f70904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f70905c = n3.a();

    /* JADX INFO: compiled from: GeocodeSearchCore.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.amap.api.services.geocoder.d f70906a;

        a(com.amap.api.services.geocoder.d dVar) {
            this.f70906a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.arg1 = 2;
                    messageObtainMessage.what = 201;
                    n3.i iVar = new n3.i();
                    iVar.f71331b = a0.this.f70904b;
                    messageObtainMessage.obj = iVar;
                    iVar.f71330a = new com.amap.api.services.geocoder.e(this.f70906a, a0.this.a(this.f70906a));
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                a0.this.f70905c.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: GeocodeSearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.amap.api.services.geocoder.a f70908a;

        b(com.amap.api.services.geocoder.a aVar) {
            this.f70908a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.what = 200;
                    messageObtainMessage.arg1 = 2;
                    messageObtainMessage.arg2 = 1000;
                    n3.e eVar = new n3.e();
                    eVar.f71323b = a0.this.f70904b;
                    messageObtainMessage.obj = eVar;
                    eVar.f71322a = new com.amap.api.services.geocoder.b(this.f70908a, a0.this.b(this.f70908a));
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                a0.this.f70905c.sendMessage(messageObtainMessage);
            }
        }
    }

    public a0(Context context) {
        this.f70903a = context.getApplicationContext();
    }

    @Override // t4.f
    public final RegeocodeAddress a(com.amap.api.services.geocoder.d dVar) throws AMapException {
        try {
            l3.d(this.f70903a);
            if (dVar == null || dVar.e() == null || dVar.b() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return (RegeocodeAddress) new i(this.f70903a, (Object) dVar).H();
        } catch (AMapException e10) {
            d3.h(e10, "GeocodeSearch", "getFromLocationAsyn");
            throw e10;
        }
    }

    @Override // t4.f
    public final List<GeocodeAddress> b(com.amap.api.services.geocoder.a aVar) throws AMapException {
        try {
            l3.d(this.f70903a);
            if (aVar != null) {
                return (List) new i3(this.f70903a, (Object) aVar).H();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e10) {
            d3.h(e10, "GeocodeSearch", "getFromLocationName");
            throw e10;
        }
    }

    @Override // t4.f
    public final void c(com.amap.api.services.geocoder.a aVar) {
        try {
            o.a().b(new b(aVar));
        } catch (Throwable th) {
            d3.h(th, "GeocodeSearch", "getFromLocationNameAsynThrowable");
        }
    }

    @Override // t4.f
    public final void d(com.amap.api.services.geocoder.d dVar) {
        try {
            o.a().b(new a(dVar));
        } catch (Throwable th) {
            d3.h(th, "GeocodeSearch", "getFromLocationAsyn_threadcreate");
        }
    }

    @Override // t4.f
    public final void e(c.a aVar) {
        this.f70904b = aVar;
    }
}