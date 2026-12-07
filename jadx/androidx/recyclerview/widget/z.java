package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f61993d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f61994e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f61995f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.LayoutManager f61996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f61998c;

    /* JADX INFO: compiled from: OrientationHelper.java */
    class a extends z {
        a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.z
        public int d(View view) {
            return this.f61996a.g0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f61996a.f0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f61996a.e0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int g(View view) {
            return this.f61996a.d0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int h() {
            return this.f61996a.D0();
        }

        @Override // androidx.recyclerview.widget.z
        public int i() {
            return this.f61996a.D0() - this.f61996a.t0();
        }

        @Override // androidx.recyclerview.widget.z
        public int j() {
            return this.f61996a.t0();
        }

        @Override // androidx.recyclerview.widget.z
        public int l() {
            return this.f61996a.E0();
        }

        @Override // androidx.recyclerview.widget.z
        public int m() {
            return this.f61996a.k0();
        }

        @Override // androidx.recyclerview.widget.z
        public int n() {
            return this.f61996a.s0();
        }

        @Override // androidx.recyclerview.widget.z
        public int o() {
            return (this.f61996a.D0() - this.f61996a.s0()) - this.f61996a.t0();
        }

        @Override // androidx.recyclerview.widget.z
        public int q(View view) {
            this.f61996a.C0(view, true, this.f61998c);
            return this.f61998c.right;
        }

        @Override // androidx.recyclerview.widget.z
        public int r(View view) {
            this.f61996a.C0(view, true, this.f61998c);
            return this.f61998c.left;
        }

        @Override // androidx.recyclerview.widget.z
        public void s(View view, int i10) {
            view.offsetLeftAndRight(i10);
        }

        @Override // androidx.recyclerview.widget.z
        public void t(int i10) {
            this.f61996a.X0(i10);
        }
    }

    /* JADX INFO: compiled from: OrientationHelper.java */
    class b extends z {
        b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.z
        public int d(View view) {
            return this.f61996a.b0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f61996a.e0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f61996a.f0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int g(View view) {
            return this.f61996a.h0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.z
        public int h() {
            return this.f61996a.j0();
        }

        @Override // androidx.recyclerview.widget.z
        public int i() {
            return this.f61996a.j0() - this.f61996a.q0();
        }

        @Override // androidx.recyclerview.widget.z
        public int j() {
            return this.f61996a.q0();
        }

        @Override // androidx.recyclerview.widget.z
        public int l() {
            return this.f61996a.k0();
        }

        @Override // androidx.recyclerview.widget.z
        public int m() {
            return this.f61996a.E0();
        }

        @Override // androidx.recyclerview.widget.z
        public int n() {
            return this.f61996a.v0();
        }

        @Override // androidx.recyclerview.widget.z
        public int o() {
            return (this.f61996a.j0() - this.f61996a.v0()) - this.f61996a.q0();
        }

        @Override // androidx.recyclerview.widget.z
        public int q(View view) {
            this.f61996a.C0(view, true, this.f61998c);
            return this.f61998c.bottom;
        }

        @Override // androidx.recyclerview.widget.z
        public int r(View view) {
            this.f61996a.C0(view, true, this.f61998c);
            return this.f61998c.top;
        }

        @Override // androidx.recyclerview.widget.z
        public void s(View view, int i10) {
            view.offsetTopAndBottom(i10);
        }

        @Override // androidx.recyclerview.widget.z
        public void t(int i10) {
            this.f61996a.Y0(i10);
        }
    }

    /* synthetic */ z(RecyclerView.LayoutManager layoutManager, a aVar) {
        this(layoutManager);
    }

    public static z a(RecyclerView.LayoutManager layoutManager) {
        return new a(layoutManager, null);
    }

    public static z b(RecyclerView.LayoutManager layoutManager, int i10) {
        if (i10 == 0) {
            return a(layoutManager);
        }
        if (i10 == 1) {
            return c(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static z c(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager, null);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public RecyclerView.LayoutManager k() {
        return this.f61996a;
    }

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public int p() {
        if (Integer.MIN_VALUE == this.f61997b) {
            return 0;
        }
        return o() - this.f61997b;
    }

    public abstract int q(View view);

    public abstract int r(View view);

    public abstract void s(View view, int i10);

    public abstract void t(int i10);

    public void u() {
        this.f61997b = o();
    }

    private z(RecyclerView.LayoutManager layoutManager) {
        this.f61997b = Integer.MIN_VALUE;
        this.f61998c = new Rect();
        this.f61996a = layoutManager;
    }
}