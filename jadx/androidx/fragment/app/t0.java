package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d0;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentStatePagerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class t0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f46378l = "FragmentStatePagerAdapt";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f46379m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    public static final int f46380n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f46381o = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FragmentManager f46382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f46383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w0 f46384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Fragment.SavedState> f46385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Fragment> f46386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Fragment f46387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f46388k;

    @Deprecated
    public t0(@androidx.annotation.o0 FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    @Override // androidx.viewpager.widget.a
    public void b(@androidx.annotation.o0 ViewGroup viewGroup, int i10, @androidx.annotation.o0 Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f46384g == null) {
            this.f46384g = this.f46382e.w();
        }
        while (this.f46385h.size() <= i10) {
            this.f46385h.add(null);
        }
        this.f46385h.set(i10, fragment.isAdded() ? this.f46382e.V1(fragment) : null);
        this.f46386i.set(i10, null);
        this.f46384g.B(fragment);
        if (fragment.equals(this.f46387j)) {
            this.f46387j = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void d(@androidx.annotation.o0 ViewGroup viewGroup) {
        w0 w0Var = this.f46384g;
        if (w0Var != null) {
            if (!this.f46388k) {
                try {
                    this.f46388k = true;
                    w0Var.t();
                } finally {
                    this.f46388k = false;
                }
            }
            this.f46384g = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @androidx.annotation.o0
    public Object j(@androidx.annotation.o0 ViewGroup viewGroup, int i10) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f46386i.size() > i10 && (fragment = this.f46386i.get(i10)) != null) {
            return fragment;
        }
        if (this.f46384g == null) {
            this.f46384g = this.f46382e.w();
        }
        Fragment fragmentV = v(i10);
        if (this.f46385h.size() > i10 && (savedState = this.f46385h.get(i10)) != null) {
            fragmentV.setInitialSavedState(savedState);
        }
        while (this.f46386i.size() <= i10) {
            this.f46386i.add(null);
        }
        fragmentV.setMenuVisibility(false);
        if (this.f46383f == 0) {
            fragmentV.setUserVisibleHint(false);
        }
        this.f46386i.set(i10, fragmentV);
        this.f46384g.f(viewGroup.getId(), fragmentV);
        if (this.f46383f == 1) {
            this.f46384g.P(fragmentV, d0.b.STARTED);
        }
        return fragmentV;
    }

    @Override // androidx.viewpager.widget.a
    public boolean k(@androidx.annotation.o0 View view, @androidx.annotation.o0 Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void n(@androidx.annotation.q0 Parcelable parcelable, @androidx.annotation.q0 ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f46385h.clear();
            this.f46386i.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f46385h.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i10 = Integer.parseInt(str.substring(1));
                    Fragment fragmentJ0 = this.f46382e.J0(bundle, str);
                    if (fragmentJ0 != null) {
                        while (this.f46386i.size() <= i10) {
                            this.f46386i.add(null);
                        }
                        fragmentJ0.setMenuVisibility(false);
                        this.f46386i.set(i10, fragmentJ0);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    @androidx.annotation.q0
    public Parcelable o() {
        Bundle bundle;
        if (this.f46385h.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f46385h.size()];
            this.f46385h.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i10 = 0; i10 < this.f46386i.size(); i10++) {
            Fragment fragment = this.f46386i.get(i10);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f46382e.C1(bundle, android.support.v4.media.a.a("f", i10), fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.a
    public void q(@androidx.annotation.o0 ViewGroup viewGroup, int i10, @androidx.annotation.o0 Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f46387j;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f46383f == 1) {
                    if (this.f46384g == null) {
                        this.f46384g = this.f46382e.w();
                    }
                    this.f46384g.P(this.f46387j, d0.b.STARTED);
                } else {
                    this.f46387j.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f46383f == 1) {
                if (this.f46384g == null) {
                    this.f46384g = this.f46382e.w();
                }
                this.f46384g.P(fragment, d0.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f46387j = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void t(@androidx.annotation.o0 ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @androidx.annotation.o0
    public abstract Fragment v(int i10);

    public t0(@androidx.annotation.o0 FragmentManager fragmentManager, int i10) {
        this.f46384g = null;
        this.f46385h = new ArrayList<>();
        this.f46386i = new ArrayList<>();
        this.f46387j = null;
        this.f46382e = fragmentManager;
        this.f46383f = i10;
    }
}