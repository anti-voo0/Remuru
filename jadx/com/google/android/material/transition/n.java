package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.g0;
import k5.a;

/* JADX INFO: compiled from: MaterialFade.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends q<d> {
    private static final float P2 = 0.8f;
    private static final float Q2 = 0.3f;

    @androidx.annotation.f
    private static final int R2 = a.c.Q9;

    @androidx.annotation.f
    private static final int S2 = a.c.T9;

    @androidx.annotation.f
    private static final int T2 = a.c.Z9;

    @androidx.annotation.f
    private static final int U2 = a.c.Y9;

    public n() {
        super(l1(), m1());
    }

    private static d l1() {
        d dVar = new d();
        dVar.e(Q2);
        return dVar;
    }

    private static w m1() {
        r rVar = new r(true);
        rVar.o(false);
        rVar.l(P2);
        return rVar;
    }

    @Override // com.google.android.material.transition.q, androidx.transition.Visibility
    public /* bridge */ /* synthetic */ Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return super.S0(viewGroup, view, g0Var, g0Var2);
    }

    @Override // com.google.android.material.transition.q, androidx.transition.Visibility
    public /* bridge */ /* synthetic */ Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return super.U0(viewGroup, view, g0Var, g0Var2);
    }

    @Override // com.google.android.material.transition.q
    public /* bridge */ /* synthetic */ void Y0(@o0 w wVar) {
        super.Y0(wVar);
    }

    @Override // com.google.android.material.transition.q
    public /* bridge */ /* synthetic */ void a1() {
        super.a1();
    }

    @Override // com.google.android.material.transition.q
    @o0
    TimeInterpolator c1(boolean z10) {
        return com.google.android.material.animation.c.f77797a;
    }

    @Override // com.google.android.material.transition.q
    @androidx.annotation.f
    int d1(boolean z10) {
        return z10 ? R2 : S2;
    }

    @Override // com.google.android.material.transition.q, androidx.transition.Transition
    public /* bridge */ /* synthetic */ boolean e0() {
        return true;
    }

    @Override // com.google.android.material.transition.q
    @androidx.annotation.f
    int e1(boolean z10) {
        return z10 ? T2 : U2;
    }

    @Override // com.google.android.material.transition.q
    @o0
    public /* bridge */ /* synthetic */ w f1() {
        return super.f1();
    }

    @Override // com.google.android.material.transition.q
    @q0
    public /* bridge */ /* synthetic */ w h1() {
        return super.h1();
    }

    @Override // com.google.android.material.transition.q
    public /* bridge */ /* synthetic */ boolean j1(@o0 w wVar) {
        return super.j1(wVar);
    }

    @Override // com.google.android.material.transition.q
    public /* bridge */ /* synthetic */ void k1(@q0 w wVar) {
        super.k1(wVar);
    }
}