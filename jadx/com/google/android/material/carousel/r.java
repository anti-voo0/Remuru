package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.g;
import com.google.android.material.carousel.k;

/* JADX INFO: compiled from: UncontainedCarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78523c = 0.85f;

    private float k(float f10, float f11, float f12) {
        float fMax = Math.max(1.5f * f12, f10);
        float f13 = f78523c * f11;
        if (fMax > f13) {
            fMax = Math.max(f13, f12 * 1.2f);
        }
        return Math.min(f11, fMax);
    }

    private k l(int i10, float f10, float f11, int i11, float f12, float f13, float f14) {
        float fMin = Math.min(f13, f11);
        float fB = g.b(fMin, f11, f10);
        float fB2 = g.b(f12, f11, f10);
        float f15 = f12 / 2.0f;
        float f16 = (f14 + 0.0f) - f15;
        float f17 = f16 + f15;
        float f18 = fMin / 2.0f;
        float f19 = (f11 / 2.0f) + f17;
        float f20 = (i11 * f11) + f17;
        k.b bVar = new k.b(f11, i10);
        bVar.d((f16 - f15) - f18, fB, fMin, false, true);
        bVar.d(f16, fB2, f12, false, false);
        bVar.h(f19, 0.0f, f11, i11, true);
        bVar.d(f20 + f15, fB2, f12, false, false);
        bVar.a(f20 + f12 + f18, fB, fMin);
        return bVar.i();
    }

    private k m(Context context, float f10, int i10, float f11, int i11, float f12, int i12, float f13) {
        float fMin = Math.min(f13, f11);
        float fMax = Math.max(fMin, 0.5f * f12);
        float fB = g.b(fMax, f11, f10);
        float fB2 = g.b(fMin, f11, f10);
        float fB3 = g.b(f12, f11, f10);
        float f14 = (i11 * f11) + 0.0f;
        k.b bVar = new k.b(f11, i10);
        bVar.d(0.0f - (fMax / 2.0f), fB, fMax, false, true);
        bVar.h(f11 / 2.0f, 0.0f, f11, i11, true);
        if (i12 > 0) {
            float f15 = (f12 / 2.0f) + f14;
            f14 += f12;
            bVar.d(f15, fB3, f12, false, false);
        }
        bVar.a((h.f(context) / 2.0f) + f14, fB2, fMin);
        return bVar.i();
    }

    @Override // com.google.android.material.carousel.g
    g.a e() {
        return g.a.UNCONTAINED;
    }

    @Override // com.google.android.material.carousel.g
    @o0
    public k g(@o0 b bVar, @o0 View view) {
        int iD = bVar.i() ? bVar.d() : bVar.b();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.i()) {
            f10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f11 = measuredHeight;
        float f12 = f10;
        float f13 = f11 + f12;
        float f14 = h.f(view.getContext()) + f12;
        float f15 = h.f(view.getContext()) + f12;
        int iMax = Math.max(1, (int) Math.floor(r1 / f13));
        float f16 = iD - (iMax * f13);
        if (bVar.f() == 1) {
            float f17 = f16 / 2.0f;
            return l(iD, f12, f13, iMax, Math.max(Math.min(3.0f * f17, f13), d() + f12), f15, f17);
        }
        int i10 = 1;
        if (f16 <= 0.0f) {
            i10 = 0;
        }
        return m(view.getContext(), f12, iD, f13, iMax, k(f14, f13, f16), i10, f15);
    }
}