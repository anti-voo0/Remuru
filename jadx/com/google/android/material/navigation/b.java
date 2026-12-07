package com.google.android.material.navigation;

import android.animation.ValueAnimator;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f79987a;

    public /* synthetic */ b(DrawerLayout drawerLayout) {
        this.f79987a = drawerLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f79987a.e0(androidx.core.graphics.h.D(c.f79988a, com.google.android.material.animation.c.c(c.f79989b, 0, valueAnimator.getAnimatedFraction())));
    }
}