package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.Transition;
import java.util.Map;

/* JADX INFO: compiled from: TextScale.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a0 extends Transition {
    private static final String F2 = "android:textscale:scale";

    /* JADX INFO: compiled from: TextScale.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f79542a;

        a(TextView textView) {
            this.f79542a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f79542a.setScaleX(fFloatValue);
            this.f79542a.setScaleY(fFloatValue);
        }
    }

    private void O0(@o0 androidx.transition.g0 g0Var) {
        View view = g0Var.f63595b;
        if (view instanceof TextView) {
            g0Var.f63594a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void l(@o0 androidx.transition.g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public void o(@o0 androidx.transition.g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public Animator s(@o0 ViewGroup viewGroup, @q0 androidx.transition.g0 g0Var, @q0 androidx.transition.g0 g0Var2) {
        if (g0Var == null || g0Var2 == null || !(g0Var.f63595b instanceof TextView)) {
            return null;
        }
        View view = g0Var2.f63595b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = g0Var.f63594a;
        Map map2 = g0Var2.f63594a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}