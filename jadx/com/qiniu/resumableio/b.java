package com.qiniu.resumableio;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PutRet.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f94517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f94518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f94519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f94520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f94521e = 0;

    public b() {
    }

    public boolean a() {
        return this.f94517a == null || this.f94521e == 0;
    }

    public b b(JSONObject jSONObject) {
        this.f94517a = jSONObject.optString("ctx", "");
        this.f94518b = jSONObject.optString("host", "");
        this.f94519c = Long.valueOf(jSONObject.optString("crc32", "0")).longValue();
        this.f94520d = jSONObject.optString("checksum", "");
        this.f94521e = jSONObject.optInt("offset", 0);
        return this;
    }

    public JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("crc32", this.f94519c);
        jSONObject.put("checksum", this.f94520d);
        jSONObject.put("offset", this.f94521e);
        jSONObject.put("host", this.f94518b);
        jSONObject.put("ctx", this.f94517a);
        return jSONObject;
    }

    public b(JSONObject jSONObject) {
        b(jSONObject);
    }
}