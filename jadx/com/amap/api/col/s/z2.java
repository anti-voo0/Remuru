package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z2<T, V> extends c0<T, V> {
    public z2(Context context, T t10) {
        super(context, t10);
        this.f70896m = false;
    }

    protected static JSONArray N(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optJSONArray("list");
        }
        return null;
    }

    protected static void O(CloudItem cloudItem, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, String> map = new HashMap<>();
        if (itKeys == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                map.put(next.toString(), jSONObject.optString(next.toString()));
            }
        }
        cloudItem.k(map);
    }

    protected static CloudItemDetail P(JSONObject jSONObject) throws JSONException {
        String strOptString;
        CloudItemDetail cloudItemDetail = new CloudItemDetail(k3.b(jSONObject, "id"), new LatLonPoint(jSONObject.optDouble("point_y"), jSONObject.optDouble("point_x")), k3.b(jSONObject, "title"), k3.b(jSONObject, "address"));
        cloudItemDetail.j(k3.b(jSONObject, "gmt_create"));
        cloudItemDetail.m(k3.b(jSONObject, "gmt_modified"));
        if (jSONObject.has("_distance") && (strOptString = jSONObject.optString("_distance")) != null && !strOptString.equals("") && !strOptString.equals("[]")) {
            cloudItemDetail.l(Integer.parseInt(strOptString));
        }
        return cloudItemDetail;
    }

    @Override // com.amap.api.col.s.a
    protected final V F(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e10) {
            d3.h(e10, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        d3.k(str);
        return E(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a, com.amap.api.col.s.b2
    public final Map<String, String> o() {
        HashMap mapA = b0.a("Content-Type", "application/x-www-form-urlencoded", "Accept-Encoding", "gzip");
        mapA.put("User-Agent", "AMAP SDK Android Search 7.9.0");
        mapA.put("X-INFO", n0.b(this.f70900q));
        mapA.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "7.9.0", "cloud"));
        mapA.put("logversion", "2.1");
        return mapA;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.b2
    public final byte[] p() {
        return null;
    }
}