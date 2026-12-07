package com.google.firebase.crashlytics.internal.metadata;

import java.io.IOException;

/* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f88672a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f88673b = new a();

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.metadata.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
    private static final class C0936a implements com.google.firebase.encoders.d<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0936a f88674a = new C0936a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88675b = com.google.firebase.encoders.c.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88676c = com.google.firebase.encoders.c.d("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88677d = com.google.firebase.encoders.c.d("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88678e = com.google.firebase.encoders.c.d("variantId");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f88679f = com.google.firebase.encoders.c.d("templateVersion");

        private C0936a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(i iVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f88675b, iVar.e());
            eVar.q(f88676c, iVar.c());
            eVar.q(f88677d, iVar.d());
            eVar.q(f88678e, iVar.g());
            eVar.i(f88679f, iVar.f());
        }
    }

    private a() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        C0936a c0936a = C0936a.f88674a;
        bVar.b(i.class, c0936a);
        bVar.b(b.class, c0936a);
    }
}