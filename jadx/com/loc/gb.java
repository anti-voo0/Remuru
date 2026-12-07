package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class gb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<Long> f92519a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f92520b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f92521c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String[] f92522d = {"ol", "cl", "gl", "ha", "bs", "ds"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f92523e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f92524f = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List<cb> f92517i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static JSONArray f92518j = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static AMapLocation f92515g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static boolean f92516h = false;

    /* JADX INFO: renamed from: com.loc.gb$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReportUtil.java */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92525a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            f92525a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92525a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92525a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String a(int i10) {
        if (i10 == 2011) {
            return "ContextIsNull";
        }
        if (i10 == 2031) {
            return "CreateApsReqException";
        }
        if (i10 == 2041) {
            return "ResponseResultIsNull";
        }
        if (i10 == 2081) {
            return "LocalLocException";
        }
        if (i10 == 2091) {
            return "InitException";
        }
        if (i10 == 2111) {
            return "ErrorCgiInfo";
        }
        if (i10 == 2121) {
            return "NotLocPermission";
        }
        if (i10 == 2141) {
            return "NoEnoughStatellites";
        }
        if (i10 == 2021) {
            return "OnlyMainWifi";
        }
        if (i10 == 2022) {
            return "OnlyOneWifiButNotMain";
        }
        if (i10 == 2061) {
            return "ServerRetypeError";
        }
        if (i10 == 2062) {
            return "ServerLocFail";
        }
        switch (i10) {
            case 2051:
                return "NeedLoginNetWork\t";
            case 2052:
                return "MaybeIntercepted";
            case 2053:
                return "DecryptResponseException";
            case 2054:
                return "ParserDataException";
            default:
                switch (i10) {
                    case AMapException.B3 /* 2101 */:
                        return "BindAPSServiceException";
                    case 2102:
                        return "AuthClientScodeFail";
                    case 2103:
                        return "NotConfigAPSService";
                    default:
                        switch (i10) {
                            case 2131:
                                return "NoCgiOAndWifiInfo";
                            case 2132:
                                return "AirPlaneModeAndWifiOff";
                            case 2133:
                                return "NoCgiAndWifiOff";
                            default:
                                switch (i10) {
                                    case 2151:
                                        return "MaybeMockNetLoc";
                                    case 2152:
                                        return "MaybeMockGPSLoc";
                                    case 2153:
                                        return "UNSUPPORT_COARSE_LBSLOC";
                                    case 2154:
                                        return "UNSUPPORT_CONTINUE_LOC";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    private static void f(Context context) {
        try {
            JSONArray jSONArray = f92518j;
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            ca.a(new bz(context, fv.c(), f92518j.toString()), context);
            f92518j = null;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    public final void b(Context context) {
        try {
            long jB = gd.b() - this.f92521c;
            int i10 = this.f92520b;
            if (i10 != -1) {
                this.f92519a.append(this.f92520b, Long.valueOf(jB + this.f92519a.get(i10, 0L).longValue()));
            }
            long jB2 = gd.b() - this.f92524f;
            int i11 = this.f92523e;
            if (i11 != -1) {
                this.f92519a.append(this.f92523e, Long.valueOf(jB2 + this.f92519a.get(i11, 0L).longValue()));
            }
            SharedPreferences.Editor editorA = gc.a(context, "pref1");
            for (int i12 = 0; i12 < this.f92522d.length; i12++) {
                long jLongValue = this.f92519a.get(i12, 0L).longValue();
                if (jLongValue > 0 && jLongValue > gc.a(context, "pref1", this.f92522d[i12], 0L)) {
                    gc.a(editorA, this.f92522d[i12], jLongValue);
                }
            }
            gc.a(editorA);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    public final int c(Context context) {
        try {
            long jA = gc.a(context, "pref1", this.f92522d[2], 0L);
            long jA2 = gc.a(context, "pref1", this.f92522d[0], 0L);
            long jA3 = gc.a(context, "pref1", this.f92522d[1], 0L);
            if (jA == 0 && jA2 == 0 && jA3 == 0) {
                return -1;
            }
            long j10 = jA2 - jA;
            long j11 = jA3 - jA;
            return jA > j10 ? jA > j11 ? 2 : 1 : j10 > j11 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final int d(Context context) {
        try {
            long jA = gc.a(context, "pref1", this.f92522d[3], 0L);
            long jA2 = gc.a(context, "pref1", this.f92522d[4], 0L);
            long jA3 = gc.a(context, "pref1", this.f92522d[5], 0L);
            if (jA == 0 && jA2 == 0 && jA3 == 0) {
                return -1;
            }
            return jA > jA2 ? jA > jA3 ? 3 : 5 : jA2 > jA3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void e(Context context) {
        try {
            SharedPreferences.Editor editorA = gc.a(context, "pref1");
            int i10 = 0;
            while (true) {
                String[] strArr = this.f92522d;
                if (i10 >= strArr.length) {
                    gc.a(editorA);
                    return;
                } else {
                    gc.a(editorA, strArr[i10], 0L);
                    i10++;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(long j10, long j11) {
        try {
            if (f92516h) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gpsTime:");
            stringBuffer.append(gd.a(j10, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",sysTime:");
            stringBuffer.append(gd.a(j11, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",serverTime:");
            long jU = fu.u();
            stringBuffer.append(0 != jU ? gd.a(jU, "yyyy-MM-dd HH:mm:ss.SSS") : "0");
            a("checkgpstime", stringBuffer.toString());
            if (0 != jU && Math.abs(j10 - jU) < 31536000000L) {
                stringBuffer.append(", correctError");
                a("checkgpstimeerror", stringBuffer.toString());
            }
            stringBuffer.delete(0, stringBuffer.length());
            f92516h = true;
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context, long j10, boolean z10) {
        if (context != null) {
            try {
                if (fu.a()) {
                    a(context, j10, z10, "O024");
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "reportCoarseLocUseTime");
            }
        }
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            try {
                if (fu.a()) {
                    List<cb> list = f92517i;
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f92517i);
                        cc.b(arrayList, context);
                        f92517i.clear();
                    }
                    f(context);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "destroy");
            }
        }
    }

    public final void a(Context context, int i10) {
        try {
            int i11 = this.f92520b;
            if (i11 == i10) {
                return;
            }
            if (i11 != -1 && i11 != i10) {
                this.f92519a.append(this.f92520b, Long.valueOf((gd.b() - this.f92521c) + this.f92519a.get(this.f92520b, 0L).longValue()));
            }
            this.f92521c = gd.b() - gc.a(context, "pref1", this.f92522d[i10], 0L);
            this.f92520b = i10;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "setLocationType");
        }
    }

    public static void a(Context context, int i10, int i11, long j10, long j11) {
        if (i10 == -1 || i11 == -1) {
            return;
        }
        try {
            a(context, "O012", i10, i11, j10, j11);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportServiceAliveTime");
        }
    }

    public static void a(Context context, long j10, boolean z10) {
        if (context != null) {
            try {
                if (fu.a()) {
                    a(context, j10, z10, "O015");
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    private static void a(Context context, long j10, boolean z10, String str) {
        a(context, str, !z10 ? "abroad" : "domestic", Long.valueOf(j10).intValue());
    }

    public static synchronized void a(Context context, AMapLocation aMapLocation) {
        int i10;
        try {
            if (gd.a(aMapLocation)) {
                int locationType = aMapLocation.getLocationType();
                int i11 = 0;
                if (locationType == 1) {
                    i10 = i11;
                    i11 = 1;
                } else if (locationType == 2 || locationType == 4) {
                    i10 = 1;
                    i11 = 1;
                } else {
                    if (locationType == 11) {
                        i10 = 4;
                    } else if (locationType == 8) {
                        i11 = 3;
                        i10 = i11;
                    } else if (locationType != 9) {
                        i10 = 0;
                    } else {
                        i10 = 2;
                    }
                    i11 = 1;
                }
                if (i11 != 0) {
                    int iC = fu.c();
                    if (iC != 0) {
                        if (i10 == 0 || i10 == 4) {
                            if (iC == 2) {
                                return;
                            }
                        } else if (iC == 1) {
                            return;
                        }
                    }
                    if (f92518j == null) {
                        f92518j = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lon", gd.b(aMapLocation.getLongitude()));
                    jSONObject.put("lat", gd.b(aMapLocation.getLatitude()));
                    jSONObject.put("type", i10);
                    jSONObject.put("timestamp", gd.a());
                    if (aMapLocation.getCoordType().equalsIgnoreCase("WGS84")) {
                        jSONObject.put("coordType", 1);
                    } else {
                        jSONObject.put("coordType", 2);
                    }
                    if (i10 == 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("accuracy", gd.c(aMapLocation.getAccuracy()));
                        jSONObject2.put("altitude", gd.c(aMapLocation.getAltitude()));
                        jSONObject2.put("bearing", gd.c(aMapLocation.getBearing()));
                        jSONObject2.put("speed", gd.c(aMapLocation.getSpeed()));
                        jSONObject.put("extension", jSONObject2);
                    }
                    JSONArray jSONArrayPut = f92518j.put(jSONObject);
                    f92518j = jSONArrayPut;
                    if (jSONArrayPut.length() >= fu.b()) {
                        f(context);
                    }
                }
            }
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "recordOfflineLocLog");
        }
    }

    public static void a(Context context, AMapLocation aMapLocation, es esVar) {
        int i10;
        if (aMapLocation == null) {
            return;
        }
        try {
            if (!"gps".equalsIgnoreCase(aMapLocation.getProvider()) && aMapLocation.getLocationType() != 1) {
                String str = a(aMapLocation) ? "abroad" : "domestic";
                String str2 = "net";
                if (aMapLocation.getErrorCode() != 0) {
                    int errorCode = aMapLocation.getErrorCode();
                    if (errorCode != 4 && errorCode != 5 && errorCode != 6 && errorCode != 11) {
                        str2 = "cache";
                    }
                    i10 = 0;
                } else {
                    int locationType = aMapLocation.getLocationType();
                    if (locationType != 5 && locationType != 6) {
                        str2 = "cache";
                    }
                    i10 = 1;
                }
                a(context, "O016", str2, str, i10, aMapLocation.getErrorCode(), esVar);
            }
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportBatting");
        }
    }

    public final void a(Context context, AMapLocationClientOption aMapLocationClientOption) {
        int i10;
        try {
            int i11 = AnonymousClass1.f92525a[aMapLocationClientOption.getLocationMode().ordinal()];
            if (i11 == 1) {
                i10 = 4;
            } else if (i11 != 2) {
                i10 = 3;
                if (i11 != 3) {
                    i10 = -1;
                }
            } else {
                i10 = 5;
            }
            int i12 = this.f92523e;
            if (i12 == i10) {
                return;
            }
            if (i12 != -1 && i12 != i10) {
                this.f92519a.append(this.f92523e, Long.valueOf((gd.b() - this.f92524f) + this.f92519a.get(this.f92523e, 0L).longValue()));
            }
            this.f92524f = gd.b() - gc.a(context, "pref1", this.f92522d[i10], 0L);
            this.f92523e = i10;
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "setLocationMode");
        }
    }

    private static void a(Context context, String str, int i10, int i11, long j10, long j11) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i10);
                    jSONObject.put("param_int_second", i11);
                    jSONObject.put("param_long_first", j10);
                    jSONObject.put("param_long_second", j11);
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    private static void a(Context context, String str, String str2, int i10) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("param_string_second", (Object) null);
                    }
                    if (i10 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i10);
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    private static void a(Context context, String str, String str2, String str3, int i10, int i11, es esVar) {
        if (context != null) {
            try {
                if (fu.a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i10 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i10);
                    }
                    if (i11 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i11);
                    }
                    if (esVar != null) {
                        if (!TextUtils.isEmpty(esVar.d())) {
                            jSONObject.put("dns", esVar.d());
                        }
                        if (!TextUtils.isEmpty(esVar.e())) {
                            jSONObject.put("domain", esVar.e());
                        }
                        if (!TextUtils.isEmpty(esVar.f())) {
                            jSONObject.put("type", esVar.f());
                        }
                        if (!TextUtils.isEmpty(esVar.g())) {
                            jSONObject.put("reason", esVar.g());
                        }
                        if (!TextUtils.isEmpty(esVar.c())) {
                            jSONObject.put("ip", esVar.c());
                        }
                        if (!TextUtils.isEmpty(esVar.b())) {
                            jSONObject.put("stack", esVar.b());
                        }
                        if (esVar.h() > 0) {
                            jSONObject.put("ctime", String.valueOf(esVar.h()));
                        }
                        if (esVar.a() > 0) {
                            jSONObject.put("ntime", String.valueOf(esVar.a()));
                        }
                    }
                    a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static synchronized void a(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (fu.a()) {
                    cb cbVar = new cb(context, "loc", "6.4.5", str);
                    if (jSONObject != null) {
                        cbVar.a(jSONObject.toString());
                    }
                    f92517i.add(cbVar);
                    if (f92517i.size() >= 30) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f92517i);
                        cc.b(arrayList, context);
                        f92517i.clear();
                    }
                }
            } catch (Throwable th) {
                fv.a(th, "ReportUtil", "applyStatistics");
            }
        }
    }

    public static void a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            if (f92515g != null) {
                if (gd.a(f92515g) || !gd.a(aMapLocation2)) {
                    return;
                }
                aMapLocation2 = aMapLocation2.m1clone();
                if (f92515g.getLocationType() != 1 && f92515g.getLocationType() != 9 && !"gps".equalsIgnoreCase(f92515g.getProvider()) && f92515g.getLocationType() != 7 && aMapLocation2.getLocationType() != 1 && aMapLocation2.getLocationType() != 9 && !"gps".equalsIgnoreCase(aMapLocation2.getProvider()) && aMapLocation2.getLocationType() != 7) {
                    long jAbs = Math.abs(aMapLocation2.getTime() - f92515g.getTime()) / 1000;
                    if (jAbs <= 0) {
                        jAbs = 1;
                    }
                    if (jAbs <= 1800) {
                        float fA = gd.a(f92515g, aMapLocation2);
                        float f10 = fA / jAbs;
                        if (fA > 30000.0f && f10 > 1000.0f) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f92515g.getLatitude());
                            sb2.append(",");
                            sb2.append(f92515g.getLongitude());
                            sb2.append(",");
                            sb2.append(f92515g.getAccuracy());
                            sb2.append(",");
                            sb2.append(f92515g.getLocationType());
                            sb2.append(",");
                            if (aMapLocation.getTime() != 0) {
                                sb2.append(gd.a(f92515g.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb2.append(f92515g.getTime());
                            }
                            sb2.append("#");
                            sb2.append(aMapLocation2.getLatitude());
                            sb2.append(",");
                            sb2.append(aMapLocation2.getLongitude());
                            sb2.append(",");
                            sb2.append(aMapLocation2.getAccuracy());
                            sb2.append(",");
                            sb2.append(aMapLocation2.getLocationType());
                            sb2.append(",");
                            if (aMapLocation2.getTime() != 0) {
                                sb2.append(gd.a(aMapLocation2.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb2.append(aMapLocation2.getTime());
                            }
                            a("bigshiftstatistics", sb2.toString());
                            sb2.delete(0, sb2.length());
                        }
                    }
                }
            } else if (gd.a(aMapLocation)) {
                f92515g = aMapLocation.m1clone();
                if (gd.a(f92515g)) {
                    return;
                } else {
                    return;
                }
            }
            f92515g = aMapLocation2;
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, int i10) {
        a(str, String.valueOf(i10), a(i10));
    }

    public static void a(String str, String str2) {
        try {
            aw.b(fv.c(), str2, str);
        } catch (Throwable th) {
            fv.a(th, "ReportUtil", "reportLog");
        }
    }

    public static void a(String str, String str2, String str3) {
        try {
            aw.a(fv.c(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, Throwable th) {
        try {
            if (th instanceof l) {
                aw.a(fv.c(), str, (l) th);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a(AMapLocation aMapLocation) {
        return gd.a(aMapLocation) ? !fv.a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) : "http://abroad.apilocate.amap.com/mobile/binary".equals(fv.f92461c);
    }
}