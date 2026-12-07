package com.google.android.datatransport.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f77405a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f77406b = new b();

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class a implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f77407a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77408b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("window"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77409c = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("logSourceMetrics"));

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77410d = com.google.android.datatransport.runtime.a.a(3, com.google.firebase.encoders.c.a("globalMetrics"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77411e = com.google.android.datatransport.runtime.a.a(4, com.google.firebase.encoders.c.a("appNamespace"));

        private a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77408b, aVar.g());
            eVar.q(f77409c, aVar.e());
            eVar.q(f77410d, aVar.d());
            eVar.q(f77411e, aVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0814b implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0814b f77412a = new C0814b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77413b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("storageMetrics"));

        private C0814b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77413b, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f77414a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77415b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("eventsDroppedCount"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77416c = com.google.android.datatransport.runtime.a.a(3, com.google.firebase.encoders.c.a("reason"));

        private c() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.c cVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f77415b, cVar.b());
            eVar.q(f77416c, cVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class d implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f77417a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77418b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("logSource"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77419c = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("logEventDropped"));

        private d() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.d dVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77418b, dVar.c());
            eVar.q(f77419c, dVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class e implements com.google.firebase.encoders.d<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f77420a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77421b = com.google.firebase.encoders.c.d("clientMetrics");

        private e() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f77421b, oVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class f implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f77422a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77423b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("currentCacheSizeBytes"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77424c = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("maxCacheSizeBytes"));

        private f() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.e eVar, com.google.firebase.encoders.e eVar2) throws IOException {
            eVar2.i(f77423b, eVar.a());
            eVar2.i(f77424c, eVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class g implements com.google.firebase.encoders.d<com.google.android.datatransport.runtime.firebase.transport.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f77425a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77426b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("startMs"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f77427c = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("endMs"));

        private g() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.f fVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f77426b, fVar.c());
            eVar.i(f77427c, fVar.b());
        }
    }

    private b() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        bVar.b(o.class, e.f77420a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.a.class, a.f77407a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.f.class, g.f77425a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.d.class, d.f77417a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.c.class, c.f77414a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.b.class, C0814b.f77412a);
        bVar.b(com.google.android.datatransport.runtime.firebase.transport.e.class, f.f77422a);
    }
}