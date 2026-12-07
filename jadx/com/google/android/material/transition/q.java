package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.Visibility;
import androidx.transition.g0;
import com.google.android.material.transition.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MaterialVisibility.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class q<P extends w> extends Visibility {
    private final P M2;

    @q0
    private w N2;
    private final List<w> O2 = new ArrayList();

    protected q(P p10, @q0 w wVar) {
        this.M2 = p10;
        this.N2 = wVar;
    }

    private static void Z0(List<Animator> list, @q0 w wVar, ViewGroup viewGroup, View view, boolean z10) {
        if (wVar == null) {
            return;
        }
        Animator animatorB = z10 ? wVar.b(viewGroup, view) : wVar.a(viewGroup, view);
        if (animatorB != null) {
            list.add(animatorB);
        }
    }

    private Animator b1(@o0 ViewGroup viewGroup, @o0 View view, boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Z0(arrayList, this.M2, viewGroup, view, z10);
        Z0(arrayList, this.N2, viewGroup, view, z10);
        Iterator<w> it = this.O2.iterator();
        while (it.hasNext()) {
            Z0(arrayList, it.next(), viewGroup, view, z10);
        }
        i1(viewGroup.getContext(), z10);
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void i1(@o0 Context context, boolean z10) {
        v.r(this, context, d1(z10));
        v.s(this, context, e1(z10), c1(z10));
    }

    @Override // androidx.transition.Visibility
    public Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return b1(viewGroup, view, true);
    }

    @Override // androidx.transition.Visibility
    public Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return b1(viewGroup, view, false);
    }

    public void Y0(@o0 w wVar) {
        this.O2.add(wVar);
    }

    public void a1() {
        this.O2.clear();
    }

    @o0
    TimeInterpolator c1(boolean z10) {
        return com.google.android.material.animation.c.f77798b;
    }

    @androidx.annotation.f
    int d1(boolean z10) {
        return 0;
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @androidx.annotation.f
    int e1(boolean z10) {
        return 0;
    }

    @o0
    public P f1() {
        return this.M2;
    }

    @q0
    public w h1() {
        return this.N2;
    }

    public boolean j1(@o0 w wVar) {
        return this.O2.remove(wVar);
    }

    public void k1(@q0 w wVar) {
        this.N2 = wVar;
    }
}