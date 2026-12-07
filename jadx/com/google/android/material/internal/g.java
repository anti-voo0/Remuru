package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ExpandCollapseAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f79610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f79611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<AnimatorListenerAdapter> f79612c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f79613d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private ValueAnimator.AnimatorUpdateListener f79614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f79615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79617h;

    /* JADX INFO: compiled from: ExpandCollapseAnimationHelper.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.f79611b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ExpandCollapseAnimationHelper.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f79611b.setVisibility(8);
        }
    }

    public g(@o0 View view, @o0 View view2) {
        this.f79610a = view;
        this.f79611b = view2;
    }

    private void f(Animator animator, List<AnimatorListenerAdapter> list) {
        Iterator<AnimatorListenerAdapter> it = list.iterator();
        while (it.hasNext()) {
            animator.addListener(it.next());
        }
    }

    private AnimatorSet g(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(k(z10), l(z10), i(z10));
        return animatorSet;
    }

    private Animator i(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f79610a.getRight() - this.f79611b.getRight()) + (this.f79611b.getLeft() - this.f79610a.getLeft()), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(r.m(this.f79613d));
        valueAnimatorOfFloat.setDuration(this.f79615f);
        valueAnimatorOfFloat.setInterpolator(w.a(z10, com.google.android.material.animation.c.f77798b));
        return valueAnimatorOfFloat;
    }

    private Animator k(boolean z10) {
        Rect rectE = g0.e(this.f79610a, this.f79616g);
        Rect rectE2 = g0.e(this.f79611b, this.f79617h);
        final Rect rect = new Rect(rectE);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new v(rect), rectE, rectE2);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g0.z(this.f79606a.f79611b, rect);
            }
        });
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f79614e;
        if (animatorUpdateListener != null) {
            valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfObject.setDuration(this.f79615f);
        valueAnimatorOfObject.setInterpolator(w.a(z10, com.google.android.material.animation.c.f77798b));
        return valueAnimatorOfObject;
    }

    private Animator l(boolean z10) {
        List<View> listK = g0.k(this.f79611b);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(r.e(listK));
        valueAnimatorOfFloat.setDuration(this.f79615f);
        valueAnimatorOfFloat.setInterpolator(w.a(z10, com.google.android.material.animation.c.f77797a));
        return valueAnimatorOfFloat;
    }

    @o0
    @y5.a
    public g c(@o0 Collection<View> collection) {
        this.f79613d.addAll(collection);
        return this;
    }

    @o0
    @y5.a
    public g d(@o0 View... viewArr) {
        Collections.addAll(this.f79613d, viewArr);
        return this;
    }

    @o0
    @y5.a
    public g e(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        this.f79612c.add(animatorListenerAdapter);
        return this;
    }

    @o0
    public Animator h() {
        AnimatorSet animatorSetG = g(false);
        animatorSetG.addListener(new b());
        f(animatorSetG, this.f79612c);
        return animatorSetG;
    }

    @o0
    public Animator j() {
        AnimatorSet animatorSetG = g(true);
        animatorSetG.addListener(new a());
        f(animatorSetG, this.f79612c);
        return animatorSetG;
    }

    @o0
    @y5.a
    public g m(@q0 ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f79614e = animatorUpdateListener;
        return this;
    }

    @o0
    @y5.a
    public g n(int i10) {
        this.f79616g = i10;
        return this;
    }

    @o0
    @y5.a
    public g o(long j10) {
        this.f79615f = j10;
        return this;
    }

    @o0
    @y5.a
    public g p(int i10) {
        this.f79617h = i10;
        return this;
    }
}