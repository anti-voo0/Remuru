package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.b;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudSearchKeywordsHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b3 extends z2<b.C0715b, com.amap.api.services.cloud.a> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f70948t;

    public b3(Context context, b.C0715b c0715b) {
        super(context, c0715b);
        this.f70948t = 0;
    }

    private String J() {
        return ((b.C0715b) this.f70897n).j() != null ? ((b.C0715b) this.f70897n).j().toString() : "";
    }

    private static String M(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (str != null) {
                str = str.replace("&&", "%26%26");
            }
            String[] strArrSplit = str.split("&");
            Arrays.sort(strArrSplit);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str2 : strArrSplit) {
                stringBuffer.append(str2);
                stringBuffer.append("&");
            }
            String string = stringBuffer.toString();
            if (string != null) {
                string = string.replace("%26%26", "&&");
            }
            return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
        } catch (Throwable th) {
            f1.e(th, "ut", "sPa");
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public com.amap.api.services.cloud.a E(String str) throws AMapException {
        ArrayList<CloudItem> arrayListR = null;
        if (str == null || str.equals("")) {
            b.C0715b c0715b = (b.C0715b) this.f70897n;
            return com.amap.api.services.cloud.a.a(c0715b, this.f70948t, c0715b.d(), ((b.C0715b) this.f70897n).h(), null);
        }
        try {
            arrayListR = R(new JSONObject(str));
        } catch (JSONException e10) {
            e10.printStackTrace();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        b.C0715b c0715b2 = (b.C0715b) this.f70897n;
        return com.amap.api.services.cloud.a.a(c0715b2, this.f70948t, c0715b2.d(), ((b.C0715b) this.f70897n).h(), arrayListR);
    }

    private ArrayList<CloudItem> R(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        ArrayList<CloudItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayN = z2.N(jSONObject);
        if (jSONArrayN != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            this.f70948t = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("info")) == null) ? 0 : jSONObjectOptJSONObject.optInt("count");
            for (int i10 = 0; i10 < jSONArrayN.length(); i10++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayN.optJSONObject(i10);
                CloudItemDetail cloudItemDetailP = z2.P(jSONObjectOptJSONObject3);
                z2.O(cloudItemDetailP, jSONObjectOptJSONObject3);
                arrayList.add(cloudItemDetailP);
            }
        }
        return arrayList;
    }

    private static String c(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        return sb2.toString();
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        return null;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a, com.amap.api.col.s.b2
    public final Map<String, String> n() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", k0.i(this.f70900q));
        hashtable.put("output", "json");
        if (((b.C0715b) this.f70897n).d() != null) {
            if (((b.C0715b) this.f70897n).d().h().equals("Bound")) {
                hashtable.put("center", d3.a(((b.C0715b) this.f70897n).d().c().c()) + "," + d3.a(((b.C0715b) this.f70897n).d().c().b()));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((b.C0715b) this.f70897n).d().g());
                hashtable.put("radius", sb2.toString());
            } else if (((b.C0715b) this.f70897n).d().h().equals("Rectangle")) {
                LatLonPoint latLonPointE = ((b.C0715b) this.f70897n).d().e();
                LatLonPoint latLonPointI = ((b.C0715b) this.f70897n).d().i();
                double dA = d3.a(latLonPointE.b());
                double dA2 = d3.a(latLonPointE.c());
                double dA3 = d3.a(latLonPointI.b());
                hashtable.put("polygon", dA2 + "," + dA + ";" + d3.a(latLonPointI.c()) + "," + dA3);
            } else if (((b.C0715b) this.f70897n).d().h().equals("Polygon")) {
                List<LatLonPoint> listF = ((b.C0715b) this.f70897n).d().f();
                if (listF != null && listF.size() > 0) {
                    hashtable.put("polygon", d3.f(listF, ";"));
                }
            } else if (((b.C0715b) this.f70897n).d().h().equals("Local")) {
                hashtable.put("city", ((b.C0715b) this.f70897n).d().d());
            }
        }
        hashtable.put("layerId", ((b.C0715b) this.f70897n).k());
        if (!d3.i(J())) {
            hashtable.put("sortrule", J());
        }
        StringBuffer stringBuffer = new StringBuffer();
        String strF = ((b.C0715b) this.f70897n).f();
        String strE = ((b.C0715b) this.f70897n).e();
        stringBuffer.append(strF);
        if (!d3.i(strF) && !d3.i(strE)) {
            stringBuffer.append("&&");
        }
        stringBuffer.append(strE);
        String string = stringBuffer.toString();
        if (!d3.i(string)) {
            hashtable.put("filter", string);
        }
        String strI = ((b.C0715b) this.f70897n).i();
        if (strI == null || "".equals(strI)) {
            hashtable.put("keywords", "");
        } else {
            hashtable.put("keywords", strI);
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((b.C0715b) this.f70897n).h());
        hashtable.put("pageSize", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(((b.C0715b) this.f70897n).g());
        hashtable.put("pageNum", sb4.toString());
        String strA = n0.a();
        String strC = n0.c(this.f70900q, strA, M(c(hashtable)));
        hashtable.put("ts", strA);
        hashtable.put("scode", strC);
        return hashtable;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        String strConcat = c3.e().concat("/datasearch");
        String strH = ((b.C0715b) this.f70897n).d().h();
        return strH.equals("Bound") ? androidx.camera.core.k.a(strConcat, "/around") : (strH.equals("Polygon") || strH.equals("Rectangle")) ? androidx.camera.core.k.a(strConcat, "/polygon") : strH.equals("Local") ? androidx.camera.core.k.a(strConcat, "/local") : strConcat;
    }
}