package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.m;
import androidx.annotation.a0;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class j extends com.google.android.material.motion.a<View> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f79845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f79846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f79847m;

    /* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f79848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f79849b;

        a(boolean z10, int i10) {
            this.f79848a = z10;
            this.f79849b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j.this.f79820b.setTranslationX(0.0f);
            j.this.k(0.0f, this.f79848a, this.f79849b);
        }
    }

    public j(@o0 View view) {
        super(view);
        Resources resources = view.getResources();
        this.f79845k = resources.getDimension(a.f.f105516w0);
        this.f79846l = resources.getDimension(a.f.f105501v0);
        this.f79847m = resources.getDimension(a.f.f105531x0);
    }

    private boolean g(@a0 int i10, @a0 int i11) {
        return (Gravity.getAbsoluteGravity(i10, this.f79820b.getLayoutDirection()) & i11) == i11;
    }

    private int i(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.f79820b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void f() {
        if (super.b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.f79820b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f79823e);
        animatorSet.start();
    }

    public void h(@o0 m mVar, @a0 int i10, @q0 Animator.AnimatorListener animatorListener, @q0 ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z10 = mVar.c() == 0;
        boolean zG = g(i10, 3);
        float scaleX = (this.f79820b.getScaleX() * this.f79820b.getWidth()) + i(zG);
        View view = this.f79820b;
        Property property = View.TRANSLATION_X;
        if (zG) {
            scaleX = -scaleX;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, scaleX);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new androidx.interpolator.view.animation.b());
        objectAnimatorOfFloat.setDuration(com.google.android.material.animation.c.c(this.f79821c, this.f79822d, mVar.b()));
        objectAnimatorOfFloat.addListener(new a(z10, i10));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void j(@o0 m mVar) {
        super.d(mVar);
    }

    @m1
    public void k(float f10, boolean z10, @a0 int i10) {
        float fA = a(f10);
        boolean zG = g(i10, 3);
        boolean z11 = z10 == zG;
        int width = this.f79820b.getWidth();
        int height = this.f79820b.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.f79845k / f11;
            float f14 = this.f79846l / f11;
            float f15 = this.f79847m / f12;
            View view = this.f79820b;
            if (zG) {
                f11 = 0.0f;
            }
            view.setPivotX(f11);
            if (!z11) {
                f14 = -f13;
            }
            float fA2 = com.google.android.material.animation.c.a(0.0f, f14, fA);
            float f16 = fA2 + 1.0f;
            float fA3 = 1.0f - com.google.android.material.animation.c.a(0.0f, f15, fA);
            if (Float.isNaN(f16) || Float.isNaN(fA3)) {
                return;
            }
            this.f79820b.setScaleX(f16);
            this.f79820b.setScaleY(fA3);
            View view2 = this.f79820b;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(zG ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z11 ? 1.0f - fA2 : 1.0f;
                    float f18 = fA3 != 0.0f ? (f16 / fA3) * f17 : 1.0f;
                    if (!Float.isNaN(f17) && !Float.isNaN(f18)) {
                        childAt.setScaleX(f17);
                        childAt.setScaleY(f18);
                    }
                }
            }
        }
    }

    public void l(@o0 m mVar, @a0 int i10) {
        if (super.e(mVar) == null) {
            return;
        }
        k(mVar.b(), mVar.c() == 0, i10);
    }
}