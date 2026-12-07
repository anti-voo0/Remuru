package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.e;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeAddress;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeocodingHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i3 extends c0<com.amap.api.services.geocoder.a, ArrayList<GeocodeAddress>> {
    public i3(Context context, com.amap.api.services.geocoder.a aVar) {
        super(context, aVar);
    }

    private static ArrayList<GeocodeAddress> N(String str) throws AMapException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("count") && jSONObject.getInt("count") > 0) {
                return k3.F(jSONObject);
            }
        } catch (JSONException e10) {
            d3.h(e10, "GeocodingHandler", "paseJSONJSONException");
        } catch (Exception e11) {
            d3.h(e11, "GeocodingHandler", "paseJSONException");
        }
        return arrayList;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return N(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("output=json&address=");
        stringBuffer.append(c0.h(((com.amap.api.services.geocoder.a) this.f70897n).c()));
        String strA = ((com.amap.api.services.geocoder.a) this.f70897n).a();
        if (!k3.D(strA)) {
            String strH = c0.h(strA);
            stringBuffer.append("&city=");
            stringBuffer.append(strH);
        }
        if (!k3.D(((com.amap.api.services.geocoder.a) this.f70897n).b())) {
            stringBuffer.append("&country=");
            stringBuffer.append(c0.h(((com.amap.api.services.geocoder.a) this.f70897n).b()));
        }
        stringBuffer.append("&key=" + k0.i(this.f70900q));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.a
    protected final e.b I() {
        e.b bVar = new e.b();
        bVar.f70986a = q() + G() + "language=" + com.amap.api.services.core.b.c().d();
        return bVar;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/geocode/geo?");
    }
}