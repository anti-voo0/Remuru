package com.amap.api.col.s;

/* JADX INFO: compiled from: RequestCacheConfig.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f70968a;

    public static synchronized void a() {
        if (!f70968a) {
            e.b().g("regeo", new g("/geocode/regeo"));
            e.b().g("placeAround", new g("/place/around"));
            e.b().g("placeText", new f("/place/text"));
            e.b().g("geo", new f("/geocode/geo"));
            f70968a = true;
        }
    }
}