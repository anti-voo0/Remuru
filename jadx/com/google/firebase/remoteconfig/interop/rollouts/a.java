package com.google.firebase.remoteconfig.interop.rollouts;

import java.io.IOException;

/* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements n6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f90110a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n6.a f90111b = new a();

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.interop.rollouts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoRolloutAssignmentEncoder.java */
    private static final class C0968a implements com.google.firebase.encoders.d<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0968a f90112a = new C0968a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90113b = com.google.firebase.encoders.c.d("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90114c = com.google.firebase.encoders.c.d("variantId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90115d = com.google.firebase.encoders.c.d("parameterKey");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90116e = com.google.firebase.encoders.c.d("parameterValue");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.c f90117f = com.google.firebase.encoders.c.d("templateVersion");

        private C0968a() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d dVar, com.google.firebase.encoders.e eVar) throws IOException {
            eVar.q(f90113b, dVar.f());
            eVar.q(f90114c, dVar.h());
            eVar.q(f90115d, dVar.d());
            eVar.q(f90116e, dVar.e());
            eVar.i(f90117f, dVar.g());
        }
    }

    private a() {
    }

    @Override // n6.a
    public void a(n6.b<?> bVar) {
        C0968a c0968a = C0968a.f90112a;
        bVar.b(d.class, c0968a);
        bVar.b(b.class, c0968a);
    }
}