package com.qiniu.resumableio;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PutExtra.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f94512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b[] f94513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f94514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1031a f94515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f94516e;

    /* JADX INFO: renamed from: com.qiniu.resumableio.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PutExtra.java */
    public interface InterfaceC1031a {
        void a(a aVar);
    }

    public a() {
    }

    public boolean a() {
        long j10 = 0;
        if (this.f94516e <= 0) {
            return false;
        }
        for (b bVar : this.f94513b) {
            j10 += (long) bVar.f94521e;
        }
        return j10 >= this.f94516e;
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (b bVar : this.f94513b) {
            jSONArray.put(bVar.c());
        }
        jSONObject.put("processes", jSONArray);
        jSONObject.put("mimeType", this.f94514c);
        if (this.f94512a != null) {
            jSONObject.put("params", new JSONObject(this.f94512a));
        }
        return jSONObject;
    }

    public a(JSONObject jSONObject) {
        this.f94514c = jSONObject.optString("mimeType", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("processes");
        this.f94513b = new b[jSONArrayOptJSONArray.length()];
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            this.f94513b[i10] = new b(jSONArrayOptJSONArray.optJSONObject(i10));
        }
        this.f94512a = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f94512a.put(next, jSONObjectOptJSONObject.optString(next));
        }
    }
}