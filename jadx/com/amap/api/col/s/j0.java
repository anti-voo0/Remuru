package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.LocalWeatherLive;
import com.amap.api.services.weather.c;

/* JADX INFO: compiled from: WeatherSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements t4.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.amap.api.services.weather.d f71163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.a f71164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.amap.api.services.weather.b f71165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.amap.api.services.weather.a f71166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f71167f;

    /* JADX INFO: compiled from: WeatherSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 13;
            Bundle bundle = new Bundle();
            if (j0.this.f71163b == null) {
                try {
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                } catch (AMapException e10) {
                    d3.h(e10, "WeatherSearch", "searchWeatherAsyn");
                    return;
                }
            }
            if (j0.this.f71163b.c() == 1) {
                try {
                    j0 j0Var = j0.this;
                    j0Var.f71165d = j0.h(j0Var);
                    bundle.putInt("errorCode", 1000);
                    return;
                } catch (AMapException e11) {
                    bundle.putInt("errorCode", e11.b());
                    d3.h(e11, "WeatherSearch", "searchWeatherAsyn");
                    return;
                } catch (Throwable th) {
                    d3.h(th, "WeatherSearch", "searchWeatherAnsyThrowable");
                    return;
                } finally {
                    n3.l lVar = new n3.l();
                    messageObtainMessage.what = 1301;
                    lVar.f71337b = j0.this.f71164c;
                    lVar.f71336a = j0.this.f71165d;
                    messageObtainMessage.obj = lVar;
                    messageObtainMessage.setData(bundle);
                    j0.this.f71167f.sendMessage(messageObtainMessage);
                }
            }
            if (j0.this.f71163b.c() == 2) {
                try {
                    j0 j0Var2 = j0.this;
                    j0Var2.f71166e = j0.l(j0Var2);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e12) {
                    bundle.putInt("errorCode", e12.b());
                    d3.h(e12, "WeatherSearch", "searchWeatherAsyn");
                } catch (Throwable th2) {
                    d3.h(th2, "WeatherSearch", "searchWeatherAnsyThrowable");
                } finally {
                    n3.k kVar = new n3.k();
                    messageObtainMessage.what = 1302;
                    kVar.f71335b = j0.this.f71164c;
                    kVar.f71334a = j0.this.f71166e;
                    messageObtainMessage.obj = kVar;
                    messageObtainMessage.setData(bundle);
                    j0.this.f71167f.sendMessage(messageObtainMessage);
                }
            }
        }
    }

    public j0(Context context) {
        this.f71167f = null;
        this.f71162a = context.getApplicationContext();
        this.f71167f = n3.a();
    }

    static com.amap.api.services.weather.b h(j0 j0Var) throws AMapException {
        l3.d(j0Var.f71162a);
        com.amap.api.services.weather.d dVar = j0Var.f71163b;
        if (dVar == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        s sVar = new s(j0Var.f71162a, dVar);
        return com.amap.api.services.weather.b.a((com.amap.api.services.weather.d) sVar.f70897n, (LocalWeatherLive) sVar.H());
    }

    static com.amap.api.services.weather.a l(j0 j0Var) throws AMapException {
        l3.d(j0Var.f71162a);
        com.amap.api.services.weather.d dVar = j0Var.f71163b;
        if (dVar == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        r rVar = new r(j0Var.f71162a, dVar);
        return com.amap.api.services.weather.a.a((com.amap.api.services.weather.d) rVar.f70897n, (LocalWeatherForecast) rVar.H());
    }

    @Override // t4.m
    public final com.amap.api.services.weather.d a() {
        return this.f71163b;
    }

    @Override // t4.m
    public final void b(c.a aVar) {
        this.f71164c = aVar;
    }

    @Override // t4.m
    public final void c(com.amap.api.services.weather.d dVar) {
        this.f71163b = dVar;
    }

    @Override // t4.m
    public final void d() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}