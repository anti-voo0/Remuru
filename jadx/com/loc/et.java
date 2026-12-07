package com.loc;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: Aps.java */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public final class et {
    static int A = -1;
    private static boolean K;
    boolean F;
    private Handler N;
    private ff O;
    private String P;
    private eu R;
    public static String[] D = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String E = "android.permission.ACCESS_BACKGROUND_LOCATION";
    private static volatile boolean Q = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f92138a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConnectivityManager f92139b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    fj f92140c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    fd f92141d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    fl f92142e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fs f92143f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<ei> f92144g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    a f92145h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    AMapLocationClientOption f92146i = new AMapLocationClientOption();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ey f92147j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f92148k = 0;
    private int I = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ft f92149l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f92150m = false;
    private String J = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    fq f92151n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    StringBuilder f92152o = new StringBuilder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f92153p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f92154q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    AMapLocationClientOption.GeoLanguage f92155r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f92156s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f92157t = false;
    private String L = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    StringBuilder f92158u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f92159v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f92160w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f92161x = 12;
    private boolean M = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    fa f92162y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f92163z = false;
    ex B = null;
    String C = null;
    IntentFilter G = null;
    LocationManager H = null;

    /* JADX INFO: renamed from: com.loc.et$1, reason: invalid class name */
    /* JADX INFO: compiled from: Aps.java */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92164a;

        static {
            int[] iArr = new int[AMapLocationClientOption.GeoLanguage.values().length];
            f92164a = iArr;
            try {
                iArr[AMapLocationClientOption.GeoLanguage.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92164a[AMapLocationClientOption.GeoLanguage.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92164a[AMapLocationClientOption.GeoLanguage.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Aps.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            fj fjVar;
            fj fjVar2;
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    fj fjVar3 = et.this.f92140c;
                    if (fjVar3 != null) {
                        fjVar3.j();
                    }
                    try {
                        if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (fjVar2 = et.this.f92140c) == null) {
                            return;
                        }
                        fjVar2.i();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                    fj fjVar4 = et.this.f92140c;
                    if (fjVar4 != null) {
                        fjVar4.k();
                        return;
                    }
                    return;
                }
                if (!action.equals("android.net.wifi.STATE_CHANGE") || (fjVar = et.this.f92140c) == null) {
                    return;
                }
                fjVar.h();
            } catch (Throwable th) {
                fv.a(th, "Aps", "onReceive");
            }
        }
    }

    public et(boolean z10) {
        this.F = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0255 A[PHI: r1
      0x0255: PHI (r1v16 java.lang.StringBuilder) = (r1v14 java.lang.StringBuilder), (r1v17 java.lang.StringBuilder) binds: [B:106:0x028e, B:99:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String c(es esVar) {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        StringBuilder sb4;
        StringBuilder sb5;
        String str3;
        fd fdVar = this.f92141d;
        String strConcat = "";
        if (fdVar != null && this.f92140c != null) {
            int iH = fdVar.h();
            fc fcVarE = this.f92141d.e();
            fc fcVarF = this.f92141d.f();
            ArrayList<ei> arrayList = this.f92144g;
            boolean z10 = arrayList == null || arrayList.isEmpty();
            if (fcVarE == null && fcVarF == null && z10) {
                if (this.f92139b == null) {
                    this.f92139b = (ConnectivityManager) gd.a(this.f92138a, "connectivity");
                }
                if (gd.c() >= 31) {
                    if (gd.a(this.f92138a) && !this.f92140c.m()) {
                        this.f92161x = 18;
                        this.f92152o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                        gb.a((String) null, 2132);
                        esVar.f("#1802");
                        return "";
                    }
                } else if (gd.a(this.f92138a) && !this.f92140c.l()) {
                    this.f92161x = 18;
                    this.f92152o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                    gb.a((String) null, 2132);
                    esVar.f("#1801");
                    return "";
                }
                if (gd.c() >= 28) {
                    if (this.H == null) {
                        this.H = (LocationManager) this.f92138a.getApplicationContext().getSystemService("location");
                    }
                    if (!((Boolean) fz.a(this.H, "isLocationEnabled", new Object[0])).booleanValue()) {
                        this.f92161x = 12;
                        this.f92152o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                        esVar.f("#1206");
                        gb.a((String) null, 2121);
                        return "";
                    }
                }
                if (!gd.e(this.f92138a)) {
                    this.f92161x = 12;
                    this.f92152o.append("定位权限被禁用,请授予应用定位权限#1201");
                    esVar.f("#1201");
                    gb.a((String) null, 2121);
                    return "";
                }
                if (gd.c() >= 24 && gd.c() < 28 && Settings.Secure.getInt(this.f92138a.getContentResolver(), "location_mode", 0) == 0) {
                    this.f92161x = 12;
                    esVar.f("#1206");
                    this.f92152o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    gb.a((String) null, 2121);
                    return "";
                }
                String strK = this.f92141d.k();
                String strD = this.f92140c.d();
                if (this.f92140c.a(this.f92139b) && strD != null) {
                    this.f92161x = 12;
                    esVar.f("#1202");
                    this.f92152o.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                    gb.a((String) null, 2121);
                    return "";
                }
                if (strK != null) {
                    this.f92161x = 12;
                    if (this.f92140c.l()) {
                        esVar.f("#1205");
                        sb5 = this.f92152o;
                        str3 = "获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205";
                    } else {
                        esVar.f("#1204");
                        sb5 = this.f92152o;
                        str3 = "WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204";
                    }
                    sb5.append(str3);
                    gb.a((String) null, 2121);
                    return "";
                }
                if (!this.f92140c.l() && !this.f92141d.n()) {
                    this.f92161x = 19;
                    esVar.f("#1901");
                    this.f92152o.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                    gb.a((String) null, 2133);
                    return "";
                }
                if (this.f92140c.l()) {
                    str2 = "#1302";
                    esVar.f("#1302");
                    if (this.f92140c.c() != null) {
                        this.f92152o.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                        if (!gd.f(this.f92138a)) {
                            this.f92152o.append("或后台运行没有后台定位权限");
                        }
                        sb4 = this.f92152o;
                    } else {
                        this.f92152o.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                        if (!gd.f(this.f92138a)) {
                        }
                        sb4 = this.f92152o;
                    }
                } else {
                    esVar.f("#1301");
                    sb4 = this.f92152o;
                    str2 = "获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301";
                }
                sb4.append(str2);
                this.f92161x = 13;
                gb.a((String) null, 2131);
                return "";
            }
            boolean zA = fj.a(this.f92140c.n());
            String str4 = "cgiwifi";
            if (iH == 0) {
                boolean z11 = !this.f92144g.isEmpty() || zA;
                boolean z12 = fcVarF != null;
                if (!z12) {
                    if (zA && this.f92144g.isEmpty()) {
                        this.f92161x = 2;
                        esVar.f("#0201");
                        this.f92152o.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                        gb.a((String) null, 2021);
                        return "";
                    }
                    if (this.f92144g.size() == 1) {
                        this.f92161x = 2;
                        if (!zA) {
                            esVar.f("#0202");
                            this.f92152o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                            gb.a((String) null, 2022);
                            return "";
                        }
                        if (this.f92144g.get(0).f92088h) {
                            esVar.f("#0202");
                            this.f92152o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                            gb.a((String) null, 2021);
                            return "";
                        }
                    }
                }
                String str5 = String.format(Locale.US, "#%s#", "network");
                if (z12) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(fcVarF.b());
                    if (this.f92144g.isEmpty() && !zA) {
                        str4 = "cgi";
                    }
                    strConcat = android.support.v4.media.c.a(sb6, "network#", str4);
                } else if (z11) {
                    strConcat = str5.concat("wifi");
                } else {
                    this.f92161x = 2;
                    if (this.f92140c.l()) {
                        esVar.f("#0204");
                        sb2 = this.f92152o;
                        str = "当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204";
                    } else {
                        esVar.f("#0203");
                        sb2 = this.f92152o;
                        str = "当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203";
                    }
                    sb2.append(str);
                    gb.a((String) null, 2022);
                }
            } else if (iH != 1) {
                if (iH != 2) {
                    this.f92161x = 11;
                    gb.a((String) null, 2111);
                    esVar.f("#1101");
                    this.f92152o.append("get cgi failure#1101");
                } else if (fcVarE != null) {
                    sb3 = new StringBuilder();
                    sb3.append(fcVarE.f92253a);
                    sb3.append("#");
                    sb3.append(fcVarE.f92254b);
                    sb3.append("#");
                    sb3.append(fcVarE.f92260h);
                    sb3.append("#");
                    sb3.append(fcVarE.f92261i);
                    sb3.append("#");
                    sb3.append(fcVarE.f92262j);
                    sb3.append("#network#");
                    if (this.f92144g.isEmpty() && !zA) {
                        str4 = "cgi";
                    }
                    sb3.append(str4);
                    strConcat = sb3.toString();
                }
            } else if (fcVarE != null) {
                sb3 = new StringBuilder();
                sb3.append(fcVarE.f92253a);
                sb3.append("#");
                sb3.append(fcVarE.f92254b);
                sb3.append("#");
                sb3.append(fcVarE.f92255c);
                sb3.append("#");
                sb3.append(fcVarE.f92256d);
                sb3.append("#network#");
                if (this.f92144g.isEmpty() && !zA) {
                }
                sb3.append(str4);
                strConcat = sb3.toString();
            }
            if (!TextUtils.isEmpty(strConcat)) {
                if (!strConcat.startsWith("#")) {
                    strConcat = "#".concat(strConcat);
                }
                return gd.e() + strConcat;
            }
        }
        return strConcat;
    }

    private void i() {
        if (this.f92151n != null) {
            try {
                if (this.f92146i == null) {
                    this.f92146i = new AMapLocationClientOption();
                }
                this.f92151n.a(this.f92146i.getHttpTimeOut(), this.f92146i.getLocationProtocol().equals(AMapLocationClientOption.AMapLocationProtocol.HTTPS), j());
            } catch (Throwable unused) {
            }
        }
    }

    private int j() {
        int i10;
        if (this.f92146i.getGeoLanguage() == null || (i10 = AnonymousClass1.f92164a[this.f92146i.getGeoLanguage().ordinal()]) == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    private void k() {
        boolean zIsNeedAddress;
        boolean z10;
        boolean zIsOffset;
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean zIsLocationCacheEnable = true;
        try {
            geoLanguage = this.f92146i.getGeoLanguage();
            zIsNeedAddress = this.f92146i.isNeedAddress();
            try {
                zIsOffset = this.f92146i.isOffset();
            } catch (Throwable unused) {
                z10 = true;
            }
        } catch (Throwable unused2) {
            zIsNeedAddress = true;
            z10 = true;
        }
        try {
            zIsLocationCacheEnable = this.f92146i.isLocationCacheEnable();
            this.f92157t = this.f92146i.isOnceLocationLatest();
            this.f92163z = this.f92146i.isSensorEnable();
            if (zIsOffset != this.f92154q || zIsNeedAddress != this.f92153p || zIsLocationCacheEnable != this.f92156s || geoLanguage != this.f92155r) {
                s();
            }
        } catch (Throwable unused3) {
            z10 = zIsLocationCacheEnable;
            zIsLocationCacheEnable = zIsOffset;
            boolean z11 = z10;
            zIsOffset = zIsLocationCacheEnable;
            zIsLocationCacheEnable = z11;
        }
        this.f92154q = zIsOffset;
        this.f92153p = zIsNeedAddress;
        this.f92156s = zIsLocationCacheEnable;
        this.f92155r = geoLanguage;
    }

    private void l() {
        a aVar;
        try {
            Context context = this.f92138a;
            if (context != null && (aVar = this.f92145h) != null) {
                context.unregisterReceiver(aVar);
            }
        } finally {
            try {
            } finally {
            }
        }
        fd fdVar = this.f92141d;
        if (fdVar != null) {
            fdVar.a(this.F);
        }
        fj fjVar = this.f92140c;
        if (fjVar != null) {
            fjVar.c(this.F);
        }
    }

    private void m() {
        try {
            if (this.f92145h == null) {
                this.f92145h = new a();
            }
            if (this.G == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.G = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.G.addAction("android.net.wifi.SCAN_RESULTS");
                this.G.addAction("android.net.wifi.STATE_CHANGE");
            }
            this.f92138a.registerReceiver(this.f92145h, this.G);
        } catch (Throwable th) {
            fv.a(th, "Aps", "initBroadcastListener");
        }
    }

    private byte[] n() throws Throwable {
        if (this.f92149l == null) {
            this.f92149l = new ft();
        }
        if (this.f92146i == null) {
            this.f92146i = new AMapLocationClientOption();
        }
        if (this.f92141d != null && this.f92140c != null) {
            this.f92149l.a(this.f92138a, this.f92146i.isNeedAddress(), this.f92146i.isOffset(), this.f92141d, this.f92140c, this.f92139b, this.C, this.O);
        }
        return this.f92149l.a();
    }

    private boolean o() {
        return this.f92148k == 0 || gd.b() - this.f92148k > 20000;
    }

    private void p() {
        fj fjVar = this.f92140c;
        if (fjVar == null) {
            return;
        }
        fjVar.a(this.f92150m);
    }

    private boolean q() {
        fj fjVar = this.f92140c;
        if (fjVar != null) {
            this.f92144g = fjVar.e();
        }
        ArrayList<ei> arrayList = this.f92144g;
        return arrayList == null || arrayList.size() <= 0;
    }

    private void r() {
        if (this.L != null) {
            this.L = null;
        }
        StringBuilder sb2 = this.f92158u;
        if (sb2 != null) {
            sb2.delete(0, sb2.length());
        }
    }

    private void s() {
        try {
            fl flVar = this.f92142e;
            if (flVar != null) {
                flVar.a();
            }
            d(null);
            this.M = false;
            ex exVar = this.B;
            if (exVar != null) {
                exVar.a();
            }
        } catch (Throwable th) {
            fv.a(th, "Aps", "cleanCache");
        }
    }

    public final ey a(double d10, double d11) {
        try {
            String strA = this.f92151n.a(this.f92138a, d10, d11);
            if (!strA.contains("\"status\":\"1\"")) {
                return null;
            }
            ey eyVarA = this.f92143f.a(strA);
            eyVarA.setLatitude(d10);
            eyVarA.setLongitude(d11);
            return eyVarA;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final ey b(boolean z10) {
        int i10;
        String string;
        fj fjVar = this.f92140c;
        if (fjVar != null && fjVar.o()) {
            i10 = 15;
            string = "networkLocation has been mocked!#1502";
        } else {
            if (!TextUtils.isEmpty(this.L)) {
                ey eyVarA = this.f92142e.a(this.f92138a, this.L, this.f92158u, true, z10);
                if (gd.a(eyVarA)) {
                    d(eyVarA);
                }
                return eyVarA;
            }
            i10 = this.f92161x;
            string = this.f92152o.toString();
        }
        return a(i10, string);
    }

    public final void d() {
        if (this.f92152o.length() > 0) {
            StringBuilder sb2 = this.f92152o;
            sb2.delete(0, sb2.length());
        }
    }

    @SuppressLint({"NewApi"})
    public final void e() {
        this.C = null;
        this.f92159v = false;
        this.f92160w = false;
        fl flVar = this.f92142e;
        if (flVar != null) {
            flVar.b(this.f92138a);
        }
        ex exVar = this.B;
        if (exVar != null) {
            exVar.a();
        }
        if (this.f92143f != null) {
            this.f92143f = null;
        }
        ff ffVar = this.O;
        if (ffVar != null) {
            ffVar.a(this.F);
        }
        l();
        ArrayList<ei> arrayList = this.f92144g;
        if (arrayList != null) {
            arrayList.clear();
        }
        fa faVar = this.f92162y;
        if (faVar != null) {
            faVar.f();
        }
        this.f92147j = null;
        this.f92138a = null;
        this.f92158u = null;
        this.H = null;
    }

    public final void f() {
        eu euVar = this.R;
        if (euVar != null) {
            euVar.d();
        }
    }

    public final void g() {
        fj fjVar;
        try {
            Context context = this.f92138a;
            if (context == null) {
                return;
            }
            if (this.R == null) {
                this.R = new eu(context);
            }
            fd fdVar = this.f92141d;
            if (fdVar == null || (fjVar = this.f92140c) == null) {
                return;
            }
            this.R.a(fdVar, fjVar, this.N);
        } catch (Throwable th) {
            aw.b(th, "as", "stc");
        }
    }

    public final void h() {
        eu euVar = this.R;
        if (euVar != null) {
            euVar.a();
        }
    }

    private static ey a(int i10, String str) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(i10);
        eyVar.setLocationDetail(str);
        if (i10 == 15) {
            gb.a((String) null, 2151);
        }
        return eyVar;
    }

    @SuppressLint({"NewApi"})
    private ey b(boolean z10, es esVar) {
        StringBuilder sb2;
        StringBuilder sb3;
        String str;
        String str2;
        try {
            if (TextUtils.isEmpty(this.P)) {
                this.P = y.b(p.a(this.f92138a) + "," + p.f(this.f92138a));
            }
            StringBuilder sb4 = this.f92152o;
            sb4.append("#id:");
            sb4.append(this.P);
        } catch (Throwable unused) {
        }
        ey eyVar = new ey("");
        try {
            byte[] bArrN = n();
            long jB = gd.b();
            this.f92148k = jB;
            esVar.a(jB);
            try {
                fv.c(this.f92138a);
                fr frVarA = this.f92151n.a(this.f92138a, bArrN, fv.a(), fv.b(), z10);
                frVarA.b();
                String strC = frVarA.c();
                n.a(this.f92138a);
                boolean z11 = !TextUtils.isEmpty(strC) && strC.contains("dualstack");
                int i10 = fo.f92369a;
                if (n.a() && n.c() && z11) {
                    i10 = fo.f92370b;
                }
                String strA = n.b() ? null : fo.a(this.f92138a).a(frVarA, i10);
                esVar.a(i10 == fo.f92370b ? "v6" : "v4");
                bv bvVarA = this.f92151n.a(frVarA);
                long jB2 = gd.b();
                if (!TextUtils.isEmpty(strA)) {
                    if (bvVarA.f91813f) {
                        fo.a(this.f92138a).a(false, i10);
                        fo.a(this.f92138a).a(i10);
                    } else {
                        fo.a(this.f92138a).a(true, i10);
                    }
                }
                if (bvVarA == null || TextUtils.isEmpty(strA)) {
                    esVar.d("SUCCESS");
                } else if (bvVarA.f91813f) {
                    esVar.b(strA);
                    esVar.c("FAIL");
                    esVar.d("SUCCESS");
                } else {
                    esVar.b(strA);
                    esVar.c("SUCCESS");
                }
                eu euVar = this.R;
                if (euVar != null) {
                    euVar.d();
                }
                esVar.b(jB2);
                if (bvVarA != null) {
                    if (!TextUtils.isEmpty(bvVarA.f91810c)) {
                        this.f92152o.append("#csid:" + bvVarA.f91810c);
                    }
                    str2 = bvVarA.f91811d;
                    eyVar.h(this.f92158u.toString());
                } else {
                    str2 = "";
                }
                ey eyVarA = a(eyVar, bvVarA, esVar);
                if (eyVarA != null) {
                    return eyVarA;
                }
                byte[] bArrB = fk.b(bvVarA.f91808a);
                if (bArrB == null) {
                    eyVar.setErrorCode(5);
                    esVar.f("#0503");
                    this.f92152o.append("解密数据失败#0503");
                    eyVar.setLocationDetail(this.f92152o.toString());
                    gb.a(str2, 2053);
                    return eyVar;
                }
                ey eyVarA2 = this.f92143f.a(eyVar, bArrB, esVar);
                if (gd.a(eyVarA2)) {
                    c(eyVarA2);
                    eyVarA2.setOffset(this.f92154q);
                    eyVarA2.a(this.f92153p);
                    eyVarA2.f(String.valueOf(this.f92155r));
                    eyVarA2.e("new");
                    eyVarA2.setLocationDetail(this.f92152o.toString());
                    this.C = eyVarA2.a();
                    return eyVarA2;
                }
                String strB = eyVarA2.b();
                this.J = strB;
                gb.a(str2, !TextUtils.isEmpty(strB) ? 2062 : 2061);
                eyVarA2.setErrorCode(6);
                esVar.f("#0601");
                StringBuilder sb5 = this.f92152o;
                StringBuilder sb6 = new StringBuilder("location faile retype:");
                sb6.append(eyVarA2.d());
                sb6.append(" rdesc:");
                sb6.append(TextUtils.isEmpty(this.J) ? "" : this.J);
                sb6.append("#0601");
                sb5.append(sb6.toString());
                eyVarA2.h(this.f92158u.toString());
                eyVarA2.setLocationDetail(this.f92152o.toString());
                return eyVarA2;
            } catch (Throwable th) {
                gd.b();
                esVar.d("FAIL");
                fo.a(this.f92138a).a(false, fo.f92369a);
                fv.a(th, "Aps", "getApsLoc req");
                gb.a("/mobile/binary", th);
                if (gd.d(this.f92138a)) {
                    if (th instanceof l) {
                        l lVar = th;
                        if (lVar.a().contains("网络异常状态码")) {
                            esVar.f("#0404");
                            StringBuilder sb7 = this.f92152o;
                            sb7.append("网络异常，状态码错误#0404");
                            sb7.append(lVar.f());
                            ey eyVarA3 = a(4, this.f92152o.toString());
                            eyVarA3.h(this.f92158u.toString());
                            return eyVarA3;
                        }
                        if (lVar.f() == 23 || Math.abs((gd.b() - this.f92148k) - this.f92146i.getHttpTimeOut()) < 500) {
                            esVar.f("#0402");
                            sb3 = this.f92152o;
                            str = "网络异常，连接超时#0402";
                        } else {
                            sb2 = new StringBuilder("#0403,");
                        }
                    } else {
                        sb2 = new StringBuilder("#0403,");
                    }
                    sb2.append(th.getMessage());
                    esVar.f(sb2.toString());
                    this.f92152o.append("网络异常,请求异常#0403");
                    ey eyVarA32 = a(4, this.f92152o.toString());
                    eyVarA32.h(this.f92158u.toString());
                    return eyVarA32;
                }
                esVar.f("#0401");
                sb3 = this.f92152o;
                str = "网络异常，未连接到网络，请连接网络#0401";
                sb3.append(str);
                ey eyVarA322 = a(4, this.f92152o.toString());
                eyVarA322.h(this.f92158u.toString());
                return eyVarA322;
            }
        } catch (Throwable th2) {
            esVar.f("#0301");
            this.f92152o.append("get parames error:" + th2.getMessage() + "#0301");
            gb.a((String) null, 2031);
            ey eyVarA4 = a(3, this.f92152o.toString());
            eyVarA4.h(this.f92158u.toString());
            return eyVarA4;
        }
    }

    private void d(ey eyVar) {
        if (eyVar != null) {
            this.f92147j = eyVar;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:57|(1:62)(1:61)|63|(1:65)(2:68|(2:70|(1:72))(11:73|(1:77)|78|(1:80)(1:67)|110|81|(2:84|(1:86)(2:87|(1:89)(2:90|(1:92)(1:93))))|94|(3:96|(1:102)(1:100)|101)|103|104))|66|67|110|81|(2:84|(0)(0))|94|(0)|103|104) */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179 A[Catch: all -> 0x0195, TryCatch #2 {all -> 0x0195, blocks: (B:81:0x0169, B:84:0x016f, B:86:0x0179, B:89:0x0183, B:92:0x018d, B:93:0x0192), top: B:110:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ey a(es esVar) throws Throwable {
        ey eyVar;
        fj fjVar;
        float fE;
        fa faVar;
        long jB;
        fj fjVar2;
        d();
        esVar.e("conitue");
        if (this.f92138a == null) {
            esVar.f("#0101");
            this.f92152o.append("context is null#0101");
            return a(1, this.f92152o.toString());
        }
        int i10 = this.I + 1;
        this.I = i10;
        if (i10 == 1) {
            p();
        }
        if (!a(this.f92148k) || !gd.a(this.f92147j)) {
            fa faVar2 = this.f92162y;
            if (faVar2 != null) {
                if (this.f92163z) {
                    faVar2.a();
                } else {
                    faVar2.b();
                }
            }
            try {
                boolean z10 = this.f92146i.isOnceLocationLatest() || !this.f92146i.isOnceLocation();
                fj fjVar3 = this.f92140c;
                if (fjVar3 != null) {
                    fjVar3.b(z10);
                    this.f92144g = this.f92140c.e();
                }
            } catch (Throwable th) {
                fv.a(th, "Aps", "getLocation getScanResultsParam");
            }
            try {
                fd fdVar = this.f92141d;
                if (fdVar != null) {
                    fdVar.a(false, q());
                }
            } catch (Throwable th2) {
                fv.a(th2, "Aps", "getLocation getCgiListParam");
            }
            String strC = c(esVar);
            this.L = strC;
            if (TextUtils.isEmpty(strC)) {
                return a(this.f92161x, this.f92152o.toString());
            }
            this.f92158u = a(this.f92158u);
            fj fjVar4 = this.f92140c;
            if (fjVar4 != null && fjVar4.o()) {
                ey eyVarA = a(15, "networkLocation has been mocked!#1502");
                esVar.f("#1502");
                eyVarA.setMock(true);
                eyVarA.setTrustedLevel(4);
                return eyVarA;
            }
            boolean zO = o();
            fd fdVar2 = this.f92141d;
            ey eyVarA2 = null;
            ey eyVarA3 = (fdVar2 == null || (fjVar2 = this.f92140c) == null) ? null : this.f92142e.a(fdVar2, zO, this.f92147j, fjVar2, this.f92158u, this.L, this.f92138a, false);
            if (gd.a(eyVarA3)) {
                eyVarA3.setTrustedLevel(2);
            } else {
                eyVarA3 = b(true, esVar);
                if (gd.a(eyVarA3)) {
                    eyVarA3.e("new");
                    this.f92142e.a(this.f92158u.toString());
                    fd fdVar3 = this.f92141d;
                    if (fdVar3 != null) {
                        this.f92142e.a(fdVar3.e());
                    }
                } else {
                    fd fdVar4 = this.f92141d;
                    if (fdVar4 != null && (fjVar = this.f92140c) != null) {
                        eyVarA2 = this.f92142e.a(fdVar4, false, this.f92147j, fjVar, this.f92158u, this.L, this.f92138a, true);
                    }
                    if (gd.a(eyVarA2)) {
                        esVar.f("#0001");
                        eyVarA2.setTrustedLevel(2);
                        d(eyVarA2);
                        eyVar = eyVarA2;
                    } else {
                        eyVar = eyVarA3;
                    }
                    if (this.f92140c != null && eyVar != null) {
                        jB = fj.b();
                        if (jB > 15) {
                            eyVar.setTrustedLevel(1);
                        } else if (jB <= 120) {
                            eyVar.setTrustedLevel(2);
                        } else if (jB <= 600) {
                            eyVar.setTrustedLevel(3);
                        } else {
                            eyVar.setTrustedLevel(4);
                        }
                    }
                    this.f92142e.a(this.L, this.f92158u, eyVar, this.f92138a, true);
                    gd.a(eyVar);
                    StringBuilder sb2 = this.f92158u;
                    sb2.delete(0, sb2.length());
                    if (eyVar != null) {
                        if (!this.f92163z || (faVar = this.f92162y) == null) {
                            eyVar.setAltitude(0.0d);
                            fE = 0.0f;
                            eyVar.setBearing(0.0f);
                        } else {
                            eyVar.setAltitude(faVar.c());
                            eyVar.setBearing(this.f92162y.d());
                            fE = (float) this.f92162y.e();
                        }
                        eyVar.setSpeed(fE);
                    }
                    d(eyVar);
                    return this.f92147j;
                }
            }
            d(eyVarA3);
            eyVar = eyVarA3;
            if (this.f92140c != null) {
                jB = fj.b();
                if (jB > 15) {
                }
            }
            this.f92142e.a(this.L, this.f92158u, eyVar, this.f92138a, true);
            gd.a(eyVar);
            StringBuilder sb22 = this.f92158u;
            sb22.delete(0, sb22.length());
            if (eyVar != null) {
            }
            d(eyVar);
            return this.f92147j;
        }
        if (this.f92156s && fu.a(this.f92147j.getTime())) {
            this.f92147j.setLocationType(2);
        }
        return this.f92147j;
    }

    public final void b() {
        this.f92151n = fq.a(this.f92138a);
        i();
        if (this.f92139b == null) {
            this.f92139b = (ConnectivityManager) gd.a(this.f92138a, "connectivity");
        }
        if (this.f92149l == null) {
            this.f92149l = new ft();
        }
    }

    private void b(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(y.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.f92150m = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final ey a(ey eyVar) {
        this.B.a(this.f92156s);
        return this.B.a(eyVar);
    }

    private ey a(ey eyVar, bv bvVar, es esVar) {
        if (bvVar != null) {
            try {
                byte[] bArr = bvVar.f91808a;
                if (bArr != null && bArr.length != 0) {
                    fs fsVar = new fs();
                    String str = new String(bvVar.f91808a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        ey eyVarA = fsVar.a(str, this.f92138a, bvVar, esVar);
                        eyVarA.h(this.f92158u.toString());
                        return eyVarA;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    eyVar.setErrorCode(5);
                    fj fjVar = this.f92140c;
                    if (fjVar == null || !fjVar.a(this.f92139b)) {
                        esVar.f("#0502");
                        this.f92152o.append("请求可能被劫持了#0502");
                        gb.a((String) null, 2052);
                    } else {
                        esVar.f("#0501");
                        this.f92152o.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        gb.a((String) null, 2051);
                    }
                    eyVar.setLocationDetail(this.f92152o.toString());
                    return eyVar;
                }
            } catch (Throwable th) {
                eyVar.setErrorCode(4);
                fv.a(th, "Aps", "checkResponseEntity");
                esVar.f("#0403");
                this.f92152o.append("check response exception ex is" + th.getMessage() + "#0403");
                eyVar.setLocationDetail(this.f92152o.toString());
                return eyVar;
            }
        }
        eyVar.setErrorCode(4);
        this.f92152o.append("网络异常,请求异常#0403");
        esVar.f("#0403");
        eyVar.h(this.f92158u.toString());
        eyVar.setLocationDetail(this.f92152o.toString());
        if (bvVar != null) {
            gb.a(bvVar.f91811d, 2041);
        }
        return eyVar;
    }

    public final void b(es esVar) {
        try {
            if (this.f92159v) {
                return;
            }
            r();
            if (this.f92157t) {
                m();
            }
            fj fjVar = this.f92140c;
            if (fjVar != null) {
                fjVar.b(this.f92157t);
                this.f92144g = this.f92140c.e();
            }
            fd fdVar = this.f92141d;
            if (fdVar != null) {
                fdVar.a(true, q());
            }
            String strC = c(esVar);
            this.L = strC;
            if (!TextUtils.isEmpty(strC)) {
                this.f92158u = a(this.f92158u);
            }
        } catch (Throwable th) {
            fv.a(th, "Aps", "initFirstLocateParam");
        }
        this.f92159v = true;
    }

    public final ey a(boolean z10, es esVar) {
        esVar.e(z10 ? "statics" : "first");
        if (this.f92138a == null) {
            esVar.f("#0101");
            this.f92152o.append("context is null#0101");
            gb.a((String) null, 2011);
            return a(1, this.f92152o.toString());
        }
        fj fjVar = this.f92140c;
        if (fjVar != null && fjVar.o()) {
            esVar.f("#1502");
            return a(15, "networkLocation has been mocked!#1502");
        }
        b();
        if (TextUtils.isEmpty(this.L)) {
            return a(this.f92161x, this.f92152o.toString());
        }
        ey eyVarB = b(z10, esVar);
        if (gd.a(eyVarB) && !Q) {
            this.f92142e.a(this.f92158u.toString());
            fd fdVar = this.f92141d;
            if (fdVar != null) {
                this.f92142e.a(fdVar.e());
            }
            d(eyVarB);
        }
        Q = true;
        return eyVarB;
    }

    public final void b(ey eyVar) {
        if (gd.a(eyVar)) {
            this.f92142e.a(this.L, this.f92158u, eyVar, this.f92138a, true);
        }
    }

    public final void c() {
        if (this.f92162y == null) {
            this.f92162y = new fa(this.f92138a);
        }
        m();
        fj fjVar = this.f92140c;
        if (fjVar != null) {
            fjVar.b(false);
            this.f92144g = this.f92140c.e();
        }
        fd fdVar = this.f92141d;
        if (fdVar != null) {
            fdVar.a(false, q());
        }
        this.f92142e.a(this.f92138a);
        b(this.f92138a);
        this.f92160w = true;
    }

    private StringBuilder a(StringBuilder sb2) {
        if (sb2 == null) {
            sb2 = new StringBuilder(700);
        } else {
            sb2.delete(0, sb2.length());
        }
        fd fdVar = this.f92141d;
        if (fdVar != null && this.f92140c != null) {
            sb2.append(fdVar.m());
            sb2.append(this.f92140c.p());
        }
        return sb2;
    }

    private static void c(ey eyVar) {
        if (eyVar.getErrorCode() == 0 && eyVar.getLocationType() == 0) {
            eyVar.setLocationType(("-5".equals(eyVar.d()) || "1".equals(eyVar.d()) || "2".equals(eyVar.d()) || "14".equals(eyVar.d()) || "24".equals(eyVar.d()) || "-1".equals(eyVar.d())) ? 5 : 6);
        }
    }

    public final void a() {
        fd fdVar = this.f92141d;
        if (fdVar != null) {
            fdVar.b();
        }
    }

    public final void a(Context context) {
        try {
            if (this.f92138a != null) {
                return;
            }
            this.B = new ex();
            Context applicationContext = context.getApplicationContext();
            this.f92138a = applicationContext;
            gd.b(applicationContext);
            if (this.f92140c == null) {
                this.f92140c = new fj(this.f92138a, (WifiManager) gd.a(this.f92138a, "wifi"), this.N);
            }
            if (this.f92141d == null) {
                this.f92141d = new fd(this.f92138a, this.N);
            }
            this.O = new ff(context, this.N);
            if (this.f92142e == null) {
                this.f92142e = new fl();
            }
            if (this.f92143f == null) {
                this.f92143f = new fs();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            fv.a(th, "Aps", "initBase");
        }
    }

    public final void a(Handler handler) {
        this.N = handler;
    }

    public final void a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            fe feVar = new fe();
            feVar.f92299a = aMapLocation.getLocationType();
            feVar.f92302d = aMapLocation.getTime();
            feVar.f92303e = (int) aMapLocation.getAccuracy();
            feVar.f92300b = aMapLocation.getLatitude();
            feVar.f92301c = aMapLocation.getLongitude();
            if (aMapLocation.getLocationType() == 1) {
                this.O.a(feVar);
            }
            if (aMapLocation.getLocationType() == 12) {
                this.O.b(feVar);
            }
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.f92146i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f92146i = new AMapLocationClientOption();
        }
        fj fjVar = this.f92140c;
        if (fjVar != null) {
            this.f92146i.isWifiActiveScan();
            fjVar.a(this.f92146i.isWifiScan(), this.f92146i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        i();
        fl flVar = this.f92142e;
        if (flVar != null) {
            flVar.a(this.f92146i);
        }
        fs fsVar = this.f92143f;
        if (fsVar != null) {
            fsVar.a(this.f92146i);
        }
        fd fdVar = this.f92141d;
        if (fdVar != null) {
            fdVar.c(this.f92146i.isNoLocReqCgiEnable());
        }
        k();
    }

    public final void a(ey eyVar, int i10) {
        if (eyVar != null && eyVar.getErrorCode() == 0) {
            fe feVar = new fe();
            feVar.f92302d = eyVar.getTime();
            feVar.f92303e = (int) eyVar.getAccuracy();
            feVar.f92300b = eyVar.getLatitude();
            feVar.f92301c = eyVar.getLongitude();
            feVar.f92299a = i10;
            feVar.f92305g = Integer.parseInt(eyVar.d());
            feVar.f92306h = eyVar.l();
            this.O.c(feVar);
        }
    }

    public final void a(boolean z10) {
        fd fdVar = this.f92141d;
        if (fdVar != null) {
            fdVar.b(z10);
        }
    }

    private boolean a(long j10) {
        if (!this.M) {
            this.M = true;
            return false;
        }
        if (gd.b() - j10 < 800) {
            if ((gd.a(this.f92147j) ? gd.a() - this.f92147j.getTime() : 0L) <= 10000) {
                return true;
            }
        }
        return false;
    }
}