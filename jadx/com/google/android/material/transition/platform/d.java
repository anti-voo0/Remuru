package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: FadeProvider.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public final class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81603a = 1.0f;

    /* JADX INFO: compiled from: FadeProvider.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f81606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f81607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f81608e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f81604a = view;
            this.f81605b = f10;
            this.f81606c = f11;
            this.f81607d = f12;
            this.f81608e = f13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f81604a.setAlpha(w.m(this.f81605b, this.f81606c, this.f81607d, this.f81608e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    /* JADX INFO: compiled from: FadeProvider.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81610b;

        b(View view, float f10) {
            this.f81609a = view;
            this.f81610b = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81609a.setAlpha(this.f81610b);
        }
    }

    private static Animator c(View view, float f10, float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, float f14) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(view, f10, f11, f12, f13));
        valueAnimatorOfFloat.addListener(new b(view, f14));
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator a(@o0 ViewGroup viewGroup, @o0 View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, alpha, 0.0f, 0.0f, 1.0f, alpha);
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator b(@o0 ViewGroup viewGroup, @o0 View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, 0.0f, alpha, 0.0f, this.f81603a, alpha);
    }

    public float d() {
        return this.f81603a;
    }

    public void e(float f10) {
        this.f81603a = f10;
    }
}