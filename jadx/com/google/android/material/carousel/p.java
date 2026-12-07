package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.compose.material3.bb;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MultiBrowseCarouselStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f78520d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f78521e = {1, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78522c = 0;

    @Override // com.google.android.material.carousel.g
    @o0
    public k g(@o0 b bVar, @o0 View view) {
        boolean z10;
        int iB = bVar.b();
        if (bVar.i()) {
            iB = bVar.d();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.i()) {
            f10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fD = d() + f10;
        float fMax = Math.max(c() + f10, fD);
        float f11 = iB;
        float fMin = Math.min(measuredHeight + f10, f11);
        float fD2 = o1.a.d((measuredHeight / 3.0f) + f10, fD + f10, fMax + f10);
        float f12 = (fMin + fD2) / 2.0f;
        int[] iArrA = f78520d;
        float f13 = 2.0f * fD;
        if (f11 <= f13) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = f78521e;
        if (bVar.f() == 1) {
            iArrA = g.a(iArrA);
            iArrA2 = g.a(iArrA2);
        }
        int[] iArr = iArrA2;
        int[] iArr2 = iArrA;
        float f14 = f10;
        int iMax = (int) Math.max(1.0d, Math.floor(bb.a(fMax, h.i(iArr2), f11 - (h.i(iArr) * f12), fMin)));
        int iCeil = (int) Math.ceil(f11 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        a aVarC = a.c(f11, fD2, fD, fMax, iArr2, f12, iArr, fMin, iArr3);
        this.f78522c = aVarC.e();
        boolean zK = k(aVarC, bVar.a());
        int i12 = aVarC.f78464d;
        if (i12 == 0 && aVarC.f78463c == 0 && f11 > f13) {
            aVarC.f78463c = 1;
            z10 = true;
        } else {
            z10 = zK;
        }
        if (z10) {
            aVarC = a.c(f11, fD2, fD, fMax, new int[]{aVarC.f78463c}, f12, new int[]{i12}, fMin, new int[]{aVarC.f78467g});
        }
        return h.d(view.getContext(), f14, iB, aVarC, bVar.f());
    }

    @Override // com.google.android.material.carousel.g
    public boolean j(@o0 b bVar, int i10) {
        if (i10 >= this.f78522c || bVar.a() < this.f78522c) {
            return i10 >= this.f78522c && bVar.a() < this.f78522c;
        }
        return true;
    }

    boolean k(a aVar, int i10) {
        int iE = aVar.e() - i10;
        boolean z10 = iE > 0 && (aVar.f78463c > 0 || aVar.f78464d > 1);
        while (iE > 0) {
            int i11 = aVar.f78463c;
            if (i11 > 0) {
                aVar.f78463c = i11 - 1;
            } else {
                int i12 = aVar.f78464d;
                if (i12 > 1) {
                    aVar.f78464d = i12 - 1;
                }
            }
            iE--;
        }
        return z10;
    }
}