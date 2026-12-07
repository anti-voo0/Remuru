package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import k5.a;

/* JADX INFO: compiled from: MaterialFade.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public final class o extends r<d> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f81716d = 0.8f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f81717e = 0.3f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.f
    private static final int f81718f = a.c.Q9;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.f
    private static final int f81719g = a.c.T9;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.f
    private static final int f81720h = a.c.Z9;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.f
    private static final int f81721i = a.c.Y9;

    public o() {
        super(m(), n());
    }

    private static d m() {
        d dVar = new d();
        dVar.e(f81717e);
        return dVar;
    }

    private static x n() {
        s sVar = new s(true);
        sVar.o(false);
        sVar.l(f81716d);
        return sVar;
    }

    @Override // com.google.android.material.transition.platform.r
    public /* bridge */ /* synthetic */ void a(@o0 x xVar) {
        super.a(xVar);
    }

    @Override // com.google.android.material.transition.platform.r
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.material.transition.platform.r
    @o0
    TimeInterpolator e(boolean z10) {
        return com.google.android.material.animation.c.f77797a;
    }

    @Override // com.google.android.material.transition.platform.r
    @androidx.annotation.f
    int f(boolean z10) {
        return z10 ? f81718f : f81719g;
    }

    @Override // com.google.android.material.transition.platform.r
    @androidx.annotation.f
    int g(boolean z10) {
        return z10 ? f81720h : f81721i;
    }

    @Override // com.google.android.material.transition.platform.r
    @o0
    public /* bridge */ /* synthetic */ x h() {
        return super.h();
    }

    @Override // com.google.android.material.transition.platform.r
    @q0
    public /* bridge */ /* synthetic */ x i() {
        return super.i();
    }

    @Override // com.google.android.material.transition.platform.r
    public /* bridge */ /* synthetic */ boolean k(@o0 x xVar) {
        return super.k(xVar);
    }

    @Override // com.google.android.material.transition.platform.r
    public /* bridge */ /* synthetic */ void l(@q0 x xVar) {
        super.l(xVar);
    }

    @Override // com.google.android.material.transition.platform.r, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // com.google.android.material.transition.platform.r, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }
}