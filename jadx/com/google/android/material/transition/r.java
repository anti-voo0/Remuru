package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ScaleProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f81763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f81764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f81765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81767f;

    /* JADX INFO: compiled from: ScaleProvider.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f81770c;

        a(View view, float f10, float f11) {
            this.f81768a = view;
            this.f81769b = f10;
            this.f81770c = f11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81768a.setScaleX(this.f81769b);
            this.f81768a.setScaleY(this.f81770c);
        }
    }

    public r() {
        this(true);
    }

    private static Animator c(View view, float f10, float f11) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f10, scaleX * f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10 * scaleY, f11 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new a(view, scaleX, scaleY));
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // com.google.android.material.transition.w
    @q0
    public Animator a(@o0 ViewGroup viewGroup, @o0 View view) {
        if (this.f81767f) {
            return this.f81766e ? c(view, this.f81762a, this.f81763b) : c(view, this.f81765d, this.f81764c);
        }
        return null;
    }

    @Override // com.google.android.material.transition.w
    @q0
    public Animator b(@o0 ViewGroup viewGroup, @o0 View view) {
        return this.f81766e ? c(view, this.f81764c, this.f81765d) : c(view, this.f81763b, this.f81762a);
    }

    public float d() {
        return this.f81765d;
    }

    public float e() {
        return this.f81764c;
    }

    public float f() {
        return this.f81763b;
    }

    public float g() {
        return this.f81762a;
    }

    public boolean h() {
        return this.f81766e;
    }

    public boolean i() {
        return this.f81767f;
    }

    public void j(boolean z10) {
        this.f81766e = z10;
    }

    public void k(float f10) {
        this.f81765d = f10;
    }

    public void l(float f10) {
        this.f81764c = f10;
    }

    public void m(float f10) {
        this.f81763b = f10;
    }

    public void n(float f10) {
        this.f81762a = f10;
    }

    public void o(boolean z10) {
        this.f81767f = z10;
    }

    public r(boolean z10) {
        this.f81762a = 1.0f;
        this.f81763b = 1.1f;
        this.f81764c = 0.8f;
        this.f81765d = 1.0f;
        this.f81767f = true;
        this.f81766e = z10;
    }
}