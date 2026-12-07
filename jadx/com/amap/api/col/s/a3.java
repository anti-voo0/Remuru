package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudSearchIdHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a3 extends z2<b, CloudItemDetail> {
    public a3(Context context, b bVar) {
        super(context, bVar);
    }

    private static CloudItemDetail Q(String str) throws AMapException {
        if (str != null && !str.equals("")) {
            try {
                JSONArray jSONArrayN = z2.N(new JSONObject(str));
                if (jSONArrayN != null && jSONArrayN.length() > 0) {
                    JSONObject jSONObject = jSONArrayN.getJSONObject(0);
                    CloudItemDetail cloudItemDetailP = z2.P(jSONObject);
                    z2.O(cloudItemDetailP, jSONObject);
                    return cloudItemDetailP;
                }
                return null;
            } catch (JSONException e10) {
                e10.printStackTrace();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    public final /* synthetic */ Object E(String str) throws AMapException {
        return Q(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        return null;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a, com.amap.api.col.s.b2
    public final Map<String, String> n() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", k0.i(this.f70900q));
        hashtable.put("layerId", ((b) this.f70897n).f70914a);
        hashtable.put("output", "json");
        hashtable.put("id", ((b) this.f70897n).f70915b);
        String strA = n0.a();
        String strC = n0.c(this.f70900q, strA, u0.s(hashtable));
        hashtable.put("ts", strA);
        hashtable.put("scode", strC);
        return hashtable;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.e().concat("/datasearch/id");
    }
}