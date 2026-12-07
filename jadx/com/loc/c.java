package com.loc;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.PoiItem;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeoFenceSearchResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f91834a;

    private static double a(DPoint dPoint, DPoint dPoint2, DPoint dPoint3) {
        double longitude;
        double latitude;
        double longitude2 = dPoint.getLongitude() - dPoint2.getLongitude();
        double latitude2 = dPoint.getLatitude() - dPoint2.getLatitude();
        double longitude3 = dPoint3.getLongitude() - dPoint2.getLongitude();
        double latitude3 = dPoint3.getLatitude() - dPoint2.getLatitude();
        double d10 = ((latitude2 * latitude3) + (longitude2 * longitude3)) / ((latitude3 * latitude3) + (longitude3 * longitude3));
        boolean z10 = dPoint2.getLongitude() == dPoint3.getLongitude() && dPoint2.getLatitude() == dPoint3.getLatitude();
        if (d10 < 0.0d || z10) {
            longitude = dPoint2.getLongitude();
            latitude = dPoint2.getLatitude();
        } else if (d10 > 1.0d) {
            longitude = dPoint3.getLongitude();
            latitude = dPoint3.getLatitude();
        } else {
            longitude = dPoint2.getLongitude() + (longitude3 * d10);
            latitude = dPoint2.getLatitude() + (d10 * latitude3);
        }
        return gd.a(new DPoint(dPoint.getLatitude(), dPoint.getLongitude()), new DPoint(latitude, longitude));
    }

    public static int b(String str, List<GeoFence> list, Bundle bundle) {
        return a(str, list, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.amap.api.fence.DistrictItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.loc.c] */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.util.List, java.util.List<com.amap.api.fence.GeoFence>] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    public final int c(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        String str2;
        int i10;
        String str3;
        String str4;
        float f10;
        long j10;
        float f11;
        long j11;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = 0;
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            String string = bundle.getString("customId");
            String string2 = bundle.getString("pendingIntentAction");
            float f12 = bundle.getFloat("fenceRadius");
            long j12 = bundle.getLong("expiration");
            int i12 = 1;
            int i13 = bundle.getInt("activatesAction", 1);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("districts")) != null) {
                int i14 = 0;
                while (i14 < jSONArrayOptJSONArray.length()) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    GeoFence geoFence = new GeoFence();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i14);
                    String strOptString = jSONObject2.optString("citycode");
                    int i15 = i11;
                    String strOptString2 = jSONObject2.optString("adcode");
                    int i16 = i12;
                    String strOptString3 = jSONObject2.optString("name");
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    String string3 = jSONObject2.getString("center");
                    int i17 = i14;
                    DPoint dPoint = new DPoint();
                    int i18 = iOptInt2;
                    if (string3 != null) {
                        String[] strArrSplit = string3.split(",");
                        arrayList = arrayList2;
                        str2 = strOptString3;
                        dPoint.setLatitude(Double.parseDouble(strArrSplit[i16]));
                        dPoint.setLongitude(Double.parseDouble(strArrSplit[i15]));
                        geoFence.setCenter(dPoint);
                    } else {
                        arrayList = arrayList2;
                        str2 = strOptString3;
                    }
                    geoFence.setCustomId(string);
                    geoFence.setPendingIntentAction(string2);
                    geoFence.setType(3);
                    geoFence.setRadius(f12);
                    geoFence.setExpiration(j12);
                    geoFence.setActivatesAction(i13);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a());
                    geoFence.setFenceId(sb2.toString());
                    String strOptString4 = jSONObject2.optString("polyline");
                    if (strOptString4 != null) {
                        String[] strArrSplit2 = strOptString4.split("\\|");
                        int length = strArrSplit2.length;
                        float fMax = Float.MIN_VALUE;
                        float fMin = Float.MAX_VALUE;
                        i10 = i13;
                        int i19 = i15;
                        while (i19 < length) {
                            int i20 = i19;
                            String str5 = strArrSplit2[i20];
                            String[] strArr = strArrSplit2;
                            ?? districtItem = new DistrictItem();
                            String str6 = string;
                            ?? arrayList4 = new ArrayList();
                            districtItem.setCitycode(strOptString);
                            districtItem.setAdcode(strOptString2);
                            String str7 = strOptString2;
                            String str8 = str2;
                            districtItem.setDistrictName(str8);
                            str2 = str8;
                            String[] strArrSplit3 = str5.split(";");
                            int i21 = i15;
                            String str9 = string2;
                            while (i21 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i21].split(",");
                                String[] strArr2 = strArrSplit3;
                                int i22 = i21;
                                int i23 = i16;
                                if (strArrSplit4.length > i23) {
                                    f11 = f12;
                                    j11 = j12;
                                    arrayList4.add(new DPoint(Double.parseDouble(strArrSplit4[i23]), Double.parseDouble(strArrSplit4[i15])));
                                } else {
                                    f11 = f12;
                                    j11 = j12;
                                }
                                i21 = i22 + 1;
                                strArrSplit3 = strArr2;
                                f12 = f11;
                                j12 = j11;
                                i16 = 1;
                            }
                            float f13 = f12;
                            long j13 = j12;
                            if (arrayList4.size() > 100.0f) {
                                try {
                                    arrayList4 = a(arrayList4, 100.0f);
                                } catch (Throwable unused) {
                                    return 5;
                                }
                            }
                            arrayList3.add(arrayList4);
                            districtItem.setPolyline(arrayList4);
                            ArrayList arrayList5 = arrayList;
                            arrayList5.add(districtItem);
                            fMax = Math.max(fMax, a.b(dPoint, (List<DPoint>) arrayList4));
                            fMin = Math.min(fMin, a.a(dPoint, (List<DPoint>) arrayList4));
                            i19 = i20 + 1;
                            arrayList = arrayList5;
                            strArrSplit2 = strArr;
                            string = str6;
                            strOptString2 = str7;
                            string2 = str9;
                            f12 = f13;
                            j12 = j13;
                            i16 = 1;
                        }
                        str3 = string;
                        str4 = string2;
                        f10 = f12;
                        j10 = j12;
                        geoFence.setMaxDis2Center(fMax);
                        geoFence.setMinDis2Center(fMin);
                        geoFence.setDistrictItemList(arrayList);
                        geoFence.setPointList(arrayList3);
                        list.add(geoFence);
                    } else {
                        i10 = i13;
                        str3 = string;
                        str4 = string2;
                        f10 = f12;
                        j10 = j12;
                    }
                    i14 = i17 + 1;
                    i11 = i15;
                    jSONArrayOptJSONArray = jSONArray;
                    iOptInt2 = i18;
                    i13 = i10;
                    string = str3;
                    string2 = str4;
                    f12 = f10;
                    j12 = j10;
                    i12 = 1;
                }
            }
            return iOptInt2;
        } catch (Throwable unused2) {
            return 5;
        }
    }

    public static int a(String str, List<GeoFence> list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        int i10;
        try {
            JSONObject jSONObject = new JSONObject(str);
            char c10 = 0;
            int iOptInt = jSONObject.optInt("status", 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null) {
                int i11 = 0;
                while (i11 < jSONArrayOptJSONArray.length()) {
                    GeoFence geoFence = new GeoFence();
                    PoiItem poiItem = new PoiItem();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    poiItem.setPoiId(jSONObject2.optString("id"));
                    poiItem.setPoiName(jSONObject2.optString("name"));
                    poiItem.setPoiType(jSONObject2.optString("type"));
                    poiItem.setTypeCode(jSONObject2.optString("typecode"));
                    poiItem.setAddress(jSONObject2.optString("address"));
                    String strOptString = jSONObject2.optString("location");
                    if (strOptString != null) {
                        String[] strArrSplit = strOptString.split(",");
                        poiItem.setLongitude(Double.parseDouble(strArrSplit[c10]));
                        poiItem.setLatitude(Double.parseDouble(strArrSplit[1]));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        i10 = iOptInt2;
                        DPoint dPoint = new DPoint(poiItem.getLatitude(), poiItem.getLongitude());
                        arrayList2.add(dPoint);
                        arrayList.add(arrayList2);
                        geoFence.setPointList(arrayList);
                        geoFence.setCenter(dPoint);
                    } else {
                        i10 = iOptInt2;
                    }
                    poiItem.setTel(jSONObject2.optString("tel"));
                    poiItem.setProvince(jSONObject2.optString("pname"));
                    poiItem.setCity(jSONObject2.optString("cityname"));
                    poiItem.setAdname(jSONObject2.optString("adname"));
                    geoFence.setPoiItem(poiItem);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a());
                    geoFence.setFenceId(sb2.toString());
                    if (bundle != null) {
                        geoFence.setCustomId(bundle.getString("customId"));
                        geoFence.setPendingIntentAction(bundle.getString("pendingIntentAction"));
                        geoFence.setType(2);
                        geoFence.setRadius(bundle.getFloat("fenceRadius"));
                        geoFence.setExpiration(bundle.getLong("expiration"));
                        geoFence.setActivatesAction(bundle.getInt("activatesAction", 1));
                    }
                    if (list != null) {
                        list.add(geoFence);
                    }
                    i11++;
                    iOptInt2 = i10;
                    c10 = 0;
                }
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }

    public static synchronized long a() {
        try {
            long jB = gd.b();
            long j10 = f91834a;
            if (jB > j10) {
                f91834a = jB;
            } else {
                f91834a = j10 + 1;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91834a;
    }

    private List<DPoint> a(List<DPoint> list, float f10) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = list.get(0);
        DPoint dPoint2 = (DPoint) androidx.appcompat.view.menu.d.a(list, 1);
        double d10 = 0.0d;
        int i10 = 0;
        for (int i11 = 1; i11 < list.size() - 1; i11++) {
            double dA = a(list.get(i11), dPoint, dPoint2);
            if (dA > d10) {
                i10 = i11;
                d10 = dA;
            }
        }
        if (d10 < f10) {
            arrayList.add(dPoint);
            arrayList.add(dPoint2);
            return arrayList;
        }
        List<DPoint> listA = a(list.subList(0, i10 + 1), f10);
        List<DPoint> listA2 = a(list.subList(i10, list.size()), f10);
        arrayList.addAll(listA);
        arrayList.remove(arrayList.size() - 1);
        arrayList.addAll(listA2);
        return arrayList;
    }
}