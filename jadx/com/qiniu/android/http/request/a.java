package com.qiniu.android.http.request;

import androidx.compose.runtime.l2;
import com.qiniu.android.http.request.b;
import com.qiniu.android.storage.a0;
import com.qiniu.android.storage.t;
import com.qiniu.android.utils.q;
import com.qiniu.android.utils.w;
import com.qiniu.android.utils.y;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpRegionRequest.java */
/* JADX INFO: loaded from: classes5.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.storage.c f93809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f93810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f93811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f93812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f93813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f93814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.qiniu.android.http.request.b f93815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f93816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.qiniu.android.http.metrics.b f93817i;

    /* JADX INFO: renamed from: com.qiniu.android.http.request.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpRegionRequest.java */
    class C1010a implements b.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f93818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i8.c f93819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f93820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f93821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f93822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Map f93823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f93824g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ i8.b f93825h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b f93826i;

        C1010a(e eVar, i8.c cVar, String str, boolean z10, f fVar, Map map, String str2, i8.b bVar, b bVar2) {
            this.f93818a = eVar;
            this.f93819b = cVar;
            this.f93820c = str;
            this.f93821d = z10;
            this.f93822e = fVar;
            this.f93823f = map;
            this.f93824g = str2;
            this.f93825h = bVar;
            this.f93826i = bVar2;
        }

        @Override // com.qiniu.android.http.request.b.d
        public void a(com.qiniu.android.http.e eVar, ArrayList<com.qiniu.android.http.metrics.c> arrayList, JSONObject jSONObject) {
            a.this.f93817i.f(arrayList);
            boolean z10 = false;
            if (arrayList != null && arrayList.size() > 0) {
                com.qiniu.android.http.metrics.c cVar = (com.qiniu.android.http.metrics.c) l2.a(arrayList, 1);
                boolean z11 = com.qiniu.android.http.dns.h.a(cVar.G()) || com.qiniu.android.http.dns.h.c(cVar.G()) || com.qiniu.android.http.dns.h.b(cVar.G());
                if (cVar.H() || (cVar.I() && z11)) {
                    z10 = true;
                }
            }
            if (z10) {
                a.this.f93812d.d(this.f93818a.a());
            }
            if ((!this.f93819b.a(eVar, jSONObject) || !a.this.f93809a.f94070n || !eVar.e()) && !z10) {
                this.f93822e.f93865h = null;
                a.this.g(eVar, jSONObject, this.f93826i);
                return;
            }
            e eVarI = a.this.i(eVar);
            if (eVarI != null) {
                a.this.j(eVarI, this.f93820c, this.f93821d, this.f93822e.f93865h, this.f93823f, this.f93824g, this.f93819b, this.f93825h, this.f93826i);
                this.f93822e.f93865h = null;
            } else {
                this.f93822e.f93865h = null;
                a.this.g(eVar, jSONObject, this.f93826i);
            }
        }
    }

    /* JADX INFO: compiled from: HttpRegionRequest.java */
    interface b {
        void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject);
    }

    a(com.qiniu.android.storage.c cVar, a0 a0Var, t tVar, d dVar, h hVar, i iVar) {
        this.f93809a = cVar;
        this.f93810b = a0Var;
        this.f93811c = tVar;
        this.f93812d = dVar;
        this.f93813e = hVar;
        this.f93814f = iVar;
        this.f93815g = new com.qiniu.android.http.request.b(cVar, a0Var, tVar, hVar, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(com.qiniu.android.http.e eVar, JSONObject jSONObject, b bVar) {
        this.f93817i.a();
        this.f93815g = null;
        if (bVar != null) {
            bVar.a(eVar, this.f93817i, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e i(com.qiniu.android.http.e eVar) {
        if (this.f93814f != null && eVar != null && eVar.w()) {
            this.f93814f.f(true);
        }
        return this.f93812d.e(this.f93814f, eVar, this.f93816h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(e eVar, String str, boolean z10, byte[] bArr, Map<String, String> map, String str2, i8.c cVar, i8.b bVar, b bVar2) {
        if (eVar == null || w.d(eVar.a())) {
            g(com.qiniu.android.http.e.i(-9, "server error"), null, bVar2);
            return;
        }
        this.f93816h = eVar;
        String strA = eVar.a();
        com.qiniu.android.http.f fVar = this.f93809a.f94074r;
        if (fVar != null) {
            strA = fVar.a(strA);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y.b(strA, this.f93809a.f94065i));
        sb2.append(str != null ? str : "");
        String string = sb2.toString();
        com.qiniu.android.storage.c cVar2 = this.f93809a;
        f fVar2 = new f(string, str2, map, bArr, cVar2.f94062f, cVar2.f94063g, cVar2.f94064h);
        fVar2.d(strA);
        q.k("key:" + w.k(this.f93813e.f93923c) + " url:" + w.k(string));
        q.k("key:" + w.k(this.f93813e.f93923c) + " headers:" + w.k(fVar2.f93860c));
        this.f93815g.p(fVar2, eVar, z10, cVar, bVar, new C1010a(eVar, cVar, str, z10, fVar2, map, str2, bVar, bVar2));
    }

    void h(String str, boolean z10, Map<String, String> map, i8.c cVar, b bVar) {
        com.qiniu.android.http.metrics.b bVar2 = new com.qiniu.android.http.metrics.b(this.f93812d);
        this.f93817i = bVar2;
        bVar2.c();
        j(i(null), str, z10, null, map, "GET", cVar, null, bVar);
    }

    void k(String str, boolean z10, byte[] bArr, Map<String, String> map, i8.c cVar, i8.b bVar, b bVar2) {
        com.qiniu.android.http.metrics.b bVar3 = new com.qiniu.android.http.metrics.b(this.f93812d);
        this.f93817i = bVar3;
        bVar3.c();
        j(i(null), str, z10, bArr, map, "POST", cVar, bVar, bVar2);
    }

    void l(String str, boolean z10, byte[] bArr, Map<String, String> map, i8.c cVar, i8.b bVar, b bVar2) {
        com.qiniu.android.http.metrics.b bVar3 = new com.qiniu.android.http.metrics.b(this.f93812d);
        this.f93817i = bVar3;
        bVar3.c();
        j(i(null), str, z10, bArr, map, "PUT", cVar, bVar, bVar2);
    }
}