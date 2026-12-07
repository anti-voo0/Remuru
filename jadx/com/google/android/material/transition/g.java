package com.google.android.material.transition;

import android.graphics.RectF;

/* JADX INFO: compiled from: FitModeEvaluators.java */
/* JADX INFO: loaded from: classes4.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f81519a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f81520b = new b();

    /* JADX INFO: compiled from: FitModeEvaluators.java */
    class a implements f {
        a() {
        }

        @Override // com.google.android.material.transition.f
        public h a(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            float fN = v.n(f13, f15, f11, f12, f10, true);
            float f17 = fN / f13;
            float f18 = fN / f15;
            return new h(f17, f18, fN, f14 * f17, fN, f16 * f18);
        }

        @Override // com.google.android.material.transition.f
        public boolean b(h hVar) {
            return hVar.f81524d > hVar.f81526f;
        }

        @Override // com.google.android.material.transition.f
        public void c(RectF rectF, float f10, h hVar) {
            rectF.bottom -= Math.abs(hVar.f81526f - hVar.f81524d) * f10;
        }
    }

    /* JADX INFO: compiled from: FitModeEvaluators.java */
    class b implements f {
        b() {
        }

        @Override // com.google.android.material.transition.f
        public h a(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
            float fN = v.n(f14, f16, f11, f12, f10, true);
            float f17 = fN / f14;
            float f18 = fN / f16;
            return new h(f17, f18, f13 * f17, fN, f15 * f18, fN);
        }

        @Override // com.google.android.material.transition.f
        public boolean b(h hVar) {
            return hVar.f81523c > hVar.f81525e;
        }

        @Override // com.google.android.material.transition.f
        public void c(RectF rectF, float f10, h hVar) {
            float fAbs = (Math.abs(hVar.f81525e - hVar.f81523c) / 2.0f) * f10;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }
    }

    private g() {
    }

    static f a(int i10, boolean z10, RectF rectF, RectF rectF2) {
        if (i10 == 0) {
            return b(z10, rectF, rectF2) ? f81519a : f81520b;
        }
        if (i10 == 1) {
            return f81519a;
        }
        if (i10 == 2) {
            return f81520b;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid fit mode: ", i10));
    }

    private static boolean b(boolean z10, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        return z10 ? (fHeight2 * fWidth) / fWidth2 >= fHeight : (fWidth2 * fHeight) / fWidth >= fHeight2;
    }
}