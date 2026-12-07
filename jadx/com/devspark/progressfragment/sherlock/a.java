package com.devspark.progressfragment.sherlock;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import com.devspark.progressfragment.b;
import com.devspark.progressfragment.states.b;
import com.devspark.progressfragment.states.c;
import com.devspark.progressfragment.states.d;
import com.devspark.progressfragment.states.e;
import com.devspark.progressfragment.states.f;
import com.devspark.progressfragment.states.g;

/* JADX INFO: compiled from: ExSherlockProgressFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f77139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected g f77140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g f77141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected g f77142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected g f77143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Animation f77144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Animation f77145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f77146h = new e();

    private void e(g gVar) {
        gVar.d(this.f77144f);
        gVar.a(this.f77145g);
        gVar.e(this.f77139a);
    }

    private void f() {
        c cVar = new c();
        this.f77140b = cVar;
        this.f77141c = new f();
        this.f77142d = new d();
        this.f77143e = new b();
        e(cVar);
        e(this.f77141c);
        e(this.f77142d);
        e(this.f77143e);
    }

    private void o(ViewGroup viewGroup, int i10, View view) {
        if (view == null) {
            return;
        }
        view.setId(i10);
        View viewFindViewById = viewGroup.findViewById(i10);
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        viewGroup.removeView(viewFindViewById);
        viewGroup.addView(view, iIndexOfChild);
        view.setVisibility(8);
    }

    public boolean g() {
        return this.f77146h == this.f77143e;
    }

    public boolean h() {
        return this.f77146h == this.f77142d;
    }

    public Animation i() {
        return AnimationUtils.loadAnimation(getActivity(), 17432576);
    }

    public Animation j() {
        return AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out);
    }

    public View k(LayoutInflater layoutInflater) {
        return null;
    }

    public View l(LayoutInflater layoutInflater) {
        return null;
    }

    public View m(LayoutInflater layoutInflater) {
        return null;
    }

    public View n(LayoutInflater layoutInflater) {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(b.i.C, viewGroup, false);
        View viewM = m(layoutInflater);
        View viewL = l(layoutInflater);
        View viewK = k(layoutInflater);
        View viewN = n(layoutInflater);
        o(viewGroup2, b.g.K, viewM);
        o(viewGroup2, b.g.M, viewL);
        o(viewGroup2, b.g.L, viewK);
        o(viewGroup2, b.g.N, viewN);
        this.f77139a = viewGroup2;
        this.f77144f = i();
        this.f77145g = j();
        f();
        return viewGroup2;
    }

    public void p(boolean z10) {
        g gVar = this.f77146h;
        g gVar2 = this.f77143e;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f77146h.c(z10);
        this.f77146h = this.f77143e;
    }

    public void q(boolean z10) {
        g gVar = this.f77146h;
        g gVar2 = this.f77140b;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f77146h.c(z10);
        this.f77146h = this.f77140b;
    }

    public void r(boolean z10) {
        g gVar = this.f77146h;
        g gVar2 = this.f77142d;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f77146h.c(z10);
        this.f77146h = this.f77142d;
    }

    public void s(boolean z10) {
        g gVar = this.f77146h;
        g gVar2 = this.f77141c;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f77146h.c(z10);
        this.f77146h = this.f77141c;
    }
}