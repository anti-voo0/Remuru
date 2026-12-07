package com.amap.api.col.s;

import com.amap.api.col.s.t0;

/* JADX INFO: compiled from: ConfigableConst.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f70967a = {"com.amap.api.services", "com.amap.api.search.admic"};

    public static t0 a(boolean z10) {
        try {
            t0.a aVar = new t0.a("sea", "7.9.0", "AMAP SDK Android Search 7.9.0");
            aVar.c(f70967a);
            aVar.b(z10);
            aVar.a("7.9.0");
            return aVar.d();
        } catch (bh e10) {
            d3.h(e10, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }

    public static String b() {
        return com.amap.api.services.core.b.c().e() == 1 ? "http://restsdk.amap.com/v3" : "https://restsdk.amap.com/v3";
    }

    public static String c() {
        return com.amap.api.services.core.b.c().e() == 1 ? "http://restsdk.amap.com/v4" : "https://restsdk.amap.com/v4";
    }

    public static String d() {
        return com.amap.api.services.core.b.c().e() == 1 ? "http://yuntuapi.amap.com" : "https://yuntuapi.amap.com";
    }

    public static String e() {
        return com.amap.api.services.core.b.c().e() == 1 ? "http://restsdk.amap.com/rest/me/cpoint" : "https://restsdk.amap.com/rest/me/cpoint";
    }

    public static String f() {
        return com.amap.api.services.core.b.c().e() == 1 ? "http://m5.amap.com/ws/mapapi/shortaddress/transform" : "https://m5.amap.com/ws/mapapi/shortaddress/transform";
    }
}