package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.Collection;

/* JADX INFO: compiled from: MultiViewUpdateListener.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class r implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f79643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View[] f79644b;

    /* JADX INFO: compiled from: MultiViewUpdateListener.java */
    interface a {
        void a(@o0 ValueAnimator valueAnimator, @o0 View view);
    }

    @SuppressLint({"LambdaLast"})
    public r(@o0 a aVar, @o0 View... viewArr) {
        this.f79643a = aVar;
        this.f79644b = viewArr;
    }

    @o0
    public static r e(@o0 Collection<View> collection) {
        return new r(new q(), collection);
    }

    @o0
    public static r f(@o0 View... viewArr) {
        return new r(new q(), viewArr);
    }

    @o0
    public static r g(@o0 Collection<View> collection) {
        return new r(new o(), collection);
    }

    @o0
    public static r h(@o0 View... viewArr) {
        return new r(new o(), viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(@o0 ValueAnimator valueAnimator, @o0 View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(@o0 ValueAnimator valueAnimator, @o0 View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(@o0 ValueAnimator valueAnimator, @o0 View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(@o0 ValueAnimator valueAnimator, @o0 View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @o0
    public static r m(@o0 Collection<View> collection) {
        return new r(new n(), collection);
    }

    @o0
    public static r n(@o0 View... viewArr) {
        return new r(new n(), viewArr);
    }

    @o0
    public static r o(@o0 Collection<View> collection) {
        return new r(new p(), collection);
    }

    @o0
    public static r p(@o0 View... viewArr) {
        return new r(new p(), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
        for (View view : this.f79644b) {
            this.f79643a.a(valueAnimator, view);
        }
    }

    @SuppressLint({"LambdaLast"})
    public r(@o0 a aVar, @o0 Collection<View> collection) {
        this.f79643a = aVar;
        this.f79644b = (View[]) collection.toArray(new View[0]);
    }
}