package com.amap.api.col.s;

import android.text.TextUtils;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.district.DistrictItem;
import com.amap.api.services.geocoder.AoiItem;
import com.amap.api.services.geocoder.BusinessArea;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeRoad;
import com.amap.api.services.geocoder.StreetNumber;
import com.amap.api.services.help.Tip;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusStep;
import com.amap.api.services.route.DistanceItem;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.District;
import com.amap.api.services.route.Doorway;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DrivePlanPath;
import com.amap.api.services.route.DrivePlanStep;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.Path;
import com.amap.api.services.route.Railway;
import com.amap.api.services.route.RailwaySpace;
import com.amap.api.services.route.RailwayStationItem;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RideStep;
import com.amap.api.services.route.RouteBusLineItem;
import com.amap.api.services.route.RouteBusWalkItem;
import com.amap.api.services.route.RouteRailwayItem;
import com.amap.api.services.route.RouteSearchCity;
import com.amap.api.services.route.TMC;
import com.amap.api.services.route.TaxiItem;
import com.amap.api.services.route.TimeInfo;
import com.amap.api.services.route.TimeInfosElement;
import com.amap.api.services.route.TruckPath;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.TruckStep;
import com.amap.api.services.route.WalkPath;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkStep;
import com.amap.api.services.routepoisearch.RoutePOIItem;
import com.amap.api.services.weather.LocalDayWeatherForecast;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.LocalWeatherLive;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f71203a = {"010", "021", "022", "023", "1852", "1853"};

    public static LocalWeatherForecast A(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("forecasts")) {
                return null;
            }
            LocalWeatherForecast localWeatherForecast = new LocalWeatherForecast();
            JSONArray jSONArray = jSONObject.getJSONArray("forecasts");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                if (jSONObjectOptJSONObject != null) {
                    localWeatherForecast.g(b(jSONObjectOptJSONObject, "city"));
                    localWeatherForecast.f(b(jSONObjectOptJSONObject, "adcode"));
                    localWeatherForecast.h(b(jSONObjectOptJSONObject, "province"));
                    localWeatherForecast.i(b(jSONObjectOptJSONObject, "reporttime"));
                    if (jSONObjectOptJSONObject.has("casts")) {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("casts");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                LocalDayWeatherForecast localDayWeatherForecast = new LocalDayWeatherForecast();
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                                if (jSONObjectOptJSONObject2 != null) {
                                    localDayWeatherForecast.k(b(jSONObjectOptJSONObject2, "date"));
                                    localDayWeatherForecast.t(b(jSONObjectOptJSONObject2, "week"));
                                    localDayWeatherForecast.m(b(jSONObjectOptJSONObject2, "dayweather"));
                                    localDayWeatherForecast.q(b(jSONObjectOptJSONObject2, "nightweather"));
                                    localDayWeatherForecast.l(b(jSONObjectOptJSONObject2, "daytemp"));
                                    localDayWeatherForecast.p(b(jSONObjectOptJSONObject2, "nighttemp"));
                                    localDayWeatherForecast.n(b(jSONObjectOptJSONObject2, "daywind"));
                                    localDayWeatherForecast.r(b(jSONObjectOptJSONObject2, "nightwind"));
                                    localDayWeatherForecast.o(b(jSONObjectOptJSONObject2, "daypower"));
                                    localDayWeatherForecast.s(b(jSONObjectOptJSONObject2, "nightpower"));
                                    arrayList.add(localDayWeatherForecast);
                                }
                            }
                            localWeatherForecast.j(arrayList);
                            return localWeatherForecast;
                        }
                        localWeatherForecast.j(arrayList);
                    }
                }
            }
            return localWeatherForecast;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<BusStationItem> B(JSONObject jSONObject) throws JSONException {
        ArrayList<BusStationItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(M(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static ArrayList<BusLineItem> C(JSONObject jSONObject) throws JSONException {
        ArrayList<BusLineItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(T(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static boolean D(String str) {
        return str == null || str.equals("");
    }

    public static RideRouteResult E(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            RideRouteResult rideRouteResult = new RideRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            rideRouteResult.c(m(jSONObjectOptJSONObject, "origin"));
            rideRouteResult.d(m(jSONObjectOptJSONObject, "destination"));
            ArrayList arrayList = new ArrayList();
            Object objOpt = jSONObjectOptJSONObject.opt("paths");
            if (objOpt == null) {
                rideRouteResult.g(arrayList);
                return rideRouteResult;
            }
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    RidePath ridePathJ0 = j0(jSONArrayOptJSONArray.optJSONObject(i10));
                    if (ridePathJ0 != null) {
                        arrayList.add(ridePathJ0);
                    }
                }
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paths");
                if (!jSONObjectOptJSONObject2.has("path")) {
                    rideRouteResult.g(arrayList);
                    return rideRouteResult;
                }
                RidePath ridePathJ02 = j0(jSONObjectOptJSONObject2.optJSONObject("path"));
                if (ridePathJ02 != null) {
                    arrayList.add(ridePathJ02);
                }
            }
            rideRouteResult.g(arrayList);
            return rideRouteResult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseRideRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<GeocodeAddress> F(JSONObject jSONObject) throws JSONException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("geocodes");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    GeocodeAddress geocodeAddress = new GeocodeAddress();
                    geocodeAddress.r(b(jSONObjectOptJSONObject, "formatted_address"));
                    geocodeAddress.w(b(jSONObjectOptJSONObject, "province"));
                    geocodeAddress.o(b(jSONObjectOptJSONObject, "city"));
                    geocodeAddress.q(b(jSONObjectOptJSONObject, "district"));
                    geocodeAddress.x(b(jSONObjectOptJSONObject, "township"));
                    geocodeAddress.u(b(jSONObjectOptJSONObject.optJSONObject("neighborhood"), "name"));
                    geocodeAddress.n(b(jSONObjectOptJSONObject.optJSONObject("building"), "name"));
                    geocodeAddress.m(b(jSONObjectOptJSONObject, "adcode"));
                    geocodeAddress.s(m(jSONObjectOptJSONObject, "location"));
                    geocodeAddress.t(b(jSONObjectOptJSONObject, "level"));
                    geocodeAddress.p(b(jSONObjectOptJSONObject, "country"));
                    geocodeAddress.v(b(jSONObjectOptJSONObject, "postcode"));
                    arrayList.add(geocodeAddress);
                }
            }
        }
        return arrayList;
    }

    public static DistanceResult G(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("results")) {
                return null;
            }
            DistanceResult distanceResult = new DistanceResult();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                DistanceItem distanceItem = new DistanceItem();
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                distanceItem.l(S(b(jSONObject2, "origin_id")));
                distanceItem.g(S(b(jSONObject2, "dest_id")));
                distanceItem.h(U(b(jSONObject2, "distance")));
                distanceItem.i(U(b(jSONObject2, "duration")));
                String strB = b(jSONObject2, "info");
                if (!TextUtils.isEmpty(strB)) {
                    distanceItem.k(strB);
                    distanceItem.j(S(b(jSONObject2, "code")));
                }
                arrayList.add(distanceItem);
            }
            distanceResult.d(arrayList);
            return distanceResult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseRouteDistance");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<Tip> H(JSONObject jSONObject) throws JSONException {
        ArrayList<Tip> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tips");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                Tip tip = new Tip();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    tip.l(b(jSONObjectOptJSONObject, "name"));
                    tip.j(b(jSONObjectOptJSONObject, "district"));
                    tip.h(b(jSONObjectOptJSONObject, "adcode"));
                    tip.k(b(jSONObjectOptJSONObject, "id"));
                    tip.i(b(jSONObjectOptJSONObject, "address"));
                    tip.n(b(jSONObjectOptJSONObject, "typecode"));
                    String strB = b(jSONObjectOptJSONObject, "location");
                    if (!TextUtils.isEmpty(strB)) {
                        String[] strArrSplit = strB.split(",");
                        if (strArrSplit.length == 2) {
                            tip.m(new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0])));
                        }
                    }
                    arrayList.add(tip);
                }
            }
        }
        return arrayList;
    }

    public static TruckRouteRestult I(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data")) {
                return null;
            }
            TruckRouteRestult truckRouteRestult = new TruckRouteRestult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data").optJSONObject("route");
            truckRouteRestult.f(m(jSONObjectOptJSONObject, "origin"));
            truckRouteRestult.g(m(jSONObjectOptJSONObject, "destination"));
            if (jSONObjectOptJSONObject.has("paths") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    TruckPath truckPath = new TruckPath();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    truckPath.i(U(b(jSONObject2, "distance")));
                    truckPath.j(Y(b(jSONObject2, "duration")));
                    truckPath.m(b(jSONObject2, "strategy"));
                    truckPath.o(U(b(jSONObject2, "tolls")));
                    truckPath.n(U(b(jSONObject2, "toll_distance")));
                    truckPath.p(S(b(jSONObject2, "traffic_lights")));
                    truckPath.k(S(b(jSONObject2, "restriction")));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                            TruckStep truckStep = new TruckStep();
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                            if (jSONObjectOptJSONObject2 != null) {
                                truckStep.r(b(jSONObjectOptJSONObject2, "instruction"));
                                truckStep.s(b(jSONObjectOptJSONObject2, "orientation"));
                                truckStep.u(b(jSONObjectOptJSONObject2, "road"));
                                truckStep.p(U(b(jSONObjectOptJSONObject2, "distance")));
                                truckStep.z(U(b(jSONObjectOptJSONObject2, "tolls")));
                                truckStep.x(U(b(jSONObjectOptJSONObject2, "toll_distance")));
                                truckStep.y(b(jSONObjectOptJSONObject2, "toll_road"));
                                truckStep.q(U(b(jSONObjectOptJSONObject2, "duration")));
                                truckStep.t(v(jSONObjectOptJSONObject2, "polyline"));
                                truckStep.n(b(jSONObjectOptJSONObject2, "action"));
                                truckStep.o(b(jSONObjectOptJSONObject2, "assistant_action"));
                                i(truckStep, jSONObjectOptJSONObject2);
                                r(truckStep, jSONObjectOptJSONObject2);
                                arrayList2.add(truckStep);
                            }
                        }
                        truckPath.l(arrayList2);
                        arrayList.add(truckPath);
                    }
                }
                truckRouteRestult.e(arrayList);
                return truckRouteRestult;
            }
            return truckRouteRestult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseTruckRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<RoutePOIItem> J(JSONObject jSONObject) throws JSONException {
        ArrayList<RoutePOIItem> arrayList = new ArrayList<>();
        Object objOpt = jSONObject.opt("pois");
        if (objOpt instanceof JSONArray) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(i0(jSONObjectOptJSONObject));
                    }
                }
            }
        } else if (objOpt instanceof JSONObject) {
            arrayList.add(i0(((JSONObject) objOpt).optJSONObject("poi")));
        }
        return arrayList;
    }

    private static SubPoiItem K(JSONObject jSONObject) throws JSONException {
        SubPoiItem subPoiItem = new SubPoiItem(b(jSONObject, "id"), m(jSONObject, "location"), b(jSONObject, "name"), b(jSONObject, "address"));
        subPoiItem.l(b(jSONObject, "sname"));
        subPoiItem.m(b(jSONObject, "subtype"));
        if (jSONObject.has("distance")) {
            String strB = b(jSONObject, "distance");
            if (!D(strB)) {
                try {
                    subPoiItem.h((int) Float.parseFloat(strB));
                    return subPoiItem;
                } catch (NumberFormatException e10) {
                    d3.h(e10, "JSONHelper", "parseSubPoiItem");
                } catch (Exception e11) {
                    d3.h(e11, "JSONHelper", "parseSubPoiItem");
                }
            }
        }
        return subPoiItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveRoutePlanResult L(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String str2;
        JSONArray jSONArray;
        int i10;
        String str3;
        JSONArray jSONArray2;
        int i11;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        int i12;
        int i13;
        int i14;
        String str4 = "starttime";
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                jSONObject.optInt("errcode");
                jSONObject.optString("errmsg");
                jSONObject.optString("errdetail");
            }
            if (!jSONObject.has("data")) {
                return null;
            }
            DriveRoutePlanResult driveRoutePlanResult = new DriveRoutePlanResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("paths") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) != null) {
                ArrayList arrayList = new ArrayList();
                int i15 = 0;
                while (i15 < jSONArrayOptJSONArray.length()) {
                    DrivePlanPath drivePlanPath = new DrivePlanPath();
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i15);
                    if (jSONObjectOptJSONObject2 != null) {
                        drivePlanPath.d(U(b(jSONObjectOptJSONObject2, "distance")));
                        drivePlanPath.f(S(b(jSONObjectOptJSONObject2, "traffic_lights")));
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("steps");
                        if (jSONArrayOptJSONArray3 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i16 = 0;
                            while (i16 < jSONArrayOptJSONArray3.length()) {
                                DrivePlanStep drivePlanStep = new DrivePlanStep();
                                JSONArray jSONArray5 = jSONArrayOptJSONArray;
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i16);
                                if (jSONObjectOptJSONObject3 != null) {
                                    i13 = i16;
                                    drivePlanStep.f(b(jSONObjectOptJSONObject3, "adcode"));
                                    drivePlanStep.i(b(jSONObjectOptJSONObject3, "road"));
                                    drivePlanStep.g(U(b(jSONObjectOptJSONObject3, "distance")));
                                    i14 = i15;
                                    drivePlanStep.j(S(b(jSONObjectOptJSONObject3, "toll")) == 1);
                                    drivePlanStep.h(v(jSONObjectOptJSONObject3, "polyline"));
                                    arrayList2.add(drivePlanStep);
                                } else {
                                    i13 = i16;
                                    i14 = i15;
                                }
                                i16 = i13 + 1;
                                jSONArrayOptJSONArray = jSONArray5;
                                i15 = i14;
                            }
                            jSONArray4 = jSONArrayOptJSONArray;
                            i12 = i15;
                            drivePlanPath.e(arrayList2);
                            arrayList.add(drivePlanPath);
                        } else {
                            jSONArray4 = jSONArrayOptJSONArray;
                            i12 = i15;
                        }
                    }
                    i15 = i12 + 1;
                    jSONArrayOptJSONArray = jSONArray4;
                }
                driveRoutePlanResult.h(arrayList);
                if (jSONObjectOptJSONObject.has("time_infos") && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("time_infos")) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    int i17 = 0;
                    while (i17 < jSONArrayOptJSONArray2.length()) {
                        TimeInfo timeInfo = new TimeInfo();
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i17);
                        if (jSONObjectOptJSONObject4 == null) {
                            str2 = str4;
                            jSONArray = jSONArrayOptJSONArray2;
                            i10 = i17;
                        } else if (jSONObjectOptJSONObject4.has(str4)) {
                            timeInfo.d(Y(b(jSONObjectOptJSONObject4, str4)));
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray("elements");
                            if (jSONArrayOptJSONArray4 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                int i18 = 0;
                                while (i18 < jSONArrayOptJSONArray4.length()) {
                                    TimeInfosElement timeInfosElement = new TimeInfosElement();
                                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i18);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        timeInfosElement.g(S(b(jSONObjectOptJSONObject5, "pathindex")));
                                        timeInfosElement.f(U(b(jSONObjectOptJSONObject5, "duration")));
                                        timeInfosElement.j(U(b(jSONObjectOptJSONObject5, "tolls")));
                                        int iS = S(b(jSONObjectOptJSONObject5, "restriction"));
                                        str3 = str4;
                                        timeInfosElement.h((iS == 2 || iS == -1) ? 0 : 1);
                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("tmcs");
                                        if (jSONArrayOptJSONArray5 != null) {
                                            ArrayList arrayList5 = new ArrayList();
                                            jSONArray2 = jSONArrayOptJSONArray2;
                                            int i19 = 0;
                                            while (i19 < jSONArrayOptJSONArray5.length()) {
                                                TMC tmc = new TMC();
                                                int i20 = i17;
                                                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray5.optJSONObject(i19);
                                                if (jSONObjectOptJSONObject6 != null) {
                                                    jSONArray3 = jSONArrayOptJSONArray5;
                                                    tmc.f(b(jSONObjectOptJSONObject6, "status"));
                                                    tmc.d(S(b(jSONObjectOptJSONObject6, "distance")));
                                                    tmc.e(v(jSONObjectOptJSONObject6, "polyline"));
                                                    arrayList5.add(tmc);
                                                } else {
                                                    jSONArray3 = jSONArrayOptJSONArray5;
                                                }
                                                i19++;
                                                i17 = i20;
                                                jSONArrayOptJSONArray5 = jSONArray3;
                                            }
                                            i11 = i17;
                                            timeInfosElement.i(arrayList5);
                                            arrayList4.add(timeInfosElement);
                                        }
                                        i18++;
                                        str4 = str3;
                                        jSONArrayOptJSONArray2 = jSONArray2;
                                        i17 = i11;
                                    } else {
                                        str3 = str4;
                                    }
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                    i11 = i17;
                                    i18++;
                                    str4 = str3;
                                    jSONArrayOptJSONArray2 = jSONArray2;
                                    i17 = i11;
                                }
                                str2 = str4;
                                jSONArray = jSONArrayOptJSONArray2;
                                i10 = i17;
                                timeInfo.c(arrayList4);
                                arrayList3.add(timeInfo);
                            }
                        }
                        i17 = i10 + 1;
                        str4 = str2;
                        jSONArrayOptJSONArray2 = jSONArray;
                    }
                    driveRoutePlanResult.i(arrayList3);
                    return driveRoutePlanResult;
                }
            }
            return driveRoutePlanResult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            d3.h(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    private static BusStationItem M(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItemO = O(jSONObject);
        busStationItemO.h(b(jSONObject, "adcode"));
        busStationItemO.l(b(jSONObject, "citycode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            busStationItemO.i(arrayList);
            return busStationItemO;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(Q(jSONObjectOptJSONObject));
            }
        }
        busStationItemO.i(arrayList);
        return busStationItemO;
    }

    private static boolean N(String str) {
        if (str != null && str.length() > 0) {
            for (String str2 : f71203a) {
                if (str.trim().equals(str2.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static BusStationItem O(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.j(b(jSONObject, "id"));
        busStationItem.m(m(jSONObject, "location"));
        busStationItem.k(b(jSONObject, "name"));
        return busStationItem;
    }

    private static ArrayList<LatLonPoint> P(String str) {
        ArrayList<LatLonPoint> arrayList = new ArrayList<>();
        for (String str2 : str.split(";")) {
            arrayList.add(R(str2));
        }
        return arrayList;
    }

    private static BusLineItem Q(JSONObject jSONObject) throws JSONException {
        BusLineItem busLineItem = new BusLineItem();
        busLineItem.s(b(jSONObject, "id"));
        busLineItem.u(b(jSONObject, "type"));
        busLineItem.t(b(jSONObject, "name"));
        busLineItem.x(v(jSONObject, "polyline"));
        busLineItem.w(b(jSONObject, "citycode"));
        busLineItem.B(b(jSONObject, "start_stop"));
        busLineItem.C(b(jSONObject, "end_stop"));
        return busLineItem;
    }

    private static LatLonPoint R(String str) {
        if (str == null || str.equals("") || str.equals("[]")) {
            return null;
        }
        String[] strArrSplit = str.split(",| ");
        if (strArrSplit.length != 2) {
            return null;
        }
        return new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    private static int S(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e10) {
                d3.h(e10, "JSONHelper", "str2int");
            }
        }
        return 0;
    }

    private static BusLineItem T(JSONObject jSONObject) throws JSONException {
        BusLineItem busLineItemQ = Q(jSONObject);
        busLineItemQ.z(d3.l(b(jSONObject, "start_time")));
        busLineItemQ.A(d3.l(b(jSONObject, "end_time")));
        busLineItemQ.r(b(jSONObject, "company"));
        busLineItemQ.y(U(b(jSONObject, "distance")));
        busLineItemQ.p(U(b(jSONObject, "basic_price")));
        busLineItemQ.D(U(b(jSONObject, "total_price")));
        busLineItemQ.q(v(jSONObject, "bounds"));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("busstops");
        if (jSONArrayOptJSONArray == null) {
            busLineItemQ.v(arrayList);
            return busLineItemQ;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(O(jSONObjectOptJSONObject));
            }
        }
        busLineItemQ.v(arrayList);
        return busLineItemQ;
    }

    private static float U(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                return Float.parseFloat(str);
            } catch (NumberFormatException e10) {
                d3.h(e10, "JSONHelper", "str2float");
            }
        }
        return 0.0f;
    }

    private static RouteBusWalkItem V(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        RouteBusWalkItem routeBusWalkItem = new RouteBusWalkItem();
        routeBusWalkItem.l(m(jSONObject, "origin"));
        routeBusWalkItem.k(m(jSONObject, "destination"));
        routeBusWalkItem.d(U(b(jSONObject, "distance")));
        routeBusWalkItem.e(Y(b(jSONObject, "duration")));
        if (!jSONObject.has("steps") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("steps")) == null) {
            return routeBusWalkItem;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                WalkStep walkStep = new WalkStep();
                walkStep.m(b(jSONObjectOptJSONObject, "instruction"));
                walkStep.n(b(jSONObjectOptJSONObject, "orientation"));
                walkStep.p(b(jSONObjectOptJSONObject, "road"));
                walkStep.k(U(b(jSONObjectOptJSONObject, "distance")));
                walkStep.l(U(b(jSONObjectOptJSONObject, "duration")));
                walkStep.o(v(jSONObjectOptJSONObject, "polyline"));
                walkStep.i(b(jSONObjectOptJSONObject, "action"));
                walkStep.j(b(jSONObjectOptJSONObject, "assistant_action"));
                arrayList.add(walkStep);
            }
        }
        routeBusWalkItem.h(arrayList);
        g(routeBusWalkItem, arrayList);
        return routeBusWalkItem;
    }

    private static double W(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException e10) {
                d3.h(e10, "JSONHelper", "str2float");
            }
        }
        return 0.0d;
    }

    private static List<RouteBusLineItem> X(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("buslines")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    RouteBusLineItem routeBusLineItem = new RouteBusLineItem();
                    routeBusLineItem.L(c0(jSONObjectOptJSONObject.optJSONObject("departure_stop")));
                    routeBusLineItem.K(c0(jSONObjectOptJSONObject.optJSONObject("arrival_stop")));
                    routeBusLineItem.t(b(jSONObjectOptJSONObject, "name"));
                    routeBusLineItem.s(b(jSONObjectOptJSONObject, "id"));
                    routeBusLineItem.u(b(jSONObjectOptJSONObject, "type"));
                    routeBusLineItem.y(U(b(jSONObjectOptJSONObject, "distance")));
                    routeBusLineItem.M(U(b(jSONObjectOptJSONObject, "duration")));
                    routeBusLineItem.P(v(jSONObjectOptJSONObject, "polyline"));
                    routeBusLineItem.z(d3.l(b(jSONObjectOptJSONObject, "start_time")));
                    routeBusLineItem.A(d3.l(b(jSONObjectOptJSONObject, "end_time")));
                    routeBusLineItem.N(S(b(jSONObjectOptJSONObject, "via_num")));
                    routeBusLineItem.O(a0(jSONObjectOptJSONObject));
                    arrayList.add(routeBusLineItem);
                }
            }
        }
        return arrayList;
    }

    private static long Y(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e10) {
                d3.h(e10, "JSONHelper", "str2long");
            }
        }
        return 0L;
    }

    private static Doorway Z(JSONObject jSONObject) throws JSONException {
        Doorway doorway = new Doorway();
        doorway.d(b(jSONObject, "name"));
        doorway.c(m(jSONObject, "location"));
        return doorway;
    }

    public static BusRouteResult a(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            BusRouteResult busRouteResult = new BusRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject != null) {
                busRouteResult.c(m(jSONObjectOptJSONObject, "origin"));
                busRouteResult.d(m(jSONObjectOptJSONObject, "destination"));
                busRouteResult.j(U(b(jSONObjectOptJSONObject, "taxi_cost")));
                if (jSONObjectOptJSONObject.has("transits") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("transits")) != null) {
                    busRouteResult.i(e(jSONArrayOptJSONArray));
                    return busRouteResult;
                }
            }
            return busRouteResult;
        } catch (JSONException unused) {
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    private static List<BusStationItem> a0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(c0(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static String b(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject == null || !jSONObject.has(str) || jSONObject.optString(str).equals("[]")) ? "" : jSONObject.optString(str).trim();
    }

    private static boolean b0(String str) {
        return (str == null || str.equals("") || str.equals("[]") || str.equals("0") || !str.equals("1")) ? false : true;
    }

    public static ArrayList<com.amap.api.services.core.c> c(JSONObject jSONObject) throws JSONException, NumberFormatException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<com.amap.api.services.core.c> arrayList = new ArrayList<>();
        if (jSONObject.has("cities") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("cities")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new com.amap.api.services.core.c(b(jSONObjectOptJSONObject, "name"), b(jSONObjectOptJSONObject, "citycode"), b(jSONObjectOptJSONObject, "adcode"), S(b(jSONObjectOptJSONObject, "num"))));
                }
            }
        }
        return arrayList;
    }

    private static BusStationItem c0(JSONObject jSONObject) throws JSONException {
        BusStationItem busStationItem = new BusStationItem();
        busStationItem.k(b(jSONObject, "name"));
        busStationItem.j(b(jSONObject, "id"));
        busStationItem.m(m(jSONObject, "location"));
        return busStationItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<com.amap.api.services.nearby.a> d(JSONObject jSONObject, boolean z10) throws JSONException {
        double dW;
        double dW2;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("datas");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return new ArrayList<>();
        }
        ArrayList<com.amap.api.services.nearby.a> arrayList = new ArrayList<>();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            String strB = b(jSONObjectOptJSONObject, "userid");
            String strB2 = b(jSONObjectOptJSONObject, "location");
            if (strB2 != null) {
                String[] strArrSplit = strB2.split(",");
                if (strArrSplit.length == 2) {
                    dW = W(strArrSplit[0]);
                    dW2 = W(strArrSplit[1]);
                } else {
                    dW = 0.0d;
                    dW2 = 0.0d;
                }
            }
            String strB3 = b(jSONObjectOptJSONObject, "distance");
            long jY = Y(b(jSONObjectOptJSONObject, "updatetime"));
            int iS = S(strB3);
            LatLonPoint latLonPoint = new LatLonPoint(dW2, dW);
            com.amap.api.services.nearby.a aVar = new com.amap.api.services.nearby.a();
            aVar.j(strB);
            aVar.i(jY);
            aVar.h(latLonPoint);
            if (z10) {
                aVar.g(iS);
            } else {
                aVar.f(iS);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    private static RailwayStationItem d0(JSONObject jSONObject) throws JSONException {
        RailwayStationItem railwayStationItem = new RailwayStationItem();
        railwayStationItem.j(b(jSONObject, "id"));
        railwayStationItem.l(b(jSONObject, "name"));
        railwayStationItem.k(m(jSONObject, "location"));
        railwayStationItem.i(b(jSONObject, "adcode"));
        railwayStationItem.m(b(jSONObject, "time"));
        railwayStationItem.p(b0(b(jSONObject, "start")));
        railwayStationItem.o(b0(b(jSONObject, "end")));
        railwayStationItem.n(U(b(jSONObject, "wait")));
        return railwayStationItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01ec A[PHI: r10
      0x01ec: PHI (r10v2 float) = (r10v1 float), (r10v1 float), (r10v4 float), (r10v4 float) binds: [B:16:0x0078, B:53:0x01b6, B:58:0x01ce, B:60:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<BusPath> e(JSONArray jSONArray) throws JSONException {
        RouteRailwayItem routeRailwayItem;
        JSONArray jSONArray2 = jSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONArray2 != null) {
            int i10 = 0;
            while (i10 < jSONArray2.length()) {
                BusPath busPath = new BusPath();
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    busPath.m(U(b(jSONObjectOptJSONObject, "cost")));
                    busPath.e(Y(b(jSONObjectOptJSONObject, "duration")));
                    busPath.n(b0(b(jSONObjectOptJSONObject, "nightflag")));
                    busPath.p(U(b(jSONObjectOptJSONObject, "walking_distance")));
                    busPath.d(U(b(jSONObjectOptJSONObject, "distance")));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("segments");
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList2 = new ArrayList();
                        float fJ = 0.0f;
                        float fA = 0.0f;
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject2 != null) {
                                BusStep busStep = new BusStep();
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("walking");
                                if (jSONObjectOptJSONObject3 != null) {
                                    busStep.n(V(jSONObjectOptJSONObject3));
                                }
                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("bus");
                                if (jSONObjectOptJSONObject4 != null) {
                                    busStep.i(X(jSONObjectOptJSONObject4));
                                }
                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("entrance");
                                if (jSONObjectOptJSONObject5 != null) {
                                    busStep.j(Z(jSONObjectOptJSONObject5));
                                }
                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject2.optJSONObject("exit");
                                if (jSONObjectOptJSONObject6 != null) {
                                    busStep.k(Z(jSONObjectOptJSONObject6));
                                }
                                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject2.optJSONObject("railway");
                                if (jSONObjectOptJSONObject7 != null) {
                                    if (jSONObjectOptJSONObject7.has("id") && jSONObjectOptJSONObject7.has("name")) {
                                        routeRailwayItem = new RouteRailwayItem();
                                        routeRailwayItem.c(b(jSONObjectOptJSONObject7, "id"));
                                        routeRailwayItem.d(b(jSONObjectOptJSONObject7, "name"));
                                        routeRailwayItem.s(b(jSONObjectOptJSONObject7, "time"));
                                        routeRailwayItem.t(b(jSONObjectOptJSONObject7, "trip"));
                                        routeRailwayItem.q(U(b(jSONObjectOptJSONObject7, "distance")));
                                        routeRailwayItem.u(b(jSONObjectOptJSONObject7, "type"));
                                        routeRailwayItem.p(d0(jSONObjectOptJSONObject7.optJSONObject("departure_stop")));
                                        routeRailwayItem.o(d0(jSONObjectOptJSONObject7.optJSONObject("arrival_stop")));
                                        routeRailwayItem.v(e0(jSONObjectOptJSONObject7));
                                        routeRailwayItem.n(f0(jSONObjectOptJSONObject7));
                                        routeRailwayItem.r(g0(jSONObjectOptJSONObject7));
                                    } else {
                                        routeRailwayItem = null;
                                    }
                                    busStep.l(routeRailwayItem);
                                }
                                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject2.optJSONObject("taxi");
                                if (jSONObjectOptJSONObject8 != null) {
                                    TaxiItem taxiItem = new TaxiItem();
                                    taxiItem.j(m(jSONObjectOptJSONObject8, "origin"));
                                    taxiItem.g(m(jSONObjectOptJSONObject8, "destination"));
                                    taxiItem.h(U(b(jSONObjectOptJSONObject8, "distance")));
                                    taxiItem.i(U(b(jSONObjectOptJSONObject8, "duration")));
                                    taxiItem.k(b(jSONObjectOptJSONObject8, "sname"));
                                    taxiItem.l(b(jSONObjectOptJSONObject8, "tname"));
                                    busStep.m(taxiItem);
                                }
                                if ((busStep.g() == null || busStep.g().g().size() == 0) && busStep.b().size() == 0 && busStep.e() == null && busStep.f() == null) {
                                    busStep = null;
                                }
                                if (busStep != null) {
                                    arrayList2.add(busStep);
                                    if (busStep.g() != null) {
                                        fA += busStep.g().a();
                                    }
                                    if (busStep.b() != null && busStep.b().size() > 0) {
                                        fJ = busStep.b().get(0).j() + fJ;
                                    }
                                }
                            }
                        }
                        busPath.o(arrayList2);
                        busPath.l(fJ);
                        busPath.p(fA);
                        arrayList.add(busPath);
                    }
                }
                i10++;
                jSONArray2 = jSONArray;
            }
        }
        return arrayList;
    }

    private static List<RailwayStationItem> e0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("via_stops")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(d0(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    private static void f(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    tmc.d(S(b(jSONObjectOptJSONObject, "distance")));
                    tmc.f(b(jSONObjectOptJSONObject, "status"));
                    tmc.e(v(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            driveStep.w(arrayList);
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    private static List<Railway> f0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("alters")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    Railway railway = new Railway();
                    railway.c(b(jSONObjectOptJSONObject, "id"));
                    railway.d(b(jSONObjectOptJSONObject, "name"));
                    arrayList.add(railway);
                }
            }
        }
        return arrayList;
    }

    private static void g(Path path, List<WalkStep> list) {
        List<LatLonPoint> listC = path.c();
        if (listC == null) {
            listC = new ArrayList<>();
        }
        for (WalkStep walkStep : list) {
            if (walkStep != null && walkStep.g() != null) {
                listC.addAll(walkStep.g());
            }
        }
        path.f(listC);
    }

    private static List<RailwaySpace> g0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("spaces")) != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new RailwaySpace(b(jSONObjectOptJSONObject, "code"), U(b(jSONObjectOptJSONObject, "cost"))));
                }
            }
        }
        return arrayList;
    }

    private static void h(RouteSearchCity routeSearchCity, JSONObject jSONObject) throws AMapException {
        if (jSONObject.has("districts")) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
                if (jSONArrayOptJSONArray == null) {
                    routeSearchCity.h(arrayList);
                    return;
                }
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    District district = new District();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        district.d(b(jSONObjectOptJSONObject, "name"));
                        district.c(b(jSONObjectOptJSONObject, "adcode"));
                        arrayList.add(district);
                    }
                }
                routeSearchCity.h(arrayList);
            } catch (JSONException e10) {
                d3.h(e10, "JSONHelper", "parseCrossDistricts");
                throw new AMapException("协议解析错误 - ProtocolException");
            }
        }
    }

    private static List<Photo> h0(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && jSONObject.has("photos")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photos");
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                Photo photo = new Photo();
                photo.c(b(jSONObjectOptJSONObject, "title"));
                photo.d(b(jSONObjectOptJSONObject, "url"));
                arrayList.add(photo);
            }
        }
        return arrayList;
    }

    private static void i(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.d(b(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.e(b(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.f(b(jSONObjectOptJSONObject, "adcode"));
                    h(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            truckStep.v(arrayList);
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    private static RoutePOIItem i0(JSONObject jSONObject) throws JSONException {
        RoutePOIItem routePOIItem = new RoutePOIItem();
        routePOIItem.h(b(jSONObject, "id"));
        routePOIItem.j(b(jSONObject, "name"));
        routePOIItem.i(m(jSONObject, "location"));
        routePOIItem.f(U(b(jSONObject, "distance")));
        routePOIItem.g(U(b(jSONObject, "duration")));
        return routePOIItem;
    }

    public static void j(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Crossroad crossroad = new Crossroad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                crossroad.i(b(jSONObjectOptJSONObject, "id"));
                crossroad.s(b(jSONObjectOptJSONObject, "direction"));
                crossroad.t(U(b(jSONObjectOptJSONObject, "distance")));
                crossroad.g(m(jSONObjectOptJSONObject, "location"));
                crossroad.u(b(jSONObjectOptJSONObject, "first_id"));
                crossroad.v(b(jSONObjectOptJSONObject, "first_name"));
                crossroad.w(b(jSONObjectOptJSONObject, "second_id"));
                crossroad.x(b(jSONObjectOptJSONObject, "second_name"));
                arrayList.add(crossroad);
            }
        }
        regeocodeAddress.A(arrayList);
    }

    private static RidePath j0(JSONObject jSONObject) throws AMapException {
        RidePath ridePath = new RidePath();
        if (jSONObject == null) {
            return null;
        }
        try {
            ridePath.d(U(b(jSONObject, "distance")));
            ridePath.e(Y(b(jSONObject, "duration")));
            if (jSONObject.has("steps")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("steps");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    return null;
                }
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    RideStep rideStep = new RideStep();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        rideStep.m(b(jSONObjectOptJSONObject, "instruction"));
                        rideStep.n(b(jSONObjectOptJSONObject, "orientation"));
                        rideStep.p(b(jSONObjectOptJSONObject, "road"));
                        rideStep.k(U(b(jSONObjectOptJSONObject, "distance")));
                        rideStep.l(U(b(jSONObjectOptJSONObject, "duration")));
                        rideStep.o(v(jSONObjectOptJSONObject, "polyline"));
                        rideStep.i(b(jSONObjectOptJSONObject, "action"));
                        rideStep.j(b(jSONObjectOptJSONObject, "assistant_action"));
                        arrayList.add(rideStep);
                    }
                }
                ridePath.h(arrayList);
                w(ridePath, arrayList);
            }
            return ridePath;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseRidePath");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void k(JSONArray jSONArray, ArrayList<DistrictItem> arrayList, DistrictItem districtItem) throws JSONException {
        String strOptString;
        if (jSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                DistrictItem districtItem2 = new DistrictItem();
                districtItem2.j(b(jSONObjectOptJSONObject, "citycode"));
                districtItem2.h(b(jSONObjectOptJSONObject, "adcode"));
                districtItem2.m(b(jSONObjectOptJSONObject, "name"));
                districtItem2.l(b(jSONObjectOptJSONObject, "level"));
                districtItem2.i(m(jSONObjectOptJSONObject, "center"));
                if (jSONObjectOptJSONObject.has("polyline") && (strOptString = jSONObjectOptJSONObject.optString("polyline")) != null && strOptString.length() > 0) {
                    districtItem2.k(strOptString.split("\\|"));
                }
                k(jSONObjectOptJSONObject.optJSONArray("districts"), new ArrayList(), districtItem2);
                arrayList.add(districtItem2);
            }
        }
        if (districtItem != null) {
            districtItem.n(arrayList);
        }
    }

    public static void l(JSONObject jSONObject, RegeocodeAddress regeocodeAddress) throws JSONException {
        regeocodeAddress.y(b(jSONObject, "country"));
        regeocodeAddress.z(b(jSONObject, "countrycode"));
        regeocodeAddress.F(b(jSONObject, "province"));
        regeocodeAddress.w(b(jSONObject, "city"));
        regeocodeAddress.x(b(jSONObject, "citycode"));
        regeocodeAddress.s(b(jSONObject, "adcode"));
        regeocodeAddress.B(b(jSONObject, "district"));
        regeocodeAddress.J(b(jSONObject, "township"));
        regeocodeAddress.D(b(jSONObject.optJSONObject("neighborhood"), "name"));
        regeocodeAddress.u(b(jSONObject.optJSONObject("building"), "name"));
        StreetNumber streetNumber = new StreetNumber();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("streetNumber");
        streetNumber.j(b(jSONObjectOptJSONObject, "street"));
        streetNumber.i(b(jSONObjectOptJSONObject, "number"));
        streetNumber.h(m(jSONObjectOptJSONObject, "location"));
        streetNumber.f(b(jSONObjectOptJSONObject, "direction"));
        streetNumber.g(U(b(jSONObjectOptJSONObject, "distance")));
        regeocodeAddress.H(streetNumber);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("businessAreas");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                BusinessArea businessArea = new BusinessArea();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject2 != null) {
                    businessArea.c(m(jSONObjectOptJSONObject2, "location"));
                    businessArea.d(b(jSONObjectOptJSONObject2, "name"));
                    arrayList.add(businessArea);
                }
            }
        }
        regeocodeAddress.v(arrayList);
        regeocodeAddress.I(b(jSONObject, "towncode"));
        if ((regeocodeAddress.e() == null || regeocodeAddress.e().length() <= 0) && N(regeocodeAddress.f())) {
            regeocodeAddress.w(regeocodeAddress.n());
        }
    }

    private static LatLonPoint m(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject != null && jSONObject.has(str)) {
            return R(jSONObject.optString(str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveRouteResult n(String str) throws AMapException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            DriveRouteResult driveRouteResult = new DriveRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            if (jSONObjectOptJSONObject != null) {
                driveRouteResult.c(m(jSONObjectOptJSONObject, "origin"));
                driveRouteResult.d(m(jSONObjectOptJSONObject, "destination"));
                driveRouteResult.j(U(b(jSONObjectOptJSONObject, "taxi_cost")));
                if (jSONObjectOptJSONObject.has("paths") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths")) != null) {
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < jSONArrayOptJSONArray.length()) {
                        DrivePath drivePath = new DrivePath();
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject2 != null) {
                            drivePath.d(U(b(jSONObjectOptJSONObject2, "distance")));
                            drivePath.e(Y(b(jSONObjectOptJSONObject2, "duration")));
                            drivePath.o(b(jSONObjectOptJSONObject2, "strategy"));
                            drivePath.q(U(b(jSONObjectOptJSONObject2, "tolls")));
                            drivePath.p(U(b(jSONObjectOptJSONObject2, "toll_distance")));
                            drivePath.r(S(b(jSONObjectOptJSONObject2, "traffic_lights")));
                            drivePath.m(S(b(jSONObjectOptJSONObject2, "restriction")));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                            if (jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                int i11 = 0;
                                while (i11 < jSONArrayOptJSONArray2.length()) {
                                    DriveStep driveStep = new DriveStep();
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i11);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        jSONArray2 = jSONArrayOptJSONArray;
                                        driveStep.r(b(jSONObjectOptJSONObject3, "instruction"));
                                        driveStep.s(b(jSONObjectOptJSONObject3, "orientation"));
                                        driveStep.u(b(jSONObjectOptJSONObject3, "road"));
                                        driveStep.p(U(b(jSONObjectOptJSONObject3, "distance")));
                                        driveStep.z(U(b(jSONObjectOptJSONObject3, "tolls")));
                                        driveStep.x(U(b(jSONObjectOptJSONObject3, "toll_distance")));
                                        driveStep.y(b(jSONObjectOptJSONObject3, "toll_road"));
                                        driveStep.q(U(b(jSONObjectOptJSONObject3, "duration")));
                                        driveStep.t(v(jSONObjectOptJSONObject3, "polyline"));
                                        driveStep.n(b(jSONObjectOptJSONObject3, "action"));
                                        driveStep.o(b(jSONObjectOptJSONObject3, "assistant_action"));
                                        p(driveStep, jSONObjectOptJSONObject3);
                                        f(driveStep, jSONObjectOptJSONObject3);
                                        arrayList2.add(driveStep);
                                    } else {
                                        jSONArray2 = jSONArrayOptJSONArray;
                                    }
                                    i11++;
                                    jSONArrayOptJSONArray = jSONArray2;
                                }
                                jSONArray = jSONArrayOptJSONArray;
                                drivePath.n(arrayList2);
                                q(drivePath, arrayList2);
                                arrayList.add(drivePath);
                            } else {
                                jSONArray = jSONArrayOptJSONArray;
                            }
                        }
                        i10++;
                        jSONArrayOptJSONArray = jSONArray;
                    }
                    driveRouteResult.i(arrayList);
                    return driveRouteResult;
                }
            }
            return driveRouteResult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseDriveRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        } catch (Throwable th) {
            d3.h(th, "JSONHelper", "parseDriveRouteThrowable");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<String> o(JSONObject jSONObject) throws JSONException {
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keywords");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i10));
            }
        }
        return arrayList;
    }

    private static void p(DriveStep driveStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cities");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                RouteSearchCity routeSearchCity = new RouteSearchCity();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    routeSearchCity.d(b(jSONObjectOptJSONObject, "name"));
                    routeSearchCity.e(b(jSONObjectOptJSONObject, "citycode"));
                    routeSearchCity.f(b(jSONObjectOptJSONObject, "adcode"));
                    h(routeSearchCity, jSONObjectOptJSONObject);
                    arrayList.add(routeSearchCity);
                }
            }
            driveStep.v(arrayList);
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseCrossCity");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    private static void q(Path path, List<DriveStep> list) {
        List<LatLonPoint> listC = path.c();
        if (listC == null) {
            listC = new ArrayList<>();
        }
        for (DriveStep driveStep : list) {
            if (driveStep != null && driveStep.g() != null) {
                listC.addAll(driveStep.g());
            }
        }
        path.f(listC);
    }

    private static void r(TruckStep truckStep, JSONObject jSONObject) throws AMapException {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tmcs");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                TMC tmc = new TMC();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    tmc.d(S(b(jSONObjectOptJSONObject, "distance")));
                    tmc.f(b(jSONObjectOptJSONObject, "status"));
                    tmc.e(v(jSONObjectOptJSONObject, "polyline"));
                    arrayList.add(tmc);
                }
            }
            truckStep.w(arrayList);
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseTMCs");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void s(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            RegeocodeRoad regeocodeRoad = new RegeocodeRoad();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                regeocodeRoad.h(b(jSONObjectOptJSONObject, "id"));
                regeocodeRoad.j(b(jSONObjectOptJSONObject, "name"));
                regeocodeRoad.i(m(jSONObjectOptJSONObject, "location"));
                regeocodeRoad.f(b(jSONObjectOptJSONObject, "direction"));
                regeocodeRoad.g(U(b(jSONObjectOptJSONObject, "distance")));
                arrayList.add(regeocodeRoad);
            }
        }
        regeocodeAddress.G(arrayList);
    }

    public static WalkRouteResult t(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("route")) {
                return null;
            }
            WalkRouteResult walkRouteResult = new WalkRouteResult();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("route");
            walkRouteResult.c(m(jSONObjectOptJSONObject, "origin"));
            walkRouteResult.d(m(jSONObjectOptJSONObject, "destination"));
            if (!jSONObjectOptJSONObject.has("paths")) {
                return walkRouteResult;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("paths");
            if (jSONArrayOptJSONArray == null) {
                walkRouteResult.g(arrayList);
                return walkRouteResult;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                WalkPath walkPath = new WalkPath();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject2 != null) {
                    walkPath.d(U(b(jSONObjectOptJSONObject2, "distance")));
                    walkPath.e(Y(b(jSONObjectOptJSONObject2, "duration")));
                    if (jSONObjectOptJSONObject2.has("steps")) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                                WalkStep walkStep = new WalkStep();
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i11);
                                if (jSONObjectOptJSONObject3 != null) {
                                    walkStep.m(b(jSONObjectOptJSONObject3, "instruction"));
                                    walkStep.n(b(jSONObjectOptJSONObject3, "orientation"));
                                    walkStep.p(b(jSONObjectOptJSONObject3, "road"));
                                    walkStep.k(U(b(jSONObjectOptJSONObject3, "distance")));
                                    walkStep.l(U(b(jSONObjectOptJSONObject3, "duration")));
                                    walkStep.o(v(jSONObjectOptJSONObject3, "polyline"));
                                    walkStep.i(b(jSONObjectOptJSONObject3, "action"));
                                    walkStep.j(b(jSONObjectOptJSONObject3, "assistant_action"));
                                    arrayList2.add(walkStep);
                                }
                            }
                            walkPath.h(arrayList2);
                            g(walkPath, arrayList2);
                            arrayList.add(walkPath);
                        }
                    } else {
                        arrayList.add(walkPath);
                    }
                }
            }
            walkRouteResult.g(arrayList);
            return walkRouteResult;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "parseWalkRoute");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static ArrayList<PoiItem> u(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(y(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    private static ArrayList<LatLonPoint> v(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.has(str)) {
            return P(jSONObject.optString(str));
        }
        return null;
    }

    private static void w(Path path, List<RideStep> list) {
        List<LatLonPoint> listC = path.c();
        if (listC == null) {
            listC = new ArrayList<>();
        }
        for (RideStep rideStep : list) {
            if (rideStep != null && rideStep.g() != null) {
                listC.addAll(rideStep.g());
            }
        }
        path.f(listC);
    }

    public static void x(JSONArray jSONArray, RegeocodeAddress regeocodeAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            AoiItem aoiItem = new AoiItem();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                aoiItem.h(b(jSONObjectOptJSONObject, "id"));
                aoiItem.j(b(jSONObjectOptJSONObject, "name"));
                aoiItem.f(b(jSONObjectOptJSONObject, "adcode"));
                aoiItem.i(m(jSONObjectOptJSONObject, "location"));
                aoiItem.g(Float.valueOf(U(b(jSONObjectOptJSONObject, "area"))));
                arrayList.add(aoiItem);
            }
        }
        regeocodeAddress.t(arrayList);
    }

    public static PoiItem y(JSONObject jSONObject) throws JSONException {
        int iS;
        String strB;
        String strB2;
        String strB3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        PoiItem poiItem = new PoiItem(b(jSONObject, "id"), m(jSONObject, "location"), b(jSONObject, "name"), b(jSONObject, "address"));
        poiItem.C(b(jSONObject, "adcode"));
        poiItem.U(b(jSONObject, "pname"));
        poiItem.G(b(jSONObject, "cityname"));
        poiItem.D(b(jSONObject, "adname"));
        poiItem.F(b(jSONObject, "citycode"));
        poiItem.T(b(jSONObject, "pcode"));
        poiItem.H(b(jSONObject, "direction"));
        if (jSONObject.has("distance")) {
            String strB4 = b(jSONObject, "distance");
            if (!D(strB4)) {
                try {
                    poiItem.I((int) Float.parseFloat(strB4));
                } catch (NumberFormatException e10) {
                    d3.h(e10, "JSONHelper", "parseBasePoi");
                } catch (Exception e11) {
                    d3.h(e11, "JSONHelper", "parseBasePoi");
                }
            }
        }
        poiItem.X(b(jSONObject, "tel"));
        poiItem.Z(b(jSONObject, "type"));
        poiItem.K(m(jSONObject, "entr_location"));
        poiItem.L(m(jSONObject, "exit_location"));
        poiItem.a0(b(jSONObject, "website"));
        poiItem.S(b(jSONObject, "postcode"));
        String strB5 = b(jSONObject, "business_area");
        if (D(strB5)) {
            strB5 = b(jSONObject, "businessarea");
        }
        poiItem.E(strB5);
        poiItem.J(b(jSONObject, "email"));
        String strB6 = b(jSONObject, "indoor_map");
        String strB7 = "";
        if (strB6 == null || strB6.equals("") || strB6.equals("0")) {
            poiItem.N(false);
        } else {
            poiItem.N(true);
        }
        poiItem.O(b(jSONObject, "parking_type"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject3 != null) {
                        arrayList.add(K(jSONObjectOptJSONObject3));
                    }
                }
            }
            poiItem.W(arrayList);
        }
        if (jSONObject.has("indoor_data") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("indoor_data")) != null && jSONObjectOptJSONObject2.has("cpid") && jSONObjectOptJSONObject2.has("floor")) {
            strB2 = b(jSONObjectOptJSONObject2, "cpid");
            iS = S(b(jSONObjectOptJSONObject2, "floor"));
            strB = b(jSONObjectOptJSONObject2, "truefloor");
        } else {
            iS = 0;
            strB = "";
            strB2 = strB;
        }
        poiItem.M(new IndoorData(strB2, iS, strB));
        if (!jSONObject.has("biz_ext") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("biz_ext")) == null) {
            strB3 = "";
        } else {
            strB7 = b(jSONObjectOptJSONObject, "open_time");
            strB3 = b(jSONObjectOptJSONObject, "rating");
        }
        poiItem.R(new PoiItemExtension(strB7, strB3));
        poiItem.Y(b(jSONObject, "typecode"));
        poiItem.V(b(jSONObject, "shopid"));
        List<Photo> listH0 = h0(jSONObject.optJSONObject("deep_info"));
        if (((ArrayList) listH0).size() == 0) {
            listH0 = h0(jSONObject);
        }
        poiItem.P(listH0);
        return poiItem;
    }

    public static LocalWeatherLive z(String str) throws AMapException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("lives")) {
                return null;
            }
            LocalWeatherLive localWeatherLive = new LocalWeatherLive();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("lives");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                localWeatherLive.j(b(jSONObjectOptJSONObject, "adcode"));
                localWeatherLive.m(b(jSONObjectOptJSONObject, "province"));
                localWeatherLive.k(b(jSONObjectOptJSONObject, "city"));
                localWeatherLive.p(b(jSONObjectOptJSONObject, "weather"));
                localWeatherLive.o(b(jSONObjectOptJSONObject, "temperature"));
                localWeatherLive.q(b(jSONObjectOptJSONObject, "winddirection"));
                localWeatherLive.r(b(jSONObjectOptJSONObject, "windpower"));
                localWeatherLive.l(b(jSONObjectOptJSONObject, "humidity"));
                localWeatherLive.n(b(jSONObjectOptJSONObject, "reporttime"));
            }
            return localWeatherLive;
        } catch (JSONException e10) {
            d3.h(e10, "JSONHelper", "WeatherForecastResult");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }
}