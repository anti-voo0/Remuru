package com.loc;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BaseAAIDRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public class ag extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f91517k;

    public ag(Context context) {
        this.f91517k = context;
        a(5000);
        b(5000);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap mapA = com.amap.api.col.s.b0.a("Content-Type", "application/json", "Accept-Encoding", "gzip");
        mapA.put("User-Agent", "AMAP SDK Android core 4.3.13");
        mapA.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.13", "core"));
        mapA.put("logversion", "2.1");
        return mapA;
    }

    @Override // com.loc.bu
    public final String b() {
        return r.a().b() ? "https://restapi.amap.com/rest/aaid/get" : "http://restapi.amap.com/rest/aaid/get";
    }

    @Override // com.loc.bu
    public final String c_() {
        return "core";
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        HashMap map = new HashMap();
        map.put("key", m.f(this.f91517k));
        String strA = o.a();
        String strA2 = o.a(this.f91517k, strA, y.b(map));
        map.put("ts", strA);
        map.put("scode", strA2);
        return map;
    }
}