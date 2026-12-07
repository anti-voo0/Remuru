package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: SheetDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class e {
    e() {
    }

    abstract int a(@o0 ViewGroup.MarginLayoutParams marginLayoutParams);

    abstract float b(int i10);

    abstract int c(@o0 ViewGroup.MarginLayoutParams marginLayoutParams);

    abstract int d();

    abstract int e();

    abstract int f();

    abstract int g();

    abstract <V extends View> int h(@o0 V v10);

    abstract int i(@o0 CoordinatorLayout coordinatorLayout);

    abstract int j();

    abstract boolean k(float f10);

    abstract boolean l(@o0 View view);

    abstract boolean m(float f10, float f11);

    abstract boolean n(@o0 View view, float f10);

    abstract void o(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10);

    abstract void p(@o0 ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);
}