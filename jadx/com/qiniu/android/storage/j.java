package com.qiniu.android.storage;

import com.qiniu.android.storage.a;
import com.qiniu.android.storage.k;
import org.json.JSONObject;

/* JADX INFO: compiled from: PartsUpload.java */
/* JADX INFO: loaded from: classes5.dex */
class j extends com.qiniu.android.storage.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    k f94141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.qiniu.android.http.e f94142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private JSONObject f94143t;

    /* JADX INFO: compiled from: PartsUpload.java */
    class a implements f {

        /* JADX INFO: renamed from: com.qiniu.android.storage.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PartsUpload.java */
        class C1020a implements h {

            /* JADX INFO: renamed from: com.qiniu.android.storage.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PartsUpload.java */
            class C1021a implements f {
                C1021a() {
                }

                @Override // com.qiniu.android.storage.j.f
                public void a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
                    if (eVar.s()) {
                        j.this.d(eVar, jSONObject);
                    } else {
                        if (j.this.r(eVar)) {
                            return;
                        }
                        j.this.d(eVar, jSONObject);
                    }
                }
            }

            C1020a() {
            }

            @Override // com.qiniu.android.storage.j.h
            public void b() {
                if (!j.this.x()) {
                    j jVar = j.this;
                    if (jVar.r(jVar.f94142s)) {
                        return;
                    }
                    j jVar2 = j.this;
                    jVar2.d(jVar2.f94142s, j.this.f94143t);
                    return;
                }
                if (j.this.f94141r.f94169m.f() == 0) {
                    j.this.d(com.qiniu.android.http.e.I("file is empty"), null);
                    return;
                }
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(j.this.f94021a) + " completeUpload");
                j.this.w(new C1021a());
            }
        }

        a() {
        }

        @Override // com.qiniu.android.storage.j.f
        public void a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            if (!eVar.s()) {
                if (j.this.r(eVar)) {
                    return;
                }
                j.this.d(eVar, jSONObject);
            } else {
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(j.this.f94021a) + " uploadRestData");
                j.this.F(new C1020a());
            }
        }
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f94147a;

        b(h hVar) {
            this.f94147a = hVar;
        }

        @Override // com.qiniu.android.storage.j.g
        public void a(boolean z10, com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            if (z10 || !(eVar == null || eVar.s())) {
                this.f94147a.b();
            } else {
                j.this.z(this.f94147a);
            }
        }
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    class c implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f94149a;

        c(f fVar) {
            this.f94149a = fVar;
        }

        @Override // com.qiniu.android.storage.k.a
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            if (eVar != null && !eVar.s()) {
                j.this.C(eVar, jSONObject);
            }
            j.this.c(bVar);
            this.f94149a.a(eVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    class d implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f94151a;

        d(g gVar) {
            this.f94151a = gVar;
        }

        @Override // com.qiniu.android.storage.k.b
        public void a(boolean z10, com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            if (eVar != null && !eVar.s()) {
                j.this.C(eVar, jSONObject);
            }
            j.this.c(bVar);
            this.f94151a.a(z10, eVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    class e implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f94153a;

        e(f fVar) {
            this.f94153a = fVar;
        }

        @Override // com.qiniu.android.storage.k.a
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            if (eVar != null && !eVar.s()) {
                j.this.C(eVar, jSONObject);
            }
            j.this.c(bVar);
            this.f94153a.a(eVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    protected interface f {
        void a(com.qiniu.android.http.e eVar, JSONObject jSONObject);
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    protected interface g {
        void a(boolean z10, com.qiniu.android.http.e eVar, JSONObject jSONObject);
    }

    /* JADX INFO: compiled from: PartsUpload.java */
    protected interface h {
        void b();
    }

    protected j(b0 b0Var, String str, t tVar, a0 a0Var, com.qiniu.android.storage.c cVar, n nVar, String str2, a.b bVar) {
        super(b0Var, str, tVar, a0Var, cVar, nVar, str2, bVar);
    }

    private void A() {
        t tVar = this.f94025e;
        if (tVar == null || !tVar.f()) {
            return;
        }
        com.qiniu.android.http.metrics.b bVarF = f();
        String str = null;
        if (bVarF == null) {
            bVarF = new com.qiniu.android.http.metrics.b(null);
        }
        String str2 = (e() == null || e().a() == null || e().a().f93549g == null) ? null : e().a().f93549g;
        if (g() != null && g().a() != null && g().a().f93549g != null) {
            str = g().a().f93549g;
        }
        com.qiniu.android.collect.b bVar = new com.qiniu.android.collect.b();
        bVar.e("block", "log_type");
        bVar.e(Long.valueOf(com.qiniu.android.utils.z.c() / 1000), "up_time");
        bVar.e(this.f94021a, "target_key");
        bVar.e(this.f94025e.f94257c, "target_bucket");
        bVar.e(str2, "target_region_id");
        bVar.e(str, "current_region_id");
        bVar.e(Long.valueOf(bVarF.d()), "total_elapsed_time");
        bVar.e(bVarF.g(), "bytes_sent");
        bVar.e(this.f94141r.f94168l, "recovered_from");
        bVar.e(Long.valueOf(this.f94024d.e()), "file_size");
        com.qiniu.android.http.metrics.c cVarH = bVarF.h();
        if (cVarH != null) {
            bVar.e(cVarH.r(), "hijacking");
        }
        if (this.f94142s == null && this.f94024d.e() > 0 && bVarF.d() > 0) {
            bVar.e(com.qiniu.android.utils.z.a(Long.valueOf(this.f94024d.e()), Long.valueOf(bVarF.d())), "perceptive_speed");
        }
        bVar.e(com.qiniu.android.utils.z.h(), "pid");
        bVar.e(com.qiniu.android.utils.z.j(), "tid");
        com.qiniu.android.storage.c cVar = this.f94027g;
        if (cVar == null || cVar.f94067k != com.qiniu.android.storage.c.f94054t) {
            bVar.e(2, "up_api_version");
        } else {
            bVar.e(1, "up_api_version");
        }
        bVar.e(Long.valueOf(com.qiniu.android.utils.z.c()), "client_time");
        bVar.e(com.qiniu.android.utils.z.t(), "os_name");
        bVar.e(com.qiniu.android.utils.z.u(), "os_version");
        bVar.e("Android", "sdk_name");
        bVar.e("8.8.0", "sdk_version");
        com.qiniu.android.collect.c.o().q(bVar, this.f94025e.f94255a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
        if (eVar == null) {
            return;
        }
        if (this.f94142s == null || eVar.f93757a != -9) {
            this.f94142s = eVar;
            if (jSONObject == null) {
                this.f94143t = eVar.f93768l;
            } else {
                this.f94143t = jSONObject;
            }
        }
    }

    private boolean D(com.qiniu.android.http.e eVar) {
        int i10;
        if (eVar != null) {
            return eVar.s() || (i10 = eVar.f93757a) == 612 || i10 == 614 || i10 == 701;
        }
        return false;
    }

    protected void B(f fVar) {
        this.f94141r.o(new c(fVar));
    }

    protected void E(g gVar) {
        this.f94141r.q(new d(gVar));
    }

    protected void F(h hVar) {
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " 串行分片");
        z(hVar);
    }

    @Override // com.qiniu.android.storage.a
    protected void d(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
        this.f94141r.b();
        if (D(eVar)) {
            this.f94141r.n();
        }
        super.d(eVar, jSONObject);
        A();
    }

    @Override // com.qiniu.android.storage.a
    String h() {
        com.qiniu.android.storage.c cVar = this.f94027g;
        if (cVar == null) {
            return null;
        }
        return cVar.f94067k == com.qiniu.android.storage.c.f94054t ? android.support.v4.media.c.a(new StringBuilder("resumable_v1<"), this.f94024d.f(), ">") : android.support.v4.media.c.a(new StringBuilder("resumable_v2<"), this.f94024d.f(), ">");
    }

    @Override // com.qiniu.android.storage.a
    protected void i() {
        super.i();
        com.qiniu.android.storage.c cVar = this.f94027g;
        if (cVar == null || cVar.f94067k != com.qiniu.android.storage.c.f94054t) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " 分片V2");
            this.f94141r = new m(this.f94024d, this.f94022b, this.f94021a, this.f94025e, this.f94026f, this.f94027g, this.f94029i);
            return;
        }
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " 分片V1");
        this.f94141r = new l(this.f94024d, this.f94022b, this.f94021a, this.f94025e, this.f94026f, this.f94027g, this.f94029i);
    }

    @Override // com.qiniu.android.storage.a
    protected int l() {
        com.qiniu.android.http.request.d dVar;
        com.qiniu.android.http.request.d dVar2 = this.f94141r.f94167k;
        if (dVar2 == null || !dVar2.isValid()) {
            this.f94141r.p(e());
        } else {
            k(this.f94141r.f94167k);
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " 使用缓存region");
        }
        k kVar = this.f94141r;
        if (kVar != null && (dVar = kVar.f94167k) != null && dVar.a() != null) {
            com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " region:" + com.qiniu.android.utils.w.k(this.f94141r.f94167k.a().f93549g));
        }
        k kVar2 = this.f94141r;
        return (kVar2 == null || !kVar2.a()) ? -7 : 0;
    }

    @Override // com.qiniu.android.storage.a
    protected boolean m() {
        return this.f94141r.d() && this.f94141r.m();
    }

    @Override // com.qiniu.android.storage.a
    protected void o() {
        super.o();
        this.f94143t = null;
        this.f94142s = null;
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " serverInit");
        B(new a());
    }

    @Override // com.qiniu.android.storage.a
    protected boolean p() {
        com.qiniu.android.http.request.d dVar;
        boolean zP = super.p();
        if (zP) {
            this.f94141r.p(e());
            k kVar = this.f94141r;
            if (kVar != null && (dVar = kVar.f94167k) != null && dVar.a() != null) {
                com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " region:" + com.qiniu.android.utils.w.k(this.f94141r.f94167k.a().f93549g));
            }
        }
        return zP;
    }

    @Override // com.qiniu.android.storage.a
    protected boolean r(com.qiniu.android.http.e eVar) {
        A();
        return super.r(eVar);
    }

    protected void w(f fVar) {
        this.f94141r.c(new e(fVar));
    }

    boolean x() {
        w wVar = this.f94141r.f94169m;
        if (wVar == null) {
            return false;
        }
        return wVar.h();
    }

    protected void z(h hVar) {
        if (x()) {
            hVar.b();
        } else {
            E(new b(hVar));
        }
    }
}