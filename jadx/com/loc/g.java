package com.loc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import java.util.List;

/* JADX INFO: compiled from: CoarseLocation.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile AMapLocation f92481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f92482b = "CoarseLocation";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static long f92483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f92484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f92485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f92486t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f92487u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ex f92491f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f92495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f92496k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LocationManager f92499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AMapLocationClientOption f92500o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f92488c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f92489d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f92490e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92492g = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f92493h = 80;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f92494i = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f92497l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f92498m = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f92501p = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f92502v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AMapLocationClientOption.GeoLanguage f92503w = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LocationListener f92504x = null;

    /* JADX INFO: compiled from: CoarseLocation.java */
    static class a implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f92505a;

        a(g gVar) {
            this.f92505a = gVar;
        }

        final void a() {
            this.f92505a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                g gVar = this.f92505a;
                if (gVar != null) {
                    gVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                g gVar = this.f92505a;
                if (gVar != null) {
                    gVar.g();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            if ("gps".equalsIgnoreCase(str)) {
                fx.a();
            }
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
            try {
                g gVar = this.f92505a;
                if (gVar != null) {
                    gVar.a(i10);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public g(Context context, Handler handler) {
        this.f92491f = null;
        this.f92496k = context;
        this.f92495j = handler;
        try {
            this.f92499n = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, f92482b, "<init>");
        }
        this.f92491f = new ex();
    }

    private static ey a(int i10, String str) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(i10);
        eyVar.setLocationDetail(str);
        return eyVar;
    }

    private void c(AMapLocation aMapLocation) {
        if (this.f92500o.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f92500o.getDeviceModeDistanceFilter() > 0.0f) {
            d(aMapLocation);
        } else if (gd.b() - this.f92497l >= this.f92500o.getInterval() - 200) {
            this.f92497l = gd.b();
            d(aMapLocation);
        }
    }

    private void d() {
        c(a(12, "定位服务没有开启，请在设置中打开定位服务开关#1206"));
    }

    private void e() {
        c(a(20, "模糊权限下不支持连续定位#2006"));
    }

    private AMapLocation f(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.f92490e < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f92491f.a(aMapLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fx.a();
            this.f92494i = 0;
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"NewApi"})
    public final int b() {
        LocationManager locationManager = this.f92499n;
        if (locationManager == null || !a(locationManager)) {
            return 1;
        }
        int i10 = Settings.Secure.getInt(this.f92496k.getContentResolver(), "location_mode", 0);
        if (i10 == 0) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        return !this.f92502v ? 4 : 0;
    }

    private static int b(Location location) {
        Bundle extras = location.getExtras();
        int i10 = extras != null ? extras.getInt("satellites") : 0;
        fx.b();
        return i10;
    }

    private boolean c() {
        boolean zBooleanValue = true;
        try {
            if (gd.c() >= 28) {
                if (this.f92499n == null) {
                    this.f92499n = (LocationManager) this.f92496k.getApplicationContext().getSystemService("location");
                }
                zBooleanValue = ((Boolean) fz.a(this.f92499n, "isLocationEnabled", new Object[0])).booleanValue();
            }
            if (gd.c() >= 24 && gd.c() < 28) {
                if (Settings.Secure.getInt(this.f92496k.getContentResolver(), "location_mode", 0) == 0) {
                    return false;
                }
            }
            return zBooleanValue;
        } catch (Throwable unused) {
            fx.a();
            return zBooleanValue;
        }
    }

    private void d(AMapLocation aMapLocation) {
        if (this.f92495j != null) {
            fx.a();
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 101;
            this.f92495j.sendMessage(messageObtain);
        }
    }

    private void e(AMapLocation aMapLocation) {
        try {
            if (!fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.f92500o.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointA = fy.a(this.f92496k, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.getLatitude());
            aMapLocation.setLongitude(dPointA.getLongitude());
            aMapLocation.setOffset(this.f92500o.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable th) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
            new StringBuilder("CoarseLocation | offset error: ").append(th.getMessage());
            fx.a();
        }
    }

    private void f() {
        if (this.f92499n == null) {
            return;
        }
        try {
            this.f92502v = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.f92496k.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.f92488c = gd.b();
            if (b(this.f92499n)) {
                if (this.f92504x == null) {
                    this.f92504x = new a(this);
                }
                this.f92499n.requestLocationUpdates("network", this.f92500o.getInterval(), this.f92500o.getDeviceModeDistanceFilter(), this.f92504x, looper);
            }
            if (a(this.f92499n)) {
                try {
                    if (gd.a() - f92483q >= 259200000) {
                        if (gd.c(this.f92496k, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.f92499n.sendExtraCommand("gps", "force_xtra_injection", null);
                            f92483q = gd.a();
                            SharedPreferences.Editor editorA = gc.a(this.f92496k, "pref");
                            gc.a(editorA, "lagt", f92483q);
                            gc.a(editorA);
                            fx.a();
                        } else {
                            fv.a(new Exception("n_alec"), "OPENSDK_CL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("CoarseLocation | sendExtraCommand error: ").append(th.getMessage());
                    fx.a();
                }
                if (this.f92504x == null) {
                    this.f92504x = new a(this);
                }
                this.f92499n.requestLocationUpdates("gps", this.f92500o.getInterval(), this.f92500o.getDeviceModeDistanceFilter(), this.f92504x, looper);
                fx.a();
            }
            if (f92485s || f92487u) {
                a(100, "系统返回定位结果超时#2002", this.f92500o.getHttpTimeOut());
            }
            if (f92485s || f92487u) {
                return;
            }
            fx.a();
            a(100, "系统定位当前不可用#2003", 0L);
        } catch (SecurityException e10) {
            fx.a();
            this.f92502v = false;
            gb.a((String) null, 2121);
            a(101, e10.getMessage() + "#2004", 0L);
        } catch (Throwable th2) {
            new StringBuilder("CoarseLocation | requestLocationUpdates error: ").append(th2.getMessage());
            fx.a();
            fv.a(th2, "CoarseLocation", "requestLocationUpdates part2");
        }
    }

    private static void g(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && fu.s()) {
            long time = aMapLocation.getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = fw.a(time, jCurrentTimeMillis, fu.t());
            if (jA != time) {
                aMapLocation.setTime(jA);
                gb.a(time, jCurrentTimeMillis);
            }
        }
    }

    public final void a() {
        fx.a();
        LocationManager locationManager = this.f92499n;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.f92504x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.f92504x).a();
                this.f92504x = null;
                fx.a();
            }
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | removeUpdates error ").append(th.getMessage());
            fx.a();
        }
        try {
            Handler handler = this.f92495j;
            if (handler != null) {
                handler.removeMessages(100);
            }
        } catch (Throwable unused) {
        }
        this.f92494i = 0;
        this.f92488c = 0L;
        this.f92497l = 0L;
        this.f92490e = 0;
        this.f92498m = 0;
        this.f92491f.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (i10 == 0) {
            try {
                fx.a();
                this.f92494i = 0;
            } catch (Throwable unused) {
            }
        }
    }

    private void b(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && this.f92495j != null) {
            long jB = gd.b();
            if (this.f92500o.getInterval() <= 8000 || jB - this.f92497l > this.f92500o.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 102;
                synchronized (this.f92501p) {
                    try {
                        if (f92481a == null || gd.a(aMapLocation, f92481a) > this.f92493h) {
                            Handler handler = this.f92495j;
                            handler.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private void a(int i10, String str, long j10) {
        try {
            if (this.f92495j != null) {
                Message messageObtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(20);
                aMapLocation.setLocationDetail(str);
                aMapLocation.setLocationType(11);
                messageObtain.obj = aMapLocation;
                messageObtain.what = i10;
                this.f92495j.sendMessageDelayed(messageObtain, j10);
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    public final void b(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.f92500o = aMapLocationClientOption;
        new StringBuilder("option: ").append(this.f92500o.toString());
        fx.a();
        this.f92495j.removeMessages(100);
        if (this.f92503w != this.f92500o.getGeoLanguage()) {
            synchronized (this.f92501p) {
                f92481a = null;
            }
        }
        this.f92503w = this.f92500o.getGeoLanguage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        Boolean bool;
        Handler handler = this.f92495j;
        if (handler != null) {
            handler.removeMessages(100);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gd.a(aMapLocation)) {
                aMapLocation.setProvider("gps".equals(location.getProvider()) ? "gps_coarse" : "network_coarse");
                aMapLocation.setLocationType(11);
                if (!this.f92489d && gd.a(aMapLocation)) {
                    gb.b(this.f92496k, gd.b() - this.f92488c, fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.f92489d = true;
                }
                Boolean bool2 = Boolean.FALSE;
                try {
                    bool = (Boolean) fz.a(location, "isFromMockProvider", new Object[0]);
                    try {
                        "CoarseLocation | isFromMock=".concat(String.valueOf(bool));
                        fx.a();
                    } catch (Throwable unused) {
                        bool2 = bool;
                        bool = bool2;
                    }
                } catch (Throwable unused2) {
                }
                if (bool.booleanValue()) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.f92500o.isMockEnable()) {
                        int i10 = this.f92498m;
                        if (i10 <= 3) {
                            this.f92498m = i10 + 1;
                            return;
                        }
                        gb.a((String) null, 2152);
                        aMapLocation.setErrorCode(15);
                        aMapLocation.setLocationDetail("CoarseLocation has been mocked!#2007");
                        aMapLocation.setLatitude(0.0d);
                        aMapLocation.setLongitude(0.0d);
                        aMapLocation.setAltitude(0.0d);
                        aMapLocation.setSpeed(0.0f);
                        aMapLocation.setAccuracy(0.0f);
                        aMapLocation.setBearing(0.0f);
                        aMapLocation.setExtras(null);
                        c(aMapLocation);
                        return;
                    }
                } else {
                    this.f92498m = 0;
                }
                int iB = b(location);
                this.f92494i = iB;
                aMapLocation.setSatellites(iB);
                e(aMapLocation);
                g(aMapLocation);
                AMapLocation aMapLocationF = f(aMapLocation);
                a(aMapLocationF);
                b(aMapLocationF);
                synchronized (this.f92501p) {
                    a(aMapLocationF, f92481a);
                }
                c(aMapLocationF);
            }
        } catch (Throwable th) {
            fv.a(th, "CoarseLocation", "onLocationChanged");
        }
    }

    private static boolean b(LocationManager locationManager) {
        try {
            if (f92486t) {
                return f92487u;
            }
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
            f92487u = zIsProviderEnabled;
            f92486t = true;
            return zIsProviderEnabled;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return f92487u;
        }
    }

    public final void a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f92492g = bundle.getInt("I_MAX_GEO_DIS");
                this.f92493h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.f92501p) {
                    f92481a = aMapLocation;
                }
            } catch (Throwable th) {
                fv.a(th, "CoarseLocation", "setLastGeoLocation");
            }
        }
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.f92490e++;
        }
    }

    private void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.f92500o.isNeedAddress() || gd.a(aMapLocation, aMapLocation2) >= this.f92492g) {
            return;
        }
        fv.a(aMapLocation, aMapLocation2);
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.f92500o = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f92500o = new AMapLocationClientOption();
        }
        new StringBuilder("option: ").append(this.f92500o.toString());
        fx.a();
        if (!this.f92500o.isOnceLocation()) {
            e();
        } else if (!c()) {
            d();
        } else {
            try {
                f92483q = gc.a(this.f92496k, "pref", "lagt", f92483q);
            } catch (Throwable unused) {
            }
            f();
        }
    }

    private static boolean a(LocationManager locationManager) {
        try {
            if (!f92484r) {
                List<String> allProviders = locationManager.getAllProviders();
                if (allProviders == null || allProviders.size() <= 0) {
                    f92485s = false;
                } else {
                    f92485s = allProviders.contains("gps");
                }
                f92484r = true;
            }
            return f92485s;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return f92485s;
        }
    }
}