package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LinearSnapHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f61949g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private z f61950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private z f61951f;

    private float m(RecyclerView.LayoutManager layoutManager, z zVar) {
        int iV = layoutManager.V();
        if (iV != 0) {
            View view = null;
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i12 = 0; i12 < iV; i12++) {
                View viewU = layoutManager.U(i12);
                int iW0 = layoutManager.w0(viewU);
                if (iW0 != -1) {
                    if (iW0 < i11) {
                        view = viewU;
                        i11 = iW0;
                    }
                    if (iW0 > i10) {
                        view2 = viewU;
                        i10 = iW0;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(zVar.d(view), zVar.d(view2)) - Math.min(zVar.g(view), zVar.g(view2));
                if (iMax != 0) {
                    return (iMax * 1.0f) / ((i10 - i11) + 1);
                }
            }
        }
        return 1.0f;
    }

    private int n(@o0 View view, z zVar) {
        return ((zVar.e(view) / 2) + zVar.g(view)) - ((zVar.o() / 2) + zVar.n());
    }

    private int o(RecyclerView.LayoutManager layoutManager, z zVar, int i10, int i11) {
        int[] iArrD = d(i10, i11);
        float fM = m(layoutManager, zVar);
        if (fM <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrD[0]) > Math.abs(iArrD[1]) ? iArrD[0] : iArrD[1]) / fM);
    }

    @q0
    private View p(RecyclerView.LayoutManager layoutManager, z zVar) {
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
    private z q(@o0 RecyclerView.LayoutManager layoutManager) {
        z zVar = this.f61951f;
        if (zVar == null || zVar.f61996a != layoutManager) {
            this.f61951f = z.a(layoutManager);
        }
        return this.f61951f;
    }

    @o0
    private z r(@o0 RecyclerView.LayoutManager layoutManager) {
        z zVar = this.f61950e;
        if (zVar == null || zVar.f61996a != layoutManager) {
            this.f61950e = z.c(layoutManager);
        }
        return this.f61950e;
    }

    @Override // androidx.recyclerview.widget.e0
    public int[] c(@o0 RecyclerView.LayoutManager layoutManager, @o0 View view) {
        int[] iArr = new int[2];
        if (layoutManager.s()) {
            iArr[0] = n(view, q(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.t()) {
            iArr[1] = n(view, r(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.e0
    public View h(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.t()) {
            return p(layoutManager, r(layoutManager));
        }
        if (layoutManager.s()) {
            return p(layoutManager, q(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.e0
    public int i(RecyclerView.LayoutManager layoutManager, int i10, int i11) {
        int iA;
        View viewH;
        int iW0;
        int i12;
        PointF pointFC;
        int iO;
        int iO2;
        if ((layoutManager instanceof RecyclerView.z.b) && (iA = layoutManager.a()) != 0 && (viewH = h(layoutManager)) != null && (iW0 = layoutManager.w0(viewH)) != -1 && (pointFC = ((RecyclerView.z.b) layoutManager).c(iA - 1)) != null) {
            if (layoutManager.s()) {
                iO = o(layoutManager, q(layoutManager), i10, 0);
                if (pointFC.x < 0.0f) {
                    iO = -iO;
                }
            } else {
                iO = 0;
            }
            if (layoutManager.t()) {
                iO2 = o(layoutManager, r(layoutManager), 0, i11);
                if (pointFC.y < 0.0f) {
                    iO2 = -iO2;
                }
            } else {
                iO2 = 0;
            }
            if (layoutManager.t()) {
                iO = iO2;
            }
            if (iO != 0) {
                int i13 = iW0 + iO;
                int i14 = i13 >= 0 ? i13 : 0;
                return i14 >= iA ? i12 : i14;
            }
        }
        return -1;
    }
}