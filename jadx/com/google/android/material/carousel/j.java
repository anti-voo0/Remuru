package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.compose.material3.bb;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: HeroCarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f78482d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f78483e = {0, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78484c = 0;

    @Override // com.google.android.material.carousel.g
    @o0
    public k g(@o0 b bVar, @o0 View view) {
        int iB = bVar.b();
        if (bVar.i()) {
            iB = bVar.d();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredWidth = view.getMeasuredWidth() * 2;
        if (bVar.i()) {
            f10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredWidth = view.getMeasuredHeight() * 2;
        }
        float fD = d() + f10;
        float fMax = Math.max(c() + f10, fD);
        float f11 = iB;
        float fMin = Math.min(measuredWidth + f10, f11);
        float fD2 = o1.a.d((measuredWidth / 3.0f) + f10, fD + f10, fMax + f10);
        float f12 = (fMin + fD2) / 2.0f;
        int i10 = 0;
        int[] iArr = f11 < 2.0f * fD ? new int[]{0} : f78482d;
        int iMax = (int) Math.max(1.0d, Math.floor(bb.a(fMax, h.i(r1), f11, fMin)));
        int iCeil = (((int) Math.ceil(f11 / fMin)) - iMax) + 1;
        int[] iArr2 = new int[iCeil];
        for (int i11 = 0; i11 < iCeil; i11++) {
            iArr2[i11] = iMax + i11;
        }
        int i12 = bVar.f() == 1 ? 1 : 0;
        a aVarC = a.c(f11, fD2, fD, fMax, i12 != 0 ? g.a(iArr) : iArr, f12, i12 != 0 ? g.a(f78483e) : f78483e, fMin, iArr2);
        this.f78484c = aVarC.e();
        if (aVarC.e() > bVar.a()) {
            aVarC = a.c(f11, fD2, fD, fMax, iArr, f12, f78483e, fMin, iArr2);
        } else {
            i10 = i12;
        }
        return h.d(view.getContext(), f10, iB, aVarC, i10);
    }

    @Override // com.google.android.material.carousel.g
    public boolean j(@o0 b bVar, int i10) {
        if (bVar.f() == 1) {
            return (i10 < this.f78484c && bVar.a() >= this.f78484c) || (i10 >= this.f78484c && bVar.a() < this.f78484c);
        }
        return false;
    }
}