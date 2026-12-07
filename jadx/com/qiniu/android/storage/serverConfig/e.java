package com.qiniu.android.storage.serverConfig;

import com.qiniu.android.utils.d;
import com.qiniu.android.utils.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerUserConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f94250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f94252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f94253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f94254e;

    public e(JSONObject jSONObject) {
        this.f94251b = 10L;
        if (jSONObject == null) {
            return;
        }
        this.f94254e = jSONObject;
        this.f94251b = jSONObject.optLong("ttl", 300L);
        if (jSONObject.opt("timestamp") != null) {
            this.f94250a = jSONObject.optLong("timestamp");
        }
        if (this.f94250a == 0) {
            long jB = z.b();
            this.f94250a = jB;
            try {
                jSONObject.putOpt("timestamp", Long.valueOf(jB));
            } catch (JSONException unused) {
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("http3");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.opt("enabled") != null) {
            this.f94252c = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("enabled"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("network_check");
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.opt("enabled") == null) {
            return;
        }
        this.f94253d = Boolean.valueOf(jSONObjectOptJSONObject2.optBoolean("enabled"));
    }

    @Override // com.qiniu.android.utils.d.c
    public JSONObject a() {
        return this.f94254e;
    }

    public Boolean b() {
        return this.f94252c;
    }

    public JSONObject c() {
        return a();
    }

    public Boolean d() {
        return this.f94253d;
    }

    public boolean e() {
        return z.b() < this.f94250a + this.f94251b;
    }
}