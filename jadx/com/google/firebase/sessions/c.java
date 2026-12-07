package com.google.firebase.sessions;

import java.io.IOException;

/* JADX INFO: compiled from: AutoSessionEventEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f90212a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f90213b = new c();

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class a implements com.google.firebase.encoders.d<com.google.firebase.sessions.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f90214a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90215b = com.google.firebase.encoders.c.d("packageName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90216c = com.google.firebase.encoders.c.d("versionName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90217d = com.google.firebase.encoders.c.d("appBuildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90218e = com.google.firebase.encoders.c.d("deviceManufacturer");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90219f = com.google.firebase.encoders.c.d("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90220g = com.google.firebase.encoders.c.d("appProcessDetails");

        private a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.sessions.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90215b, aVar.m());
            eVar.q(f90216c, aVar.n());
            eVar.q(f90217d, aVar.i());
            eVar.q(f90218e, aVar.l());
            eVar.q(f90219f, aVar.k());
            eVar.q(f90220g, aVar.j());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class b implements com.google.firebase.encoders.d<com.google.firebase.sessions.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f90221a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90222b = com.google.firebase.encoders.c.d("appId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90223c = com.google.firebase.encoders.c.d("deviceModel");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90224d = com.google.firebase.encoders.c.d("sessionSdkVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90225e = com.google.firebase.encoders.c.d("osVersion");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90226f = com.google.firebase.encoders.c.d("logEnvironment");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90227g = com.google.firebase.encoders.c.d("androidAppInfo");

        private b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.sessions.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90222b, bVar.j());
            eVar.q(f90223c, bVar.k());
            eVar.q(f90224d, bVar.n());
            eVar.q(f90225e, bVar.m());
            eVar.q(f90226f, bVar.l());
            eVar.q(f90227g, bVar.i());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class C0974c implements com.google.firebase.encoders.d<com.google.firebase.sessions.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0974c f90228a = new C0974c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90229b = com.google.firebase.encoders.c.d("performance");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90230c = com.google.firebase.encoders.c.d("crashlytics");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90231d = com.google.firebase.encoders.c.d("sessionSamplingRate");

        private C0974c() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.sessions.f fVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90229b, fVar.g());
            eVar.q(f90230c, fVar.f());
            eVar.l(f90231d, fVar.h());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class d implements com.google.firebase.encoders.d<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f90232a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90233b = com.google.firebase.encoders.c.d("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90234c = com.google.firebase.encoders.c.d("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90235d = com.google.firebase.encoders.c.d("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90236e = com.google.firebase.encoders.c.d("defaultProcess");

        private d() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90233b, vVar.i());
            eVar.j(f90234c, vVar.h());
            eVar.j(f90235d, vVar.g());
            eVar.h(f90236e, vVar.j());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class e implements com.google.firebase.encoders.d<c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f90237a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90238b = com.google.firebase.encoders.c.d("eventType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90239c = com.google.firebase.encoders.c.d("sessionData");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90240d = com.google.firebase.encoders.c.d("applicationInfo");

        private e() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c0 c0Var, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90238b, c0Var.g());
            eVar.q(f90239c, c0Var.h());
            eVar.q(f90240d, c0Var.f());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class f implements com.google.firebase.encoders.d<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f90241a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90242b = com.google.firebase.encoders.c.d("sessionId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90243c = com.google.firebase.encoders.c.d("firstSessionId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90244d = com.google.firebase.encoders.c.d("sessionIndex");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90245e = com.google.firebase.encoders.c.d("eventTimestampUs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90246f = com.google.firebase.encoders.c.d("dataCollectionStatus");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90247g = com.google.firebase.encoders.c.d("firebaseInstallationId");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90248h = com.google.firebase.encoders.c.d("firebaseAuthenticationToken");

        private f() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(h0 h0Var, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90242b, h0Var.o());
            eVar.q(f90243c, h0Var.n());
            eVar.j(f90244d, h0Var.p());
            eVar.i(f90245e, h0Var.k());
            eVar.q(f90246f, h0Var.j());
            eVar.q(f90247g, h0Var.m());
            eVar.q(f90248h, h0Var.l());
        }
    }

    private c() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        bVar.b(c0.class, e.f90237a);
        bVar.b(h0.class, f.f90241a);
        bVar.b(com.google.firebase.sessions.f.class, C0974c.f90228a);
        bVar.b(com.google.firebase.sessions.b.class, b.f90221a);
        bVar.b(com.google.firebase.sessions.a.class, a.f90214a);
        bVar.b(v.class, d.f90232a);
    }
}