package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.o;
import androidx.core.view.o3;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements n0, androidx.core.view.b1, androidx.core.view.z0, androidx.core.view.a1 {
    private static final int H = 600;
    private static final o3 L;
    private static final Rect M;
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final androidx.core.view.c1 E;
    private final e F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f2226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f2227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o0 f2228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f2229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f2233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Rect f2236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f2237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f2238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f2239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f2240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f2241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f2242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f2243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.o0
    private o3 f2244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.o0
    private o3 f2245v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.o0
    private o3 f2246w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.o0
    private o3 f2247x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f2248y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f2249z;
    private static final String G = "ActionBarOverlayLayout";
    static final int[] I = {a.b.f95523d, R.attr.windowContentOverlay};

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f2233j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f2233j = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.E();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f2227d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.E();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f2227d.animate().translationY(-ActionBarOverlayLayout.this.f2227d.getHeight()).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e(int i10);

        void f(boolean z10);
    }

    private static final class e extends View {
        e(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    static {
        o3.b bVar = new o3.b();
        bVar.h(androidx.core.graphics.m.d(0, 1, 0, 1));
        L = bVar.a();
        M = new Rect();
    }

    public ActionBarOverlayLayout(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private o0 D(View view) {
        if (view instanceof o0) {
            return (o0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).c0();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(view.getClass().getSimpleName()));
    }

    private void F(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(I);
        this.f2224a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f2229f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f2249z = new OverScroller(context);
    }

    private void I() {
        E();
        postDelayed(this.D, 600L);
    }

    private void J() {
        E();
        postDelayed(this.C, 600L);
    }

    private void L() {
        E();
        this.C.run();
    }

    private boolean S(float f10) {
        this.f2249z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f2249z.getFinalY() > this.f2227d.getHeight();
    }

    private void b() {
        E();
        this.D.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean y(@androidx.annotation.o0 View view, @androidx.annotation.o0 Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    private boolean z() {
        androidx.core.view.y1.p(this.F, L, this.f2239p);
        return !this.f2239p.equals(M);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int C() {
        ActionBarContainer actionBarContainer = this.f2227d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    void E() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean G() {
        return this.f2232i;
    }

    public boolean H() {
        return this.f2230g;
    }

    void K() {
        if (this.f2226c == null) {
            this.f2226c = (ContentFrameLayout) findViewById(a.g.f95808b);
            this.f2227d = (ActionBarContainer) findViewById(a.g.f95810c);
            this.f2228e = D(findViewById(a.g.f95806a));
        }
    }

    public void M(int i10) {
        E();
        this.f2227d.setTranslationY(-Math.max(0, Math.min(i10, this.f2227d.getHeight())));
    }

    public void N(d dVar) {
        this.f2248y = dVar;
        if (getWindowToken() != null) {
            this.f2248y.e(this.f2225b);
            int i10 = this.f2235l;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                androidx.core.view.y1.C1(this);
            }
        }
    }

    public void O(boolean z10) {
        this.f2231h = z10;
    }

    public void P(boolean z10) {
        if (z10 != this.f2232i) {
            this.f2232i = z10;
            if (z10) {
                return;
            }
            E();
            M(0);
        }
    }

    public void Q(boolean z10) {
        this.f2230g = z10;
    }

    public void R(boolean z10) {
    }

    @Override // androidx.appcompat.widget.n0
    public boolean a() {
        K();
        return this.f2228e.a();
    }

    @Override // androidx.appcompat.widget.n0
    public boolean c() {
        K();
        return this.f2228e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.n0
    public boolean d() {
        K();
        return this.f2228e.d();
    }

    @Override // android.view.View
    public void draw(@androidx.annotation.o0 Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f2229f != null) {
            if (this.f2227d.getVisibility() == 0) {
                translationY = (int) (this.f2227d.getTranslationY() + this.f2227d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f2229f.setBounds(0, translationY, getWidth(), this.f2229f.getIntrinsicHeight() + translationY);
            this.f2229f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.n0
    public void e(Window.Callback callback) {
        K();
        this.f2228e.e(callback);
    }

    @Override // androidx.appcompat.widget.n0
    public boolean f() {
        K();
        return this.f2228e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.n0
    public boolean g() {
        K();
        return this.f2228e.g();
    }

    @Override // android.view.ViewGroup, androidx.core.view.b1
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    @Override // androidx.appcompat.widget.n0
    public CharSequence getTitle() {
        K();
        return this.f2228e.getTitle();
    }

    @Override // androidx.appcompat.widget.n0
    public void h(Menu menu, o.a aVar) {
        K();
        this.f2228e.h(menu, aVar);
    }

    @Override // androidx.appcompat.widget.n0
    public void i(CharSequence charSequence) {
        K();
        this.f2228e.i(charSequence);
    }

    @Override // androidx.appcompat.widget.n0
    public void j() {
        K();
        this.f2228e.j();
    }

    @Override // androidx.appcompat.widget.n0
    public void k(int i10) {
        K();
        this.f2228e.k(i10);
    }

    @Override // androidx.appcompat.widget.n0
    public boolean l() {
        K();
        return this.f2228e.l();
    }

    @Override // androidx.appcompat.widget.n0
    public boolean m() {
        K();
        return this.f2228e.m();
    }

    @Override // androidx.appcompat.widget.n0
    public void n(SparseArray<Parcelable> sparseArray) {
        K();
        this.f2228e.C(sparseArray);
    }

    @Override // androidx.core.view.z0
    public void o(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    @androidx.annotation.x0(21)
    public WindowInsets onApplyWindowInsets(@androidx.annotation.o0 WindowInsets windowInsets) {
        K();
        o3 o3VarM = o3.M(windowInsets, this);
        boolean zY = y(this.f2227d, new Rect(o3VarM.p(), o3VarM.r(), o3VarM.q(), o3VarM.o()), true, true, false, true);
        androidx.core.view.y1.p(this, o3VarM, this.f2236m);
        Rect rect = this.f2236m;
        o3 o3VarX = o3VarM.x(rect.left, rect.top, rect.right, rect.bottom);
        this.f2244u = o3VarX;
        boolean z10 = true;
        if (!this.f2245v.equals(o3VarX)) {
            this.f2245v = this.f2244u;
            zY = true;
        }
        if (this.f2237n.equals(this.f2236m)) {
            z10 = zY;
        } else {
            this.f2237n.set(this.f2236m);
        }
        if (z10) {
            requestLayout();
        }
        return o3VarM.a().c().b().K();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        F(getContext());
        androidx.core.view.y1.C1(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        E();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        K();
        measureChildWithMargins(this.f2227d, i10, 0, i11, 0);
        LayoutParams layoutParams = (LayoutParams) this.f2227d.getLayoutParams();
        int iMax = Math.max(0, this.f2227d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.f2227d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2227d.getMeasuredState());
        boolean z10 = (androidx.core.view.y1.H0(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f2224a;
            if (this.f2231h && this.f2227d.b() != null) {
                measuredHeight += this.f2224a;
            }
        } else {
            measuredHeight = this.f2227d.getVisibility() != 8 ? this.f2227d.getMeasuredHeight() : 0;
        }
        this.f2238o.set(this.f2236m);
        this.f2246w = this.f2244u;
        if (this.f2230g || z10 || !z()) {
            androidx.core.graphics.m mVarD = androidx.core.graphics.m.d(this.f2246w.p(), this.f2246w.r() + measuredHeight, this.f2246w.q(), this.f2246w.o());
            o3.b bVar = new o3.b(this.f2246w);
            bVar.h(mVarD);
            this.f2246w = bVar.a();
        } else {
            Rect rect = this.f2238o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f2246w = this.f2246w.x(0, measuredHeight, 0, 0);
        }
        y(this.f2226c, this.f2238o, true, true, true, true);
        if (!this.f2247x.equals(this.f2246w)) {
            o3 o3Var = this.f2246w;
            this.f2247x = o3Var;
            androidx.core.view.y1.q(this.f2226c, o3Var);
        }
        measureChildWithMargins(this.f2226c, i10, 0, i11, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f2226c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f2226c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f2226c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2226c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f2232i || !z10) {
            return false;
        }
        if (S(f11)) {
            b();
        } else {
            L();
        }
        this.f2233j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f2234k + i11;
        this.f2234k = i14;
        M(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.E.b(view, view2, i10);
        this.f2234k = C();
        E();
        d dVar = this.f2248y;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f2227d.getVisibility() != 0) {
            return false;
        }
        return this.f2232i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onStopNestedScroll(View view) {
        if (!this.f2232i || this.f2233j) {
            return;
        }
        if (this.f2234k <= this.f2227d.getHeight()) {
            J();
        } else {
            I();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        K();
        int i11 = this.f2235l ^ i10;
        this.f2235l = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f2248y;
        if (dVar != null) {
            dVar.f(!z11);
            if (z10 || !z11) {
                this.f2248y.a();
            } else {
                this.f2248y.c();
            }
        }
        if ((i11 & 256) == 0 || this.f2248y == null) {
            return;
        }
        androidx.core.view.y1.C1(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f2225b = i10;
        d dVar = this.f2248y;
        if (dVar != null) {
            dVar.e(i10);
        }
    }

    @Override // androidx.core.view.z0
    public void p(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.appcompat.widget.n0
    public void q(int i10) {
    }

    @Override // androidx.appcompat.widget.n0
    public void r(SparseArray<Parcelable> sparseArray) {
        K();
        this.f2228e.U(sparseArray);
    }

    @Override // androidx.core.view.z0
    public void s(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.appcompat.widget.n0
    public void setIcon(int i10) {
        K();
        this.f2228e.setIcon(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.n0
    public void t(int i10) {
        K();
        if (i10 == 2) {
            this.f2228e.getClass();
        } else if (i10 == 5) {
            this.f2228e.getClass();
        } else {
            if (i10 != 109) {
                return;
            }
            Q(true);
        }
    }

    @Override // androidx.core.view.z0
    public void u(View view, int i10, int i11, int[] iArr, int i12) {
    }

    @Override // androidx.appcompat.widget.n0
    public void v() {
        K();
        this.f2228e.y();
    }

    @Override // androidx.core.view.a1
    public void w(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        s(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.z0
    public boolean x(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    public ActionBarOverlayLayout(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2225b = 0;
        this.f2236m = new Rect();
        this.f2237n = new Rect();
        this.f2238o = new Rect();
        this.f2239p = new Rect();
        this.f2240q = new Rect();
        this.f2241r = new Rect();
        this.f2242s = new Rect();
        this.f2243t = new Rect();
        o3 o3Var = o3.f44128c;
        this.f2244u = o3Var;
        this.f2245v = o3Var;
        this.f2246w = o3Var;
        this.f2247x = o3Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        F(context);
        this.E = new androidx.core.view.c1();
        e eVar = new e(context);
        this.F = eVar;
        addView(eVar);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.widget.n0
    public void setIcon(Drawable drawable) {
        K();
        this.f2228e.setIcon(drawable);
    }
}