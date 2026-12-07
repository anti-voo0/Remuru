package com.devspark.progressfragment;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.devspark.progressfragment.b;

/* JADX INFO: compiled from: SherlockProgressFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f77133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f77134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f77135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f77136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77138f;

    private void e() {
        if (this.f77134b == null || this.f77133a == null) {
            View view = getView();
            if (view == null) {
                throw new IllegalStateException("Content view not yet created");
            }
            View viewFindViewById = view.findViewById(b.g.f76600p0);
            this.f77133a = viewFindViewById;
            if (viewFindViewById == null) {
                throw new RuntimeException("Your content must have a ViewGroup whose id attribute is 'R.id.progress_container'");
            }
            View viewFindViewById2 = view.findViewById(b.g.D);
            this.f77134b = viewFindViewById2;
            if (viewFindViewById2 == null) {
                throw new RuntimeException("Your content must have a ViewGroup whose id attribute is 'R.id.content_container'");
            }
            View viewFindViewById3 = view.findViewById(R.id.empty);
            this.f77136d = viewFindViewById3;
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            this.f77137e = true;
            if (this.f77135c == null) {
                j(false, false);
            }
        }
    }

    private void j(boolean z10, boolean z11) {
        e();
        if (this.f77137e == z10) {
            return;
        }
        this.f77137e = z10;
        if (z10) {
            if (z11) {
                this.f77133a.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
                this.f77134b.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            } else {
                this.f77133a.clearAnimation();
                this.f77134b.clearAnimation();
            }
            this.f77133a.setVisibility(8);
            this.f77134b.setVisibility(0);
            return;
        }
        if (z11) {
            this.f77133a.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            this.f77134b.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
        } else {
            this.f77133a.clearAnimation();
            this.f77134b.clearAnimation();
        }
        this.f77133a.setVisibility(0);
        this.f77134b.setVisibility(8);
    }

    public View f() {
        return this.f77135c;
    }

    public boolean g() {
        return this.f77138f;
    }

    public void h(boolean z10) {
        e();
        if (this.f77135c == null) {
            throw new IllegalStateException("Content view must be initialized before");
        }
        if (z10) {
            this.f77136d.setVisibility(0);
            this.f77135c.setVisibility(8);
        } else {
            this.f77136d.setVisibility(8);
            this.f77135c.setVisibility(0);
        }
        this.f77138f = z10;
    }

    public void i(boolean z10) {
        j(z10, true);
    }

    public void k(boolean z10) {
        j(z10, false);
    }

    public void l(int i10) {
        m(LayoutInflater.from(getActivity()).inflate(i10, (ViewGroup) null));
    }

    public void m(View view) {
        e();
        if (view == null) {
            throw new IllegalArgumentException("Content view can't be null");
        }
        View view2 = this.f77134b;
        if (!(view2 instanceof ViewGroup)) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        ViewGroup viewGroup = (ViewGroup) view2;
        View view3 = this.f77135c;
        if (view3 == null) {
            viewGroup.addView(view);
        } else {
            int iIndexOfChild = viewGroup.indexOfChild(view3);
            viewGroup.removeView(this.f77135c);
            viewGroup.addView(view, iIndexOfChild);
        }
        this.f77135c = view;
    }

    public void n(int i10) {
        o(getString(i10));
    }

    public void o(CharSequence charSequence) {
        e();
        View view = this.f77136d;
        if (view == null || !(view instanceof TextView)) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        ((TextView) view).setText(charSequence);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(b.i.E, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f77137e = false;
        this.f77138f = false;
        this.f77136d = null;
        this.f77135c = null;
        this.f77134b = null;
        this.f77133a = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        e();
    }
}