package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ScaleProvider.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public final class s implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f81736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f81737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f81738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81740f;

    /* JADX INFO: compiled from: ScaleProvider.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f81743c;

        a(View view, float f10, float f11) {
            this.f81741a = view;
            this.f81742b = f10;
            this.f81743c = f11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81741a.setScaleX(this.f81742b);
            this.f81741a.setScaleY(this.f81743c);
        }
    }

    public s() {
        this(true);
    }

    private static Animator c(View view, float f10, float f11) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f10, scaleX * f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10 * scaleY, f11 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new a(view, scaleX, scaleY));
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator a(@o0 ViewGroup viewGroup, @o0 View view) {
        if (this.f81740f) {
            return this.f81739e ? c(view, this.f81735a, this.f81736b) : c(view, this.f81738d, this.f81737c);
        }
        return null;
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator b(@o0 ViewGroup viewGroup, @o0 View view) {
        return this.f81739e ? c(view, this.f81737c, this.f81738d) : c(view, this.f81736b, this.f81735a);
    }

    public float d() {
        return this.f81738d;
    }

    public float e() {
        return this.f81737c;
    }

    public float f() {
        return this.f81736b;
    }

    public float g() {
        return this.f81735a;
    }

    public boolean h() {
        return this.f81739e;
    }

    public boolean i() {
        return this.f81740f;
    }

    public void j(boolean z10) {
        this.f81739e = z10;
    }

    public void k(float f10) {
        this.f81738d = f10;
    }

    public void l(float f10) {
        this.f81737c = f10;
    }

    public void m(float f10) {
        this.f81736b = f10;
    }

    public void n(float f10) {
        this.f81735a = f10;
    }

    public void o(boolean z10) {
        this.f81740f = z10;
    }

    public s(boolean z10) {
        this.f81735a = 1.0f;
        this.f81736b = 1.1f;
        this.f81737c = 0.8f;
        this.f81738d = 1.0f;
        this.f81740f = true;
        this.f81739e = z10;
    }
}