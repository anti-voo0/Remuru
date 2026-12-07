package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: RightSheetDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SideSheetBehavior<? extends View> f80747a;

    b(@o0 SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f80747a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.e
    int a(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.e
    float b(int i10) {
        float fX0 = this.f80747a.x0();
        return (fX0 - i10) / (fX0 - d());
    }

    @Override // com.google.android.material.sidesheet.e
    int c(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.e
    int d() {
        return Math.max(0, (this.f80747a.x0() - this.f80747a.m0()) - this.f80747a.t0());
    }

    @Override // com.google.android.material.sidesheet.e
    int e() {
        return this.f80747a.x0();
    }

    @Override // com.google.android.material.sidesheet.e
    int f() {
        return this.f80747a.x0();
    }

    @Override // com.google.android.material.sidesheet.e
    int g() {
        return d();
    }

    @Override // com.google.android.material.sidesheet.e
    <V extends View> int h(@o0 V v10) {
        return v10.getLeft() - this.f80747a.t0();
    }

    @Override // com.google.android.material.sidesheet.e
    public int i(@o0 CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.e
    int j() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean k(float f10) {
        return f10 < 0.0f;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean l(@o0 View view) {
        return view.getLeft() > (this.f80747a.x0() + d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean m(float f10, float f11) {
        if (!h.a(f10, f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f80747a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // com.google.android.material.sidesheet.e
    boolean n(@o0 View view, float f10) {
        float fAbs = Math.abs((this.f80747a.r0() * f10) + view.getRight());
        this.f80747a.getClass();
        return fAbs > 0.5f;
    }

    @Override // com.google.android.material.sidesheet.e
    void o(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // com.google.android.material.sidesheet.e
    void p(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iX0 = this.f80747a.x0();
        if (i10 <= iX0) {
            marginLayoutParams.rightMargin = iX0 - i10;
        }
    }
}