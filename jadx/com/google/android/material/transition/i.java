package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.Visibility;
import androidx.transition.g0;

/* JADX INFO: compiled from: Hold.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends Visibility {
    @Override // androidx.transition.Visibility
    @o0
    public Animator S0(@o0 ViewGroup viewGroup, @o0 View view, @q0 g0 g0Var, @q0 g0 g0Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // androidx.transition.Visibility
    @o0
    public Animator U0(@o0 ViewGroup viewGroup, @o0 View view, @q0 g0 g0Var, @q0 g0 g0Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}