package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.s.e;
import com.amap.api.col.s.g;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.RegeocodeAddress;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReverseGeocodingHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c0<com.amap.api.services.geocoder.d, RegeocodeAddress> {
    public i(Context context, com.amap.api.services.geocoder.d dVar) {
        super(context, dVar);
    }

    private String N(boolean z10) {
        StringBuilder sb2 = new StringBuilder("output=json&location=");
        if (z10) {
            sb2.append(d3.a(((com.amap.api.services.geocoder.d) this.f70897n).e().c()));
            sb2.append(",");
            sb2.append(d3.a(((com.amap.api.services.geocoder.d) this.f70897n).e().b()));
        }
        if (!TextUtils.isEmpty(((com.amap.api.services.geocoder.d) this.f70897n).d())) {
            sb2.append("&poitype=");
            sb2.append(((com.amap.api.services.geocoder.d) this.f70897n).d());
        }
        if (!TextUtils.isEmpty(((com.amap.api.services.geocoder.d) this.f70897n).c())) {
            sb2.append("&mode=");
            sb2.append(((com.amap.api.services.geocoder.d) this.f70897n).c());
        }
        if (TextUtils.isEmpty(((com.amap.api.services.geocoder.d) this.f70897n).a())) {
            sb2.append("&extensions=base");
        } else {
            sb2.append("&extensions=");
            sb2.append(((com.amap.api.services.geocoder.d) this.f70897n).a());
        }
        sb2.append("&radius=");
        sb2.append((int) ((com.amap.api.services.geocoder.d) this.f70897n).f());
        sb2.append("&coordsys=");
        sb2.append(((com.amap.api.services.geocoder.d) this.f70897n).b());
        sb2.append("&key=");
        sb2.append(k0.i(this.f70900q));
        return sb2.toString();
    }

    private static RegeocodeAddress O(String str) throws AMapException {
        RegeocodeAddress regeocodeAddress = new RegeocodeAddress();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            if (jSONObjectOptJSONObject != null) {
                regeocodeAddress.C(k3.b(jSONObjectOptJSONObject, "formatted_address"));
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
                if (jSONObjectOptJSONObject2 != null) {
                    k3.l(jSONObjectOptJSONObject2, regeocodeAddress);
                }
                regeocodeAddress.E(k3.u(jSONObjectOptJSONObject));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("roads");
                if (jSONArrayOptJSONArray != null) {
                    k3.s(jSONArrayOptJSONArray, regeocodeAddress);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("roadinters");
                if (jSONArrayOptJSONArray2 != null) {
                    k3.j(jSONArrayOptJSONArray2, regeocodeAddress);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("aois");
                if (jSONArrayOptJSONArray3 != null) {
                    k3.x(jSONArrayOptJSONArray3, regeocodeAddress);
                    return regeocodeAddress;
                }
            }
        } catch (JSONException e10) {
            d3.h(e10, "ReverseGeocodingHandler", "paseJSON");
        }
        return regeocodeAddress;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return O(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        return N(true);
    }

    @Override // com.amap.api.col.s.a
    protected final e.b I() {
        f fVarC = e.b().c("regeo");
        g gVar = fVarC == null ? null : (g) fVarC;
        double dJ = gVar != null ? gVar.j() : 0.0d;
        e.b bVar = new e.b();
        bVar.f70986a = q() + N(false) + "language=" + com.amap.api.services.core.b.c().d();
        Object obj = this.f70897n;
        if (obj != null && ((com.amap.api.services.geocoder.d) obj).e() != null) {
            bVar.f70987b = new g.a(((com.amap.api.services.geocoder.d) this.f70897n).e().b(), ((com.amap.api.services.geocoder.d) this.f70897n).e().c(), dJ);
        }
        return bVar;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/geocode/regeo?");
    }
}