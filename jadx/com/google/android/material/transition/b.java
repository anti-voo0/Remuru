package com.google.android.material.transition;

/* JADX INFO: compiled from: FadeModeEvaluators.java */
/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.material.transition.a f81495a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.material.transition.a f81496b = new C0846b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.material.transition.a f81497c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.material.transition.a f81498d = new d();

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class a implements com.google.android.material.transition.a {
        a() {
        }

        @Override // com.google.android.material.transition.a
        public com.google.android.material.transition.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.c.a(255, v.o(0, 255, f11, f12, f10));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class C0846b implements com.google.android.material.transition.a {
        C0846b() {
        }

        @Override // com.google.android.material.transition.a
        public com.google.android.material.transition.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.c.b(v.o(255, 0, f11, f12, f10), 255);
        }
    }

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class c implements com.google.android.material.transition.a {
        c() {
        }

        @Override // com.google.android.material.transition.a
        public com.google.android.material.transition.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.c.b(v.o(255, 0, f11, f12, f10), v.o(0, 255, f11, f12, f10));
        }
    }

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class d implements com.google.android.material.transition.a {
        d() {
        }

        @Override // com.google.android.material.transition.a
        public com.google.android.material.transition.c a(float f10, float f11, float f12, float f13) {
            float fA = androidx.appcompat.graphics.drawable.d.a(f12, f11, f13, f11);
            return com.google.android.material.transition.c.b(v.o(255, 0, f11, fA, f10), v.o(0, 255, fA, f12, f10));
        }
    }

    private b() {
    }

    static com.google.android.material.transition.a a(int i10, boolean z10) {
        if (i10 == 0) {
            return z10 ? f81495a : f81496b;
        }
        if (i10 == 1) {
            return z10 ? f81496b : f81495a;
        }
        if (i10 == 2) {
            return f81497c;
        }
        if (i10 == 3) {
            return f81498d;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid fade mode: ", i10));
    }
}