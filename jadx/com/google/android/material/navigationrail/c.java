package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q;
import com.google.android.material.navigation.NavigationBarItemView;
import k5.a;

/* JADX INFO: compiled from: NavigationRailItemView.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
final class c extends NavigationBarItemView {
    public c(@o0 Context context) {
        super(context);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i11) == 0) {
            setMeasuredDimension(getMeasuredWidthAndState(), Math.max(getMeasuredHeight(), View.MeasureSpec.getSize(i11)));
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarItemView
    @q
    protected int s() {
        return a.f.Xg;
    }

    @Override // com.google.android.material.navigation.NavigationBarItemView
    @j0
    protected int t() {
        return a.k.f105833h0;
    }
}