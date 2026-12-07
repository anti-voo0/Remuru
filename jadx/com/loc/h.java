package com.loc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: GpsLocation.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static AMapLocation f92550j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static long f92551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Object f92552l = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static long f92553q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static boolean f92554t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static boolean f92555u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile AMapLocation f92556y;
    private GnssStatus.Callback F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f92557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LocationManager f92558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AMapLocationClientOption f92559c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ex f92562f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Context f92575z;
    private long A = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f92560d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f92561e = false;
    private int B = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f92563g = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f92564h = 80;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    AMapLocation f92565i = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f92566m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f92567n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Object f92568o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Object f92569p = new Object();
    private int C = 0;
    private GpsStatus D = null;
    private GpsStatus.Listener E = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    AMapLocationClientOption.GeoLanguage f92570r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f92571s = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f92572v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f92573w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LocationListener f92574x = null;
    private String G = null;
    private boolean H = false;
    private int I = 0;
    private boolean J = false;

    /* JADX INFO: renamed from: com.loc.h$2, reason: invalid class name */
    /* JADX INFO: compiled from: GpsLocation.java */
    final class AnonymousClass2 implements GpsStatus.Listener {
        AnonymousClass2() {
        }

        @Override // android.location.GpsStatus.Listener
        public final void onGpsStatusChanged(int i10) {
            try {
                h hVar = h.this;
                LocationManager locationManager = hVar.f92558b;
                if (locationManager == null) {
                    return;
                }
                hVar.D = locationManager.getGpsStatus(hVar.D);
                if (i10 == 1) {
                    h.j();
                    return;
                }
                if (i10 == 2) {
                    h.this.k();
                } else if (i10 == 3) {
                    h.l();
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    h.this.m();
                }
            } catch (Throwable th) {
                new StringBuilder("GpsLocation | onGpsStatusChanged error: ").append(th.getMessage());
                fx.a();
                fv.a(th, "GpsLocation", "onGpsStatusChanged");
            }
        }
    }

    /* JADX INFO: compiled from: GpsLocation.java */
    static class a implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h f92578a;

        a(h hVar) {
            this.f92578a = hVar;
        }

        final void a() {
            this.f92578a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(Thread.currentThread().getId());
                fx.a();
                h hVar = this.f92578a;
                if (hVar != null) {
                    hVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                h hVar = this.f92578a;
                if (hVar != null) {
                    hVar.a(str);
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
                h hVar = this.f92578a;
                if (hVar != null) {
                    hVar.a(i10);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public h(Context context, Handler handler) {
        this.f92562f = null;
        this.f92575z = context;
        this.f92557a = handler;
        try {
            this.f92558b = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            fv.a(th, "GpsLocation", "<init>");
        }
        this.f92562f = new ex();
    }

    private void f(AMapLocation aMapLocation) {
        try {
            int i10 = this.C;
            if (i10 >= 4) {
                aMapLocation.setGpsAccuracyStatus(1);
            } else if (i10 == 0) {
                aMapLocation.setGpsAccuracyStatus(-1);
            } else {
                aMapLocation.setGpsAccuracyStatus(0);
            }
        } catch (Throwable unused) {
        }
    }

    private AMapLocation g(AMapLocation aMapLocation) {
        if (!gd.a(aMapLocation) || this.B < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f92562f.a(aMapLocation);
    }

    private void i() {
        h hVar;
        if (this.f92558b == null) {
            return;
        }
        try {
            n();
            this.f92571s = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.f92575z.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.A = gd.b();
            if (!a(this.f92558b)) {
                fx.a();
                hVar = this;
                try {
                    hVar.a(8, 14, "no gps provider#1402", 0L);
                    return;
                } catch (SecurityException e10) {
                    e = e10;
                    fx.a();
                    hVar.f92571s = false;
                    gb.a((String) null, 2121);
                    hVar.a(2, 12, e.getMessage() + "#1201", 0L);
                } catch (Throwable th) {
                    th = th;
                    new StringBuilder("GpsLocation | requestLocationUpdates error: ").append(th.getMessage());
                    fx.a();
                    fv.a(th, "GpsLocation", "requestLocationUpdates part2");
                }
            }
            try {
                if (gd.a() - f92553q >= 259200000) {
                    if (gd.c(this.f92575z, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                        this.f92558b.sendExtraCommand("gps", "force_xtra_injection", null);
                        f92553q = gd.a();
                        SharedPreferences.Editor editorA = gc.a(this.f92575z, "pref");
                        gc.a(editorA, "lagt", f92553q);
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
            if (this.f92574x == null) {
                this.f92574x = new a(this);
            }
            if (!this.f92559c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) || this.f92559c.getDeviceModeDistanceFilter() <= 0.0f) {
                this.f92558b.requestLocationUpdates("gps", 900L, 0.0f, this.f92574x, looper);
            } else {
                this.f92558b.requestLocationUpdates("gps", this.f92559c.getInterval(), this.f92559c.getDeviceModeDistanceFilter(), this.f92574x, looper);
            }
            GnssStatus.Callback callback = new GnssStatus.Callback() { // from class: com.loc.h.1
                @Override // android.location.GnssStatus.Callback
                public final void onFirstFix(int i10) {
                    h.l();
                }

                @Override // android.location.GnssStatus.Callback
                public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    h.this.a(gnssStatus);
                }

                @Override // android.location.GnssStatus.Callback
                public final void onStarted() {
                    h.j();
                }

                @Override // android.location.GnssStatus.Callback
                public final void onStopped() {
                    h.this.k();
                }
            };
            this.F = callback;
            this.f92558b.registerGnssStatusCallback(callback);
            a(8, 14, "no enough satellites#1401", this.f92559c.getHttpTimeOut());
        } catch (SecurityException e11) {
            e = e11;
            hVar = this;
            fx.a();
            hVar.f92571s = false;
            gb.a((String) null, 2121);
            hVar.a(2, 12, e.getMessage() + "#1201", 0L);
        } catch (Throwable th3) {
            th = th3;
            new StringBuilder("GpsLocation | requestLocationUpdates error: ").append(th.getMessage());
            fx.a();
            fv.a(th, "GpsLocation", "requestLocationUpdates part2");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j() {
        fx.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        fx.a();
        this.C = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        fx.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        Iterable<GpsSatellite> satellites;
        int i10 = 0;
        try {
            GpsStatus gpsStatus = this.D;
            if (gpsStatus != null && (satellites = gpsStatus.getSatellites()) != null) {
                Iterator<GpsSatellite> it = satellites.iterator();
                int maxSatellites = this.D.getMaxSatellites();
                while (it.hasNext() && i10 < maxSatellites) {
                    if (it.next().usedInFix()) {
                        i10++;
                    }
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GpsLocation", "GPS_EVENT_SATELLITE_STATUS");
        }
        this.C = i10;
    }

    private void n() {
        if (gd.b() - f92551k > 5000 || !gd.a(f92550j)) {
            return;
        }
        if (this.f92559c.isMockEnable() || !f92550j.isMock()) {
            this.f92560d = gd.b();
            c(f92550j);
        }
    }

    private static boolean o() {
        try {
            return ((Boolean) fz.a(y.c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), y.c("UaXNOYXZpU3RhcnRlZA=="), (Object[]) null, (Class<?>[]) null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private AMapLocation p() {
        float f10;
        float f11;
        try {
            if (gd.a(this.f92565i) && fu.k() && o()) {
                JSONObject jSONObject = new JSONObject((String) fz.a(y.c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), y.c("UZ2V0TmF2aUxvY2F0aW9u"), (Object[]) null, (Class<?>[]) null));
                long jOptLong = jSONObject.optLong("time");
                if (!this.J) {
                    this.J = true;
                    gb.a("useNaviLoc", "use NaviLoc");
                }
                if (gd.a() - jOptLong <= 5500) {
                    double dOptDouble = jSONObject.optDouble("lat", 0.0d);
                    double dOptDouble2 = jSONObject.optDouble("lng", 0.0d);
                    float f12 = 0.0f;
                    try {
                        f10 = Float.parseFloat(jSONObject.optString("accuracy", "0"));
                    } catch (NumberFormatException unused) {
                        f10 = 0.0f;
                    }
                    double dOptDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f11 = Float.parseFloat(jSONObject.optString("bearing", "0"));
                    } catch (NumberFormatException unused2) {
                        f11 = 0.0f;
                    }
                    try {
                        f12 = (Float.parseFloat(jSONObject.optString("speed", "0")) * 10.0f) / 36.0f;
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.setLocationType(9);
                    aMapLocation.setLatitude(dOptDouble);
                    aMapLocation.setLongitude(dOptDouble2);
                    aMapLocation.setAccuracy(f10);
                    aMapLocation.setAltitude(dOptDouble3);
                    aMapLocation.setBearing(f11);
                    aMapLocation.setSpeed(f12);
                    aMapLocation.setTime(jOptLong);
                    aMapLocation.setCoordType("GCJ02");
                    if (gd.a(aMapLocation, this.f92565i) <= 300.0f) {
                        synchronized (this.f92569p) {
                            this.f92565i.setLongitude(dOptDouble2);
                            this.f92565i.setLatitude(dOptDouble);
                            this.f92565i.setAccuracy(f10);
                            this.f92565i.setBearing(f11);
                            this.f92565i.setSpeed(f12);
                            this.f92565i.setTime(jOptLong);
                            this.f92565i.setCoordType("GCJ02");
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    public final void c() {
        this.f92573w = 0;
    }

    @SuppressLint({"NewApi"})
    public final int d() {
        LocationManager locationManager = this.f92558b;
        if (locationManager == null || !a(locationManager)) {
            return 1;
        }
        int i10 = Settings.Secure.getInt(this.f92575z.getContentResolver(), "location_mode", 0);
        if (i10 == 0) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        return !this.f92571s ? 4 : 0;
    }

    public final int e() {
        return this.C;
    }

    private void b(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation) && this.f92557a != null) {
            long jB = gd.b();
            if (this.f92559c.getInterval() <= 8000 || jB - this.f92572v > this.f92559c.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 5;
                synchronized (this.f92568o) {
                    try {
                        if (f92556y == null || gd.a(aMapLocation, f92556y) > this.f92564h) {
                            Handler handler = this.f92557a;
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
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption.AMapLocationMode.Device_Sensors.equals(this.f92559c.getLocationMode())) {
            if (this.f92559c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f92559c.getDeviceModeDistanceFilter() > 0.0f) {
                d(aMapLocation);
            } else if (gd.b() - this.f92572v >= this.f92559c.getInterval() - 200) {
                this.f92572v = gd.b();
                d(aMapLocation);
            }
        }
    }

    private void d(AMapLocation aMapLocation) {
        if (this.f92557a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 2;
            this.f92557a.sendMessage(messageObtain);
        }
    }

    private void e(AMapLocation aMapLocation) {
        try {
            if (!fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.f92559c.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointA = fy.a(this.f92575z, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.getLatitude());
            aMapLocation.setLongitude(dPointA.getLongitude());
            aMapLocation.setOffset(this.f92559c.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
        }
    }

    private static void h(AMapLocation aMapLocation) {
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

    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AMapLocation a(AMapLocation aMapLocation, String str) {
        long j10;
        long jB;
        if (this.f92565i != null && ((this.f92559c.isMockEnable() || !this.f92565i.isMock()) && gd.a(this.f92565i))) {
            AMapLocation aMapLocationP = p();
            if (aMapLocationP != null && gd.a(aMapLocationP)) {
                aMapLocationP.setTrustedLevel(2);
                return aMapLocationP;
            }
            float speed = this.f92565i.getSpeed();
            if (speed == 0.0f) {
                long j11 = this.f92566m;
                if (j11 > 0 && j11 < 8) {
                    float f10 = this.f92567n;
                    if (f10 > 0.0f) {
                        speed = f10 / j11;
                    }
                }
            }
            if (aMapLocation == null || !gd.a(aMapLocation)) {
                j10 = 30000;
                jB = gd.b() - this.f92560d;
                if (jB <= 30000) {
                    if (jB < j10) {
                        if (this.G == null && this.I >= 2) {
                            this.G = str;
                        }
                        AMapLocation aMapLocationM1clone = this.f92565i.m1clone();
                        aMapLocationM1clone.setTrustedLevel(2);
                        return aMapLocationM1clone;
                    }
                    if (this.H && b(str)) {
                        AMapLocation aMapLocationM1clone2 = this.f92565i.m1clone();
                        aMapLocationM1clone2.setTrustedLevel(3);
                        return aMapLocationM1clone2;
                    }
                    this.G = null;
                    this.I = 0;
                    synchronized (this.f92569p) {
                        this.f92565i = null;
                    }
                    this.f92566m = 0L;
                    this.f92567n = 0.0f;
                    return aMapLocation;
                }
            } else {
                if (aMapLocation.getAccuracy() < 200.0f) {
                    int i10 = this.I + 1;
                    this.I = i10;
                    if (this.G == null && i10 >= 2) {
                        this.H = true;
                    }
                    j10 = speed > 5.0f ? 10000L : 15000L;
                } else {
                    if (!TextUtils.isEmpty(this.G)) {
                        this.H = false;
                        this.I = 0;
                    }
                    if (speed > 5.0f) {
                        j10 = 20000;
                    }
                }
                jB = gd.b() - this.f92560d;
                if (jB <= 30000) {
                }
            }
        }
        return aMapLocation;
    }

    public final boolean f() {
        AMapLocationClientOption aMapLocationClientOption = this.f92559c;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gd.b() - this.f92560d <= 300000) ? false : true;
    }

    public final void a() {
        LocationManager locationManager = this.f92558b;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.f92574x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.f92574x).a();
                this.f92574x = null;
            }
        } catch (Throwable unused) {
        }
        try {
            GpsStatus.Listener listener = this.E;
            if (listener != null) {
                this.f92558b.removeGpsStatusListener(listener);
            }
        } catch (Throwable unused2) {
        }
        try {
            GnssStatus.Callback callback = this.F;
            if (callback != null) {
                this.f92558b.unregisterGnssStatusCallback(callback);
            }
        } catch (Throwable unused3) {
        }
        try {
            Handler handler = this.f92557a;
            if (handler != null) {
                handler.removeMessages(8);
            }
        } catch (Throwable unused4) {
        }
        this.C = 0;
        this.A = 0L;
        this.f92572v = 0L;
        this.f92560d = 0L;
        this.B = 0;
        this.f92573w = 0;
        this.f92562f.a();
        this.f92565i = null;
        this.f92566m = 0L;
        this.f92567n = 0.0f;
        this.G = null;
        this.J = false;
    }

    public final void b(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.f92559c = aMapLocationClientOption;
        if (aMapLocationClientOption.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors && (handler = this.f92557a) != null) {
            handler.removeMessages(8);
        }
        if (this.f92570r != this.f92559c.getGeoLanguage()) {
            synchronized (this.f92568o) {
                f92556y = null;
            }
        }
        this.f92570r = this.f92559c.getGeoLanguage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (i10 == 0) {
            try {
                this.f92560d = 0L;
                this.C = 0;
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean b() {
        return gd.b() - this.f92560d <= 2800;
    }

    private void a(int i10, int i11, String str, long j10) {
        try {
            if (this.f92557a == null || this.f92559c.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("gps");
            aMapLocation.setErrorCode(i11);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(1);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i10;
            this.f92557a.sendMessageDelayed(messageObtain, j10);
        } catch (Throwable unused) {
        }
    }

    private boolean b(String str) {
        try {
            ArrayList<String> arrayListB = gd.b(str);
            ArrayList<String> arrayListB2 = gd.b(this.G);
            if (arrayListB.size() < 8 || arrayListB2.size() < 8) {
                return false;
            }
            return gd.a(this.G, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GnssStatus gnssStatus) {
        int i10 = 0;
        if (gnssStatus != null) {
            try {
                int satelliteCount = gnssStatus.getSatelliteCount();
                int i11 = 0;
                while (i10 < satelliteCount) {
                    try {
                        if (gnssStatus.usedInFix(i10)) {
                            i11++;
                        }
                        i10++;
                    } catch (Throwable th) {
                        th = th;
                        i10 = i11;
                        fv.a(th, "GpsLocation_Gnss", "GPS_EVENT_SATELLITE_STATUS");
                        this.C = i10;
                    }
                }
                i10 = i11;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        this.C = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        Handler handler = this.f92557a;
        if (handler != null) {
            handler.removeMessages(8);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gd.a(aMapLocation)) {
                aMapLocation.setProvider("gps");
                aMapLocation.setLocationType(1);
                if (!this.f92561e && gd.a(aMapLocation)) {
                    gb.a(this.f92575z, gd.b() - this.A, fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.f92561e = true;
                }
                if (gd.a(aMapLocation, this.C)) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.f92559c.isMockEnable()) {
                        int i10 = this.f92573w;
                        if (i10 <= 3) {
                            this.f92573w = i10 + 1;
                            return;
                        }
                        gb.a((String) null, 2152);
                        aMapLocation.setErrorCode(15);
                        aMapLocation.setLocationDetail("GpsLocation has been mocked!#1501");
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
                    this.f92573w = 0;
                }
                aMapLocation.setSatellites(this.C);
                e(aMapLocation);
                f(aMapLocation);
                h(aMapLocation);
                AMapLocation aMapLocationG = g(aMapLocation);
                a(aMapLocationG);
                b(aMapLocationG);
                synchronized (this.f92568o) {
                    a(aMapLocationG, f92556y);
                }
                try {
                    if (gd.a(aMapLocationG)) {
                        if (this.f92565i != null) {
                            this.f92566m = location.getTime() - this.f92565i.getTime();
                            this.f92567n = gd.a(this.f92565i, aMapLocationG);
                        }
                        synchronized (this.f92569p) {
                            this.f92565i = aMapLocationG.m1clone();
                        }
                        this.G = null;
                        this.H = false;
                        this.I = 0;
                    }
                } catch (Throwable th) {
                    fv.a(th, "GpsLocation", "onLocationChangedLast");
                }
                c(aMapLocationG);
            }
        } catch (Throwable th2) {
            fv.a(th2, "GpsLocation", "onLocationChanged");
        }
    }

    public final void a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f92563g = bundle.getInt("I_MAX_GEO_DIS");
                this.f92564h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.f92568o) {
                    f92556y = aMapLocation;
                }
            } catch (Throwable th) {
                fv.a(th, "GpsLocation", "setLastGeoLocation");
            }
        }
    }

    private void a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            this.f92560d = gd.b();
            synchronized (f92552l) {
                f92551k = gd.b();
                f92550j = aMapLocation.m1clone();
            }
            this.B++;
        }
    }

    private void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.f92559c.isNeedAddress() || gd.a(aMapLocation, aMapLocation2) >= this.f92563g) {
            return;
        }
        fv.a(aMapLocation, aMapLocation2);
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.f92559c = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f92559c = new AMapLocationClientOption();
        }
        try {
            f92553q = gc.a(this.f92575z, "pref", "lagt", f92553q);
        } catch (Throwable unused) {
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            if ("gps".equalsIgnoreCase(str)) {
                this.f92560d = 0L;
                this.C = 0;
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a(LocationManager locationManager) {
        try {
            if (!f92554t) {
                List<String> allProviders = locationManager.getAllProviders();
                if (allProviders == null || allProviders.size() <= 0) {
                    f92555u = false;
                } else {
                    f92555u = allProviders.contains("gps");
                }
                f92554t = true;
            }
            return f92555u;
        } catch (Throwable th) {
            new StringBuilder("GpsLocation | hasProvider error: ").append(th.getMessage());
            fx.a();
            return f92555u;
        }
    }
}