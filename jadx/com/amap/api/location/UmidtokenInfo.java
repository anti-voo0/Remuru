package com.amap.api.location;

import android.content.Context;
import android.os.Handler;
import com.loc.fv;
import com.loc.p;

/* JADX INFO: loaded from: classes3.dex */
public class UmidtokenInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AMapLocationClient f71772d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Handler f71769a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f71770b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f71773e = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f71771c = true;

    static class a implements AMapLocationListener {
        a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            try {
                if (UmidtokenInfo.f71772d != null) {
                    UmidtokenInfo.f71769a.removeCallbacksAndMessages(null);
                    UmidtokenInfo.f71772d.onDestroy();
                }
            } catch (Throwable th) {
                fv.a(th, "UmidListener", "onLocationChanged");
            }
        }
    }

    public static String getUmidtoken() {
        return f71770b;
    }

    public static void setLocAble(boolean z10) {
        f71771c = z10;
    }

    public static synchronized void setUmidtoken(Context context, String str) {
        try {
            f71770b = str;
            p.a(str);
            if (f71772d == null && f71771c) {
                a aVar = new a();
                f71772d = new AMapLocationClient(context);
                AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                aMapLocationClientOption.setOnceLocation(true);
                aMapLocationClientOption.setNeedAddress(false);
                f71772d.setLocationOption(aMapLocationClientOption);
                f71772d.setLocationListener(aVar);
                f71772d.startLocation();
                f71769a.postDelayed(new Runnable() { // from class: com.amap.api.location.UmidtokenInfo.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (UmidtokenInfo.f71772d != null) {
                                UmidtokenInfo.f71772d.onDestroy();
                            }
                        } catch (Throwable th) {
                            fv.a(th, "UmidListener", "postDelayed");
                        }
                    }
                }, 30000L);
            }
        } catch (Throwable th) {
            fv.a(th, "UmidListener", "setUmidtoken");
        }
    }
}