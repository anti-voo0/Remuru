package com.devspark.progressfragment.states;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: compiled from: AbstractShowState.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected View f77147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Animation f77148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Animation f77149c;

    @Override // com.devspark.progressfragment.states.g
    public void a(Animation animation) {
        this.f77149c = animation;
    }

    @Override // com.devspark.progressfragment.states.g
    public void d(Animation animation) {
        this.f77148b = animation;
    }

    @Override // com.devspark.progressfragment.states.g
    public void e(View view) {
        this.f77147a = view;
    }

    protected void f(int i10, boolean z10) {
        View view = this.f77147a;
        if (view != null) {
            View viewFindViewById = view.findViewById(i10);
            if (z10) {
                this.f77149c.reset();
                viewFindViewById.startAnimation(this.f77149c);
            } else {
                viewFindViewById.clearAnimation();
            }
            viewFindViewById.setVisibility(8);
        }
    }

    protected void g(int i10, boolean z10) {
        View view = this.f77147a;
        if (view != null) {
            View viewFindViewById = view.findViewById(i10);
            if (z10) {
                this.f77148b.reset();
                viewFindViewById.startAnimation(this.f77148b);
            } else {
                viewFindViewById.clearAnimation();
            }
            viewFindViewById.setVisibility(0);
        }
    }
}