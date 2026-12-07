package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.nearby.b;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NearbySearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p3 extends c0<b.c, com.amap.api.services.nearby.d> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Context f71385t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.c f71386u;

    public p3(Context context, b.c cVar) {
        super(context, cVar);
        this.f71385t = context;
        this.f71386u = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public com.amap.api.services.nearby.d E(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean z10 = true;
            if (this.f71386u.e() != 1) {
                z10 = false;
            }
            ArrayList<com.amap.api.services.nearby.a> arrayListD = k3.d(jSONObject, z10);
            com.amap.api.services.nearby.d dVar = new com.amap.api.services.nearby.d();
            dVar.c(arrayListD);
            return dVar;
        } catch (JSONException e10) {
            d3.h(e10, "NearbySearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f71385t));
        LatLonPoint latLonPointA = this.f71386u.a();
        if (latLonPointA != null) {
            stringBuffer.append("&center=");
            stringBuffer.append(latLonPointA.c());
            stringBuffer.append(",");
            stringBuffer.append(latLonPointA.b());
        }
        stringBuffer.append("&radius=");
        stringBuffer.append(this.f71386u.c());
        stringBuffer.append("&limit=30&searchtype=");
        stringBuffer.append(this.f71386u.e());
        stringBuffer.append("&timerange=");
        stringBuffer.append(this.f71386u.d());
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.d().concat("/nearby/around");
    }
}