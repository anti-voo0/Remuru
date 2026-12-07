package com.google.firebase.messaging;

import com.google.firebase.encoders.c;
import java.io.IOException;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f89691a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f89692b = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0964a implements com.google.firebase.encoders.d<com.google.firebase.messaging.reporting.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0964a f89693a = new C0964a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89694b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("projectNumber"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89695c = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("messageId"));

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89696d = com.google.android.datatransport.runtime.a.a(3, com.google.firebase.encoders.c.a("instanceId"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89697e = com.google.android.datatransport.runtime.a.a(4, com.google.firebase.encoders.c.a("messageType"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89698f = com.google.android.datatransport.runtime.a.a(5, com.google.firebase.encoders.c.a("sdkPlatform"));

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89699g = com.google.android.datatransport.runtime.a.a(6, com.google.firebase.encoders.c.a("packageName"));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89700h = com.google.android.datatransport.runtime.a.a(7, com.google.firebase.encoders.c.a("collapseKey"));

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89701i = com.google.android.datatransport.runtime.a.a(8, com.google.firebase.encoders.c.a("priority"));

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89702j = com.google.android.datatransport.runtime.a.a(9, com.google.firebase.encoders.c.a("ttl"));

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89703k = com.google.android.datatransport.runtime.a.a(10, com.google.firebase.encoders.c.a("topic"));

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89705m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89706n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89707o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89708p;

        static {
            c.b bVarA = com.google.firebase.encoders.c.a("bulkId");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.d(11);
            bVarA.b(aVar.a());
            f89704l = bVarA.a();
            f89705m = com.google.android.datatransport.runtime.a.a(12, com.google.firebase.encoders.c.a("event"));
            f89706n = com.google.android.datatransport.runtime.a.a(13, com.google.firebase.encoders.c.a("analyticsLabel"));
            f89707o = com.google.android.datatransport.runtime.a.a(14, com.google.firebase.encoders.c.a("campaignId"));
            f89708p = com.google.android.datatransport.runtime.a.a(15, com.google.firebase.encoders.c.a("composerLabel"));
        }

        private C0964a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.messaging.reporting.a aVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.i(f89694b, aVar.m());
            eVar.q(f89695c, aVar.i());
            eVar.q(f89696d, aVar.h());
            eVar.q(f89697e, aVar.j());
            eVar.q(f89698f, aVar.n());
            eVar.q(f89699g, aVar.k());
            eVar.q(f89700h, aVar.d());
            eVar.j(f89701i, aVar.l());
            eVar.j(f89702j, aVar.p());
            eVar.q(f89703k, aVar.o());
            eVar.i(f89704l, aVar.b());
            eVar.q(f89705m, aVar.g());
            eVar.q(f89706n, aVar.a());
            eVar.i(f89707o, aVar.c());
            eVar.q(f89708p, aVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class b implements com.google.firebase.encoders.d<com.google.firebase.messaging.reporting.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f89709a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89710b = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("messagingClientEvent"));

        private b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.messaging.reporting.b bVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f89710b, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements com.google.firebase.encoders.d<q0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f89711a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f89712b = com.google.firebase.encoders.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(q0 q0Var, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f89712b, q0Var.c());
        }
    }

    private a() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        bVar.b(q0.class, c.f89711a);
        bVar.b(com.google.firebase.messaging.reporting.b.class, b.f89709a);
        bVar.b(com.google.firebase.messaging.reporting.a.class, C0964a.f89693a);
    }
}