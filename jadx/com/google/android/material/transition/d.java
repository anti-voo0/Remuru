package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;

/* JADX INFO: compiled from: FadeProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81502a = 1.0f;

    /* JADX INFO: compiled from: FadeProvider.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f81505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f81506d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f81507e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f81503a = view;
            this.f81504b = f10;
            this.f81505c = f11;
            this.f81506d = f12;
            this.f81507e = f13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f81503a.setAlpha(v.m(this.f81504b, this.f81505c, this.f81506d, this.f81507e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    /* JADX INFO: compiled from: FadeProvider.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81509b;

        b(View view, float f10) {
            this.f81508a = view;
            this.f81509b = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81508a.setAlpha(this.f81509b);
        }
    }

    private static Animator c(View view, float f10, float f11, @x(from = 0.0d, to = 1.0d) float f12, @x(from = 0.0d, to = 1.0d) float f13, float f14) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(view, f10, f11, f12, f13));
        valueAnimatorOfFloat.addListener(new b(view, f14));
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.transition.w
    @q0
    public Animator a(@o0 ViewGroup viewGroup, @o0 View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, alpha, 0.0f, 0.0f, 1.0f, alpha);
    }

    @Override // com.google.android.material.transition.w
    @q0
    public Animator b(@o0 ViewGroup viewGroup, @o0 View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, 0.0f, alpha, 0.0f, this.f81502a, alpha);
    }

    public float d() {
        return this.f81502a;
    }

    public void e(float f10) {
        this.f81502a = f10;
    }
}