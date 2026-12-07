package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.d0;

/* JADX INFO: compiled from: FragmentPagerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class p0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f46341j = "FragmentPagerAdapter";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f46342k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public static final int f46343l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f46344m = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FragmentManager f46345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f46346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w0 f46347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Fragment f46348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46349i;

    @Deprecated
    public p0(@androidx.annotation.o0 FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    private static String x(int i10, long j10) {
        return "android:switcher:" + i10 + ":" + j10;
    }

    @Override // androidx.viewpager.widget.a
    public void b(@androidx.annotation.o0 ViewGroup viewGroup, int i10, @androidx.annotation.o0 Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f46347g == null) {
            this.f46347g = this.f46345e.w();
        }
        this.f46347g.v(fragment);
        if (fragment.equals(this.f46348h)) {
            this.f46348h = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void d(@androidx.annotation.o0 ViewGroup viewGroup) {
        w0 w0Var = this.f46347g;
        if (w0Var != null) {
            if (!this.f46349i) {
                try {
                    this.f46349i = true;
                    w0Var.t();
                } finally {
                    this.f46349i = false;
                }
            }
            this.f46347g = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @androidx.annotation.o0
    public Object j(@androidx.annotation.o0 ViewGroup viewGroup, int i10) {
        if (this.f46347g == null) {
            this.f46347g = this.f46345e.w();
        }
        long jW = w(i10);
        Fragment fragmentW0 = this.f46345e.w0(x(viewGroup.getId(), jW));
        if (fragmentW0 != null) {
            this.f46347g.p(fragmentW0);
        } else {
            fragmentW0 = v(i10);
            this.f46347g.g(viewGroup.getId(), fragmentW0, x(viewGroup.getId(), jW));
        }
        if (fragmentW0 != this.f46348h) {
            fragmentW0.setMenuVisibility(false);
            if (this.f46346f == 1) {
                this.f46347g.P(fragmentW0, d0.b.STARTED);
                return fragmentW0;
            }
            fragmentW0.setUserVisibleHint(false);
        }
        return fragmentW0;
    }

    @Override // androidx.viewpager.widget.a
    public boolean k(@androidx.annotation.o0 View view, @androidx.annotation.o0 Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void n(@androidx.annotation.q0 Parcelable parcelable, @androidx.annotation.q0 ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    @androidx.annotation.q0
    public Parcelable o() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void q(@androidx.annotation.o0 ViewGroup viewGroup, int i10, @androidx.annotation.o0 Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f46348h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f46346f == 1) {
                    if (this.f46347g == null) {
                        this.f46347g = this.f46345e.w();
                    }
                    this.f46347g.P(this.f46348h, d0.b.STARTED);
                } else {
                    this.f46348h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f46346f == 1) {
                if (this.f46347g == null) {
                    this.f46347g = this.f46345e.w();
                }
                this.f46347g.P(fragment, d0.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f46348h = fragment;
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

    public long w(int i10) {
        return i10;
    }

    public p0(@androidx.annotation.o0 FragmentManager fragmentManager, int i10) {
        this.f46347g = null;
        this.f46348h = null;
        this.f46345e = fragmentManager;
        this.f46346f = i10;
    }
}