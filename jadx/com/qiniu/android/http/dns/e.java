package com.qiniu.android.http.dns;

import com.qiniu.android.utils.z;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DnsNetworkAddress.java */
/* JADX INFO: loaded from: classes5.dex */
class e implements k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f93708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f93709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f93710e;

    e(String str, String str2, Long l10, String str3, Long l11) {
        this.f93706a = str;
        this.f93707b = str2;
        this.f93708c = l10;
        this.f93709d = str3;
        this.f93710e = l11;
    }

    static e f(JSONObject jSONObject) throws JSONException {
        String string;
        String string2;
        Long lValueOf;
        Long lValueOf2;
        String string3 = null;
        try {
            string = jSONObject.getString("hostValue");
        } catch (JSONException unused) {
            string = null;
        }
        try {
            string2 = jSONObject.getString("ipValue");
        } catch (JSONException unused2) {
            string2 = null;
        }
        try {
            lValueOf = Long.valueOf(jSONObject.getLong("ttlValue"));
        } catch (JSONException unused3) {
            lValueOf = null;
        }
        try {
            lValueOf2 = Long.valueOf(jSONObject.getLong("timestampValue"));
        } catch (JSONException unused4) {
            lValueOf2 = null;
        }
        try {
            string3 = jSONObject.getString("sourceValue");
        } catch (JSONException unused5) {
        }
        return new e(string, string2, lValueOf, string3, lValueOf2);
    }

    @Override // com.qiniu.android.http.dns.k
    public Long a() {
        return this.f93710e;
    }

    @Override // com.qiniu.android.http.dns.k
    public String b() {
        return this.f93706a;
    }

    @Override // com.qiniu.android.http.dns.k
    public String c() {
        return this.f93707b;
    }

    @Override // com.qiniu.android.http.dns.k
    public String d() {
        return this.f93709d;
    }

    @Override // com.qiniu.android.http.dns.k
    public Long e() {
        return this.f93708c;
    }

    boolean g() {
        String str;
        if (this.f93710e != null && (str = this.f93707b) != null && str.length() != 0) {
            if (z.c() / 1000 < this.f93710e.longValue() + ((long) com.qiniu.android.storage.g.d().f94126e)) {
                return true;
            }
        }
        return false;
    }

    boolean h() {
        String str;
        if (this.f93710e != null && this.f93708c != null && (str = this.f93707b) != null && str.length() != 0) {
            if (z.c() / 1000 > this.f93710e.longValue() + ((long) this.f93708c.intValue())) {
                return true;
            }
        }
        return false;
    }

    JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hostValue", this.f93706a);
        } catch (JSONException unused) {
        }
        try {
            jSONObject.put("ipValue", this.f93707b);
        } catch (JSONException unused2) {
        }
        try {
            jSONObject.put("ttlValue", this.f93708c);
        } catch (JSONException unused3) {
        }
        try {
            jSONObject.put("timestampValue", this.f93710e);
        } catch (JSONException unused4) {
        }
        try {
            jSONObject.put("sourceValue", this.f93709d);
        } catch (JSONException unused5) {
        }
        return jSONObject;
    }
}