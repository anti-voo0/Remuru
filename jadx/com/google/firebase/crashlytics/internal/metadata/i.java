package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.model.g0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RolloutAssignment.java */
/* JADX INFO: loaded from: classes5.dex */
@m6.a
@r5.c
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f88725a = 256;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.firebase.encoders.a f88726b;

    static {
        com.google.firebase.encoders.json.e eVar = new com.google.firebase.encoders.json.e();
        a.f88673b.a(eVar);
        f88726b = eVar.j();
    }

    static i a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static i b(String str, String str2, String str3, String str4, long j10) {
        return new b(str, str2, i(str3), str4, j10);
    }

    private static String i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract long f();

    public abstract String g();

    public g0.f.d.e h() {
        g0.f.d.e.a aVarA = g0.f.d.e.a();
        g0.f.d.e.b.a aVarA2 = g0.f.d.e.b.a();
        aVarA2.c(g());
        aVarA2.b(e());
        aVarA.d(aVarA2.a());
        aVarA.b(c());
        aVarA.c(d());
        aVarA.e(f());
        return aVarA.a();
    }
}