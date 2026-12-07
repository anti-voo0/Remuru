package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.o0;

/* JADX INFO: compiled from: HideRightViewOnScrollDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends f {
    d() {
    }

    @Override // com.google.android.material.behavior.f
    <V extends View> int a(@o0 V v10, @o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
        return v10.getMeasuredWidth() + marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.behavior.f
    int b() {
        return 0;
    }

    @Override // com.google.android.material.behavior.f
    int c() {
        return 0;
    }

    @Override // com.google.android.material.behavior.f
    <V extends View> ViewPropertyAnimator d(@o0 V v10, int i10) {
        return v10.animate().translationX(i10);
    }

    @Override // com.google.android.material.behavior.f
    <V extends View> void e(@o0 V v10, int i10, int i11) {
        v10.setTranslationX(i10 + i11);
    }

    @Override // com.google.android.material.behavior.f
    <V extends View> void f(@o0 V v10, int i10) {
        v10.setTranslationX(i10);
    }
}