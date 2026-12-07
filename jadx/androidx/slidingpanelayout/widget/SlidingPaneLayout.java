package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.core.graphics.m;
import androidx.core.view.accessibility.b0;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import androidx.slidingpanelayout.widget.a;
import androidx.transition.ChangeBounds;
import androidx.transition.c0;
import androidx.window.layout.c;
import androidx.window.layout.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingPaneLayout extends ViewGroup implements androidx.customview.widget.c {
    private static final int C = 400;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 3;
    private static boolean I;
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f63153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f63154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f63155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f63156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f63157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f63158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f63159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f63160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f63162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f63163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<e> f63164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private e f63165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final androidx.customview.widget.d f63166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f63167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f63168r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f63169s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ArrayList<c> f63170t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f63171u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    androidx.window.layout.c f63172v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a.InterfaceC0603a f63173w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.slidingpanelayout.widget.a f63174x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Method f63175y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Field f63176z;
    private static final String B = "SlidingPaneLayout";
    private static final String D = "androidx.slidingpanelayout.widget.SlidingPaneLayout";

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f63182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63183d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f63182c ? 1 : 0);
            parcel.writeInt(this.f63183d);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f63182c = parcel.readInt() != 0;
            this.f63183d = parcel.readInt();
        }
    }

    class a implements a.InterfaceC0603a {
        a() {
        }

        @Override // androidx.slidingpanelayout.widget.a.InterfaceC0603a
        public void a(@o0 androidx.window.layout.c cVar) {
            SlidingPaneLayout.this.f63172v = cVar;
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.F0(300L);
            changeBounds.H0(new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f));
            c0.b(SlidingPaneLayout.this, changeBounds);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    class b extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f63185a = new Rect();

        b() {
        }

        private void a(b0 b0Var, b0 b0Var2) {
            Rect rect = this.f63185a;
            b0Var2.t(rect);
            b0Var.f1(rect);
            b0Var.r2(b0Var2.N0());
            b0Var.P1(b0Var2.S());
            b0Var.k1(b0Var2.y());
            b0Var.p1(b0Var2.D());
            b0Var.v1(b0Var2.x0());
            b0Var.l1(b0Var2.s0());
            b0Var.y1(b0Var2.z0());
            b0Var.z1(b0Var2.A0());
            b0Var.b1(b0Var2.p0());
            b0Var.a2(b0Var2.J0());
            b0Var.K1(b0Var2.E0());
            b0Var.a(b0Var2.p());
            b0Var.N1(b0Var2.Q());
        }

        public boolean b(View view) {
            return SlidingPaneLayout.this.r(view);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            b0 b0VarR0 = b0.R0(b0Var);
            super.onInitializeAccessibilityNodeInfo(view, b0VarR0);
            a(b0Var, b0VarR0);
            b0Var.k1("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            b0Var.c2(view);
            Object objQ0 = y1.q0(view);
            if (objQ0 instanceof View) {
                b0Var.R1((View) objQ0);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i10);
                if (!b(childAt) && childAt.getVisibility() == 0) {
                    childAt.setImportantForAccessibility(1);
                    b0Var.c(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (b(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f63187a;

        c(View view) {
            this.f63187a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f63187a.getParent() == SlidingPaneLayout.this) {
                this.f63187a.setLayerType(0, null);
                SlidingPaneLayout.this.q(this.f63187a);
            }
            SlidingPaneLayout.this.f63170t.remove(this);
        }
    }

    private class d extends d.AbstractC0380d {
        d() {
        }

        private boolean n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f63160j || slidingPaneLayout.l() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.isOpen() && SlidingPaneLayout.this.l() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.isOpen() || SlidingPaneLayout.this.l() != 2;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f63156f.getLayoutParams();
            if (!SlidingPaneLayout.this.s()) {
                int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                return Math.min(Math.max(i10, paddingLeft), SlidingPaneLayout.this.f63159i + paddingLeft);
            }
            int width = SlidingPaneLayout.this.getWidth() - (SlidingPaneLayout.this.f63156f.getWidth() + (SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
            return Math.max(Math.min(i10, width), width - SlidingPaneLayout.this.f63159i);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int d(View view) {
            return SlidingPaneLayout.this.f63159i;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void f(int i10, int i11) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f63166p.e(slidingPaneLayout.f63156f, i11);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void h(int i10, int i11) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f63166p.e(slidingPaneLayout.f63156f, i11);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void i(View view, int i10) {
            SlidingPaneLayout.this.A();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void j(int i10) {
            if (SlidingPaneLayout.this.f63166p.H() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.f63157g != 1.0f) {
                    slidingPaneLayout.g(slidingPaneLayout.f63156f);
                    SlidingPaneLayout.this.f63167q = true;
                } else {
                    slidingPaneLayout.R(slidingPaneLayout.f63156f);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.f(slidingPaneLayout2.f63156f);
                    SlidingPaneLayout.this.f63167q = false;
                }
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(View view, int i10, int i11, int i12, int i13) {
            SlidingPaneLayout.this.v(i10);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void l(View view, float f10, float f11) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.s()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f10 < 0.0f || (f10 == 0.0f && SlidingPaneLayout.this.f63157g > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f63159i;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f63156f.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f10 > 0.0f || (f10 == 0.0f && SlidingPaneLayout.this.f63157g > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f63159i;
                }
            }
            SlidingPaneLayout.this.f63166p.Y(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(View view, int i10) {
            if (n()) {
                return ((LayoutParams) view.getLayoutParams()).f63179b;
            }
            return false;
        }
    }

    public interface e {
        void a(@o0 View view);

        void b(@o0 View view);

        void c(@o0 View view, float f10);
    }

    public static class f implements e {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void a(@o0 View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void b(@o0 View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void c(@o0 View view, float f10) {
        }
    }

    private static class g extends FrameLayout {
        g(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    static {
        I = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(@o0 Context context) {
        this(context, null);
    }

    private void C(androidx.slidingpanelayout.widget.a aVar) {
        this.f63174x = aVar;
        aVar.f(this.f63173w);
    }

    private ArrayList<Rect> Q() {
        Rect rectK;
        androidx.window.layout.c cVar = this.f63172v;
        if (cVar == null || !cVar.b() || this.f63172v.getBounds().left == 0 || this.f63172v.getBounds().top != 0 || (rectK = k(this.f63172v, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), rectK.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList<>(Arrays.asList(rect, new Rect(Math.min(width, rectK.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    private static boolean S(View view) {
        return view.isOpaque();
    }

    private boolean e(int i10) {
        if (!this.f63155e) {
            this.f63167q = false;
        }
        if (!this.f63168r && !P(1.0f, i10)) {
            return false;
        }
        this.f63167q = false;
        return true;
    }

    @q0
    private static Activity i(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private static Rect k(@o0 androidx.window.layout.c cVar, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], view.getWidth() + i10, view.getWidth() + iArr[1]);
        Rect rect2 = new Rect(cVar.getBounds());
        boolean zIntersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !zIntersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    private static int m(View view) {
        return view instanceof g ? y1.k0(((g) view).getChildAt(0)) : y1.k0(view);
    }

    private m p() {
        o3 o3VarT0;
        if (!I || (o3VarT0 = y1.t0(this)) == null) {
            return null;
        }
        return o3VarT0.n();
    }

    private static int u(@o0 View view, int i10, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        return (((ViewGroup.MarginLayoutParams) layoutParams).width != 0 || layoutParams.f63178a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824) : ViewGroup.getChildMeasureSpec(i10, i11, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    private boolean x(int i10) {
        if (!this.f63155e) {
            this.f63167q = true;
        }
        if (!this.f63168r && !P(0.0f, i10)) {
            return false;
        }
        this.f63167q = true;
        return true;
    }

    private void y(float f10) {
        boolean zS = s();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.f63156f) {
                float f11 = 1.0f - this.f63158h;
                int i11 = this.f63161k;
                this.f63158h = f10;
                int i12 = ((int) (f11 * i11)) - ((int) ((1.0f - f10) * i11));
                if (zS) {
                    i12 = -i12;
                }
                childAt.offsetLeftAndRight(i12);
            }
        }
    }

    void A() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Deprecated
    public void B(@l int i10) {
        this.f63152b = i10;
    }

    public final void D(int i10) {
        this.f63171u = i10;
    }

    @Deprecated
    public void E(@q0 e eVar) {
        e eVar2 = this.f63165o;
        if (eVar2 != null) {
            z(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f63165o = eVar;
    }

    public void F(@u0 int i10) {
        this.f63161k = i10;
        requestLayout();
    }

    @Deprecated
    public void G(Drawable drawable) {
        H(drawable);
    }

    public void H(@q0 Drawable drawable) {
        this.f63153c = drawable;
    }

    public void I(@q0 Drawable drawable) {
        this.f63154d = drawable;
    }

    @Deprecated
    public void J(@v int i10) {
        H(getResources().getDrawable(i10));
    }

    public void K(int i10) {
        H(androidx.core.content.e.getDrawable(getContext(), i10));
    }

    public void L(int i10) {
        I(androidx.core.content.e.getDrawable(getContext(), i10));
    }

    @Deprecated
    public void M(@l int i10) {
        this.f63151a = i10;
    }

    @Deprecated
    public void N() {
        d();
    }

    @Deprecated
    public void O() {
        w();
    }

    boolean P(float f10, int i10) {
        int paddingLeft;
        if (!this.f63155e) {
            return false;
        }
        boolean zS = s();
        LayoutParams layoutParams = (LayoutParams) this.f63156f.getLayoutParams();
        if (zS) {
            int paddingRight = getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            paddingLeft = (int) (getWidth() - (((f10 * this.f63159i) + paddingRight) + this.f63156f.getWidth()));
        } else {
            paddingLeft = (int) ((f10 * this.f63159i) + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
        }
        androidx.customview.widget.d dVar = this.f63166p;
        View view = this.f63156f;
        if (!dVar.a0(view, paddingLeft, view.getTop())) {
            return false;
        }
        A();
        y1.u1(this);
        return true;
    }

    void R(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        boolean z10;
        View view2 = view;
        boolean zS = s();
        int width = zS ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zS ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view2.isOpaque()) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount && (childAt = getChildAt(i10)) != view2) {
            if (childAt.getVisibility() == 8) {
                z10 = zS;
            } else {
                z10 = zS;
                childAt.setVisibility((Math.max(zS ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zS ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i10++;
            view2 = view;
            zS = z10;
        }
    }

    public void a(@o0 e eVar) {
        this.f63164n.add(eVar);
    }

    @Override // android.view.ViewGroup
    public void addView(@o0 View view, int i10, @q0 ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new g(view), i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    protected boolean b(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && b(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (!z10) {
            return false;
        }
        if (!s()) {
            i10 = -i10;
        }
        return view.canScrollHorizontally(i10);
    }

    @Deprecated
    public boolean c() {
        return this.f63155e;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // androidx.customview.widget.c
    public void close() {
        d();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f63166p.p(true)) {
            if (this.f63155e) {
                y1.u1(this);
            } else {
                this.f63166p.a();
            }
        }
    }

    public boolean d() {
        return e(0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int right;
        super.draw(canvas);
        Drawable drawable = s() ? this.f63154d : this.f63153c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (s()) {
            right = childAt.getRight();
            i10 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i11 = left - intrinsicWidth;
            i10 = left;
            right = i11;
        }
        drawable.setBounds(right, top, i10, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        if (s() ^ isOpen()) {
            this.f63166p.W(1);
            m mVarP = p();
            if (mVarP != null) {
                androidx.customview.widget.d dVar = this.f63166p;
                dVar.V(Math.max(dVar.C(), mVarP.f43020a));
            }
        } else {
            this.f63166p.W(2);
            m mVarP2 = p();
            if (mVarP2 != null) {
                androidx.customview.widget.d dVar2 = this.f63166p;
                dVar2.V(Math.max(dVar2.C(), mVarP2.f43022c));
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f63155e && !layoutParams.f63179b && this.f63156f != null) {
            canvas.getClipBounds(this.f63169s);
            if (s()) {
                Rect rect = this.f63169s;
                rect.left = Math.max(rect.left, this.f63156f.getRight());
            } else {
                Rect rect2 = this.f63169s;
                rect2.right = Math.min(rect2.right, this.f63156f.getLeft());
            }
            canvas.clipRect(this.f63169s);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    void f(@o0 View view) {
        Iterator<e> it = this.f63164n.iterator();
        while (it.hasNext()) {
            it.next().b(view);
        }
        sendAccessibilityEvent(32);
    }

    void g(@o0 View view) {
        Iterator<e> it = this.f63164n.iterator();
        while (it.hasNext()) {
            it.next().a(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    void h(@o0 View view) {
        Iterator<e> it = this.f63164n.iterator();
        while (it.hasNext()) {
            it.next().c(view, this.f63157g);
        }
    }

    @Override // androidx.customview.widget.c
    public boolean isOpen() {
        return !this.f63155e || this.f63157g == 0.0f;
    }

    @l
    @Deprecated
    public int j() {
        return this.f63152b;
    }

    public final int l() {
        return this.f63171u;
    }

    @u0
    public int n() {
        return this.f63161k;
    }

    @l
    @Deprecated
    public int o() {
        return this.f63151a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Activity activityI;
        super.onAttachedToWindow();
        this.f63168r = true;
        if (this.f63174x == null || (activityI = i(getContext())) == null) {
            return;
        }
        this.f63174x.e(activityI);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f63168r = true;
        androidx.slidingpanelayout.widget.a aVar = this.f63174x;
        if (aVar != null) {
            aVar.g();
        }
        int size = this.f63170t.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f63170t.get(i10).run();
        }
        this.f63170t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f63155e && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f63167q = this.f63166p.N(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f63155e || (this.f63160j && actionMasked != 0)) {
            this.f63166p.d();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.f63166p.d();
            return false;
        }
        if (actionMasked == 0) {
            this.f63160j = false;
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f63162l = x10;
            this.f63163m = y10;
            if (this.f63166p.N(this.f63156f, (int) x10, (int) y10) && r(this.f63156f)) {
                z10 = true;
            }
            return !this.f63166p.Z(motionEvent) || z10;
        }
        if (actionMasked == 2) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float fAbs = Math.abs(x11 - this.f63162l);
            float fAbs2 = Math.abs(y11 - this.f63163m);
            if (fAbs > this.f63166p.G() && fAbs2 > fAbs) {
                this.f63166p.d();
                this.f63160j = true;
                return false;
            }
        }
        z10 = false;
        if (this.f63166p.Z(motionEvent)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean zS = s();
        int i19 = i12 - i10;
        int paddingRight = zS ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zS ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f63168r) {
            this.f63157g = (this.f63155e && this.f63167q) ? 0.0f : 1.0f;
        }
        int i20 = paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f63179b) {
                    int i22 = i19 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i22) - i20) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f63159i = iMin;
                    int i23 = zS ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f63180c = (measuredWidth / 2) + ((i20 + i23) + iMin) > i22;
                    float f10 = iMin;
                    int i24 = (int) (this.f63157g * f10);
                    i14 = i23 + i24 + i20;
                    this.f63157g = i24 / f10;
                } else if (!this.f63155e || (i15 = this.f63161k) == 0) {
                    i14 = paddingRight;
                } else {
                    i16 = (int) ((1.0f - this.f63157g) * i15);
                    i14 = paddingRight;
                    if (zS) {
                        i17 = i14 - i16;
                        i18 = i17 + measuredWidth;
                    } else {
                        i18 = (i19 - i14) + i16;
                        i17 = i18 - measuredWidth;
                    }
                    childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                    androidx.window.layout.c cVar = this.f63172v;
                    paddingRight = Math.abs((cVar == null && cVar.a() == c.b.f64786c && this.f63172v.b()) ? this.f63172v.getBounds().width() : 0) + childAt.getWidth() + paddingRight;
                    i20 = i14;
                }
                i16 = 0;
                if (zS) {
                }
                childAt.layout(i17, paddingTop, i18, childAt.getMeasuredHeight() + paddingTop);
                androidx.window.layout.c cVar2 = this.f63172v;
                if (cVar2 == null) {
                    paddingRight = Math.abs((cVar2 == null && cVar2.a() == c.b.f64786c && this.f63172v.b()) ? this.f63172v.getBounds().width() : 0) + childAt.getWidth() + paddingRight;
                    i20 = i14;
                }
            }
        }
        if (this.f63168r) {
            if (this.f63155e && this.f63161k != 0) {
                y(this.f63157g);
            }
            R(this.f63156f);
        }
        this.f63168r = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int paddingTop;
        int iMin;
        int i12;
        int iMax;
        int iMakeMeasureSpec;
        int i13;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 != Integer.MIN_VALUE) {
            iMin = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        }
        int iMax2 = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        this.f63156f = null;
        int i14 = 0;
        boolean z10 = false;
        int i15 = iMax2;
        float f10 = 0.0f;
        while (true) {
            i12 = 8;
            if (i14 >= childCount) {
                break;
            }
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i16 = iMax2;
            if (childAt.getVisibility() == 8) {
                layoutParams.f63180c = false;
            } else {
                float f11 = layoutParams.f63178a;
                if (f11 > 0.0f) {
                    f10 += f11;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width == 0) {
                    }
                    i14 = i13 + 1;
                    iMax2 = i16;
                }
                int iMax3 = Math.max(i16 - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), 0);
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                i13 = i14;
                childAt.measure(i17 == -2 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode == 0 ? mode : Integer.MIN_VALUE) : i17 == -1 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode) : View.MeasureSpec.makeMeasureSpec(i17, 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > iMin) {
                    if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    } else if (mode2 == 0) {
                        iMin = measuredHeight;
                    }
                }
                i15 -= measuredWidth;
                if (i13 != 0) {
                    boolean z11 = i15 < 0;
                    layoutParams.f63179b = z11;
                    z10 |= z11;
                    if (z11) {
                        this.f63156f = childAt;
                    }
                }
                i14 = i13 + 1;
                iMax2 = i16;
            }
            i13 = i14;
            i14 = i13 + 1;
            iMax2 = i16;
        }
        int i18 = iMax2;
        if (z10 || f10 > 0.0f) {
            int i19 = 0;
            while (i19 < childCount) {
                View childAt2 = getChildAt(i19);
                if (childAt2.getVisibility() != i12) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    int measuredWidth2 = (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0 || layoutParams2.f63178a <= 0.0f) ? childAt2.getMeasuredWidth() : 0;
                    if (z10) {
                        iMax = i18 - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else if (layoutParams2.f63178a > 0.0f) {
                        iMax = measuredWidth2 + ((int) ((layoutParams2.f63178a * Math.max(0, i15)) / f10));
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        iMax = measuredWidth2;
                        iMakeMeasureSpec = 0;
                    }
                    int iU = u(childAt2, i11, getPaddingBottom() + getPaddingTop());
                    if (measuredWidth2 != iMax) {
                        childAt2.measure(iMakeMeasureSpec, iU);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                iMin = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 == 0) {
                                iMin = measuredHeight2;
                            }
                        }
                    }
                }
                i19++;
                i12 = 8;
            }
        }
        ArrayList<Rect> arrayListQ = Q();
        if (arrayListQ != null && !z10) {
            for (int i20 = 0; i20 < childCount; i20++) {
                View childAt3 = getChildAt(i20);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = arrayListQ.get(i20);
                    LayoutParams layoutParams3 = (LayoutParams) childAt3.getLayoutParams();
                    int i21 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), iMakeMeasureSpec2);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) == 1 || (m(childAt3) != 0 && rect.width() < m(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(i18 - i21, 1073741824), iMakeMeasureSpec2);
                        if (i20 != 0) {
                            layoutParams3.f63179b = true;
                            this.f63156f = childAt3;
                            z10 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), iMakeMeasureSpec2);
                    }
                }
            }
        }
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + iMin);
        this.f63155e = z10;
        if (this.f63166p.H() == 0 || z10) {
            return;
        }
        this.f63166p.a();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        if (savedState.f63182c) {
            w();
        } else {
            d();
        }
        this.f63167q = savedState.f63182c;
        this.f63171u = savedState.f63183d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f63182c = t() ? isOpen() : this.f63167q;
        savedState.f63183d = this.f63171u;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.f63168r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f63155e) {
            return super.onTouchEvent(motionEvent);
        }
        this.f63166p.O(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f63162l = x10;
            this.f63163m = y10;
            return true;
        }
        if (actionMasked == 1 && r(this.f63156f)) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float f10 = x11 - this.f63162l;
            float f11 = y11 - this.f63163m;
            int iG = this.f63166p.G();
            if ((f11 * f11) + (f10 * f10) < iG * iG && this.f63166p.N(this.f63156f, (int) x11, (int) y11)) {
                e(0);
            }
        }
        return true;
    }

    @Override // androidx.customview.widget.c
    public void open() {
        w();
    }

    void q(View view) {
        y1.g2(view, ((LayoutParams) view.getLayoutParams()).f63181d);
    }

    boolean r(View view) {
        if (view == null) {
            return false;
        }
        return this.f63155e && ((LayoutParams) view.getLayoutParams()).f63180c && this.f63157g > 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(@o0 View view) {
        if (view.getParent() instanceof g) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f63155e) {
            return;
        }
        this.f63167q = view == this.f63156f;
    }

    boolean s() {
        return y1.e0(this) == 1;
    }

    public boolean t() {
        return this.f63155e;
    }

    void v(int i10) {
        if (this.f63156f == null) {
            this.f63157g = 0.0f;
            return;
        }
        boolean zS = s();
        LayoutParams layoutParams = (LayoutParams) this.f63156f.getLayoutParams();
        int width = this.f63156f.getWidth();
        if (zS) {
            i10 = (getWidth() - i10) - width;
        }
        float paddingRight = (i10 - ((zS ? getPaddingRight() : getPaddingLeft()) + (zS ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.f63159i;
        this.f63157g = paddingRight;
        if (this.f63161k != 0) {
            y(paddingRight);
        }
        h(this.f63156f);
    }

    public boolean w() {
        return x(0);
    }

    public void z(@o0 e eVar) {
        this.f63164n.remove(eVar);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int[] f63177e = {R.attr.layout_weight};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f63178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f63179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f63180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f63181d;

        public LayoutParams() {
            super(-1, -1);
            this.f63178a = 0.0f;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f63178a = 0.0f;
        }

        public LayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f63178a = 0.0f;
        }

        public LayoutParams(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f63178a = 0.0f;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f63178a = 0.0f;
            this.f63178a = layoutParams.f63178a;
        }

        public LayoutParams(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f63178a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f63177e);
            this.f63178a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63151a = 0;
        this.f63157g = 1.0f;
        this.f63164n = new CopyOnWriteArrayList();
        this.f63168r = true;
        this.f63169s = new Rect();
        this.f63170t = new ArrayList<>();
        this.f63173w = new a();
        float f10 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        y1.I1(this, new b());
        setImportantForAccessibility(1);
        androidx.customview.widget.d dVarQ = androidx.customview.widget.d.q(this, 0.5f, new d());
        this.f63166p = dVarQ;
        dVarQ.X(f10 * 400.0f);
        C(new androidx.slidingpanelayout.widget.a(o.e(context), androidx.core.content.e.getMainExecutor(context)));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}