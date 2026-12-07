package com.qiniu.android.storage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PartsUploadPerformer.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f94157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f94158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b0 f94159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f94160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final t f94161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a0 f94162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final c f94163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final n f94164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f94165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.qiniu.android.http.request.d f94166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.qiniu.android.http.request.d f94167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Long f94168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    w f94169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<com.qiniu.android.http.request.g> f94170n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f94156p = "recordZoneInfo";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f94155o = "recordFileInfo";

    /* JADX INFO: compiled from: PartsUploadPerformer.java */
    interface a {
        void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject);
    }

    /* JADX INFO: compiled from: PartsUploadPerformer.java */
    interface b {
        void a(boolean z10, com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject);
    }

    k(b0 b0Var, String str, String str2, t tVar, a0 a0Var, c cVar, String str3) {
        this.f94159c = b0Var;
        this.f94157a = str2;
        this.f94158b = str;
        this.f94161e = tVar;
        this.f94162f = a0Var;
        this.f94163g = cVar;
        this.f94164h = cVar.f94071o;
        this.f94165i = str3;
        this.f94160d = new q(a0Var.f94040e);
        i();
    }

    boolean a() {
        w wVar = this.f94169m;
        return wVar != null && wVar.g();
    }

    void b() {
        w wVar = this.f94169m;
        if (wVar != null) {
            wVar.c();
        }
    }

    abstract void c(a aVar);

    boolean d() {
        return this.f94169m.d();
    }

    com.qiniu.android.http.request.g e() {
        com.qiniu.android.http.request.g gVar = new com.qiniu.android.http.request.g(this.f94163g, this.f94162f, this.f94166j, this.f94167k, this.f94157a, this.f94161e);
        synchronized (this) {
            try {
                List<com.qiniu.android.http.request.g> list = this.f94170n;
                if (list != null) {
                    list.add(gVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    void f(com.qiniu.android.http.request.g gVar) {
        if (gVar != null) {
            synchronized (this) {
                try {
                    List<com.qiniu.android.http.request.g> list = this.f94170n;
                    if (list != null) {
                        list.remove(gVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    abstract w g();

    abstract w h(b0 b0Var, JSONObject jSONObject);

    void i() {
        this.f94170n = new ArrayList();
        this.f94169m = g();
        l();
    }

    void j(Boolean bool) throws Throwable {
        if (this.f94169m == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f94160d.c(this.f94157a, this.f94169m.f());
        } else {
            this.f94160d.d(this.f94157a, this.f94169m.o(), this.f94169m.f());
        }
    }

    void k() {
        String str = this.f94165i;
        if (this.f94164h == null || str == null || str.length() == 0) {
            return;
        }
        synchronized (this) {
            try {
                com.qiniu.android.http.request.d dVar = this.f94167k;
                JSONObject jSONObject = (dVar == null || dVar.a() == null) ? null : this.f94167k.a().f93551i;
                w wVar = this.f94169m;
                JSONObject jSONObjectN = wVar != null ? wVar.n() : null;
                if (jSONObject != null && jSONObjectN != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("recordZoneInfo", jSONObject);
                        jSONObject2.put("recordFileInfo", jSONObjectN);
                    } catch (JSONException unused) {
                    }
                    this.f94164h.b(str, jSONObject2.toString().getBytes());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(str) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recordUploadInfo");
    }

    void l() {
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recorder:" + com.qiniu.android.utils.w.k(this.f94164h) + " recoverUploadInfoFromRecord");
        String str = this.f94165i;
        if (this.f94164h == null || str == null || str.length() == 0 || this.f94159c == null) {
            return;
        }
        byte[] bArr = this.f94164h.get(str);
        if (bArr == null) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(str) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recoverUploadInfoFromRecord data:null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            com.qiniu.android.common.g gVarA = com.qiniu.android.common.g.a(jSONObject.getJSONObject("recordZoneInfo"));
            w wVarH = h(this.f94159c, jSONObject.getJSONObject("recordFileInfo"));
            if (gVarA == null || wVarH == null || !wVarH.j() || !this.f94169m.i(wVarH)) {
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(str) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recoverUploadInfoFromRecord invalid");
                this.f94164h.a(str);
                this.f94167k = null;
                this.f94166j = null;
                this.f94168l = null;
                return;
            }
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(str) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recoverUploadInfoFromRecord valid");
            wVarH.a();
            this.f94169m = wVarH;
            com.qiniu.android.http.serverRegion.b bVar = new com.qiniu.android.http.serverRegion.b(this.f94163g);
            bVar.b(gVarA);
            this.f94167k = bVar;
            this.f94166j = bVar;
            this.f94168l = Long.valueOf(wVarH.o());
        } catch (Exception unused) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(str) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " recoverUploadInfoFromRecord json:error");
            this.f94164h.a(str);
            this.f94167k = null;
            this.f94166j = null;
            this.f94168l = null;
        }
    }

    boolean m() {
        w wVar = this.f94169m;
        if (wVar == null) {
            return false;
        }
        this.f94168l = null;
        wVar.b();
        return this.f94169m.l();
    }

    void n() {
        String str;
        this.f94168l = null;
        w wVar = this.f94169m;
        if (wVar != null) {
            wVar.b();
        }
        n nVar = this.f94164h;
        if (nVar != null && (str = this.f94165i) != null) {
            nVar.a(str);
        }
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " recorderKey:" + com.qiniu.android.utils.w.k(this.f94165i) + " removeUploadInfoRecord");
    }

    abstract void o(a aVar);

    void p(com.qiniu.android.http.request.d dVar) {
        this.f94167k = dVar;
        if (this.f94166j == null) {
            this.f94166j = dVar;
        }
    }

    abstract void q(b bVar);
}