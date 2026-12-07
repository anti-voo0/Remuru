package com.qiniu.android.storage;

import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.k;
import com.qiniu.android.storage.v;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PartsUploadPerformerV1.java */
/* JADX INFO: loaded from: classes5.dex */
class l extends k {

    /* JADX INFO: compiled from: PartsUploadPerformerV1.java */
    class a implements i8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f94171a;

        a(v vVar) {
            this.f94171a = vVar;
        }

        @Override // i8.b
        public void a(long j10, long j11) throws Throwable {
            this.f94171a.g(j10);
            l.this.j(Boolean.FALSE);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV1.java */
    class b implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f94173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f94174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k.b f94175c;

        b(u uVar, v vVar, k.b bVar) {
            this.f94173a = uVar;
            this.f94174b = vVar;
            this.f94175c = bVar;
        }

        @Override // com.qiniu.android.storage.k.a
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) throws Throwable {
            String string;
            Long l10;
            Long lValueOf = null;
            lValueOf = null;
            String str = null;
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("ctx");
                    try {
                        lValueOf = Long.valueOf(jSONObject.getLong("expired_at"));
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
            if (!eVar.s() || str == null || l10 == null) {
                synchronized (l.this.f94159c) {
                    this.f94174b.i(v.b.WaitToUpload);
                }
            } else {
                synchronized (l.this.f94159c) {
                    u uVar = this.f94173a;
                    uVar.f94266g = str;
                    uVar.f94264e = l10;
                    this.f94174b.i(v.b.Complete);
                }
                l.this.k();
                l.this.j(Boolean.FALSE);
            }
            this.f94175c.a(false, eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV1.java */
    class c implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k.a f94178b;

        c(com.qiniu.android.http.request.g gVar, k.a aVar) {
            this.f94177a = gVar;
            this.f94178b = aVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) throws Throwable {
            if (eVar.s()) {
                l.this.j(Boolean.TRUE);
            }
            l.this.f(this.f94177a);
            this.f94178b.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV1.java */
    class d implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k.a f94181b;

        d(com.qiniu.android.http.request.g gVar, k.a aVar) {
            this.f94180a = gVar;
            this.f94181b = aVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            l.this.f(this.f94180a);
            this.f94181b.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUploadPerformerV1.java */
    class e implements g.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.request.g f94183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k.a f94184b;

        e(com.qiniu.android.http.request.g gVar, k.a aVar) {
            this.f94183a = gVar;
            this.f94184b = aVar;
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            l.this.f(this.f94183a);
            this.f94184b.a(eVar, bVar, jSONObject);
        }
    }

    l(b0 b0Var, String str, String str2, t tVar, a0 a0Var, com.qiniu.android.storage.c cVar, String str3) {
        super(b0Var, str, str2, tVar, a0Var, cVar, str3);
    }

    private void r(u uVar, v vVar, i8.b bVar, k.a aVar) {
        com.qiniu.android.http.request.g gVarE = e();
        gVarE.f(uVar.f94260a, uVar.f94261b, vVar.f94274h, true, bVar, new d(gVarE, aVar));
    }

    private void s(u uVar, v vVar, i8.b bVar, k.a aVar) {
        com.qiniu.android.http.request.g gVarE = e();
        gVarE.m(uVar.f94266g, uVar.f94260a, vVar.f94274h, vVar.f94267a, true, bVar, new e(gVarE, aVar));
    }

    @Override // com.qiniu.android.storage.k
    void c(k.a aVar) {
        x xVar = (x) this.f94169m;
        ArrayList<String> arrayListP = xVar.p();
        String[] strArr = (arrayListP == null || arrayListP.size() <= 0) ? null : (String[]) arrayListP.toArray(new String[arrayListP.size()]);
        com.qiniu.android.http.request.g gVarE = e();
        gVarE.g(xVar.f(), this.f94158b, strArr, true, new c(gVarE, aVar));
    }

    @Override // com.qiniu.android.storage.k
    w g() {
        return new x(this.f94159c, this.f94163g);
    }

    @Override // com.qiniu.android.storage.k
    w h(b0 b0Var, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return x.q(b0Var, jSONObject);
    }

    @Override // com.qiniu.android.storage.k
    void o(k.a aVar) {
        aVar.a(com.qiniu.android.http.e.G(), null, null);
    }

    @Override // com.qiniu.android.storage.k
    void q(k.b bVar) {
        u uVarT;
        v vVarV;
        x xVar = (x) this.f94169m;
        synchronized (this.f94159c) {
            try {
                uVarT = xVar.t();
                vVarV = xVar.v(uVarT);
                if (vVarV != null) {
                    vVarV.i(v.b.Uploading);
                }
            } catch (Exception e10) {
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + e10.getMessage());
                bVar.a(true, com.qiniu.android.http.e.i(-7, e10.getMessage()), null, null);
                return;
            }
        }
        if (uVarT == null || vVarV == null) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " no chunk left");
            bVar.a(true, this.f94169m.f() == 0 ? com.qiniu.android.http.e.I("file is empty") : com.qiniu.android.http.e.i(-9, "no chunk left"), null, null);
            return;
        }
        if (vVarV.f94274h == null) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " get chunk null");
            bVar.a(true, com.qiniu.android.http.e.i(-4, "chunk data is null"), null, null);
            return;
        }
        a aVar = new a(vVarV);
        b bVar2 = new b(uVarT, vVarV, bVar);
        if (xVar.r(vVarV)) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " makeBlock");
            r(uVarT, vVarV, aVar, bVar2);
            return;
        }
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94157a) + " uploadChunk");
        s(uVarT, vVarV, aVar, bVar2);
    }
}