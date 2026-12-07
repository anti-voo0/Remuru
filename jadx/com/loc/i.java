package com.loc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: H5LocationClient.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f92581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f92582d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WebView f92584f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f92579a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AMapLocationClient f92583e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f92585g = "AMap.Geolocation.cbk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AMapLocationClientOption f92580b = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f92586h = false;

    /* JADX INFO: renamed from: com.loc.i$2, reason: invalid class name */
    /* JADX INFO: compiled from: H5LocationClient.java */
    final class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f92588a;

        AnonymousClass2(String str) {
            this.f92588a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.f92584f.loadUrl("javascript:" + i.this.f92585g + "('" + this.f92588a + "')");
        }
    }

    /* JADX INFO: compiled from: H5LocationClient.java */
    class a implements AMapLocationListener {
        a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            if (i.this.f92586h) {
                i.this.b(i.b(aMapLocation));
            }
        }
    }

    public i(Context context, WebView webView) {
        this.f92584f = null;
        this.f92581c = null;
        this.f92582d = context.getApplicationContext();
        this.f92584f = webView;
        this.f92581c = new a();
    }

    @JavascriptInterface
    public final void getLocation(String str) {
        synchronized (this.f92579a) {
            try {
                if (this.f92586h) {
                    a(str);
                    AMapLocationClient aMapLocationClient = this.f92583e;
                    if (aMapLocationClient != null) {
                        aMapLocationClient.setLocationOption(this.f92580b);
                        this.f92583e.stopLocation();
                        this.f92583e.startLocation();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JavascriptInterface
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient;
        if (this.f92586h && (aMapLocationClient = this.f92583e) != null) {
            aMapLocationClient.stopLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(AMapLocation aMapLocation) {
        String locationDetail;
        JSONObject jSONObject = new JSONObject();
        String str = "errorInfo";
        if (aMapLocation == null) {
            jSONObject.put("errorCode", -1);
            locationDetail = "unknownError";
        } else {
            if (aMapLocation.getErrorCode() == 0) {
                jSONObject.put("errorCode", 0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", aMapLocation.getLongitude());
                jSONObject2.put("y", aMapLocation.getLatitude());
                jSONObject2.put("precision", aMapLocation.getAccuracy());
                jSONObject2.put("type", aMapLocation.getLocationType());
                jSONObject2.put("country", aMapLocation.getCountry());
                jSONObject2.put("province", aMapLocation.getProvince());
                jSONObject2.put("city", aMapLocation.getCity());
                jSONObject2.put("cityCode", aMapLocation.getCityCode());
                jSONObject2.put("district", aMapLocation.getDistrict());
                jSONObject2.put("adCode", aMapLocation.getAdCode());
                jSONObject2.put("street", aMapLocation.getStreet());
                jSONObject2.put("streetNum", aMapLocation.getStreetNum());
                jSONObject2.put("floor", aMapLocation.getFloor());
                jSONObject2.put("address", aMapLocation.getAddress());
                jSONObject.put("result", jSONObject2);
                return jSONObject.toString();
            }
            jSONObject.put("errorCode", aMapLocation.getErrorCode());
            jSONObject.put("errorInfo", aMapLocation.getErrorInfo());
            str = "locationDetail";
            locationDetail = aMapLocation.getLocationDetail();
        }
        jSONObject.put(str, locationDetail);
        return jSONObject.toString();
    }

    public final void a() {
        if (this.f92584f == null || this.f92582d == null || this.f92586h) {
            return;
        }
        try {
            this.f92584f.getSettings().setJavaScriptEnabled(true);
            this.f92584f.addJavascriptInterface(this, "AMapAndroidLoc");
            if (!TextUtils.isEmpty(this.f92584f.getUrl())) {
                this.f92584f.reload();
            }
            if (this.f92583e == null) {
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.f92582d);
                this.f92583e = aMapLocationClient;
                aMapLocationClient.setLocationListener(this.f92581c);
            }
            this.f92586h = true;
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        synchronized (this.f92579a) {
            try {
                this.f92586h = false;
                AMapLocationClient aMapLocationClient = this.f92583e;
                if (aMapLocationClient != null) {
                    aMapLocationClient.unRegisterLocationListener(this.f92581c);
                    this.f92583e.stopLocation();
                    this.f92583e.onDestroy();
                    this.f92583e = null;
                }
                this.f92580b = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void b(String str) {
        try {
            WebView webView = this.f92584f;
            if (webView != null) {
                webView.evaluateJavascript("javascript:" + this.f92585g + "('" + str + "')", new ValueCallback<String>() { // from class: com.loc.i.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
            }
        } catch (Throwable th) {
            fv.a(th, "H5LocationClient", "callbackJs()");
        }
    }

    private void a(String str) {
        boolean z10;
        boolean z11;
        AMapLocationClientOption aMapLocationClientOption;
        AMapLocationClientOption.AMapLocationMode aMapLocationMode;
        if (this.f92580b == null) {
            this.f92580b = new AMapLocationClientOption();
        }
        int iOptInt = 5;
        long jOptLong = 30000;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jOptLong = jSONObject.optLong("to", 30000L);
            z11 = jSONObject.optInt("useGPS", 1) == 1;
            try {
                z = jSONObject.optInt("watch", 0) == 1;
                iOptInt = jSONObject.optInt("interval", 5);
                String strOptString = jSONObject.optString("callback", null);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "AMap.Geolocation.cbk";
                }
                this.f92585g = strOptString;
            } catch (Throwable unused) {
                boolean z12 = z;
                z = z11;
                z10 = z12;
                boolean z13 = z;
                z = z10;
                z11 = z13;
            }
        } catch (Throwable unused2) {
            z10 = false;
        }
        try {
            this.f92580b.setHttpTimeOut(jOptLong);
            if (z11) {
                aMapLocationClientOption = this.f92580b;
                aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;
            } else {
                aMapLocationClientOption = this.f92580b;
                aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Battery_Saving;
            }
            aMapLocationClientOption.setLocationMode(aMapLocationMode);
            this.f92580b.setOnceLocation(!z);
            if (z) {
                this.f92580b.setInterval(iOptInt * 1000);
            }
        } catch (Throwable unused3) {
        }
    }
}