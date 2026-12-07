package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: SnapHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 extends RecyclerView.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final float f61602d = 100.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f61603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f61604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.s f61605c = new a();

    /* JADX INFO: compiled from: SnapHelper.java */
    class a extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f61606a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0 && this.f61606a) {
                this.f61606a = false;
                e0.this.l();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f61606a = true;
        }
    }

    /* JADX INFO: compiled from: SnapHelper.java */
    class b extends s {
        b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.s, androidx.recyclerview.widget.RecyclerView.z
        protected void p(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            e0 e0Var = e0.this;
            RecyclerView recyclerView = e0Var.f61603a;
            if (recyclerView == null) {
                return;
            }
            int[] iArrC = e0Var.c(recyclerView.M0(), view);
            int i10 = iArrC[0];
            int i11 = iArrC[1];
            int iX = x(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iX > 0) {
                aVar.l(i10, i11, iX, this.f61942j);
            }
        }

        @Override // androidx.recyclerview.widget.s
        protected float w(DisplayMetrics displayMetrics) {
            return e0.f61602d / displayMetrics.densityDpi;
        }
    }

    private void g() {
        this.f61603a.T1(this.f61605c);
        this.f61603a.q2(null);
    }

    private void j() throws IllegalStateException {
        if (this.f61603a.Q0() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f61603a.u(this.f61605c);
        this.f61603a.q2(this);
    }

    private boolean k(@o0 RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        RecyclerView.z zVarE;
        int i12;
        if (!(layoutManager instanceof RecyclerView.z.b) || (zVarE = e(layoutManager)) == null || (i12 = i(layoutManager, i10, i11)) == -1) {
            return false;
        }
        zVarE.q(i12);
        layoutManager.k2(zVarE);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean a(int i10, int i11) {
        RecyclerView.LayoutManager layoutManagerM0 = this.f61603a.M0();
        if (layoutManagerM0 == null || this.f61603a.t0() == null) {
            return false;
        }
        int iO0 = this.f61603a.O0();
        return (Math.abs(i11) > iO0 || Math.abs(i10) > iO0) && k(layoutManagerM0, i10, i11);
    }

    public void b(@q0 RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f61603a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            g();
        }
        this.f61603a = recyclerView;
        if (recyclerView != null) {
            j();
            this.f61604b = new Scroller(this.f61603a.getContext(), new DecelerateInterpolator());
            l();
        }
    }

    @q0
    public abstract int[] c(@o0 RecyclerView.LayoutManager layoutManager, @o0 View view);

    @SuppressLint({"UnknownNullness"})
    public int[] d(int i10, int i11) {
        this.f61604b.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f61604b.getFinalX(), this.f61604b.getFinalY()};
    }

    @q0
    protected RecyclerView.z e(@o0 RecyclerView.LayoutManager layoutManager) {
        return f(layoutManager);
    }

    @q0
    @Deprecated
    protected s f(@o0 RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.z.b) {
            return new b(this.f61603a.getContext());
        }
        return null;
    }

    @q0
    @SuppressLint({"UnknownNullness"})
    public abstract View h(RecyclerView.LayoutManager layoutManager);

    @SuppressLint({"UnknownNullness"})
    public abstract int i(RecyclerView.LayoutManager layoutManager, int i10, int i11);

    void l() {
        RecyclerView.LayoutManager layoutManagerM0;
        View viewH;
        RecyclerView recyclerView = this.f61603a;
        if (recyclerView == null || (layoutManagerM0 = recyclerView.M0()) == null || (viewH = h(layoutManagerM0)) == null) {
            return;
        }
        int[] iArrC = c(layoutManagerM0, viewH);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f61603a.B2(i10, iArrC[1]);
    }
}