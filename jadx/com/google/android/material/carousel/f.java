package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e0;
import androidx.recyclerview.widget.s;

/* JADX INFO: compiled from: CarouselSnapHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f78474g = 100.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f78475h = 50.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f78476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f78477f;

    /* JADX INFO: compiled from: CarouselSnapHelper.java */
    class a extends s {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ RecyclerView.LayoutManager f78478x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, RecyclerView.LayoutManager layoutManager) {
            super(context);
            this.f78478x = layoutManager;
        }

        @Override // androidx.recyclerview.widget.s, androidx.recyclerview.widget.RecyclerView.z
        protected void p(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            if (f.this.f78477f != null) {
                f fVar = f.this;
                int[] iArrO = fVar.o(fVar.f78477f.M0(), view, true);
                int i10 = iArrO[0];
                int i11 = iArrO[1];
                int iX = x(Math.max(Math.abs(i10), Math.abs(i11)));
                if (iX > 0) {
                    aVar.l(i10, i11, iX, this.f61942j);
                }
            }
        }

        @Override // androidx.recyclerview.widget.s
        protected float w(DisplayMetrics displayMetrics) {
            float f10;
            float f11;
            if (this.f78478x.t()) {
                f10 = displayMetrics.densityDpi;
                f11 = 50.0f;
            } else {
                f10 = displayMetrics.densityDpi;
                f11 = f.f78474g;
            }
            return f11 / f10;
        }
    }

    public f() {
        this(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] o(@o0 RecyclerView.LayoutManager layoutManager, @o0 View view, boolean z10) {
        if (!(layoutManager instanceof CarouselLayoutManager)) {
            return new int[]{0, 0};
        }
        int iP = p(view, (CarouselLayoutManager) layoutManager, z10);
        return layoutManager.s() ? new int[]{iP, 0} : layoutManager.t() ? new int[]{0, iP} : new int[]{0, 0};
    }

    private int p(@o0 View view, CarouselLayoutManager carouselLayoutManager, boolean z10) {
        return carouselLayoutManager.T2(carouselLayoutManager.w0(view), z10);
    }

    @q0
    private View q(RecyclerView.LayoutManager layoutManager) {
        int iV = layoutManager.V();
        View view = null;
        if (iV != 0 && (layoutManager instanceof CarouselLayoutManager)) {
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) layoutManager;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < iV; i11++) {
                View viewU = layoutManager.U(i11);
                int iAbs = Math.abs(carouselLayoutManager.T2(layoutManager.w0(viewU), false));
                if (iAbs < i10) {
                    view = viewU;
                    i10 = iAbs;
                }
            }
        }
        return view;
    }

    private boolean r(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        return layoutManager.s() ? i10 > 0 : i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean s(RecyclerView.LayoutManager layoutManager) {
        PointF pointFC;
        int iA = layoutManager.a();
        if (!(layoutManager instanceof RecyclerView.z.b) || (pointFC = ((RecyclerView.z.b) layoutManager).c(iA - 1)) == null) {
            return false;
        }
        return pointFC.x < 0.0f || pointFC.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.e0
    public void b(@q0 RecyclerView recyclerView) {
        super.b(recyclerView);
        this.f78477f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.e0
    @q0
    public int[] c(@o0 RecyclerView.LayoutManager layoutManager, @o0 View view) {
        return o(layoutManager, view, false);
    }

    @Override // androidx.recyclerview.widget.e0
    @q0
    protected RecyclerView.z e(@o0 RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.z.b) {
            return new a(this.f78477f.getContext(), layoutManager);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.e0
    @q0
    public View h(RecyclerView.LayoutManager layoutManager) {
        return q(layoutManager);
    }

    @Override // androidx.recyclerview.widget.e0
    public int i(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        int iA;
        if (this.f78476e && (iA = layoutManager.a()) != 0) {
            int iV = layoutManager.V();
            View view = null;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MIN_VALUE;
            View view2 = null;
            for (int i14 = 0; i14 < iV; i14++) {
                View viewU = layoutManager.U(i14);
                if (viewU != null) {
                    CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) layoutManager;
                    int iT2 = carouselLayoutManager.T2(carouselLayoutManager.w0(viewU), false);
                    if (iT2 <= 0 && iT2 > i13) {
                        view2 = viewU;
                        i13 = iT2;
                    }
                    if (iT2 >= 0 && iT2 < i12) {
                        view = viewU;
                        i12 = iT2;
                    }
                }
            }
            boolean zR = r(layoutManager, i10, i11);
            if (zR && view != null) {
                return layoutManager.w0(view);
            }
            if (!zR && view2 != null) {
                return layoutManager.w0(view2);
            }
            if (zR) {
                view = view2;
            }
            if (view != null) {
                int iW0 = layoutManager.w0(view) + (s(layoutManager) == zR ? -1 : 1);
                if (iW0 >= 0 && iW0 < iA) {
                    return iW0;
                }
            }
        }
        return -1;
    }

    public f(boolean z10) {
        this.f78476e = z10;
    }
}