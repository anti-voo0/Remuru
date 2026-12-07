package com.loc;

import android.content.Context;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrivacyUploadRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ay extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f91629a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f91630b = null;

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap mapA = com.amap.api.col.s.b0.a("Content-Type", "application/x-www-form-urlencoded", "Accept-Encoding", "gzip");
        mapA.put("User-Agent", "AMAP SDK Android core 4.3.13");
        mapA.put("X-INFO", o.a(this.f91630b));
        mapA.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.13", "core"));
        mapA.put("logversion", "2.1");
        return mapA;
    }

    @Override // com.loc.bu
    public final String b() {
        return r.a().b() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // com.loc.bu
    public final String c_() {
        return "core";
    }

    @Override // com.loc.bu
    public final byte[] d() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.f91629a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + "=" + URLEncoder.encode(this.f91629a.get(next).toString(), "utf-8") + "&");
                }
            }
            stringBuffer.append("output=json");
            String strF = m.f(this.f91630b);
            stringBuffer.append("&key=".concat(String.valueOf(strF)));
            String strA = o.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + o.a(this.f91630b, strA, "key=".concat(String.valueOf(strF))));
            return stringBuffer.toString().getBytes("utf-8");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return null;
    }
}