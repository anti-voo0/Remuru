package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: LeftSheetDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SideSheetBehavior<? extends View> f80746a;

    a(@o0 SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f80746a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.e
    int a(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.e
    float b(int i10) {
        float fE = e();
        return (i10 - fE) / (d() - fE);
    }

    @Override // com.google.android.material.sidesheet.e
    int c(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.e
    int d() {
        return Math.max(0, this.f80746a.w0() + this.f80746a.t0());
    }

    @Override // com.google.android.material.sidesheet.e
    int e() {
        return (-this.f80746a.m0()) - this.f80746a.t0();
    }

    @Override // com.google.android.material.sidesheet.e
    int f() {
        return this.f80746a.t0();
    }

    @Override // com.google.android.material.sidesheet.e
    int g() {
        return -this.f80746a.m0();
    }

    @Override // com.google.android.material.sidesheet.e
    <V extends View> int h(@o0 V v10) {
        return v10.getRight() + this.f80746a.t0();
    }

    @Override // com.google.android.material.sidesheet.e
    public int i(@o0 CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.e
    int j() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean k(float f10) {
        return f10 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean l(@o0 View view) {
        return view.getRight() < (d() - e()) / 2;
    }

    @Override // com.google.android.material.sidesheet.e
    boolean m(float f10, float f11) {
        if (!h.a(f10, f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f80746a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // com.google.android.material.sidesheet.e
    boolean n(@o0 View view, float f10) {
        float fAbs = Math.abs((this.f80746a.r0() * f10) + view.getLeft());
        this.f80746a.getClass();
        return fAbs > 0.5f;
    }

    @Override // com.google.android.material.sidesheet.e
    void o(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // com.google.android.material.sidesheet.e
    void p(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f80746a.x0()) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}