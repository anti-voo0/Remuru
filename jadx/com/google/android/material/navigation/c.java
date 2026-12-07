package com.google.android.material.navigation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: DrawerLayoutUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f79988a = -1728053248;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f79989b = Color.alpha(f79988a);

    /* JADX INFO: compiled from: DrawerLayoutUtils.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DrawerLayout f79990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f79991b;

        a(DrawerLayout drawerLayout, View view) {
            this.f79990a = drawerLayout;
            this.f79991b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79990a.g(this.f79991b, false);
            this.f79990a.e0(c.f79988a);
        }
    }

    private c() {
    }

    @o0
    public static Animator.AnimatorListener b(@o0 DrawerLayout drawerLayout, @o0 View view) {
        return new a(drawerLayout, view);
    }

    @o0
    public static ValueAnimator.AnimatorUpdateListener c(@o0 DrawerLayout drawerLayout) {
        return new b(drawerLayout);
    }
}