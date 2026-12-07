package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: compiled from: SlideDistanceProvider.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public final class t implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f81744c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f81745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @u0
    private int f81746b = -1;

    /* JADX INFO: compiled from: SlideDistanceProvider.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81748b;

        a(View view, float f10) {
            this.f81747a = view;
            this.f81748b = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81747a.setTranslationX(this.f81748b);
        }
    }

    /* JADX INFO: compiled from: SlideDistanceProvider.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f81750b;

        b(View view, float f10) {
            this.f81749a = view;
            this.f81750b = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81749a.setTranslationY(this.f81750b);
        }
    }

    /* JADX INFO: compiled from: SlideDistanceProvider.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public t(int i10) {
        this.f81745a = i10;
    }

    private static Animator c(View view, View view2, int i10, @u0 int i11) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return e(view2, i11 + translationX, translationX, translationX);
        }
        if (i10 == 5) {
            return e(view2, translationX - i11, translationX, translationX);
        }
        if (i10 == 48) {
            return f(view2, translationY - i11, translationY, translationY);
        }
        if (i10 == 80) {
            return f(view2, i11 + translationY, translationY, translationY);
        }
        if (i10 == 8388611) {
            return e(view2, j(view) ? i11 + translationX : translationX - i11, translationX, translationX);
        }
        if (i10 == 8388613) {
            return e(view2, j(view) ? translationX - i11 : i11 + translationX, translationX, translationX);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid slide direction: ", i10));
    }

    private static Animator d(View view, View view2, int i10, @u0 int i11) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return e(view2, translationX, translationX - i11, translationX);
        }
        if (i10 == 5) {
            return e(view2, translationX, i11 + translationX, translationX);
        }
        if (i10 == 48) {
            return f(view2, translationY, i11 + translationY, translationY);
        }
        if (i10 == 80) {
            return f(view2, translationY, translationY - i11, translationY);
        }
        if (i10 == 8388611) {
            return e(view2, translationX, j(view) ? translationX - i11 : i11 + translationX, translationX);
        }
        if (i10 == 8388613) {
            return e(view2, translationX, j(view) ? i11 + translationX : translationX - i11, translationX);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid slide direction: ", i10));
    }

    private static Animator e(View view, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f11));
        objectAnimatorOfPropertyValuesHolder.addListener(new a(view, f12));
        return objectAnimatorOfPropertyValuesHolder;
    }

    private static Animator f(View view, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f10, f11));
        objectAnimatorOfPropertyValuesHolder.addListener(new b(view, f12));
        return objectAnimatorOfPropertyValuesHolder;
    }

    private int h(Context context) {
        int i10 = this.f81746b;
        return i10 != -1 ? i10 : context.getResources().getDimensionPixelSize(a.f.fi);
    }

    private static boolean j(View view) {
        return view.getLayoutDirection() == 1;
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator a(@o0 ViewGroup viewGroup, @o0 View view) {
        return d(viewGroup, view, this.f81745a, h(view.getContext()));
    }

    @Override // com.google.android.material.transition.platform.x
    @q0
    public Animator b(@o0 ViewGroup viewGroup, @o0 View view) {
        return c(viewGroup, view, this.f81745a, h(view.getContext()));
    }

    @u0
    public int g() {
        return this.f81746b;
    }

    public int i() {
        return this.f81745a;
    }

    public void k(@u0 int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
        }
        this.f81746b = i10;
    }

    public void l(int i10) {
        this.f81745a = i10;
    }
}