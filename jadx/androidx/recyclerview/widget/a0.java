package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f61537g = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private z f61538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private z f61539f;

    /* JADX INFO: compiled from: PagerSnapHelper.java */
    class a extends s {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.s, androidx.recyclerview.widget.RecyclerView.z
        protected void p(@o0 View view, @o0 RecyclerView.a0 a0Var, @o0 RecyclerView.z.a aVar) {
            a0 a0Var2 = a0.this;
            int[] iArrC = a0Var2.c(a0Var2.f61603a.M0(), view);
            int i10 = iArrC[0];
            int i11 = iArrC[1];
            int iX = x(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iX > 0) {
                aVar.l(i10, i11, iX, this.f61942j);
            }
        }

        @Override // androidx.recyclerview.widget.s
        protected float w(@o0 DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.s
        protected int y(int i10) {
            return Math.min(100, super.y(i10));
        }
    }

    private int m(@o0 View view, z zVar) {
        return ((zVar.e(view) / 2) + zVar.g(view)) - ((zVar.o() / 2) + zVar.n());
    }

    @q0
    private View n(RecyclerView.LayoutManager layoutManager, z zVar) {
        int iV = layoutManager.V();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iO = (zVar.o() / 2) + zVar.n();
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iV; i11++) {
            View viewU = layoutManager.U(i11);
            int iAbs = Math.abs(((zVar.e(viewU) / 2) + zVar.g(viewU)) - iO);
            if (iAbs < i10) {
                view = viewU;
                i10 = iAbs;
            }
        }
        return view;
    }

    @o0
    private z o(@o0 RecyclerView.LayoutManager layoutManager) {
        z zVar = this.f61539f;
        if (zVar == null || zVar.f61996a != layoutManager) {
            this.f61539f = z.a(layoutManager);
        }
        return this.f61539f;
    }

    @q0
    private z p(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.t()) {
            return q(layoutManager);
        }
        if (layoutManager.s()) {
            return o(layoutManager);
        }
        return null;
    }

    @o0
    private z q(@o0 RecyclerView.LayoutManager layoutManager) {
        z zVar = this.f61538e;
        if (zVar == null || zVar.f61996a != layoutManager) {
            this.f61538e = z.c(layoutManager);
        }
        return this.f61538e;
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
    @q0
    public int[] c(@o0 RecyclerView.LayoutManager layoutManager, @o0 View view) {
        int[] iArr = new int[2];
        if (layoutManager.s()) {
            iArr[0] = m(view, o(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.t()) {
            iArr[1] = m(view, q(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.e0
    @q0
    protected RecyclerView.z e(@o0 RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.z.b) {
            return new a(this.f61603a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.e0
    @q0
    @SuppressLint({"UnknownNullness"})
    public View h(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.t()) {
            return n(layoutManager, q(layoutManager));
        }
        if (layoutManager.s()) {
            return n(layoutManager, o(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.e0
    @SuppressLint({"UnknownNullness"})
    public int i(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        z zVarP;
        int iA = layoutManager.a();
        if (iA != 0 && (zVarP = p(layoutManager)) != null) {
            int iV = layoutManager.V();
            View view = null;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MIN_VALUE;
            View view2 = null;
            for (int i14 = 0; i14 < iV; i14++) {
                View viewU = layoutManager.U(i14);
                if (viewU != null) {
                    int iM = m(viewU, zVarP);
                    if (iM <= 0 && iM > i13) {
                        view2 = viewU;
                        i13 = iM;
                    }
                    if (iM >= 0 && iM < i12) {
                        view = viewU;
                        i12 = iM;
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
}