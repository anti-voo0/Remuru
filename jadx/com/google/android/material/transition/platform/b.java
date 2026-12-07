package com.google.android.material.transition.platform;

import androidx.annotation.x0;

/* JADX INFO: compiled from: FadeModeEvaluators.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.material.transition.platform.a f81596a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.material.transition.platform.a f81597b = new C0847b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.material.transition.platform.a f81598c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.material.transition.platform.a f81599d = new d();

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class a implements com.google.android.material.transition.platform.a {
        a() {
        }

        @Override // com.google.android.material.transition.platform.a
        public com.google.android.material.transition.platform.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.platform.c.a(255, w.o(0, 255, f11, f12, f10));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class C0847b implements com.google.android.material.transition.platform.a {
        C0847b() {
        }

        @Override // com.google.android.material.transition.platform.a
        public com.google.android.material.transition.platform.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.platform.c.b(w.o(255, 0, f11, f12, f10), 255);
        }
    }

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class c implements com.google.android.material.transition.platform.a {
        c() {
        }

        @Override // com.google.android.material.transition.platform.a
        public com.google.android.material.transition.platform.c a(float f10, float f11, float f12, float f13) {
            return com.google.android.material.transition.platform.c.b(w.o(255, 0, f11, f12, f10), w.o(0, 255, f11, f12, f10));
        }
    }

    /* JADX INFO: compiled from: FadeModeEvaluators.java */
    class d implements com.google.android.material.transition.platform.a {
        d() {
        }

        @Override // com.google.android.material.transition.platform.a
        public com.google.android.material.transition.platform.c a(float f10, float f11, float f12, float f13) {
            float fA = androidx.appcompat.graphics.drawable.d.a(f12, f11, f13, f11);
            return com.google.android.material.transition.platform.c.b(w.o(255, 0, f11, fA, f10), w.o(0, 255, fA, f12, f10));
        }
    }

    private b() {
    }

    static com.google.android.material.transition.platform.a a(int i10, boolean z10) {
        if (i10 == 0) {
            return z10 ? f81596a : f81597b;
        }
        if (i10 == 1) {
            return z10 ? f81597b : f81596a;
        }
        if (i10 == 2) {
            return f81598c;
        }
        if (i10 == 3) {
            return f81599d;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid fade mode: ", i10));
    }
}