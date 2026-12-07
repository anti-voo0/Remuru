package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.x;
import com.google.android.material.internal.g0;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: TabIndicatorInterpolator.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @r(unit = 0)
    private static final int f81056a = 24;

    c() {
    }

    static RectF a(TabLayout tabLayout, @q0 View view) {
        return view == null ? new RectF() : (tabLayout.V() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((TabLayout.TabView) view, 24);
    }

    static RectF b(@o0 TabLayout.TabView tabView, @r(unit = 0) int i10) {
        int iM = tabView.m();
        int iL = tabView.l();
        int i11 = (int) g0.i(tabView.getContext(), i10);
        if (iM < i11) {
            iM = i11;
        }
        int right = (tabView.getRight() + tabView.getLeft()) / 2;
        int bottom = (tabView.getBottom() + tabView.getTop()) / 2;
        int i12 = iM / 2;
        return new RectF(right - i12, bottom - (iL / 2), i12 + right, (right / 2) + bottom);
    }

    void c(TabLayout tabLayout, View view, @o0 Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
    }

    void d(TabLayout tabLayout, View view, View view2, @x(from = 0.0d, to = 1.0d) float f10, @o0 Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        RectF rectFA2 = a(tabLayout, view2);
        drawable.setBounds(com.google.android.material.animation.c.c((int) rectFA.left, (int) rectFA2.left, f10), drawable.getBounds().top, com.google.android.material.animation.c.c((int) rectFA.right, (int) rectFA2.right, f10), drawable.getBounds().bottom);
    }
}