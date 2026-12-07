package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f77937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77939c;

    public ViewOffsetBehavior() {
        this.f77938b = 0;
        this.f77939c = 0;
    }

    public int N() {
        c cVar = this.f77937a;
        if (cVar != null) {
            return cVar.d();
        }
        return 0;
    }

    public int O() {
        c cVar = this.f77937a;
        if (cVar != null) {
            return cVar.e();
        }
        return 0;
    }

    public boolean P() {
        c cVar = this.f77937a;
        return cVar != null && cVar.f();
    }

    public boolean Q() {
        c cVar = this.f77937a;
        return cVar != null && cVar.g();
    }

    protected void R(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        coordinatorLayout.W(v10, i10);
    }

    public void S(boolean z10) {
        c cVar = this.f77937a;
        if (cVar != null) {
            cVar.i(z10);
        }
    }

    public boolean T(int i10) {
        c cVar = this.f77937a;
        if (cVar != null) {
            return cVar.j(i10);
        }
        this.f77939c = i10;
        return false;
    }

    public boolean U(int i10) {
        c cVar = this.f77937a;
        if (cVar != null) {
            return cVar.k(i10);
        }
        this.f77938b = i10;
        return false;
    }

    public void V(boolean z10) {
        c cVar = this.f77937a;
        if (cVar != null) {
            cVar.l(z10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        R(coordinatorLayout, v10, i10);
        if (this.f77937a == null) {
            this.f77937a = new c(v10);
        }
        this.f77937a.h();
        this.f77937a.a();
        int i11 = this.f77938b;
        if (i11 != 0) {
            this.f77937a.k(i11);
            this.f77938b = 0;
        }
        int i12 = this.f77939c;
        if (i12 == 0) {
            return true;
        }
        this.f77937a.j(i12);
        this.f77939c = 0;
        return true;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f77938b = 0;
        this.f77939c = 0;
    }
}