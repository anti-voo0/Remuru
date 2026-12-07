package com.google.android.material.navigationrail;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.Transition;
import androidx.transition.g0;

/* JADX INFO: compiled from: LabelMoveTransition.java */
/* JADX INFO: loaded from: classes4.dex */
class b extends Transition {
    private static final String F2 = "NavigationRailLabelVisibility";
    private static final float G2 = -30.0f;

    b() {
    }

    @Override // androidx.transition.Transition
    public void l(@o0 g0 g0Var) {
        g0Var.f63594a.put("NavigationRailLabelVisibility", Integer.valueOf(g0Var.f63595b.getVisibility()));
    }

    @Override // androidx.transition.Transition
    public void o(@o0 g0 g0Var) {
        g0Var.f63594a.put("NavigationRailLabelVisibility", Integer.valueOf(g0Var.f63595b.getVisibility()));
    }

    @Override // androidx.transition.Transition
    @q0
    public Animator s(@o0 ViewGroup viewGroup, @q0 g0 g0Var, @q0 g0 g0Var2) {
        if (g0Var == null || g0Var2 == null || g0Var.f63594a.get("NavigationRailLabelVisibility") == null || g0Var2.f63594a.get("NavigationRailLabelVisibility") == null || ((Integer) g0Var.f63594a.get("NavigationRailLabelVisibility")).intValue() != 8 || ((Integer) g0Var2.f63594a.get("NavigationRailLabelVisibility")).intValue() != 0) {
            return null;
        }
        final View view = g0Var2.f63595b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigationrail.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setTranslationX((1.0f - valueAnimator.getAnimatedFraction()) * b.G2);
            }
        });
        return valueAnimatorOfFloat;
    }
}