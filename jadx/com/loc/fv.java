package com.loc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.animation.core.o2;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.loc.x;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.apache.log4j.Priority;
import org.json.JSONObject;

/* JADX INFO: compiled from: CoreUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fv {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f92470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static HashMap<String, String> f92471m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f92459a = "5.3";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f92460b = {"5.1"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f92461c = "http://apilocate.amap.com/mobile/binary";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f92462d = "http://dualstack-a.apilocate.amap.com/mobile/binary";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f92463e = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f92474p = {"com.amap.api.location", "com.loc", "com.amap.api.fence"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f92464f = "11G;11K;13J;13S;15O;15U;17J;17Y;197;1A6";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f92465g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f92466h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f92467i = Priority.WARN_INT;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f92468j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f92469k = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static x f92475q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f92476r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f92477s = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static boolean f92472n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static boolean f92473o = false;

    public static Bundle a(AMapLocationClientOption aMapLocationClientOption) {
        Bundle bundle = new Bundle();
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        try {
            bundle.putParcelable("opt", aMapLocationClientOption);
            return bundle;
        } catch (Throwable th) {
            a(th, "CoreUtil", "getOptionBundle");
            return bundle;
        }
    }

    private static double b(double d10, double d11, double d12, double d13, double d14, double d15) {
        return ((d15 - d11) * (d12 - d10)) - ((d13 - d11) * (d14 - d10));
    }

    public static x c() {
        try {
            if (f92475q == null) {
                f92475q = new x.a("loc", "6.4.5", "AMAP_Location_SDK_Android 6.4.5").a(e()).a("6.4.5").a();
            }
        } catch (Throwable th) {
            a(th, "CoreUtil", "getSDKInfo");
        }
        return f92475q;
    }

    public static String d() {
        return f92464f;
    }

    private static String[] e() {
        return (String[]) f92474p.clone();
    }

    private static void f() {
        try {
            if (f92471m == null) {
                f92471m = new HashMap<>(16);
            }
            f92471m.clear();
            f92471m.put("fe643c382e5c3b3962141f1a2e815a78", "FB923EE67A8B4032DAA517DD8CD7A26FF7C25B0C3663F92A0B61251C4FFFA858DF169D61321C3E7919CB67DF8EFEC827");
            f92471m.put("9a571aa113ad987d626c0457828962e6", "D2FF99A88BEB04683D89470D4FA72B1749DA456AB0D0F1A476477CE5A6874F53A9106423D905F9D808C0FCE8E7F1E04AC642F01FE41D0C7D933971F45CBA72B7");
            f92471m.put("668319f11506def6208d6afe320dfd52", "53E53D46011A6BBAEA4FAE5442E659E0577CDD336F930C28635C322FB3F51C3C63F7FBAC9EAE448DFA2E5E5D716C4807");
        } catch (Throwable th) {
            a(th, "CoreUtil", "initUrlHash");
        }
    }

    public static AMapLocation a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 != null) {
            try {
                aMapLocation.setCountry(aMapLocation2.getCountry());
                aMapLocation.setRoad(aMapLocation2.getRoad());
                aMapLocation.setPoiName(aMapLocation2.getPoiName());
                aMapLocation.setStreet(aMapLocation2.getStreet());
                aMapLocation.setNumber(aMapLocation2.getStreetNum());
                String cityCode = aMapLocation2.getCityCode();
                String adCode = aMapLocation2.getAdCode();
                aMapLocation.setCityCode(cityCode);
                aMapLocation.setAdCode(adCode);
                aMapLocation.setCity(aMapLocation2.getCity());
                aMapLocation.setDistrict(aMapLocation2.getDistrict());
                aMapLocation.setProvince(aMapLocation2.getProvince());
                aMapLocation.setAoiName(aMapLocation2.getAoiName());
                aMapLocation.setAddress(aMapLocation2.getAddress());
                aMapLocation.setDescription(aMapLocation2.getDescription());
                if (aMapLocation.getExtras() != null) {
                    aMapLocation.getExtras().putString("citycode", aMapLocation2.getCityCode());
                    aMapLocation.getExtras().putString("desc", aMapLocation2.getExtras().getString("desc"));
                    aMapLocation.getExtras().putString("adcode", aMapLocation2.getAdCode());
                    return aMapLocation;
                }
                Bundle bundle = new Bundle();
                bundle.putString("citycode", aMapLocation2.getCityCode());
                bundle.putString("desc", aMapLocation2.getExtras().getString("desc"));
                bundle.putString("adcode", aMapLocation2.getAdCode());
                aMapLocation.setExtras(bundle);
            } catch (Throwable unused) {
            }
        }
        return aMapLocation;
    }

    public static String b() {
        return f92462d;
    }

    public static void c(Context context) {
        try {
            if (y.b(context)) {
                f92461c = "http://abroad.apilocate.amap.com/mobile/binary";
                f92462d = "http://abroad.apilocate.amap.com/mobile/binary";
            } else {
                f92461c = "http://apilocate.amap.com/mobile/binary";
                f92462d = "http://dualstack-a.apilocate.amap.com/mobile/binary";
            }
        } catch (Throwable th) {
            a(th, "CoreUtil", "changeUrl");
        }
    }

    public static AMapLocationClientOption a(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocationClientOption.class.getClassLoader());
                return (AMapLocationClientOption) bundle.getParcelable("opt");
            } catch (Throwable th) {
                a(th, "CoreUtil", "getOptionFromBundle");
            }
        }
        return aMapLocationClientOption;
    }

    public static String b(Context context) {
        return t.a(m.e(context));
    }

    public static String a() {
        return f92461c;
    }

    private static byte[] b(String str) {
        if (str == null || str.length() < 2) {
            return new byte[0];
        }
        String lowerCase = str.toLowerCase(Locale.US);
        int length = lowerCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (gd.f(lowerCase.substring(i11, i11 + 2)) & 255);
        }
        return bArr;
    }

    public static void a(Context context) {
        try {
            if (y.b(context)) {
                f92461c = "http://abroad.apilocate.amap.com/mobile/binary";
                return;
            }
            f();
            String strA = fk.a(m.f(context));
            f92470l = strA;
            a(strA);
        } catch (Throwable th) {
            a(th, "CoreUtil", "checkUrl");
        }
    }

    public static void a(AMapLocation aMapLocation, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            try {
                double dOptDouble = jSONObject.optDouble("lat", aMapLocation.getLatitude());
                double dOptDouble2 = jSONObject.optDouble("lon", aMapLocation.getLongitude());
                aMapLocation.setProvider(jSONObject.optString("provider", aMapLocation.getProvider()));
                aMapLocation.setLatitude(dOptDouble);
                aMapLocation.setLongitude(dOptDouble2);
                aMapLocation.setAltitude(jSONObject.optDouble("altitude", aMapLocation.getAltitude()));
                try {
                    String strOptString2 = jSONObject.optString("accuracy");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        aMapLocation.setAccuracy(Float.parseFloat(strOptString2));
                    }
                } catch (Throwable unused) {
                }
                try {
                    String strOptString3 = jSONObject.optString("speed");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        aMapLocation.setSpeed(Float.parseFloat(strOptString3));
                    }
                } catch (Throwable unused2) {
                }
                try {
                    String strOptString4 = jSONObject.optString("bearing");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        aMapLocation.setBearing(Float.parseFloat(strOptString4));
                    }
                } catch (Throwable unused3) {
                }
                aMapLocation.setAdCode(jSONObject.optString("adcode", aMapLocation.getAdCode()));
                aMapLocation.setCityCode(jSONObject.optString("citycode", aMapLocation.getCityCode()));
                aMapLocation.setAddress(jSONObject.optString("address", aMapLocation.getAddress()));
                String strOptString5 = jSONObject.optString("desc", "");
                aMapLocation.setCountry(jSONObject.optString("country", aMapLocation.getCountry()));
                aMapLocation.setProvince(jSONObject.optString("province", aMapLocation.getProvince()));
                aMapLocation.setCity(jSONObject.optString("city", aMapLocation.getCity()));
                aMapLocation.setDistrict(jSONObject.optString("district", aMapLocation.getDistrict()));
                aMapLocation.setRoad(jSONObject.optString("road", aMapLocation.getRoad()));
                aMapLocation.setStreet(jSONObject.optString("street", aMapLocation.getStreet()));
                aMapLocation.setNumber(jSONObject.optString("number", aMapLocation.getStreetNum()));
                aMapLocation.setPoiName(jSONObject.optString("poiname", aMapLocation.getPoiName()));
                aMapLocation.setAoiName(jSONObject.optString("aoiname", aMapLocation.getAoiName()));
                aMapLocation.setErrorCode(jSONObject.optInt("errorCode", aMapLocation.getErrorCode()));
                aMapLocation.setErrorInfo(jSONObject.optString("errorInfo", aMapLocation.getErrorInfo()));
                aMapLocation.setLocationType(jSONObject.optInt("locationType", aMapLocation.getLocationType()));
                aMapLocation.setLocationDetail(jSONObject.optString("locationDetail", aMapLocation.getLocationDetail()));
                aMapLocation.setTime(jSONObject.optLong("time", aMapLocation.getTime()));
                boolean zOptBoolean = jSONObject.optBoolean("isOffset", aMapLocation.isOffset());
                aMapLocation.setOffset(zOptBoolean);
                aMapLocation.setBuildingId(jSONObject.optString("poiid", aMapLocation.getBuildingId()));
                aMapLocation.setFloor(jSONObject.optString("floor", aMapLocation.getFloor()));
                aMapLocation.setDescription(jSONObject.optString("description", aMapLocation.getDescription()));
                if (jSONObject.has("coordType")) {
                    strOptString = jSONObject.optString("coordType", "GCJ02");
                } else {
                    if (a(dOptDouble, dOptDouble2) && zOptBoolean) {
                        aMapLocation.setCoordType("GCJ02");
                        Bundle bundle = new Bundle();
                        bundle.putString("citycode", aMapLocation.getCityCode());
                        bundle.putString("desc", strOptString5.toString());
                        bundle.putString("adcode", aMapLocation.getAdCode());
                        aMapLocation.setExtras(bundle);
                    }
                    strOptString = "WGS84";
                }
                aMapLocation.setCoordType(strOptString);
                Bundle bundle2 = new Bundle();
                bundle2.putString("citycode", aMapLocation.getCityCode());
                bundle2.putString("desc", strOptString5.toString());
                bundle2.putString("adcode", aMapLocation.getAdCode());
                aMapLocation.setExtras(bundle2);
            } catch (Throwable th) {
                a(th, "CoreUtil", "transformLocation");
            }
        }
    }

    private static void a(String str) {
        HashMap<String, String> map;
        if (str != null) {
            try {
                if (str.length() != 0 && (map = f92471m) != null && map.containsKey(str)) {
                    String str2 = f92471m.get(str);
                    String str3 = (str2 == null || str2.length() <= 0) ? null : new String(fk.b(b(str2), str), "utf-8");
                    if (str3 == null || str3.length() <= 0 || !str3.contains("http:")) {
                        return;
                    }
                    f92463e = str3;
                    f92461c = str3;
                }
            } catch (Throwable th) {
                a(th, "CoreUtil", "checkUrl");
            }
        }
    }

    public static void a(Throwable th, String str, String str2) {
        if ("reportError".equals(str2) || (th instanceof l)) {
            return;
        }
        try {
            aw.b(th, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static boolean a(double d10, double d11) {
        int i10 = (int) ((d11 - 73.0d) / 0.5d);
        int i11 = (int) ((d10 - 3.5d) / 0.5d);
        if (i11 < 0 || i11 >= 101 || i10 < 0 || i10 >= 124) {
            return false;
        }
        try {
            return "00000000000000000000000000000000000000000000000000000000000000000000000000000010000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000010000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000010000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001100000001011000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011101010111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000110111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111101111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001000110111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011010111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001110011100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000010001000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000110000001000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001010011100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111100110001000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111000111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111110011000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111000000000111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111100000000000010111110100000011000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111110000000001111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111111111000000111111111111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111101111111111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111111111111111111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000101111111111111111111111111111111111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111111111111111111111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000001111111111111111111111111111111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000111111111111111111111111111111111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000001111111111111111111111111111111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111111111111111111111111111111111111100000000000000000000000000000000000000000000000000000000000000000011110000000001111111111111111111111111111111111111111111110000000000000000000000000000000000000000000000000000000000011000011111100000000111111111111111111111111111111111111111111111100000000000000000000000000000000000000000000000000001111111100111111111100110111111111111111111111111111111111111111111111110000000000000000000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000000000101111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111011111000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111100100000000000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111100011100000000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111000111110000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111110011111110000000000000000000000111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111110111111110000000000000000000000111011111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111110000000000000000000000001111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111100000000000000000000000011111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111000000000000000000000000011111111111111111111111111111111111111111111111100001111111111111111111111111111111111111111111111111010000000000000000000000111111111111111111111111111111111111111111110000000000000001111111111111111111111111111111111111111111100000000000000000000011111111111111111111111111111111100000000000000000000000000001111111111111111111111111111111111111111110000000000000000000001111111111111111111111111111111100000000000000000000000000000001111111111111111111111111111111111111111000000000000000000000111111111111111111111111111111110000000000000000000000000000001111111111111111111111111111111111111111100000000000000000000111111111111111111111111111111000000000000000000000000000000000111111111111111111111111111111111111111111000000000000000000001111111111111111111111111110000000000000000000000000000000000001110011111111111111111111111111111111111111100000000000000000000011111111111111111100000000000000000000000000000000000000000000000001111111111111111111111111111111111111000000000000000000001111111111111111111000000000000000000000000000000000000000000000000011111111111111111111111111111111111100000000000000000000011111111111111111100000000000000000000000000000000000000000000000000011111111111111111111111111111111111000000000000000000001111111111111111100000000000000000000000000000000000000000000000000000000111111111111111111111111111111110000000000000000000000000111111111100000000000000000000000000000000000000000000000000111111111111111111111111111111111111111000000000000000000000000011111111100000000000000000000000000000000000000000000000000011111111111111111111111111111110001111100000000000000000000000000111110000000000000000000000000000000000000000000000000000001111111111111111111111111111111000000000000000000000000000000000001110000000000000000000000000000000000000000000000000000000011111111111111111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111111111111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111111111000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000111111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111111100000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000011111111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001111111111110000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000010110000000000000000000000".charAt((i11 * org.objectweb.asm.w.f117690k2) + i10) == '1';
        } catch (Throwable th) {
            a(th, "CoreUtil", "isChina");
            return true;
        }
    }

    private static boolean a(double d10, double d11, double d12, double d13, double d14, double d15) {
        if (Math.abs(b(d10, d11, d12, d13, d14, d15)) >= 1.0E-9d) {
            return false;
        }
        if ((d10 - d14) * (d10 - d12) <= 0.0d) {
            return (d11 - d15) * (d11 - d13) <= 0.0d;
        }
        return false;
    }

    private static boolean a(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d12 - d10;
        double d18 = d16 - d15;
        double d19 = d13 - d11;
        double d20 = 180.0d - d14;
        double d21 = (d17 * d18) - (d19 * d20);
        if (d21 == 0.0d) {
            return false;
        }
        double d22 = d11 - d15;
        double d23 = d10 - d14;
        double dA = o2.a(d23, d18, d20 * d22, d21);
        double dA2 = o2.a(d23, d19, d22 * d17, d21);
        return dA >= 0.0d && dA <= 1.0d && dA2 >= 0.0d && dA2 <= 1.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8 A[PHI: r5 r7 r11
      0x00a8: PHI (r5v7 double) = (r5v6 double), (r5v3 double), (r5v3 double) binds: [B:24:0x00ce, B:21:0x00bc, B:16:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r7v7 double) = (r7v6 double), (r7v3 double), (r7v3 double) binds: [B:24:0x00ce, B:21:0x00bc, B:16:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r11v8 double) = (r11v7 double), (r11v5 double), (r11v5 double) binds: [B:24:0x00ce, B:21:0x00bc, B:16:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(DPoint dPoint, List<DPoint> list) {
        double d10;
        double longitude = dPoint.getLongitude();
        double latitude = dPoint.getLatitude();
        double latitude2 = dPoint.getLatitude();
        if (!list.get(0).equals(list.get(list.size() - 1))) {
            list.add(list.get(0));
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size() - 1) {
            double longitude2 = list.get(i10).getLongitude();
            double latitude3 = list.get(i10).getLatitude();
            int i12 = i10 + 1;
            double longitude3 = list.get(i12).getLongitude();
            double latitude4 = list.get(i12).getLatitude();
            double d11 = longitude;
            double d12 = latitude;
            longitude = d11;
            latitude = d12;
            if (a(d11, d12, longitude2, latitude3, longitude3, latitude4)) {
                return true;
            }
            if (Math.abs(latitude4 - latitude3) >= 1.0E-9d) {
                d10 = latitude2;
                if (a(longitude2, latitude3, longitude, latitude, 180.0d, d10)) {
                    if (latitude3 > latitude4) {
                        i11++;
                    }
                } else if (!a(longitude3, latitude4, longitude, latitude, 180.0d, d10)) {
                    boolean zA = a(longitude2, latitude3, longitude3, latitude4, longitude, latitude, d10);
                    longitude = longitude;
                    latitude = latitude;
                    d10 = d10;
                    if (zA) {
                    }
                } else if (latitude4 > latitude3) {
                }
            } else {
                d10 = latitude2;
            }
            latitude2 = d10;
            i10 = i12;
        }
        return i11 % 2 != 0;
    }
}