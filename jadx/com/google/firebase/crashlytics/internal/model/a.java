package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.g0;
import java.io.IOException;

/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f88753a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f88754b = new a();

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class C0937a implements com.google.firebase.encoders.d<g0.a.AbstractC0939a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0937a f88755a = new C0937a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88756b = com.google.firebase.encoders.c.d("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88757c = com.google.firebase.encoders.c.d("libraryName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88758d = com.google.firebase.encoders.c.d("buildId");

        private C0937a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.a.AbstractC0939a abstractC0939a, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88756b, abstractC0939a.b());
            eVar.q(f88757c, abstractC0939a.d());
            eVar.q(f88758d, abstractC0939a.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class b implements com.google.firebase.encoders.d<g0.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f88759a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88760b = com.google.firebase.encoders.c.d("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88761c = com.google.firebase.encoders.c.d("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88762d = com.google.firebase.encoders.c.d("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88763e = com.google.firebase.encoders.c.d("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88764f = com.google.firebase.encoders.c.d("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88765g = com.google.firebase.encoders.c.d("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88766h = com.google.firebase.encoders.c.d("timestamp");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88767i = com.google.firebase.encoders.c.d("traceFile");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88768j = com.google.firebase.encoders.c.d("buildIdMappingForArch");

        private b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.j(f88760b, aVar.d());
            eVar.q(f88761c, aVar.e());
            eVar.j(f88762d, aVar.g());
            eVar.j(f88763e, aVar.c());
            eVar.i(f88764f, aVar.f());
            eVar.i(f88765g, aVar.h());
            eVar.i(f88766h, aVar.i());
            eVar.q(f88767i, aVar.j());
            eVar.q(f88768j, aVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class c implements com.google.firebase.encoders.d<g0.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f88769a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88770b = com.google.firebase.encoders.c.d("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88771c = com.google.firebase.encoders.c.d("value");

        private c() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.d dVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88770b, dVar.b());
            eVar.q(f88771c, dVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class d implements com.google.firebase.encoders.d<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f88772a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88773b = com.google.firebase.encoders.c.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88774c = com.google.firebase.encoders.c.d("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88775d = com.google.firebase.encoders.c.d("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88776e = com.google.firebase.encoders.c.d("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88777f = com.google.firebase.encoders.c.d("firebaseInstallationId");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88778g = com.google.firebase.encoders.c.d("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88779h = com.google.firebase.encoders.c.d("appQualitySessionId");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88780i = com.google.firebase.encoders.c.d("buildVersion");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88781j = com.google.firebase.encoders.c.d("displayVersion");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88782k = com.google.firebase.encoders.c.d("session");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88783l = com.google.firebase.encoders.c.d("ndkPayload");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88784m = com.google.firebase.encoders.c.d("appExitInfo");

        private d() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0 g0Var, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88773b, g0Var.m());
            eVar.q(f88774c, g0Var.i());
            eVar.j(f88775d, g0Var.l());
            eVar.q(f88776e, g0Var.j());
            eVar.q(f88777f, g0Var.h());
            eVar.q(f88778g, g0Var.g());
            eVar.q(f88779h, g0Var.d());
            eVar.q(f88780i, g0Var.e());
            eVar.q(f88781j, g0Var.f());
            eVar.q(f88782k, g0Var.n());
            eVar.q(f88783l, g0Var.k());
            eVar.q(f88784m, g0Var.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class e implements com.google.firebase.encoders.d<g0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f88785a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88786b = com.google.firebase.encoders.c.d("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88787c = com.google.firebase.encoders.c.d("orgId");

        private e() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.e eVar, com.google.firebase.encoders.e eVar2) throws IOException {
            eVar2.q(f88786b, eVar.b());
            eVar2.q(f88787c, eVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class f implements com.google.firebase.encoders.d<g0.e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f88788a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88789b = com.google.firebase.encoders.c.d("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88790c = com.google.firebase.encoders.c.d("contents");

        private f() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.e.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88789b, bVar.c());
            eVar.q(f88790c, bVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class g implements com.google.firebase.encoders.d<g0.f.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f88791a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88792b = com.google.firebase.encoders.c.d("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88793c = com.google.firebase.encoders.c.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88794d = com.google.firebase.encoders.c.d("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88795e = com.google.firebase.encoders.c.d("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88796f = com.google.firebase.encoders.c.d("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88797g = com.google.firebase.encoders.c.d("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88798h = com.google.firebase.encoders.c.d("developmentPlatformVersion");

        private g() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88792b, aVar.e());
            eVar.q(f88793c, aVar.h());
            eVar.q(f88794d, aVar.d());
            eVar.q(f88795e, aVar.g());
            eVar.q(f88796f, aVar.f());
            eVar.q(f88797g, aVar.b());
            eVar.q(f88798h, aVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class h implements com.google.firebase.encoders.d<g0.f.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f88799a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88800b = com.google.firebase.encoders.c.d("clsId");

        private h() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.a.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88800b, bVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class i implements com.google.firebase.encoders.d<g0.f.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f88801a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88802b = com.google.firebase.encoders.c.d("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88803c = com.google.firebase.encoders.c.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88804d = com.google.firebase.encoders.c.d("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88805e = com.google.firebase.encoders.c.d("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88806f = com.google.firebase.encoders.c.d("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88807g = com.google.firebase.encoders.c.d("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88808h = com.google.firebase.encoders.c.d("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88809i = com.google.firebase.encoders.c.d("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88810j = com.google.firebase.encoders.c.d("modelClass");

        private i() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.c cVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.j(f88802b, cVar.b());
            eVar.q(f88803c, cVar.f());
            eVar.j(f88804d, cVar.c());
            eVar.i(f88805e, cVar.h());
            eVar.i(f88806f, cVar.d());
            eVar.h(f88807g, cVar.j());
            eVar.j(f88808h, cVar.i());
            eVar.q(f88809i, cVar.e());
            eVar.q(f88810j, cVar.g());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class j implements com.google.firebase.encoders.d<g0.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f88811a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88812b = com.google.firebase.encoders.c.d("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88813c = com.google.firebase.encoders.c.d("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88814d = com.google.firebase.encoders.c.d("appQualitySessionId");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88815e = com.google.firebase.encoders.c.d("startedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88816f = com.google.firebase.encoders.c.d("endedAt");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88817g = com.google.firebase.encoders.c.d("crashed");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88818h = com.google.firebase.encoders.c.d("app");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88819i = com.google.firebase.encoders.c.d("user");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88820j = com.google.firebase.encoders.c.d("os");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88821k = com.google.firebase.encoders.c.d("device");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88822l = com.google.firebase.encoders.c.d("events");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88823m = com.google.firebase.encoders.c.d("generatorType");

        private j() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f fVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88812b, fVar.g());
            eVar.q(f88813c, fVar.j());
            eVar.q(f88814d, fVar.c());
            eVar.i(f88815e, fVar.l());
            eVar.q(f88816f, fVar.e());
            eVar.h(f88817g, fVar.n());
            eVar.q(f88818h, fVar.b());
            eVar.q(f88819i, fVar.m());
            eVar.q(f88820j, fVar.k());
            eVar.q(f88821k, fVar.d());
            eVar.q(f88822l, fVar.f());
            eVar.j(f88823m, fVar.h());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class k implements com.google.firebase.encoders.d<g0.f.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f88824a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88825b = com.google.firebase.encoders.c.d("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88826c = com.google.firebase.encoders.c.d("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88827d = com.google.firebase.encoders.c.d("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88828e = com.google.firebase.encoders.c.d("background");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88829f = com.google.firebase.encoders.c.d("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88830g = com.google.firebase.encoders.c.d("appProcessDetails");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88831h = com.google.firebase.encoders.c.d("uiOrientation");

        private k() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88825b, aVar.f());
            eVar.q(f88826c, aVar.e());
            eVar.q(f88827d, aVar.g());
            eVar.q(f88828e, aVar.c());
            eVar.q(f88829f, aVar.d());
            eVar.q(f88830g, aVar.b());
            eVar.j(f88831h, aVar.h());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class l implements com.google.firebase.encoders.d<g0.f.d.a.b.AbstractC0944a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f88832a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88833b = com.google.firebase.encoders.c.d("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88834c = com.google.firebase.encoders.c.d("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88835d = com.google.firebase.encoders.c.d("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88836e = com.google.firebase.encoders.c.d("uuid");

        private l() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b.AbstractC0944a abstractC0944a, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f88833b, abstractC0944a.b());
            eVar.i(f88834c, abstractC0944a.d());
            eVar.q(f88835d, abstractC0944a.c());
            eVar.q(f88836e, abstractC0944a.f());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class m implements com.google.firebase.encoders.d<g0.f.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f88837a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88838b = com.google.firebase.encoders.c.d("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88839c = com.google.firebase.encoders.c.d("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88840d = com.google.firebase.encoders.c.d("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88841e = com.google.firebase.encoders.c.d("signal");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88842f = com.google.firebase.encoders.c.d("binaries");

        private m() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88838b, bVar.f());
            eVar.q(f88839c, bVar.d());
            eVar.q(f88840d, bVar.b());
            eVar.q(f88841e, bVar.e());
            eVar.q(f88842f, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class n implements com.google.firebase.encoders.d<g0.f.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f88843a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88844b = com.google.firebase.encoders.c.d("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88845c = com.google.firebase.encoders.c.d("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88846d = com.google.firebase.encoders.c.d("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88847e = com.google.firebase.encoders.c.d("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88848f = com.google.firebase.encoders.c.d("overflowCount");

        private n() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b.c cVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88844b, cVar.f());
            eVar.q(f88845c, cVar.e());
            eVar.q(f88846d, cVar.c());
            eVar.q(f88847e, cVar.b());
            eVar.j(f88848f, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class o implements com.google.firebase.encoders.d<g0.f.d.a.b.AbstractC0948d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f88849a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88850b = com.google.firebase.encoders.c.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88851c = com.google.firebase.encoders.c.d("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88852d = com.google.firebase.encoders.c.d("address");

        private o() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b.AbstractC0948d abstractC0948d, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88850b, abstractC0948d.d());
            eVar.q(f88851c, abstractC0948d.c());
            eVar.i(f88852d, abstractC0948d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class p implements com.google.firebase.encoders.d<g0.f.d.a.b.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f88853a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88854b = com.google.firebase.encoders.c.d("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88855c = com.google.firebase.encoders.c.d("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88856d = com.google.firebase.encoders.c.d("frames");

        private p() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b.e eVar, com.google.firebase.encoders.e eVar2) throws IOException {
            eVar2.q(f88854b, eVar.d());
            eVar2.j(f88855c, eVar.c());
            eVar2.q(f88856d, eVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class q implements com.google.firebase.encoders.d<g0.f.d.a.b.e.AbstractC0951b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f88857a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88858b = com.google.firebase.encoders.c.d("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88859c = com.google.firebase.encoders.c.d("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88860d = com.google.firebase.encoders.c.d("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88861e = com.google.firebase.encoders.c.d("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88862f = com.google.firebase.encoders.c.d("importance");

        private q() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.b.e.AbstractC0951b abstractC0951b, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f88858b, abstractC0951b.e());
            eVar.q(f88859c, abstractC0951b.f());
            eVar.q(f88860d, abstractC0951b.b());
            eVar.i(f88861e, abstractC0951b.d());
            eVar.j(f88862f, abstractC0951b.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class r implements com.google.firebase.encoders.d<g0.f.d.a.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r f88863a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88864b = com.google.firebase.encoders.c.d("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88865c = com.google.firebase.encoders.c.d("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88866d = com.google.firebase.encoders.c.d("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88867e = com.google.firebase.encoders.c.d("defaultProcess");

        private r() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.a.c cVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88864b, cVar.d());
            eVar.j(f88865c, cVar.c());
            eVar.j(f88866d, cVar.b());
            eVar.h(f88867e, cVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class s implements com.google.firebase.encoders.d<g0.f.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f88868a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88869b = com.google.firebase.encoders.c.d("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88870c = com.google.firebase.encoders.c.d("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88871d = com.google.firebase.encoders.c.d("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88872e = com.google.firebase.encoders.c.d("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88873f = com.google.firebase.encoders.c.d("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88874g = com.google.firebase.encoders.c.d("diskUsed");

        private s() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.c cVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88869b, cVar.b());
            eVar.j(f88870c, cVar.c());
            eVar.h(f88871d, cVar.g());
            eVar.j(f88872e, cVar.e());
            eVar.i(f88873f, cVar.f());
            eVar.i(f88874g, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class t implements com.google.firebase.encoders.d<g0.f.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final t f88875a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88876b = com.google.firebase.encoders.c.d("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88877c = com.google.firebase.encoders.c.d("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88878d = com.google.firebase.encoders.c.d("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88879e = com.google.firebase.encoders.c.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88880f = com.google.firebase.encoders.c.d("log");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88881g = com.google.firebase.encoders.c.d("rollouts");

        private t() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d dVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f88876b, dVar.f());
            eVar.q(f88877c, dVar.g());
            eVar.q(f88878d, dVar.b());
            eVar.q(f88879e, dVar.c());
            eVar.q(f88880f, dVar.d());
            eVar.q(f88881g, dVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class u implements com.google.firebase.encoders.d<g0.f.d.AbstractC0954d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final u f88882a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88883b = com.google.firebase.encoders.c.d("content");

        private u() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.AbstractC0954d abstractC0954d, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88883b, abstractC0954d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class v implements com.google.firebase.encoders.d<g0.f.d.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final v f88884a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88885b = com.google.firebase.encoders.c.d("rolloutVariant");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88886c = com.google.firebase.encoders.c.d("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88887d = com.google.firebase.encoders.c.d("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88888e = com.google.firebase.encoders.c.d("templateVersion");

        private v() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.e eVar, com.google.firebase.encoders.e eVar2) throws IOException {
            eVar2.q(f88885b, eVar.d());
            eVar2.q(f88886c, eVar.b());
            eVar2.q(f88887d, eVar.c());
            eVar2.i(f88888e, eVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class w implements com.google.firebase.encoders.d<g0.f.d.e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f88889a = new w();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88890b = com.google.firebase.encoders.c.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88891c = com.google.firebase.encoders.c.d("variantId");

        private w() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.e.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88890b, bVar.b());
            eVar.q(f88891c, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class x implements com.google.firebase.encoders.d<g0.f.d.AbstractC0955f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final x f88892a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88893b = com.google.firebase.encoders.c.d("assignments");

        private x() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.d.AbstractC0955f abstractC0955f, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88893b, abstractC0955f.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class y implements com.google.firebase.encoders.d<g0.f.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final y f88894a = new y();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88895b = com.google.firebase.encoders.c.d("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88896c = com.google.firebase.encoders.c.d("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88897d = com.google.firebase.encoders.c.d("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88898e = com.google.firebase.encoders.c.d("jailbroken");

        private y() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.e eVar, com.google.firebase.encoders.e eVar2) throws IOException {
            eVar2.j(f88895b, eVar.c());
            eVar2.q(f88896c, eVar.d());
            eVar2.q(f88897d, eVar.b());
            eVar2.h(f88898e, eVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class z implements com.google.firebase.encoders.d<g0.f.AbstractC0956f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final z f88899a = new z();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88900b = com.google.firebase.encoders.c.d("identifier");

        private z() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g0.f.AbstractC0956f abstractC0956f, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88900b, abstractC0956f.b());
        }
    }

    private a() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        d dVar = d.f88772a;
        bVar.b(g0.class, dVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.b.class, dVar);
        j jVar = j.f88811a;
        bVar.b(g0.f.class, jVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.i.class, jVar);
        g gVar = g.f88791a;
        bVar.b(g0.f.a.class, gVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.j.class, gVar);
        h hVar = h.f88799a;
        bVar.b(g0.f.a.b.class, hVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.k.class, hVar);
        z zVar = z.f88899a;
        bVar.b(g0.f.AbstractC0956f.class, zVar);
        bVar.b(b0.class, zVar);
        y yVar = y.f88894a;
        bVar.b(g0.f.e.class, yVar);
        bVar.b(a0.class, yVar);
        i iVar = i.f88801a;
        bVar.b(g0.f.c.class, iVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.l.class, iVar);
        t tVar = t.f88875a;
        bVar.b(g0.f.d.class, tVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.m.class, tVar);
        k kVar = k.f88824a;
        bVar.b(g0.f.d.a.class, kVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.n.class, kVar);
        m mVar = m.f88837a;
        bVar.b(g0.f.d.a.b.class, mVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.o.class, mVar);
        p pVar = p.f88853a;
        bVar.b(g0.f.d.a.b.e.class, pVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.s.class, pVar);
        q qVar = q.f88857a;
        bVar.b(g0.f.d.a.b.e.AbstractC0951b.class, qVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.t.class, qVar);
        n nVar = n.f88843a;
        bVar.b(g0.f.d.a.b.c.class, nVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.q.class, nVar);
        b bVar2 = b.f88759a;
        bVar.b(g0.a.class, bVar2);
        bVar.b(com.google.firebase.crashlytics.internal.model.d.class, bVar2);
        C0937a c0937a = C0937a.f88755a;
        bVar.b(g0.a.AbstractC0939a.class, c0937a);
        bVar.b(com.google.firebase.crashlytics.internal.model.e.class, c0937a);
        o oVar = o.f88849a;
        bVar.b(g0.f.d.a.b.AbstractC0948d.class, oVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.r.class, oVar);
        l lVar = l.f88832a;
        bVar.b(g0.f.d.a.b.AbstractC0944a.class, lVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.p.class, lVar);
        c cVar = c.f88769a;
        bVar.b(g0.d.class, cVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.f.class, cVar);
        r rVar = r.f88863a;
        bVar.b(g0.f.d.a.c.class, rVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.u.class, rVar);
        s sVar = s.f88868a;
        bVar.b(g0.f.d.c.class, sVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.v.class, sVar);
        u uVar = u.f88882a;
        bVar.b(g0.f.d.AbstractC0954d.class, uVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.w.class, uVar);
        x xVar = x.f88892a;
        bVar.b(g0.f.d.AbstractC0955f.class, xVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.z.class, xVar);
        v vVar = v.f88884a;
        bVar.b(g0.f.d.e.class, vVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.x.class, vVar);
        w wVar = w.f88889a;
        bVar.b(g0.f.d.e.b.class, wVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.y.class, wVar);
        e eVar = e.f88785a;
        bVar.b(g0.e.class, eVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.g.class, eVar);
        f fVar = f.f88788a;
        bVar.b(g0.e.b.class, fVar);
        bVar.b(com.google.firebase.crashlytics.internal.model.h.class, fVar);
    }
}