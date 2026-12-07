package com.amap.api.fence;

import android.app.PendingIntent;
import android.content.Context;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.loc.a;
import com.loc.fv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeoFenceClient {
    public static final int GEOFENCE_IN = 1;
    public static final int GEOFENCE_OUT = 2;
    public static final int GEOFENCE_STAYED = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f71669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f71670b;

    public GeoFenceClient(Context context) {
        this.f71669a = null;
        this.f71670b = null;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            Context applicationContext = context.getApplicationContext();
            this.f71669a = applicationContext;
            this.f71670b = a(applicationContext);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "<init>");
        }
    }

    private static a a(Context context) {
        return new a(context);
    }

    public void addGeoFence(DPoint dPoint, float f10, String str) {
        try {
            this.f71670b.a(dPoint, f10, str);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "addGeoFence round");
        }
    }

    public PendingIntent createPendingIntent(String str) {
        try {
            return this.f71670b.a(str);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "creatPendingIntent");
            return null;
        }
    }

    public List<GeoFence> getAllGeoFence() {
        ArrayList arrayList = new ArrayList();
        try {
            return this.f71670b.b();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "getGeoFenceList");
            return arrayList;
        }
    }

    public boolean isPause() {
        try {
            return this.f71670b.i();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "isPause");
            return true;
        }
    }

    public void pauseGeoFence() {
        try {
            this.f71670b.f();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "pauseGeoFence");
        }
    }

    public void removeGeoFence() {
        try {
            this.f71670b.a();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "removeGeoFence");
        }
    }

    public void resumeGeoFence() {
        try {
            this.f71670b.h();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "resumeGeoFence");
        }
    }

    public void setActivateAction(int i10) {
        try {
            this.f71670b.a(i10);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "setActivatesAction");
        }
    }

    public void setGeoFenceAble(String str, boolean z10) {
        try {
            this.f71670b.a(str, z10);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "setGeoFenceAble");
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        try {
            this.f71670b.a(geoFenceListener);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "setGeoFenceListener");
        }
    }

    public void setLocationClientOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.f71670b.a(aMapLocationClientOption);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "setGeoFenceListener");
        }
    }

    public void addGeoFence(String str, String str2) {
        try {
            this.f71670b.a(str, str2);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "addGeoFence district");
        }
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        try {
            return this.f71670b.a(geoFence);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "removeGeoFence1");
            return false;
        }
    }

    public void addGeoFence(String str, String str2, DPoint dPoint, float f10, int i10, String str3) {
        try {
            this.f71670b.a(str, str2, dPoint, f10, i10, str3);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(String str, String str2, String str3, int i10, String str4) {
        try {
            this.f71670b.a(str, str2, str3, i10, str4);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(List<DPoint> list, String str) {
        try {
            this.f71670b.a(list, str);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceClient", "addGeoFence polygon");
        }
    }
}