package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.transition.g0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: compiled from: MaterialSharedAxis.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends q<w> {
    public static final int R2 = 0;
    public static final int S2 = 1;
    public static final int T2 = 2;

    @androidx.annotation.f
    private static final int U2 = a.c.J9;

    @androidx.annotation.f
    private static final int V2 = a.c.f104416aa;
    private final int P2;
    private final boolean Q2;

    /* JADX INFO: compiled from: MaterialSharedAxis.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public p(int i10, boolean z10) {
        super(l1(i10, z10), new e());
        this.P2 = i10;
        this.Q2 = z10;
    }

    private static w l1(int i10, boolean z10) {
        if (i10 == 0) {
            return new s(z10 ? 8388613 : 8388611);
        }
        if (i10 == 1) {
            return new s(z10 ? 80 : 48);
        }
        if (i10 == 2) {
            return new r(z10);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid axis: ", i10));
    }

    private static w m1() {
        return new e();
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
    @androidx.annotation.f
    int d1(boolean z10) {
        return U2;
    }

    @Override // com.google.android.material.transition.q, androidx.transition.Transition
    public /* bridge */ /* synthetic */ boolean e0() {
        return true;
    }

    @Override // com.google.android.material.transition.q
    @androidx.annotation.f
    int e1(boolean z10) {
        return V2;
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

    public int n1() {
        return this.P2;
    }

    public boolean o1() {
        return this.Q2;
    }
}