package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.m;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: MaterialBottomContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class f extends com.google.android.material.motion.a<View> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f79832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f79833l;

    /* JADX INFO: compiled from: MaterialBottomContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f79820b.setTranslationY(0.0f);
            f.this.k(0.0f);
        }
    }

    public f(@o0 View view) {
        super(view);
        Resources resources = view.getResources();
        this.f79832k = resources.getDimension(a.f.f105441r0);
        this.f79833l = resources.getDimension(a.f.f105456s0);
    }

    private Animator g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f79820b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f79820b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v10 = this.f79820b;
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new androidx.interpolator.view.animation.b());
        return animatorSet;
    }

    public void f() {
        if (super.b() == null) {
            return;
        }
        Animator animatorG = g();
        animatorG.setDuration(this.f79823e);
        animatorG.start();
    }

    public void h(@o0 m mVar, @q0 Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f79820b, (Property<V, Float>) View.TRANSLATION_Y, this.f79820b.getScaleY() * this.f79820b.getHeight());
        objectAnimatorOfFloat.setInterpolator(new androidx.interpolator.view.animation.b());
        objectAnimatorOfFloat.setDuration(com.google.android.material.animation.c.c(this.f79821c, this.f79822d, mVar.b()));
        objectAnimatorOfFloat.addListener(new a());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void i(@o0 m mVar, @q0 Animator.AnimatorListener animatorListener) {
        Animator animatorG = g();
        animatorG.setDuration(com.google.android.material.animation.c.c(this.f79821c, this.f79822d, mVar.b()));
        if (animatorListener != null) {
            animatorG.addListener(animatorListener);
        }
        animatorG.start();
    }

    public void j(@o0 m mVar) {
        super.d(mVar);
    }

    @m1
    public void k(float f10) {
        float fA = a(f10);
        float width = this.f79820b.getWidth();
        float height = this.f79820b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f11 = this.f79832k / width;
        float f12 = this.f79833l / height;
        float fA2 = 1.0f - com.google.android.material.animation.c.a(0.0f, f11, fA);
        float fA3 = 1.0f - com.google.android.material.animation.c.a(0.0f, f12, fA);
        if (Float.isNaN(fA2) || Float.isNaN(fA3)) {
            return;
        }
        this.f79820b.setScaleX(fA2);
        this.f79820b.setPivotY(height);
        this.f79820b.setScaleY(fA3);
        V v10 = this.f79820b;
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fA3 != 0.0f ? fA2 / fA3 : 1.0f);
            }
        }
    }

    public void l(@o0 m mVar) {
        if (super.e(mVar) == null) {
            return;
        }
        k(mVar.b());
    }
}