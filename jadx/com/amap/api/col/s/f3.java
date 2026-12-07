package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearchQuery;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DistrictServerHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f3 extends c0<DistrictSearchQuery, DistrictResult> {
    public f3(Context context, DistrictSearchQuery districtSearchQuery) {
        super(context, districtSearchQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public DistrictResult E(String str) throws AMapException {
        ArrayList arrayList = new ArrayList();
        DistrictResult districtResult = new DistrictResult((DistrictSearchQuery) this.f70897n, arrayList);
        try {
            JSONObject jSONObject = new JSONObject(str);
            districtResult.g(jSONObject.optInt("count"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
            if (jSONArrayOptJSONArray != null) {
                k3.k(jSONArrayOptJSONArray, arrayList, null);
                return districtResult;
            }
        } catch (JSONException e10) {
            d3.h(e10, "DistrictServerHandler", "paseJSONJSONException");
        } catch (Exception e11) {
            d3.h(e11, "DistrictServerHandler", "paseJSONException");
        }
        return districtResult;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("output=json&page=");
        stringBuffer.append(((DistrictSearchQuery) this.f70897n).f());
        stringBuffer.append("&offset=");
        stringBuffer.append(((DistrictSearchQuery) this.f70897n).g());
        if (((DistrictSearchQuery) this.f70897n).i()) {
            stringBuffer.append("&extensions=all");
        } else {
            stringBuffer.append("&extensions=base");
        }
        if (((DistrictSearchQuery) this.f70897n).a()) {
            String strH = c0.h(((DistrictSearchQuery) this.f70897n).d());
            stringBuffer.append("&keywords=");
            stringBuffer.append(strH);
        }
        stringBuffer.append("&key=" + k0.i(this.f70900q));
        stringBuffer.append("&subdistrict=" + String.valueOf(((DistrictSearchQuery) this.f70897n).h()));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/config/district?");
    }
}