package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NetworkLocation.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static AMapLocation f92600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static long f92601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Object f92602l = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static long f92603q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static boolean f92604t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static boolean f92605u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile AMapLocation f92606y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f92607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LocationManager f92608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AMapLocationClientOption f92609c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ex f92612f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Context f92625z;
    private String A = null;
    private int B = 0;
    private boolean C = false;
    private long D = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f92610d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f92611e = false;
    private int E = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f92613g = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f92614h = 80;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    AMapLocation f92615i = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f92616m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f92617n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Object f92618o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Object f92619p = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    AMapLocationClientOption.GeoLanguage f92620r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f92621s = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f92622v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f92623w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LocationListener f92624x = null;

    /* JADX INFO: compiled from: NetworkLocation.java */
    static class a implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k f92626a;

        a(k kVar) {
            this.f92626a = kVar;
        }

        final void a() {
            this.f92626a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(Thread.currentThread().getId());
                fx.a();
                k kVar = this.f92626a;
                if (kVar != null) {
                    kVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                k kVar = this.f92626a;
                if (kVar != null) {
                    kVar.a(str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
            try {
                k kVar = this.f92626a;
                if (kVar != null) {
                    kVar.a(i10);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public k(Context context, Handler handler) {
        this.f92612f = null;
        this.f92625z = context;
        this.f92607a = handler;
        try {
            this.f92608b = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, "NetworkLocation", "<init>");
        }
        this.f92612f = new ex();
    }

    private void b(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && this.f92607a != null) {
            long jB = gd.b();
            if (this.f92609c.getInterval() <= 8000 || jB - this.f92622v > this.f92609c.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 14;
                synchronized (this.f92618o) {
                    try {
                        if (f92606y == null || gd.a(aMapLocation, f92606y) > this.f92614h) {
                            Handler handler = this.f92607a;
                            handler.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private void c(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption.AMapLocationMode.Battery_Saving.equals(this.f92609c.getLocationMode())) {
            if (this.f92609c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Battery_Saving) && this.f92609c.getDeviceModeDistanceFilter() > 0.0f) {
                d(aMapLocation);
            } else if (gd.b() - this.f92622v >= this.f92609c.getInterval() - 200) {
                this.f92622v = gd.b();
                d(aMapLocation);
            }
        }
    }

    private void d() {
        k kVar;
        if (this.f92608b == null) {
            return;
        }
        try {
            e();
            this.f92621s = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.f92625z.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.D = gd.b();
            if (!a(this.f92608b)) {
                fx.a();
                kVar = this;
                try {
                    kVar.a(17, 13, "no network provider#1402", 0L);
                    return;
                } catch (SecurityException e10) {
                    e = e10;
                    fx.a();
                    kVar.f92621s = false;
                    gb.a((String) null, 2121);
                    kVar.a(15, 12, e.getMessage() + "#1201", 0L);
                } catch (Throwable th) {
                    th = th;
                    new StringBuilder("NetworkLocation | requestLocationUpdates error: ").append(th.getMessage());
                    fx.a();
                    fv.a(th, "NetworkLocation", "requestLocationUpdates part2");
                }
            }
            try {
                if (gd.a() - f92603q >= 259200000) {
                    if (gd.c(this.f92625z, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                        this.f92608b.sendExtraCommand("gps", "force_xtra_injection", null);
                        f92603q = gd.a();
                        SharedPreferences.Editor editorA = gc.a(this.f92625z, "pref");
                        gc.a(editorA, "lagt", f92603q);
                        gc.a(editorA);
                        fx.a();
                    } else {
                        fv.a(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                    }
                }
            } catch (Throwable th2) {
                new StringBuilder("GpsLocation | sendExtraCommand error: ").append(th2.getMessage());
                fx.a();
            }
            if (this.f92624x == null) {
                this.f92624x = new a(this);
            }
            if (!this.f92609c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Battery_Saving) || this.f92609c.getDeviceModeDistanceFilter() <= 0.0f) {
                this.f92608b.requestLocationUpdates("network", 900L, 0.0f, this.f92624x, looper);
            } else {
                this.f92608b.requestLocationUpdates("network", this.f92609c.getInterval(), this.f92609c.getDeviceModeDistanceFilter(), this.f92624x, looper);
            }
            a(17, 13, "no enough satellites#1401", this.f92609c.getHttpTimeOut());
        } catch (SecurityException e11) {
            e = e11;
            kVar = this;
            fx.a();
            kVar.f92621s = false;
            gb.a((String) null, 2121);
            kVar.a(15, 12, e.getMessage() + "#1201", 0L);
        } catch (Throwable th3) {
            th = th3;
            new StringBuilder("NetworkLocation | requestLocationUpdates error: ").append(th.getMessage());
            fx.a();
            fv.a(th, "NetworkLocation", "requestLocationUpdates part2");
        }
    }

    private void e() {
        if (gd.b() - f92601k > 5000 || !gd.a(f92600j)) {
            return;
        }
        if (this.f92609c.isMockEnable() || !f92600j.isMock()) {
            this.f92610d = gd.b();
            c(f92600j);
        }
    }

    private AMapLocation f(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.E < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f92612f.a(aMapLocation);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AMapLocation a(AMapLocation aMapLocation, String str) {
        long j10;
        long jB;
        if (this.f92615i != null && ((this.f92609c.isMockEnable() || !this.f92615i.isMock()) && gd.a(this.f92615i))) {
            float speed = this.f92615i.getSpeed();
            if (speed == 0.0f) {
                long j11 = this.f92616m;
                if (j11 > 0 && j11 < 8) {
                    float f10 = this.f92617n;
                    if (f10 > 0.0f) {
                        speed = f10 / j11;
                    }
                }
            }
            if (aMapLocation == null || !gd.a(aMapLocation)) {
                j10 = 30000;
                jB = gd.b() - this.f92610d;
                if (jB <= 30000) {
                    if (jB < j10) {
                        if (this.A == null && this.B >= 2) {
                            this.A = str;
                        }
                        AMapLocation aMapLocationM1clone = this.f92615i.m1clone();
                        aMapLocationM1clone.setTrustedLevel(2);
                        return aMapLocationM1clone;
                    }
                    if (this.C && b(str)) {
                        AMapLocation aMapLocationM1clone2 = this.f92615i.m1clone();
                        aMapLocationM1clone2.setTrustedLevel(3);
                        return aMapLocationM1clone2;
                    }
                    this.A = null;
                    this.B = 0;
                    synchronized (this.f92619p) {
                        this.f92615i = null;
                    }
                    this.f92616m = 0L;
                    this.f92617n = 0.0f;
                    return aMapLocation;
                }
            } else {
                if (aMapLocation.getAccuracy() < 200.0f) {
                    int i10 = this.B + 1;
                    this.B = i10;
                    if (this.A == null && i10 >= 2) {
                        this.C = true;
                    }
                    j10 = speed > 5.0f ? 10000L : 15000L;
                } else {
                    if (!TextUtils.isEmpty(this.A)) {
                        this.C = false;
                        this.B = 0;
                    }
                    if (speed > 5.0f) {
                        j10 = 20000;
                    }
                }
                jB = gd.b() - this.f92610d;
                if (jB <= 30000) {
                }
            }
        }
        return aMapLocation;
    }

    private void d(AMapLocation aMapLocation) {
        if (this.f92607a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 15;
            this.f92607a.sendMessage(messageObtain);
        }
    }

    private void e(AMapLocation aMapLocation) {
        try {
            if (!fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.f92609c.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointA = fy.a(this.f92625z, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.getLatitude());
            aMapLocation.setLongitude(dPointA.getLongitude());
            aMapLocation.setOffset(this.f92609c.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
        }
    }

    public final void a() {
        LocationManager locationManager = this.f92608b;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.f92624x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.f92624x).a();
                this.f92624x = null;
            }
        } catch (Throwable unused) {
        }
        try {
            Handler handler = this.f92607a;
            if (handler != null) {
                handler.removeMessages(17);
            }
        } catch (Throwable unused2) {
        }
        this.D = 0L;
        this.f92622v = 0L;
        this.f92610d = 0L;
        this.E = 0;
        this.f92623w = 0;
        this.f92612f.a();
        this.f92615i = null;
        this.f92616m = 0L;
        this.f92617n = 0.0f;
        this.A = null;
    }

    public final boolean b() {
        AMapLocationClientOption aMapLocationClientOption = this.f92609c;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gd.b() - this.f92610d <= 300000) ? false : true;
    }

    public final boolean c() {
        return gd.b() - this.f92610d <= 2800;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (i10 == 0) {
            try {
                this.f92610d = 0L;
            } catch (Throwable unused) {
            }
        }
    }

    private boolean b(String str) {
        try {
            ArrayList<String> arrayListB = gd.b(str);
            ArrayList<String> arrayListB2 = gd.b(this.A);
            if (arrayListB.size() < 8 || arrayListB2.size() < 8) {
                return false;
            }
            return gd.a(this.A, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private void a(int i10, int i11, String str, long j10) {
        try {
            if (this.f92607a == null || this.f92609c.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Battery_Saving) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("network");
            aMapLocation.setErrorCode(i11);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(12);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i10;
            this.f92607a.sendMessageDelayed(messageObtain, j10);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        Handler handler = this.f92607a;
        if (handler != null) {
            handler.removeMessages(17);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gd.a(aMapLocation)) {
                aMapLocation.setProvider("network");
                aMapLocation.setLocationType(12);
                if (!this.f92611e && gd.a(aMapLocation)) {
                    gb.a(this.f92625z, gd.b() - this.D, fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.f92611e = true;
                }
                e(aMapLocation);
                AMapLocation aMapLocationF = f(aMapLocation);
                a(aMapLocationF);
                b(aMapLocationF);
                synchronized (this.f92618o) {
                    a(aMapLocationF, f92606y);
                }
                try {
                    if (gd.a(aMapLocationF)) {
                        if (this.f92615i != null) {
                            this.f92616m = location.getTime() - this.f92615i.getTime();
                            this.f92617n = gd.a(this.f92615i, aMapLocationF);
                        }
                        synchronized (this.f92619p) {
                            this.f92615i = aMapLocationF.m1clone();
                        }
                        this.A = null;
                        this.C = false;
                        this.B = 0;
                    }
                } catch (Throwable th) {
                    fv.a(th, "NetworkLocation", "onLocationChangedLast");
                }
                c(aMapLocationF);
            }
        } catch (Throwable th2) {
            fv.a(th2, "NetworkLocation", "onLocationChanged");
        }
    }

    public final void a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f92613g = bundle.getInt("I_MAX_GEO_DIS");
                this.f92614h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.f92618o) {
                    f92606y = aMapLocation;
                }
            } catch (Throwable th) {
                fv.a(th, "NetworkLocation", "setLastGeoLocation");
            }
        }
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.f92610d = gd.b();
            synchronized (f92602l) {
                f92601k = gd.b();
                f92600j = aMapLocation.m1clone();
            }
            this.E++;
        }
    }

    private void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.f92609c.isNeedAddress() || gd.a(aMapLocation, aMapLocation2) >= this.f92613g) {
            return;
        }
        fv.a(aMapLocation, aMapLocation2);
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.f92609c = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f92609c = new AMapLocationClientOption();
        }
        try {
            f92603q = gc.a(this.f92625z, "pref", "lagt", f92603q);
        } catch (Throwable unused) {
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            if ("network".equalsIgnoreCase(str)) {
                this.f92610d = 0L;
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a(LocationManager locationManager) {
        try {
            if (!f92604t) {
                List<String> allProviders = locationManager.getAllProviders();
                if (allProviders == null || allProviders.size() <= 0) {
                    f92605u = false;
                } else {
                    f92605u = allProviders.contains("network");
                }
                f92604t = true;
            }
            return f92605u;
        } catch (Throwable th) {
            new StringBuilder("NetworkLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return f92605u;
        }
    }
}