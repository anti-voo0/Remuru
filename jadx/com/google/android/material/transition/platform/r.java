package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.android.material.transition.platform.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MaterialVisibility.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
abstract class r<P extends x> extends Visibility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f81732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private x f81733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<x> f81734c = new ArrayList();

    protected r(P p10, @q0 x xVar) {
        this.f81732a = p10;
        this.f81733b = xVar;
    }

    private static void b(List<Animator> list, @q0 x xVar, ViewGroup viewGroup, View view, boolean z10) {
        if (xVar == null) {
            return;
        }
        Animator animatorB = z10 ? xVar.b(viewGroup, view) : xVar.a(viewGroup, view);
        if (animatorB != null) {
            list.add(animatorB);
        }
    }

    private Animator d(@o0 ViewGroup viewGroup, @o0 View view, boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        b(arrayList, this.f81732a, viewGroup, view, z10);
        b(arrayList, this.f81733b, viewGroup, view, z10);
        Iterator<x> it = this.f81734c.iterator();
        while (it.hasNext()) {
            b(arrayList, it.next(), viewGroup, view, z10);
        }
        j(viewGroup.getContext(), z10);
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void j(@o0 Context context, boolean z10) {
        w.r(this, context, f(z10));
        w.s(this, context, g(z10), e(z10));
    }

    public void a(@o0 x xVar) {
        this.f81734c.add(xVar);
    }

    public void c() {
        this.f81734c.clear();
    }

    @o0
    TimeInterpolator e(boolean z10) {
        return com.google.android.material.animation.c.f77798b;
    }

    @androidx.annotation.f
    int f(boolean z10) {
        return 0;
    }

    @androidx.annotation.f
    int g(boolean z10) {
        return 0;
    }

    @o0
    public P h() {
        return this.f81732a;
    }

    @q0
    public x i() {
        return this.f81733b;
    }

    public boolean k(@o0 x xVar) {
        return this.f81734c.remove(xVar);
    }

    public void l(@q0 x xVar) {
        this.f81733b = xVar;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return d(viewGroup, view, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return d(viewGroup, view, false);
    }
}