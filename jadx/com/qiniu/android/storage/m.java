package com.qiniu.android.storage;

import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.k;
import com.qiniu.android.storage.v;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PartsUploadPerformerV2.java */
/* JADX INFO: loaded from: classes5.dex */
class m extends k {

    /* JADX INFO: compiled from: PartsUploadPerformerV2.java */
    class a implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y f94187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k.a f94188c;

        a(com.qiniu.android.http.request.g gVar, y yVar, k.a aVar) {
            this.f94186a = gVar;
            this.f94187b = yVar;
            this.f94188c = aVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            String string;
            Long l10;
            m.this.f(this.f94186a);
            Long lValueOf = null;
            lValueOf = null;
            String str = null;
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("uploadId");
                    try {
                        lValueOf = Long.valueOf(jSONObject.getLong("expireAt"));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    string = null;
                }
                String str2 = string;
                l10 = lValueOf;
                str = str2;
            } else {
                l10 = null;
            }
            if (eVar.s() && str != null && l10 != null) {
                y yVar = this.f94187b;
                yVar.f94310i = str;
                yVar.f94311j = l10;
                m.this.k();
            }
            this.f94188c.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV2.java */
    class b implements i8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f94190a;

        b(v vVar) {
            this.f94190a = vVar;
        }

        @Override // i8.b
        public void a(long j10, long j11) throws Throwable {
            this.f94190a.g(j10);
            m.this.j(Boolean.FALSE);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV2.java */
    class c implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f94193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k.b f94194c;

        c(com.qiniu.android.http.request.g gVar, v vVar, k.b bVar) {
            this.f94192a = gVar;
            this.f94193b = vVar;
            this.f94194c = bVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) throws Throwable {
            String string;
            String str;
            m.this.f(this.f94192a);
            String string2 = null;
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("etag");
                    try {
                        string2 = jSONObject.getString("md5");
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    string = null;
                }
                String str2 = string;
                str = string2;
                string2 = str2;
            } else {
                str = null;
            }
            if (!eVar.s() || string2 == null || str == null) {
                synchronized (m.this.f94159c) {
                    this.f94193b.i(v.b.WaitToUpload);
                }
            } else {
                synchronized (m.this.f94159c) {
                    v vVar = this.f94193b;
                    vVar.f94271e = string2;
                    vVar.i(v.b.Complete);
                }
                m.this.k();
                m.this.j(Boolean.FALSE);
            }
            this.f94194c.a(false, eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV2.java */
    class d implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k.a f94197b;

        d(com.qiniu.android.http.request.g gVar, k.a aVar) {
            this.f94196a = gVar;
            this.f94197b = aVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) throws Throwable {
            if (eVar.s()) {
                m.this.j(Boolean.TRUE);
            }
            m.this.f(this.f94196a);
            this.f94197b.a(eVar, bVar, jSONObject);
        }
    }

    m(b0 b0Var, String str, String str2, t tVar, a0 a0Var, com.qiniu.android.storage.c cVar, String str3) {
        super(b0Var, str, str2, tVar, a0Var, cVar, str3);
    }

    @Override // com.qiniu.android.storage.k
    void c(k.a aVar) {
        y yVar = (y) this.f94169m;
        List<Map<String, Object>> listQ = yVar.q();
        com.qiniu.android.http.request.g gVarE = e();
        gVarE.c(true, this.f94158b, yVar.f94310i, listQ, new d(gVarE, aVar));
    }

    @Override // com.qiniu.android.storage.k
    w g() {
        return new y(this.f94159c, this.f94163g);
    }

    @Override // com.qiniu.android.storage.k
    w h(b0 b0Var, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return y.r(b0Var, jSONObject);
    }

    @Override // com.qiniu.android.storage.k
    void o(k.a aVar) {
        y yVar = (y) this.f94169m;
        if (yVar == null || !yVar.j()) {
            com.qiniu.android.http.request.g gVarE = e();
            gVarE.e(true, new a(gVarE, yVar, aVar));
            return;
        }
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " serverInit success");
        aVar.a(com.qiniu.android.http.e.G(), null, null);
    }

    @Override // com.qiniu.android.storage.k
    void q(k.b bVar) {
        v vVarT;
        y yVar = (y) this.f94169m;
        synchronized (this.f94159c) {
            try {
                vVarT = yVar.t();
                if (vVarT != null) {
                    vVarT.i(v.b.Uploading);
                }
            } catch (Exception e10) {
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " " + e10.getMessage());
                com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-7, e10.getMessage());
                bVar.a(true, eVarI, null, eVarI.f93768l);
                return;
            }
        }
        if (vVarT != null) {
            b bVar2 = new b(vVarT);
            com.qiniu.android.http.request.g gVarE = e();
            gVarE.o(true, yVar.f94310i, yVar.p(vVarT), vVarT.f94274h, bVar2, new c(gVarE, vVarT, bVar));
        } else {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " no data left");
            bVar.a(true, this.f94169m.f() == 0 ? com.qiniu.android.http.e.I("file is empty") : com.qiniu.android.http.e.i(-9, "no chunk left"), null, null);
        }
    }
}