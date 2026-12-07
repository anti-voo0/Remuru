package com.loc;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: HistoryLocation.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f92299a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f92300b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f92301c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f92302d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f92303e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f92304f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f92305g = 63;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f92306h = 0;

    public final String a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("time", this.f92302d);
            jSONObject.put("lon", this.f92301c);
            jSONObject.put("lat", this.f92300b);
            jSONObject.put("radius", this.f92303e);
            jSONObject.put("locationType", this.f92299a);
            jSONObject.put("reType", this.f92305g);
            jSONObject.put("reSubType", this.f92306h);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fe.class == obj.getClass()) {
            fe feVar = (fe) obj;
            if (this.f92299a == feVar.f92299a && Double.compare(feVar.f92300b, this.f92300b) == 0 && Double.compare(feVar.f92301c, this.f92301c) == 0 && this.f92302d == feVar.f92302d && this.f92303e == feVar.f92303e && this.f92304f == feVar.f92304f && this.f92305g == feVar.f92305g && this.f92306h == feVar.f92306h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f92299a), Double.valueOf(this.f92300b), Double.valueOf(this.f92301c), Long.valueOf(this.f92302d), Integer.valueOf(this.f92303e), Integer.valueOf(this.f92304f), Integer.valueOf(this.f92305g), Integer.valueOf(this.f92306h));
    }

    public final void a(JSONObject jSONObject) {
        try {
            this.f92300b = jSONObject.optDouble("lat", this.f92300b);
            this.f92301c = jSONObject.optDouble("lon", this.f92301c);
            this.f92299a = jSONObject.optInt("locationType", this.f92299a);
            this.f92305g = jSONObject.optInt("reType", this.f92305g);
            this.f92306h = jSONObject.optInt("reSubType", this.f92306h);
            this.f92303e = jSONObject.optInt("radius", this.f92303e);
            this.f92302d = jSONObject.optLong("time", this.f92302d);
        } catch (Throwable th) {
            fv.a(th, "CoreUtil", "transformLocation");
        }
    }
}