package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: FadeThroughUpdateListener.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final View f79636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final View f79637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f79638c = new float[2];

    public j(@q0 View view, @q0 View view2) {
        this.f79636a = view;
        this.f79637b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
        k.a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f79638c);
        View view = this.f79636a;
        if (view != null) {
            view.setAlpha(this.f79638c[0]);
        }
        View view2 = this.f79637b;
        if (view2 != null) {
            view2.setAlpha(this.f79638c[1]);
        }
    }
}