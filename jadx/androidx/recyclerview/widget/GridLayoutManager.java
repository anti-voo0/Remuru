package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.i1;
import androidx.core.view.accessibility.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean X = false;
    private static final String Y = "GridLayoutManager";
    public static final int Z = -1;
    boolean O;
    int P;
    int[] Q;
    View[] R;
    final SparseIntArray S;
    final SparseIntArray T;
    b U;
    final Rect V;
    private boolean W;

    public static final class a extends b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanIndex(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int i10) {
            return 1;
        }
    }

    public static abstract class b {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int getCachedSpanGroupIndex(int i10, int i11) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i10, i11);
            }
            int i12 = this.mSpanGroupIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanGroupIndex = getSpanGroupIndex(i10, i11);
            this.mSpanGroupIndexCache.put(i10, spanGroupIndex);
            return spanGroupIndex;
        }

        int getCachedSpanIndex(int i10, int i11) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i10, i11);
            }
            int i12 = this.mSpanIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanIndex = getSpanIndex(i10, i11);
            this.mSpanIndexCache.put(i10, spanIndex);
            return spanIndex;
        }

        public int getSpanGroupIndex(int i10, int i11) {
            int spanSize;
            int i12;
            int i13;
            int iFindFirstKeyLessThan;
            if (!this.mCacheSpanGroupIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i10)) == -1) {
                spanSize = 0;
                i12 = 0;
                i13 = 0;
            } else {
                i12 = this.mSpanGroupIndexCache.get(iFindFirstKeyLessThan);
                i13 = iFindFirstKeyLessThan + 1;
                spanSize = getSpanSize(iFindFirstKeyLessThan) + getCachedSpanIndex(iFindFirstKeyLessThan, i11);
                if (spanSize == i11) {
                    i12++;
                    spanSize = 0;
                }
            }
            int spanSize2 = getSpanSize(i10);
            while (i13 < i10) {
                int spanSize3 = getSpanSize(i13);
                spanSize += spanSize3;
                if (spanSize == i11) {
                    i12++;
                    spanSize = 0;
                } else if (spanSize > i11) {
                    i12++;
                    spanSize = spanSize3;
                }
                i13++;
            }
            return spanSize + spanSize2 > i11 ? i12 + 1 : i12;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int getSpanIndex(int i10, int i11) {
            int iFindFirstKeyLessThan;
            int spanSize;
            int spanSize2 = getSpanSize(i10);
            if (spanSize2 == i11) {
                return 0;
            }
            if (!this.mCacheSpanIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanIndexCache, i10)) < 0) {
                iFindFirstKeyLessThan = 0;
                spanSize = 0;
                if (iFindFirstKeyLessThan >= i10) {
                    int spanSize3 = getSpanSize(iFindFirstKeyLessThan);
                    spanSize += spanSize3;
                    if (spanSize == i11) {
                        spanSize = 0;
                    } else if (spanSize > i11) {
                        spanSize = spanSize3;
                    }
                    iFindFirstKeyLessThan++;
                    if (iFindFirstKeyLessThan >= i10) {
                        if (spanSize2 + spanSize <= i11) {
                            return spanSize;
                        }
                        return 0;
                    }
                }
            } else {
                spanSize = getSpanSize(iFindFirstKeyLessThan) + this.mSpanIndexCache.get(iFindFirstKeyLessThan);
                iFindFirstKeyLessThan++;
                if (iFindFirstKeyLessThan >= i10) {
                }
            }
        }

        public abstract int getSpanSize(int i10);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z10;
        }

        public void setSpanIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z10;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.O = false;
        this.P = -1;
        this.S = new SparseIntArray();
        this.T = new SparseIntArray();
        this.U = new a();
        this.V = new Rect();
        Q3(RecyclerView.LayoutManager.x0(context, attributeSet, i10, i11).f61385b);
    }

    static int[] A3(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void B3() {
        this.S.clear();
        this.T.clear();
    }

    private int C3(RecyclerView.a0 a0Var) {
        if (V() != 0 && a0Var.d() != 0) {
            v2();
            boolean zV2 = V2();
            boolean z10 = !zV2;
            View viewA2 = A2(z10, true);
            View viewZ2 = z2(z10, true);
            if (viewA2 != null && viewZ2 != null) {
                int cachedSpanGroupIndex = this.U.getCachedSpanGroupIndex(w0(viewA2), this.P);
                int cachedSpanGroupIndex2 = this.U.getCachedSpanGroupIndex(w0(viewZ2), this.P);
                int iMax = this.f61272x ? Math.max(0, ((this.U.getCachedSpanGroupIndex(a0Var.d() - 1, this.P) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2));
                if (zV2) {
                    return Math.round((iMax * (Math.abs(this.f61269u.d(viewZ2) - this.f61269u.g(viewA2)) / ((this.U.getCachedSpanGroupIndex(w0(viewZ2), this.P) - this.U.getCachedSpanGroupIndex(w0(viewA2), this.P)) + 1))) + (this.f61269u.n() - this.f61269u.g(viewA2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int D3(RecyclerView.a0 a0Var) {
        if (V() == 0 || a0Var.d() == 0) {
            return 0;
        }
        v2();
        View viewA2 = A2(!V2(), true);
        View viewZ2 = z2(!V2(), true);
        if (viewA2 == null || viewZ2 == null) {
            return 0;
        }
        if (!V2()) {
            return this.U.getCachedSpanGroupIndex(a0Var.d() - 1, this.P) + 1;
        }
        int iD = this.f61269u.d(viewZ2) - this.f61269u.g(viewA2);
        int cachedSpanGroupIndex = this.U.getCachedSpanGroupIndex(w0(viewA2), this.P);
        return (int) ((iD / ((this.U.getCachedSpanGroupIndex(w0(viewZ2), this.P) - cachedSpanGroupIndex) + 1)) * (this.U.getCachedSpanGroupIndex(a0Var.d() - 1, this.P) + 1));
    }

    private void E3(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int iJ3 = J3(vVar, a0Var, aVar.f61279b);
        if (z10) {
            while (iJ3 > 0) {
                int i11 = aVar.f61279b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f61279b = i12;
                iJ3 = J3(vVar, a0Var, i12);
            }
            return;
        }
        int iD = a0Var.d() - 1;
        int i13 = aVar.f61279b;
        while (i13 < iD) {
            int i14 = i13 + 1;
            int iJ32 = J3(vVar, a0Var, i14);
            if (iJ32 <= iJ3) {
                break;
            }
            i13 = i14;
            iJ3 = iJ32;
        }
        aVar.f61279b = i13;
    }

    private void F3() {
        View[] viewArr = this.R;
        if (viewArr == null || viewArr.length != this.P) {
            this.R = new View[this.P];
        }
    }

    private int I3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.j()) {
            return this.U.getCachedSpanGroupIndex(i10, this.P);
        }
        int iG = vVar.g(i10);
        if (iG == -1) {
            return 0;
        }
        return this.U.getCachedSpanGroupIndex(iG, this.P);
    }

    private int J3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.j()) {
            return this.U.getCachedSpanIndex(i10, this.P);
        }
        int i11 = this.T.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iG = vVar.g(i10);
        if (iG == -1) {
            return 0;
        }
        return this.U.getCachedSpanIndex(iG, this.P);
    }

    private int K3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (!a0Var.j()) {
            return this.U.getSpanSize(i10);
        }
        int i11 = this.S.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iG = vVar.g(i10);
        if (iG == -1) {
            return 1;
        }
        return this.U.getSpanSize(iG);
    }

    private void M3(float f10, int i10) {
        z3(Math.max(Math.round(f10 * this.P), i10));
    }

    private void O3(View view, int i10, boolean z10) {
        int iW;
        int iW2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f61391b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iG3 = G3(layoutParams.f61265e, layoutParams.f61266f);
        if (this.f61267s == 1) {
            iW2 = RecyclerView.LayoutManager.W(iG3, i10, i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            iW = RecyclerView.LayoutManager.W(this.f61269u.o(), k0(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int iW3 = RecyclerView.LayoutManager.W(iG3, i10, i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int iW4 = RecyclerView.LayoutManager.W(this.f61269u.o(), E0(), i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        P3(view, iW2, iW, z10);
    }

    private void P3(View view, int i10, int i11, boolean z10) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z10 ? i2(view, i10, i11, layoutParams) : g2(view, i10, i11, layoutParams)) {
            view.measure(i10, i11);
        }
    }

    private void T3() {
        int iJ0;
        int iV0;
        if (Q2() == 1) {
            iJ0 = D0() - t0();
            iV0 = s0();
        } else {
            iJ0 = j0() - q0();
            iV0 = v0();
        }
        z3(iJ0 - iV0);
    }

    private void x3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.R[i11];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iK3 = K3(vVar, a0Var, w0(view));
            layoutParams.f61266f = iK3;
            layoutParams.f61265e = i14;
            i14 += iK3;
            i11 += i13;
        }
    }

    private void y3() {
        int iV = V();
        for (int i10 = 0; i10 < iV; i10++) {
            LayoutParams layoutParams = (LayoutParams) U(i10).getLayoutParams();
            int iD = layoutParams.d();
            this.S.put(iD, layoutParams.k());
            this.T.put(iD, layoutParams.j());
        }
    }

    private void z3(int i10) {
        this.Q = A3(this.Q, this.P, i10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int A(RecyclerView.a0 a0Var) {
        return this.W ? D3(a0Var) : super.A(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int C(RecyclerView.a0 a0Var) {
        return this.W ? C3(a0Var) : super.C(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int D(RecyclerView.a0 a0Var) {
        return this.W ? D3(a0Var) : super.D(a0Var);
    }

    int G3(int i10, int i11) {
        if (this.f61267s != 1 || !U2()) {
            int[] iArr = this.Q;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.Q;
        int i12 = this.P;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public int H3() {
        return this.P;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View J2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int iV;
        int iV2 = V();
        int i11 = 1;
        if (z11) {
            iV = V() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iV2;
            iV = 0;
        }
        int iD = a0Var.d();
        v2();
        int iN = this.f61269u.n();
        int i12 = this.f61269u.i();
        View view = null;
        View view2 = null;
        while (iV != i10) {
            View viewU = U(iV);
            int iW0 = w0(viewU);
            if (iW0 >= 0 && iW0 < iD && J3(vVar, a0Var, iW0) == 0) {
                if (((RecyclerView.LayoutParams) viewU.getLayoutParams()).g()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f61269u.g(viewU) < i12 && this.f61269u.d(viewU) >= iN) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i11;
        }
        return view != null ? view : view2;
    }

    public b L3() {
        return this.U;
    }

    public boolean N3() {
        return this.W;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams P() {
        return this.f61267s == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams Q(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public void Q3(int i10) {
        if (i10 == this.P) {
            return;
        }
        this.O = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Span count should be at least 1. Provided ", i10));
        }
        this.P = i10;
        this.U.invalidateSpanIndexCache();
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams R(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public void R3(b bVar) {
        this.U = bVar;
    }

    public void S3(boolean z10) {
        this.W = z10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int U1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        T3();
        F3();
        return super.U1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int W1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        T3();
        F3();
        return super.W1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void W2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int iS0;
        int iV0;
        int iF;
        int iF2;
        int i12;
        int iW;
        int iW2;
        View viewE;
        int iM = this.f61269u.m();
        boolean z10 = iM != 1073741824;
        int i13 = V() > 0 ? this.Q[this.P] : 0;
        if (z10) {
            T3();
        }
        boolean z11 = cVar.f61298e == 1;
        int iJ3 = this.P;
        if (!z11) {
            iJ3 = J3(vVar, a0Var, cVar.f61297d) + K3(vVar, a0Var, cVar.f61297d);
        }
        int i14 = 0;
        while (i14 < this.P && cVar.c(a0Var) && iJ3 > 0) {
            int i15 = cVar.f61297d;
            int iK3 = K3(vVar, a0Var, i15);
            if (iK3 > this.P) {
                throw new IllegalArgumentException(android.support.v4.media.b.a(i1.a("Item at position ", i15, " requires ", iK3, " spans but GridLayoutManager has only "), this.P, " spans."));
            }
            iJ3 -= iK3;
            if (iJ3 < 0 || (viewE = cVar.e(vVar)) == null) {
                break;
            }
            this.R[i14] = viewE;
            i14++;
        }
        if (i14 == 0) {
            bVar.f61284b = true;
            return;
        }
        x3(vVar, a0Var, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.R[i17];
            if (cVar.f61305l == null) {
                if (z11) {
                    j(view);
                } else {
                    k(view, 0);
                }
            } else if (z11) {
                g(view);
            } else {
                h(view, 0);
            }
            r(view, this.V);
            O3(view, iM, false);
            int iE = this.f61269u.e(view);
            if (iE > i16) {
                i16 = iE;
            }
            float f11 = (this.f61269u.f(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).f61266f;
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            M3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.R[i18];
                O3(view2, 1073741824, true);
                int iE2 = this.f61269u.e(view2);
                if (iE2 > i16) {
                    i16 = iE2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.R[i19];
            if (this.f61269u.e(view3) != i16) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.f61391b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int iG3 = G3(layoutParams.f61265e, layoutParams.f61266f);
                if (this.f61267s == 1) {
                    iW2 = RecyclerView.LayoutManager.W(iG3, 1073741824, i21, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iW = RecyclerView.LayoutManager.W(iG3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
                    iW2 = iMakeMeasureSpec;
                }
                P3(view3, iW2, iW, true);
            }
        }
        bVar.f61283a = i16;
        if (this.f61267s == 1) {
            if (cVar.f61299f == -1) {
                iF2 = cVar.f61295b;
                i12 = iF2 - i16;
            } else {
                i12 = cVar.f61295b;
                iF2 = i12 + i16;
            }
            iV0 = i12;
            iF = 0;
            iS0 = 0;
        } else {
            if (cVar.f61299f == -1) {
                i11 = cVar.f61295b;
                i10 = i11 - i16;
            } else {
                i10 = cVar.f61295b;
                i11 = i10 + i16;
            }
            iS0 = i10;
            iV0 = 0;
            iF = i11;
            iF2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.R[i22];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.f61267s != 1) {
                iV0 = this.Q[layoutParams2.f61265e] + v0();
                iF2 = this.f61269u.f(view4) + iV0;
            } else if (U2()) {
                iF = s0() + this.Q[this.P - layoutParams2.f61265e];
                iS0 = iF - this.f61269u.f(view4);
            } else {
                iS0 = this.Q[layoutParams2.f61265e] + s0();
                iF = this.f61269u.f(view4) + iS0;
            }
            int i23 = iF2;
            int i24 = iV0;
            int i25 = iF;
            int i26 = iS0;
            T0(view4, i26, i24, i25, i23);
            iF2 = i23;
            iS0 = i26;
            iF = i25;
            iV0 = i24;
            if (layoutParams2.g() || layoutParams2.f()) {
                bVar.f61285c = true;
            }
            bVar.f61286d = view4.hasFocusable() | bVar.f61286d;
        }
        Arrays.fill(this.R, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void Z2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        T3();
        if (a0Var.d() > 0 && !a0Var.j()) {
            E3(vVar, a0Var, aVar, i10);
        }
        F3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int a0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f61267s == 1) {
            return this.P;
        }
        if (a0Var.d() < 1) {
            return 0;
        }
        return I3(vVar, a0Var, a0Var.d() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void c2(Rect rect, int i10, int i11) {
        int iV;
        int iV2;
        if (this.Q == null) {
            super.c2(rect, i10, i11);
        }
        int iT0 = t0() + s0();
        int iQ0 = q0() + v0();
        if (this.f61267s == 1) {
            iV2 = RecyclerView.LayoutManager.v(i11, rect.height() + iQ0, o0());
            int[] iArr = this.Q;
            iV = RecyclerView.LayoutManager.v(i10, iArr[iArr.length - 1] + iT0, p0());
        } else {
            iV = RecyclerView.LayoutManager.v(i10, rect.width() + iT0, p0());
            int[] iArr2 = this.Q;
            iV2 = RecyclerView.LayoutManager.v(i11, iArr2[iArr2.length - 1] + iQ0, o0());
        }
        b2(iV, iV2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View e1(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iV;
        int i11;
        int iV2;
        View view2;
        View view3;
        View view4;
        int i12;
        int i13;
        int i14;
        RecyclerView.v vVar2 = vVar;
        RecyclerView.a0 a0Var2 = a0Var;
        View viewN = N(view);
        View view5 = null;
        if (viewN == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewN.getLayoutParams();
        int i15 = layoutParams.f61265e;
        int i16 = layoutParams.f61266f + i15;
        if (super.e1(view, i10, vVar, a0Var) == null) {
            return null;
        }
        if ((t2(i10) == 1) != this.f61272x) {
            iV2 = V() - 1;
            iV = -1;
            i11 = -1;
        } else {
            iV = V();
            i11 = 1;
            iV2 = 0;
        }
        boolean z10 = this.f61267s == 1 && U2();
        int iI3 = I3(vVar2, a0Var2, iV2);
        int i17 = -1;
        int i18 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i19 = iV2;
        View view6 = null;
        while (i19 != iV) {
            int iI32 = I3(vVar2, a0Var2, i19);
            View viewU = U(i19);
            if (viewU == viewN) {
                break;
            }
            if (!viewU.hasFocusable() || iI32 == iI3) {
                LayoutParams layoutParams2 = (LayoutParams) viewU.getLayoutParams();
                int i20 = layoutParams2.f61265e;
                view2 = viewN;
                int i21 = layoutParams2.f61266f + i20;
                if (viewU.hasFocusable() && i20 == i15 && i21 == i16) {
                    return viewU;
                }
                if (!(viewU.hasFocusable() && view5 == null) && (viewU.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i21, i16) - Math.max(i20, i15);
                    if (!viewU.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i12 = iMin;
                            if (R0(viewU, false, true)) {
                                i13 = iMin2;
                                if (iMin3 > i13) {
                                    i14 = i18;
                                } else if (iMin3 == i13) {
                                    i14 = i18;
                                    if (z10 == (i20 > i14)) {
                                    }
                                    iMin = i12;
                                    view5 = view3;
                                    i19 += i11;
                                    vVar2 = vVar;
                                    a0Var2 = a0Var;
                                    viewN = view2;
                                } else {
                                    i14 = i18;
                                }
                                if (viewU.hasFocusable()) {
                                    int i22 = layoutParams2.f61265e;
                                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                                    view6 = viewU;
                                    i18 = i22;
                                    iMin = i12;
                                    view5 = view3;
                                    i19 += i11;
                                    vVar2 = vVar;
                                    a0Var2 = a0Var;
                                    viewN = view2;
                                } else {
                                    i18 = i14;
                                    iMin2 = i13;
                                    i17 = layoutParams2.f61265e;
                                    view6 = view4;
                                    view5 = viewU;
                                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                                    i19 += i11;
                                    vVar2 = vVar;
                                    a0Var2 = a0Var;
                                    viewN = view2;
                                }
                            }
                            i18 = i14;
                            iMin2 = i13;
                            view6 = view4;
                            iMin = i12;
                            view5 = view3;
                            i19 += i11;
                            vVar2 = vVar;
                            a0Var2 = a0Var;
                            viewN = view2;
                        }
                        i14 = i18;
                        i13 = iMin2;
                        i18 = i14;
                        iMin2 = i13;
                        view6 = view4;
                        iMin = i12;
                        view5 = view3;
                        i19 += i11;
                        vVar2 = vVar;
                        a0Var2 = a0Var;
                        viewN = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i12 = iMin;
                i14 = i18;
                i13 = iMin2;
                if (viewU.hasFocusable()) {
                }
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewN;
                view3 = view5;
            }
            view4 = view6;
            i12 = iMin;
            i14 = i18;
            i13 = iMin2;
            i18 = i14;
            iMin2 = i13;
            view6 = view4;
            iMin = i12;
            view5 = view3;
            i19 += i11;
            vVar2 = vVar;
            a0Var2 = a0Var;
            viewN = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void i1(@o0 RecyclerView.v vVar, @o0 RecyclerView.a0 a0Var, @o0 androidx.core.view.accessibility.b0 b0Var) {
        super.i1(vVar, a0Var, b0Var);
        b0Var.k1(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void k1(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, androidx.core.view.accessibility.b0 b0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.j1(view, b0Var);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iI3 = I3(vVar, a0Var, layoutParams2.d());
        if (this.f61267s == 0) {
            b0Var.n1(b0.g.j(layoutParams2.j(), layoutParams2.k(), iI3, 1, false, false));
        } else {
            b0Var.n1(b0.g.j(iI3, 1, layoutParams2.j(), layoutParams2.k(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void m1(RecyclerView recyclerView, int i10, int i11) {
        this.U.invalidateSpanIndexCache();
        this.U.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void n1(RecyclerView recyclerView) {
        this.U.invalidateSpanIndexCache();
        this.U.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean n2() {
        return this.D == null && !this.O;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void n3(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.n3(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void o1(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.U.invalidateSpanIndexCache();
        this.U.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void p1(RecyclerView recyclerView, int i10, int i11) {
        this.U.invalidateSpanIndexCache();
        this.U.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void p2(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.LayoutManager.c cVar2) {
        int spanSize = this.P;
        for (int i10 = 0; i10 < this.P && cVar.c(a0Var) && spanSize > 0; i10++) {
            int i11 = cVar.f61297d;
            cVar2.a(i11, Math.max(0, cVar.f61300g));
            spanSize -= this.U.getSpanSize(i11);
            cVar.f61297d += cVar.f61298e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void r1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.U.invalidateSpanIndexCache();
        this.U.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void s1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.j()) {
            y3();
        }
        super.s1(vVar, a0Var);
        B3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void t1(RecyclerView.a0 a0Var) {
        super.t1(a0Var);
        this.O = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean u(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int z(RecyclerView.a0 a0Var) {
        return this.W ? C3(a0Var) : super.z(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int z0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f61267s == 0) {
            return this.P;
        }
        if (a0Var.d() < 1) {
            return 0;
        }
        return I3(vVar, a0Var, a0Var.d() - 1) + 1;
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f61264g = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f61265e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f61266f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61265e = -1;
            this.f61266f = 0;
        }

        public int j() {
            return this.f61265e;
        }

        public int k() {
            return this.f61266f;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f61265e = -1;
            this.f61266f = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f61265e = -1;
            this.f61266f = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61265e = -1;
            this.f61266f = 0;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61265e = -1;
            this.f61266f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.O = false;
        this.P = -1;
        this.S = new SparseIntArray();
        this.T = new SparseIntArray();
        this.U = new a();
        this.V = new Rect();
        Q3(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.O = false;
        this.P = -1;
        this.S = new SparseIntArray();
        this.T = new SparseIntArray();
        this.U = new a();
        this.V = new Rect();
        Q3(i10);
    }
}