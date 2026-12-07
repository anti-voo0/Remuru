package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements h.b, androidx.appcompat.view.menu.p {
    static final int Q1 = 56;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final String f2279p1 = "ActionMenuView";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    static final int f2280p2 = 4;
    private androidx.appcompat.view.menu.h B;
    private Context C;
    private int D;
    private boolean E;
    private ActionMenuPresenter F;
    private o.a G;
    h.a H;
    private boolean I;
    private int L;
    private int M;
    private int Q;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    d f2281p0;

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f2282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f2283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f2284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f2285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f2286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2287f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f2282a = false;
        }

        LayoutParams(int i10, int i11, boolean z10) {
            super(i10, i11);
            this.f2282a = z10;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f2282a = layoutParams.f2282a;
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean d();

        boolean e();
    }

    private static class b implements o.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public boolean c(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            return false;
        }
    }

    private class c implements h.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
            d dVar = ActionMenuView.this.f2281p0;
            return dVar != null && dVar.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            h.a aVar = ActionMenuView.this.H;
            if (aVar != null) {
                aVar.b(hVar);
            }
        }
    }

    public interface d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int s0(View view, int i10, int i11, int i12, int i13) {
        int i14;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = false;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.P();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
            } else {
                i14 = 0;
            }
        }
        if (!layoutParams.f2282a && z11) {
            z10 = true;
        }
        layoutParams.f2285d = z10;
        layoutParams.f2283b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), iMakeMeasureSpec);
        return i14;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    private void t0(int i10, int i11) {
        int i12;
        int i13;
        long j10;
        int i14;
        int i15;
        boolean z10;
        boolean z11;
        ?? r32;
        int i16;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int i17 = size - paddingRight;
        int i18 = this.M;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount = getChildCount();
        int iMax = 0;
        int i22 = 0;
        boolean z12 = false;
        int i23 = 0;
        int iMax2 = 0;
        int i24 = 0;
        long j11 = 0;
        while (i22 < childCount) {
            View childAt = getChildAt(i22);
            int i25 = size2;
            if (childAt.getVisibility() == 8) {
                i16 = paddingBottom;
            } else {
                boolean z13 = childAt instanceof ActionMenuItemView;
                i23++;
                if (z13) {
                    int i26 = this.Q;
                    z11 = z13;
                    r32 = 0;
                    childAt.setPadding(i26, 0, i26, 0);
                } else {
                    z11 = z13;
                    r32 = 0;
                }
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.f2287f = r32;
                layoutParams.f2284c = r32;
                layoutParams.f2283b = r32;
                layoutParams.f2285d = r32;
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = r32;
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = r32;
                layoutParams.f2286e = z11 && ((ActionMenuItemView) childAt).P();
                int iS0 = s0(childAt, i21, layoutParams.f2282a ? 1 : i19, childMeasureSpec, paddingBottom);
                iMax2 = Math.max(iMax2, iS0);
                i16 = paddingBottom;
                if (layoutParams.f2285d) {
                    i24++;
                }
                if (layoutParams.f2282a) {
                    z12 = true;
                }
                i19 -= iS0;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iS0 == 1) {
                    j11 |= (long) (1 << i22);
                    i19 = i19;
                }
            }
            i22++;
            size2 = i25;
            paddingBottom = i16;
        }
        int i27 = size2;
        char c10 = 2;
        boolean z14 = z12 && i23 == 2;
        boolean z15 = false;
        while (i24 > 0 && i19 > 0) {
            long j12 = 0;
            char c11 = c10;
            int i28 = Integer.MAX_VALUE;
            int i29 = 0;
            int i30 = 0;
            j10 = 1;
            while (i30 < childCount) {
                boolean z16 = z14;
                LayoutParams layoutParams2 = (LayoutParams) getChildAt(i30).getLayoutParams();
                int i31 = i21;
                if (layoutParams2.f2285d) {
                    int i32 = layoutParams2.f2283b;
                    if (i32 < i28) {
                        j12 = 1 << i30;
                        i28 = i32;
                        i29 = 1;
                    } else if (i32 == i28) {
                        j12 |= 1 << i30;
                        i29++;
                    }
                }
                i30++;
                i21 = i31;
                z14 = z16;
            }
            boolean z17 = z14;
            i12 = i21;
            j11 |= j12;
            if (i29 > i19) {
                i13 = iMax;
                break;
            }
            int i33 = i28 + 1;
            int i34 = 0;
            while (i34 < childCount) {
                View childAt2 = getChildAt(i34);
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                int i35 = iMax;
                long j13 = 1 << i34;
                if ((j12 & j13) == 0) {
                    if (layoutParams3.f2283b == i33) {
                        j11 |= j13;
                    }
                    i15 = i34;
                } else {
                    if (!z17 || !layoutParams3.f2286e) {
                        i15 = i34;
                        z10 = true;
                    } else if (i19 == 1) {
                        int i36 = this.Q;
                        z10 = true;
                        i15 = i34;
                        childAt2.setPadding(i36 + i12, 0, i36, 0);
                    } else {
                        i15 = i34;
                        z10 = true;
                    }
                    layoutParams3.f2283b++;
                    layoutParams3.f2287f = z10;
                    i19--;
                }
                i34 = i15 + 1;
                iMax = i35;
            }
            i21 = i12;
            c10 = c11;
            z14 = z17;
            z15 = true;
        }
        i12 = i21;
        i13 = iMax;
        j10 = 1;
        boolean z18 = !z12 && i23 == 1;
        if (i19 <= 0 || j11 == 0 || (i19 >= i23 - 1 && !z18 && iMax2 <= 1)) {
            i14 = 0;
        } else {
            float fBitCount = Long.bitCount(j11);
            if (z18) {
                i14 = 0;
            } else {
                if ((j11 & j10) != 0) {
                    i14 = 0;
                    if (!((LayoutParams) getChildAt(0).getLayoutParams()).f2286e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i14 = 0;
                }
                int i37 = childCount - 1;
                if ((j11 & ((long) (1 << i37))) != 0 && !((LayoutParams) getChildAt(i37).getLayoutParams()).f2286e) {
                    fBitCount -= 0.5f;
                }
            }
            int i38 = fBitCount > 0.0f ? (int) ((i19 * i12) / fBitCount) : i14;
            for (int i39 = i14; i39 < childCount; i39++) {
                if ((j11 & ((long) (1 << i39))) != 0) {
                    View childAt3 = getChildAt(i39);
                    LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams4.f2284c = i38;
                        layoutParams4.f2287f = true;
                        if (i39 == 0 && !layoutParams4.f2286e) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = (-i38) / 2;
                        }
                        z15 = true;
                    } else if (layoutParams4.f2282a) {
                        layoutParams4.f2284c = i38;
                        layoutParams4.f2287f = true;
                        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = (-i38) / 2;
                        z15 = true;
                    } else {
                        if (i39 != 0) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = i38 / 2;
                        }
                        if (i39 != childCount - 1) {
                            ((LinearLayout.LayoutParams) layoutParams4).rightMargin = i38 / 2;
                        }
                    }
                }
            }
        }
        if (z15) {
            for (int i40 = i14; i40 < childCount; i40++) {
                View childAt4 = getChildAt(i40);
                LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams5.f2287f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams5.f2283b * i12) + layoutParams5.f2284c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i17, mode != 1073741824 ? i13 : i27);
    }

    public void A0(@androidx.annotation.h1 int i10) {
        if (this.D != i10) {
            this.D = i10;
            if (i10 == 0) {
                this.C = getContext();
            } else {
                this.C = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void B0(ActionMenuPresenter actionMenuPresenter) {
        this.F = actionMenuPresenter;
        actionMenuPresenter.M(this);
    }

    public boolean C0() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.Q();
    }

    @Override // androidx.appcompat.view.menu.p
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void c(androidx.appcompat.view.menu.h hVar) {
        this.B = hVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.view.menu.p
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int d() {
        return 0;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public void f0() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.view.menu.h.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean i(androidx.appcompat.view.menu.k kVar) {
        return this.B.P(kVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (((LinearLayout.LayoutParams) layoutParams2).gravity <= 0) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        return layoutParams2;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public LayoutParams j0() {
        LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.f2282a = true;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    public Menu k0() {
        if (this.B == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(context);
            this.B = hVar;
            hVar.Y(new c());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.F = actionMenuPresenter;
            actionMenuPresenter.O(true);
            ActionMenuPresenter actionMenuPresenter2 = this.F;
            o.a bVar = this.G;
            if (bVar == null) {
                bVar = new b();
            }
            actionMenuPresenter2.j(bVar);
            this.B.c(this.F, this.C);
            this.F.M(this);
        }
        return this.B;
    }

    @androidx.annotation.q0
    public Drawable l0() {
        k0();
        return this.F.D();
    }

    public int m0() {
        return this.D;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected boolean n0(int i10) {
        boolean zD = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            zD = ((a) childAt).d();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? zD : ((a) childAt2).e() | zD;
    }

    public boolean o0() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.E();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.F;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.f(false);
            if (this.F.H()) {
                this.F.E();
                this.F.Q();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f0();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.I) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int iB = B();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zB = k2.b(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f2282a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n0(i18)) {
                        measuredWidth += iB;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    n0(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f2282a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f2282a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + iMax + i27;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i10, int i11) {
        androidx.appcompat.view.menu.h hVar;
        boolean z10 = this.I;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.I = z11;
        if (z10 != z11) {
            this.L = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.I && (hVar = this.B) != null && size != this.L) {
            this.L = size;
            hVar.O(true);
        }
        int childCount = getChildCount();
        if (this.I && childCount > 0) {
            t0(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean p0() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.G();
    }

    public boolean q0() {
        ActionMenuPresenter actionMenuPresenter = this.F;
        return actionMenuPresenter != null && actionMenuPresenter.H();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean r0() {
        return this.E;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public androidx.appcompat.view.menu.h u0() {
        return this.B;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void v0(boolean z10) {
        this.F.K(z10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void w0(o.a aVar, h.a aVar2) {
        this.G = aVar;
        this.H = aVar2;
    }

    public void x0(d dVar) {
        this.f2281p0 = dVar;
    }

    public void y0(@androidx.annotation.q0 Drawable drawable) {
        k0();
        this.F.N(drawable);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void z0(boolean z10) {
        this.E = z10;
    }

    public ActionMenuView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        T(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.M = (int) (56.0f * f10);
        this.Q = (int) (f10 * 4.0f);
        this.C = context;
        this.D = 0;
    }
}