package com.amap.api.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.loc.bp;
import com.loc.d;
import com.loc.fv;
import com.loc.fx;
import com.loc.gb;
import com.loc.p;
import com.loc.u;
import com.loc.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AMapLocationClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f71708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f71709b;

    public AMapLocationClient(Context context) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            Context applicationContext = context.getApplicationContext();
            this.f71708a = applicationContext;
            fx.a(applicationContext);
            this.f71709b = new d(context, null, null);
        } catch (Throwable th) {
            fv.a(th, "AMClt", "ne1");
        }
    }

    private static void a(Context context) throws Exception {
        v vVarA = u.a(context, fv.c());
        if (vVarA.f92821a != u.c.SuccessCode) {
            throw new Exception(vVarA.f92822b);
        }
    }

    public static String getDeviceId(Context context) {
        return p.q(context);
    }

    public static void setApiKey(String str) {
        try {
            AMapLocationClientOption.f71710a = str;
        } catch (Throwable th) {
            fv.a(th, "AMClt", "sKey");
        }
    }

    public static void setHost(String str) {
        if (TextUtils.isEmpty(str)) {
            bp.f91692a = -1;
            str = "";
        } else {
            bp.f91692a = 1;
        }
        bp.f91693b = str;
    }

    public static void updatePrivacyAgree(Context context, boolean z10) {
        u.a(context, z10, fv.c());
    }

    public static void updatePrivacyShow(Context context, boolean z10, boolean z11) {
        u.a(context, z10, z11, fv.c());
    }

    public void disableBackgroundLocation(boolean z10) {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.a(z10);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "dBackL");
        }
    }

    public void enableBackgroundLocation(int i10, Notification notification) {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.a(i10, notification);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "eBackL");
        }
    }

    public AMapLocation getLastKnownLocation() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                return dVar.e();
            }
            return null;
        } catch (Throwable th) {
            fv.a(th, "AMClt", "gLastL");
            return null;
        }
    }

    public String getVersion() {
        return "6.4.5";
    }

    public boolean isStarted() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                return dVar.a();
            }
            return false;
        } catch (Throwable th) {
            fv.a(th, "AMClt", "isS");
            return false;
        }
    }

    public void onDestroy() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.d();
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "onDy");
        }
    }

    public void setLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            if (aMapLocationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.a(aMapLocationListener);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "sLocL");
        }
    }

    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (aMapLocationClientOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption.f71716b) {
                aMapLocationClientOption.f71716b = false;
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(aMapLocationClientOption.f71717c)) {
                    jSONObject.put("amap_loc_scenes_type", aMapLocationClientOption.f71717c);
                }
                gb.a(this.f71708a, "O019", jSONObject);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "sLocnO");
        }
    }

    public void startAssistantLocation(WebView webView) {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.a(webView);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "sttAssL1");
        }
    }

    public void startLocation() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.b();
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "stl");
        }
    }

    public void stopAssistantLocation() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.f();
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "stAssL");
        }
    }

    public void stopLocation() {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.c();
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "stl");
        }
    }

    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            d dVar = this.f71709b;
            if (dVar != null) {
                dVar.b(aMapLocationListener);
            }
        } catch (Throwable th) {
            fv.a(th, "AMClt", "unRL");
        }
    }

    public AMapLocationClient(Context context, Intent intent) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.f71708a = context.getApplicationContext();
            this.f71709b = new d(this.f71708a, intent, null);
        } catch (Throwable th) {
            fv.a(th, "AMClt", "ne2");
        }
    }

    public AMapLocationClient(Looper looper, Context context) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.f71708a = context.getApplicationContext();
            this.f71709b = new d(this.f71708a, null, looper);
        } catch (Throwable th) {
            fv.a(th, "AMClt", "ne3");
        }
    }
}