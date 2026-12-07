package com.google.android.datatransport.cct.internal;

import java.io.IOException;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f77270a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f77271b = new b();

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class a implements com.google.firebase.encoders.d<com.google.android.datatransport.cct.internal.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f77272a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77273b = com.google.firebase.encoders.c.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77274c = com.google.firebase.encoders.c.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77275d = com.google.firebase.encoders.c.d("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77276e = com.google.firebase.encoders.c.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77277f = com.google.firebase.encoders.c.d("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77278g = com.google.firebase.encoders.c.d("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77279h = com.google.firebase.encoders.c.d("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77280i = com.google.firebase.encoders.c.d("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77281j = com.google.firebase.encoders.c.d("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77282k = com.google.firebase.encoders.c.d("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77283l = com.google.firebase.encoders.c.d("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77284m = com.google.firebase.encoders.c.d("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.cct.internal.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77273b, aVar.m());
            eVar.q(f77274c, aVar.j());
            eVar.q(f77275d, aVar.f());
            eVar.q(f77276e, aVar.d());
            eVar.q(f77277f, aVar.l());
            eVar.q(f77278g, aVar.k());
            eVar.q(f77279h, aVar.h());
            eVar.q(f77280i, aVar.e());
            eVar.q(f77281j, aVar.g());
            eVar.q(f77282k, aVar.c());
            eVar.q(f77283l, aVar.i());
            eVar.q(f77284m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class C0813b implements com.google.firebase.encoders.d<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0813b f77285a = new C0813b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77286b = com.google.firebase.encoders.c.d("logRequest");

        private C0813b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n nVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77286b, nVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class c implements com.google.firebase.encoders.d<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f77287a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77288b = com.google.firebase.encoders.c.d("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77289c = com.google.firebase.encoders.c.d("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77288b, oVar.c());
            eVar.q(f77289c, oVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class d implements com.google.firebase.encoders.d<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f77290a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77291b = com.google.firebase.encoders.c.d("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77292c = com.google.firebase.encoders.c.d("productIdOrigin");

        private d() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p pVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77291b, pVar.b());
            eVar.q(f77292c, pVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class e implements com.google.firebase.encoders.d<q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f77293a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77294b = com.google.firebase.encoders.c.d("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77295c = com.google.firebase.encoders.c.d("encryptedBlob");

        private e() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(q qVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77294b, qVar.b());
            eVar.q(f77295c, qVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class f implements com.google.firebase.encoders.d<r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f77296a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77297b = com.google.firebase.encoders.c.d("originAssociatedProductId");

        private f() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(r rVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77297b, rVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class g implements com.google.firebase.encoders.d<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f77298a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77299b = com.google.firebase.encoders.c.d("prequest");

        private g() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s sVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77299b, sVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class h implements com.google.firebase.encoders.d<t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f77300a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77301b = com.google.firebase.encoders.c.d("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77302c = com.google.firebase.encoders.c.d("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77303d = com.google.firebase.encoders.c.d("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77304e = com.google.firebase.encoders.c.d("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77305f = com.google.firebase.encoders.c.d("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77306g = com.google.firebase.encoders.c.d("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77307h = com.google.firebase.encoders.c.d("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77308i = com.google.firebase.encoders.c.d("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77309j = com.google.firebase.encoders.c.d("experimentIds");

        private h() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t tVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f77301b, tVar.d());
            eVar.q(f77302c, tVar.c());
            eVar.q(f77303d, tVar.b());
            eVar.i(f77304e, tVar.e());
            eVar.q(f77305f, tVar.h());
            eVar.q(f77306g, tVar.i());
            eVar.i(f77307h, tVar.j());
            eVar.q(f77308i, tVar.g());
            eVar.q(f77309j, tVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class i implements com.google.firebase.encoders.d<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f77310a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77311b = com.google.firebase.encoders.c.d("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77312c = com.google.firebase.encoders.c.d("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77313d = com.google.firebase.encoders.c.d("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77314e = com.google.firebase.encoders.c.d("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77315f = com.google.firebase.encoders.c.d("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77316g = com.google.firebase.encoders.c.d("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77317h = com.google.firebase.encoders.c.d("qosTier");

        private i() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(u uVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f77311b, uVar.g());
            eVar.i(f77312c, uVar.h());
            eVar.q(f77313d, uVar.b());
            eVar.q(f77314e, uVar.d());
            eVar.q(f77315f, uVar.e());
            eVar.q(f77316g, uVar.c());
            eVar.q(f77317h, uVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class j implements com.google.firebase.encoders.d<w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f77318a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77319b = com.google.firebase.encoders.c.d("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77320c = com.google.firebase.encoders.c.d("mobileSubtype");

        private j() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77319b, wVar.c());
            eVar.q(f77320c, wVar.b());
        }
    }

    private b() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        C0813b c0813b = C0813b.f77285a;
        bVar.b(n.class, c0813b);
        bVar.b(com.google.android.datatransport.cct.internal.d.class, c0813b);
        i iVar = i.f77310a;
        bVar.b(u.class, iVar);
        bVar.b(k.class, iVar);
        c cVar = c.f77287a;
        bVar.b(o.class, cVar);
        bVar.b(com.google.android.datatransport.cct.internal.e.class, cVar);
        a aVar = a.f77272a;
        bVar.b(com.google.android.datatransport.cct.internal.a.class, aVar);
        bVar.b(com.google.android.datatransport.cct.internal.c.class, aVar);
        h hVar = h.f77300a;
        bVar.b(t.class, hVar);
        bVar.b(com.google.android.datatransport.cct.internal.j.class, hVar);
        d dVar = d.f77290a;
        bVar.b(p.class, dVar);
        bVar.b(com.google.android.datatransport.cct.internal.f.class, dVar);
        g gVar = g.f77298a;
        bVar.b(s.class, gVar);
        bVar.b(com.google.android.datatransport.cct.internal.i.class, gVar);
        f fVar = f.f77296a;
        bVar.b(r.class, fVar);
        bVar.b(com.google.android.datatransport.cct.internal.h.class, fVar);
        j jVar = j.f77318a;
        bVar.b(w.class, jVar);
        bVar.b(m.class, jVar);
        e eVar = e.f77293a;
        bVar.b(q.class, eVar);
        bVar.b(com.google.android.datatransport.cct.internal.g.class, eVar);
    }
}