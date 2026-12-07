package com.qiniu.android.storage.serverConfig;

import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.t;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerConfigSynchronizer.java */
/* JADX INFO: loaded from: classes5.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f94244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f94245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f94246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g f94247d;

    /* JADX INFO: compiled from: ServerConfigSynchronizer.java */
    class a implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f94248a;

        a(c cVar) {
            this.f94248a = cVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            if (!eVar.s() || jSONObject == null) {
                this.f94248a.a(null);
            } else {
                this.f94248a.a(new com.qiniu.android.storage.serverConfig.a(jSONObject));
            }
            d.e();
        }
    }

    /* JADX INFO: compiled from: ServerConfigSynchronizer.java */
    class b implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f94249a;

        b(InterfaceC1024d interfaceC1024d) {
            this.f94249a = interfaceC1024d;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            if (!eVar.s() || jSONObject == null) {
                this.f94249a.a(null);
            } else {
                this.f94249a.a(new e(jSONObject));
            }
            d.f();
        }
    }

    /* JADX INFO: compiled from: ServerConfigSynchronizer.java */
    interface c {
        void a(com.qiniu.android.storage.serverConfig.a aVar);
    }

    /* JADX INFO: renamed from: com.qiniu.android.storage.serverConfig.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ServerConfigSynchronizer.java */
    interface InterfaceC1024d {
        void a(e eVar);
    }

    d() {
    }

    private static synchronized g c() {
        try {
            if (f94246c != null) {
                return null;
            }
            t tVarJ = t.j(f94244a);
            if (tVarJ == null) {
                tVarJ = t.b();
            }
            String[] strArr = f94245b;
            g gVar = new g((strArr == null || strArr.length <= 0) ? Arrays.asList(com.qiniu.android.common.c.b()) : Arrays.asList(strArr), tVarJ);
            f94246c = gVar;
            return gVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized g d() {
        String str;
        try {
            if (f94247d == null && (str = f94244a) != null) {
                t tVarJ = t.j(str);
                if (tVarJ != null && tVarJ.f()) {
                    String[] strArr = f94245b;
                    g gVar = new g((strArr == null || strArr.length <= 0) ? Arrays.asList(com.qiniu.android.common.c.b()) : Arrays.asList(strArr), tVarJ);
                    f94247d = gVar;
                    return gVar;
                }
                return null;
            }
            return null;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void e() {
        f94246c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void f() {
        f94247d = null;
    }

    static void g(c cVar) {
        if (cVar == null) {
            return;
        }
        g gVarC = c();
        if (gVarC == null) {
            cVar.a(null);
        } else {
            gVarC.k(true, new a(cVar));
        }
    }

    static void h(InterfaceC1024d interfaceC1024d) {
        if (interfaceC1024d == null) {
            return;
        }
        g gVarD = d();
        if (gVarD == null) {
            interfaceC1024d.a(null);
        } else {
            gVarD.l(true, new b(interfaceC1024d));
        }
    }

    static void i(String[] strArr) {
        f94245b = strArr;
    }

    static void j(String str) {
        f94244a = str;
    }
}