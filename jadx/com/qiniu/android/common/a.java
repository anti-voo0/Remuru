package com.qiniu.android.common;

import com.qiniu.android.common.f;
import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.a0;
import com.qiniu.android.storage.c;
import com.qiniu.android.utils.d;
import com.qiniu.android.utils.o;
import com.qiniu.android.utils.t;
import com.qiniu.android.utils.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoZone.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t<d> f93498e = new t<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.qiniu.android.utils.d f93499f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f93500a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f93502c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.qiniu.android.http.request.g> f93501b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, h> f93503d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.qiniu.android.common.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoZone.java */
    class C1000a implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.a f93504a;

        C1000a(f.a aVar) {
            this.f93504a = aVar;
        }

        @Override // com.qiniu.android.common.f.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, h hVar) {
            if (this.f93504a != null) {
                this.f93504a.a(eVar != null ? eVar.s() ? 0 : eVar.f93757a : -1, eVar, bVar);
            }
        }
    }

    /* JADX INFO: compiled from: AutoZone.java */
    class b implements t.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.storage.c f93506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.storage.t f93507b;

        /* JADX INFO: renamed from: com.qiniu.android.common.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutoZone.java */
        class C1001a implements g.w {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.qiniu.android.http.request.g f93509a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t.c f93510b;

            C1001a(com.qiniu.android.http.request.g gVar, t.c cVar) {
                this.f93509a = gVar;
                this.f93510b = cVar;
            }

            @Override // com.qiniu.android.http.request.g.w
            public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
                a.this.k(this.f93509a);
                d dVar = new d();
                dVar.f93517a = eVar;
                dVar.f93518b = jSONObject;
                dVar.f93519c = bVar;
                this.f93510b.h(dVar);
            }
        }

        b(com.qiniu.android.storage.c cVar, com.qiniu.android.storage.t tVar) {
            this.f93506a = cVar;
            this.f93507b = tVar;
        }

        @Override // com.qiniu.android.utils.t.b
        public void a(t.c<d> cVar) throws Exception {
            com.qiniu.android.http.request.g gVarJ = a.this.j(this.f93506a, this.f93507b);
            gVarJ.h(true, new C1001a(gVarJ, cVar));
        }
    }

    /* JADX INFO: compiled from: AutoZone.java */
    class c implements t.c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.b f93513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.storage.t f93514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f93515d;

        c(String str, f.b bVar, com.qiniu.android.storage.t tVar, h hVar) {
            this.f93512a = str;
            this.f93513b = bVar;
            this.f93514c = tVar;
            this.f93515d = hVar;
        }

        @Override // com.qiniu.android.utils.t.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void h(d dVar) {
            com.qiniu.android.http.e eVar = dVar.f93517a;
            com.qiniu.android.http.metrics.b bVar = dVar.f93519c;
            JSONObject jSONObject = dVar.f93518b;
            if (eVar != null && eVar.s() && jSONObject != null) {
                h hVar = new h(jSONObject);
                if (hVar.e()) {
                    a.f93499f.c(this.f93512a, hVar, true);
                    a.this.f93503d.put(this.f93512a, hVar);
                    this.f93513b.a(eVar, bVar, hVar);
                    return;
                } else {
                    this.f93513b.a(com.qiniu.android.http.e.i(-1015, "origin response:" + eVar), bVar, null);
                    return;
                }
            }
            if (a.this.f93502c != null) {
                h hVarA = a.this.f93502c.a(this.f93514c);
                a.this.f93503d.put(this.f93512a, hVarA);
                com.qiniu.android.http.e eVarG = com.qiniu.android.http.e.G();
                eVarG.f93759c = "origin response:" + eVar;
                this.f93513b.a(eVarG, bVar, hVarA);
                return;
            }
            if (this.f93515d == null) {
                this.f93513b.a(eVar, bVar, null);
                return;
            }
            a.this.f93503d.put(this.f93512a, this.f93515d);
            String str = "origin response:" + eVar;
            com.qiniu.android.http.e eVarG2 = com.qiniu.android.http.e.G();
            eVarG2.f93759c = str;
            this.f93513b.a(eVarG2, bVar, this.f93515d);
        }
    }

    /* JADX INFO: compiled from: AutoZone.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.qiniu.android.http.e f93517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f93518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.qiniu.android.http.metrics.b f93519c;

        private d() {
        }
    }

    static {
        d.b bVar = new d.b(h.class);
        bVar.c("v1");
        f93499f = bVar.a();
    }

    public static void i() {
        com.qiniu.android.utils.d dVar = f93499f;
        dVar.f();
        dVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.qiniu.android.http.request.g j(com.qiniu.android.storage.c cVar, com.qiniu.android.storage.t tVar) {
        List<String> listM = m();
        if (cVar == null) {
            cVar = new c.b().w();
        }
        com.qiniu.android.http.request.g gVar = new com.qiniu.android.http.request.g(cVar, a0.a(), listM, "unknown", (String) null, tVar);
        this.f93501b.add(gVar);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(com.qiniu.android.http.request.g gVar) {
        this.f93501b.remove(gVar);
    }

    private String[] l() {
        String[] strArr = this.f93500a;
        return (strArr == null || strArr.length <= 0) ? com.qiniu.android.common.c.b() : strArr;
    }

    private String n(com.qiniu.android.storage.c cVar, String str) {
        String str2 = cVar != null ? str + str + ":" + cVar.f94069m : str;
        List<String> listM = m();
        if (o.a(listM)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str3 : listM) {
            if (str3 != null && !str3.isEmpty()) {
                sb2.append(str3);
                sb2.append(":");
            }
        }
        return x.b(((Object) sb2) + str2);
    }

    @Override // com.qiniu.android.common.f
    @Deprecated
    public h a(com.qiniu.android.storage.t tVar) {
        if (tVar == null) {
            return null;
        }
        h hVar = this.f93503d.get(n(null, tVar.d()));
        if (hVar != null) {
            try {
                return (h) hVar.clone();
            } catch (Exception unused) {
            }
        }
        return hVar;
    }

    @Override // com.qiniu.android.common.f
    public void b(com.qiniu.android.storage.t tVar, f.a aVar) {
        c(null, tVar, new C1000a(aVar));
    }

    @Override // com.qiniu.android.common.f
    public void c(com.qiniu.android.storage.c cVar, com.qiniu.android.storage.t tVar, f.b bVar) {
        f.b bVar2;
        if (tVar == null || !tVar.f()) {
            bVar.a(com.qiniu.android.http.e.i(-5, "invalid token"), null, null);
            return;
        }
        com.qiniu.android.http.metrics.b bVar3 = new com.qiniu.android.http.metrics.b(null);
        bVar3.c();
        String strN = n(cVar, tVar.d());
        d.c cVarD = f93499f.d(strN);
        h hVar = cVarD instanceof h ? (h) cVarD : null;
        if (hVar != null && hVar.e()) {
            bVar3.a();
            this.f93503d.put(strN, hVar);
            bVar.a(com.qiniu.android.http.e.G(), bVar3, hVar);
            return;
        }
        com.qiniu.android.http.dns.f.c(l());
        try {
            bVar2 = bVar;
        } catch (Exception e10) {
            e = e10;
            bVar2 = bVar;
        }
        try {
            f93498e.b(strN, new b(cVar, tVar), new c(strN, bVar2, tVar, hVar));
        } catch (Exception e11) {
            e = e11;
            bVar2.a(com.qiniu.android.http.e.i(-7, e.toString()), null, null);
        }
    }

    public List<String> m() {
        String[] strArr = this.f93500a;
        if (strArr == null || strArr.length <= 0) {
            return Arrays.asList(com.qiniu.android.common.c.b());
        }
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, this.f93500a);
        return arrayList;
    }

    public void o(e[] eVarArr) {
        this.f93502c = e.d(eVarArr);
    }

    public void p(String str) {
        if (str != null) {
            this.f93500a = new String[]{str};
        }
    }

    public void q(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.f93500a = strArr;
    }
}