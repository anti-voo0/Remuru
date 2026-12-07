package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.e;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PoiSearchIdHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s3 extends r3<String, PoiItem> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b.C0719b f71439t;

    public s3(Context context, String str, b.C0719b c0719b) {
        super(context, str);
        this.f71439t = c0719b;
    }

    private static PoiItem O(String str) throws AMapException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("pois");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return null;
            }
            return k3.y(jSONObjectOptJSONObject);
        } catch (JSONException e10) {
            d3.h(e10, "PoiSearchIdHandler", "paseJSONJSONException");
            return null;
        } catch (Exception e11) {
            d3.h(e11, "PoiSearchIdHandler", "paseJSONException");
            return null;
        }
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    public final /* synthetic */ Object E(String str) throws AMapException {
        return O(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuilder sb2 = new StringBuilder("id=");
        sb2.append((String) this.f70897n);
        sb2.append("&output=json");
        b.C0719b c0719b = this.f71439t;
        if (c0719b == null || r3.N(c0719b.f())) {
            sb2.append("&extensions=base");
        } else {
            sb2.append("&extensions=");
            sb2.append(this.f71439t.f());
        }
        sb2.append("&children=1");
        sb2.append("&key=" + k0.i(this.f70900q));
        return sb2.toString();
    }

    @Override // com.amap.api.col.s.a
    protected final e.b I() {
        e.b bVar = new e.b();
        bVar.f70986a = q() + G() + "language=" + com.amap.api.services.core.b.c().d();
        return bVar;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/place/detail?");
    }
}