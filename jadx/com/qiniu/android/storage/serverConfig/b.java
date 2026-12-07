package com.qiniu.android.storage.serverConfig;

import com.qiniu.android.utils.d;

/* JADX INFO: compiled from: ServerConfigCache.java */
/* JADX INFO: loaded from: classes5.dex */
class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f94234c = "ServerConfig";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f94235d = "ServerUserConfig";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.utils.d f94236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.qiniu.android.utils.d f94237b;

    b() {
        d.b bVar = new d.b(a.class);
        bVar.c("v1");
        this.f94236a = bVar.a();
        d.b bVar2 = new d.b(e.class);
        bVar2.c("v1");
        this.f94237b = bVar2.a();
    }

    a a() {
        d.c cVarD = this.f94236a.d("ServerConfig");
        if (cVarD instanceof a) {
            return (a) cVarD;
        }
        return null;
    }

    e b() {
        d.c cVarD = this.f94237b.d("ServerUserConfig");
        if (cVarD instanceof e) {
            return (e) cVarD;
        }
        return null;
    }

    public synchronized void c() {
        this.f94236a.e();
        this.f94236a.f();
        this.f94237b.e();
        this.f94237b.f();
    }

    void d(a aVar) {
        this.f94236a.c("ServerConfig", aVar, true);
    }

    void e(e eVar) {
        this.f94237b.c("ServerUserConfig", eVar, true);
    }
}