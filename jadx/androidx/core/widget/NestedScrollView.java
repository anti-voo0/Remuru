package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.core.view.a1;
import androidx.core.view.accessibility.b0;
import androidx.core.view.j1;
import androidx.core.view.k1;
import androidx.core.view.u0;
import androidx.core.view.w0;
import androidx.core.view.y0;
import androidx.core.view.y1;
import java.util.ArrayList;
import k1.a;

/* JADX INFO: loaded from: classes2.dex */
public class NestedScrollView extends FrameLayout implements a1, w0, k1 {
    static final int E = 250;
    static final float F = 0.5f;
    private static final int H = 250;
    private static final float I = 0.015f;
    private static final float L = 0.35f;
    private static final float Q = 4.0f;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f44372p0 = -1;
    private float A;
    private e B;

    @m1
    final d C;

    @m1
    androidx.core.view.v D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f44374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f44375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f44376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OverScroller f44377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    public EdgeEffect f44378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    public EdgeEffect f44379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m1
    j1 f44380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f44382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f44383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f44384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f44385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VelocityTracker f44386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f44387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f44388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f44389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f44391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f44392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f44393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f44394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f44395v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f44396w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SavedState f44397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.core.view.c1 f44398y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final y0 f44399z;
    private static final String G = "NestedScrollView";
    private static final float M = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final a f44373p1 = new a();
    private static final int[] Q1 = {R.attr.fillViewport};

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44400a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return android.support.v4.media.b.a(sb2, this.f44400a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f44400a);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f44400a = parcel.readInt();
        }
    }

    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.D() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.D());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            int iD;
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            b0Var.k1(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (iD = nestedScrollView.D()) <= 0) {
                return;
            }
            b0Var.Z1(true);
            if (nestedScrollView.getScrollY() > 0) {
                b0Var.b(b0.a.f43797s);
                b0Var.b(b0.a.D);
            }
            if (nestedScrollView.getScrollY() < iD) {
                b0Var.b(b0.a.f43796r);
                b0Var.b(b0.a.F);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        @Override // androidx.core.view.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (nestedScrollView.isEnabled()) {
                int height = nestedScrollView.getHeight();
                Rect rect = new Rect();
                if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                    height = rect.height();
                }
                if (i10 == 4096) {
                    int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.D());
                    if (iMin != nestedScrollView.getScrollY()) {
                        nestedScrollView.m0(0, iMin, true);
                        return true;
                    }
                } else if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax != nestedScrollView.getScrollY()) {
                        nestedScrollView.m0(0, iMax, true);
                        return true;
                    }
                } else if (i10 == 16908346) {
                }
            }
            return false;
        }
    }

    @x0(21)
    static class b {
        private b() {
        }

        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    @x0(35)
    private static final class c {
        private c() {
        }

        public static void a(View view, float f10) {
            try {
                view.setFrameContentVelocity(f10);
            } catch (LinkageError unused) {
            }
        }
    }

    class d implements androidx.core.view.w {
        d() {
        }

        @Override // androidx.core.view.w
        public float a() {
            return -NestedScrollView.this.F();
        }

        @Override // androidx.core.view.w
        public boolean b(float f10) {
            if (f10 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.z((int) f10);
            return true;
        }

        @Override // androidx.core.view.w
        public void c() {
            NestedScrollView.this.f44377d.abortAnimation();
        }
    }

    public interface e {
        void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private j1 C() {
        if (this.f44380g == null) {
            this.f44380g = j1.a(this);
        }
        return this.f44380g;
    }

    private float E(int i10) {
        double dLog = Math.log((Math.abs(i10) * L) / (this.f44374a * I));
        float f10 = M;
        return (float) (Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog) * ((double) (this.f44374a * I)));
    }

    private boolean G(int i10, int i11) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    private void H() {
        VelocityTracker velocityTracker = this.f44386m;
        if (velocityTracker == null) {
            this.f44386m = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void I() {
        this.f44377d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f44389p = viewConfiguration.getScaledTouchSlop();
        this.f44390q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f44391r = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void J() {
        if (this.f44386m == null) {
            this.f44386m = VelocityTracker.obtain();
        }
    }

    private void K(int i10, int i11) {
        this.f44381h = i10;
        this.f44392s = i11;
        g(2, 0);
    }

    private boolean M(View view) {
        return !P(view, 0, getHeight());
    }

    private static boolean O(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && O((View) parent, view2);
    }

    private boolean P(View view, int i10, int i11) {
        view.getDrawingRect(this.f44376c);
        offsetDescendantRectToMyCoords(view, this.f44376c);
        return this.f44376c.bottom + i10 >= getScrollY() && this.f44376c.top - i10 <= getScrollY() + i11;
    }

    private void Q(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f44399z.e(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    private void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f44392s) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f44381h = (int) motionEvent.getY(i10);
            this.f44392s = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f44386m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void U() {
        VelocityTracker velocityTracker = this.f44386m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f44386m = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int V(int i10, float f10) {
        float fJ;
        int iRound;
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        float f11 = 0.0f;
        if (i.d(this.f44378e) == 0.0f) {
            if (i.d(this.f44379f) != 0.0f) {
                fJ = i.j(this.f44379f, height, 1.0f - width);
                if (i.d(this.f44379f) == 0.0f) {
                    this.f44379f.onRelease();
                }
            }
            iRound = Math.round(f11 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fJ = -i.j(this.f44378e, -height, width);
        if (i.d(this.f44378e) == 0.0f) {
            this.f44378e.onRelease();
        }
        f11 = fJ;
        iRound = Math.round(f11 * getHeight());
        if (iRound != 0) {
        }
        return iRound;
    }

    private void W(boolean z10) {
        if (z10) {
            g(2, 1);
        } else {
            b(1);
        }
        this.f44396w = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean X(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z10 = false;
        boolean z11 = i10 == 33;
        View viewY = y(z11, i11, i12);
        if (viewY == null) {
            viewY = this;
        }
        if (i11 < scrollY || i12 > i13) {
            Y(z11 ? i11 - scrollY : i12 - i13, 0, 1, true);
            z10 = true;
        }
        if (viewY != findFocus()) {
            viewY.requestFocus(i10);
        }
        return z10;
    }

    private int Y(int i10, int i11, int i12, boolean z10) {
        return Z(i10, -1, null, i11, i12, z10);
    }

    private void a0(View view) {
        view.getDrawingRect(this.f44376c);
        offsetDescendantRectToMyCoords(view, this.f44376c);
        int iM = m(this.f44376c);
        if (iM != 0) {
            scrollBy(0, iM);
        }
    }

    private boolean b0(Rect rect, boolean z10) {
        int iM = m(rect);
        boolean z11 = iM != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iM);
                return z11;
            }
            g0(0, iM);
        }
        return z11;
    }

    private void c() {
        this.f44377d.abortAnimation();
        b(1);
    }

    private boolean f0(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return E(-i10) < i.d(edgeEffect) * ((float) getHeight());
    }

    private void i0(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f44375b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f44377d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, i12);
            W(z10);
        } else {
            if (!this.f44377d.isFinished()) {
                c();
            }
            scrollBy(i10, i11);
        }
        this.f44375b = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean j() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && D() > 0);
    }

    private boolean k() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int l(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private boolean n0(MotionEvent motionEvent) {
        boolean z10;
        if (i.d(this.f44378e) != 0.0f) {
            i.j(this.f44378e, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        if (i.d(this.f44379f) == 0.0f) {
            return z10;
        }
        i.j(this.f44379f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void q(int i10) {
        if (i10 != 0) {
            if (this.f44388o) {
                g0(0, i10);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    private boolean r(int i10) {
        if (i.d(this.f44378e) != 0.0f) {
            if (f0(this.f44378e, i10)) {
                this.f44378e.onAbsorb(i10);
                return true;
            }
            z(-i10);
            return true;
        }
        if (i.d(this.f44379f) == 0.0f) {
            return false;
        }
        int i11 = -i10;
        if (f0(this.f44379f, i11)) {
            this.f44379f.onAbsorb(i11);
            return true;
        }
        z(i11);
        return true;
    }

    private void t() {
        this.f44392s = -1;
        this.f44385l = false;
        U();
        b(0);
        this.f44378e.onRelease();
        this.f44379f.onRelease();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private View y(boolean z10, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z12 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    if (z11) {
                        if (z12 && z13) {
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (z13) {
                    }
                }
            }
        }
        return view;
    }

    public boolean A(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f44376c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f44376c.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.f44376c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f44376c;
        return X(i10, rect3.top, rect3.bottom);
    }

    public int B() {
        return (int) (getHeight() * 0.5f);
    }

    int D() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @m1
    float F() {
        if (this.A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.A = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.A;
    }

    public boolean L() {
        return this.f44387n;
    }

    public boolean N() {
        return this.f44388o;
    }

    boolean S(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        boolean z11;
        boolean z12;
        int i18;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i19 = i12 + i10;
        int i20 = !z15 ? 0 : i16;
        int i21 = i13 + i11;
        int i22 = !z16 ? 0 : i17;
        int i23 = -i20;
        int i24 = i20 + i14;
        int i25 = -i22;
        int i26 = i22 + i15;
        if (i19 > i24) {
            i19 = i24;
            z11 = true;
        } else if (i19 < i23) {
            z11 = true;
            i19 = i23;
        } else {
            z11 = false;
        }
        if (i21 > i26) {
            i21 = i26;
            z12 = true;
        } else if (i21 < i25) {
            z12 = true;
            i21 = i25;
        } else {
            z12 = false;
        }
        if (!z12 || f(1)) {
            i18 = i19;
        } else {
            int i27 = i19;
            this.f44377d.springBack(i27, i21, 0, 0, 0, D());
            i18 = i27;
        }
        onOverScrolled(i18, i21, z11, z12);
        return z11 || z12;
    }

    public boolean T(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        if (z10) {
            this.f44376c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                Rect rect = this.f44376c;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            this.f44376c.top = getScrollY() - height;
            Rect rect2 = this.f44376c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f44376c;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return X(i10, i11, i12);
    }

    @m1
    int Z(int i10, int i11, MotionEvent motionEvent, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        VelocityTracker velocityTracker;
        if (i13 == 1) {
            g(2, i13);
        }
        boolean z11 = false;
        if (a(0, i10, this.f44394u, this.f44393t, i13)) {
            int i16 = i10 - this.f44394u[1];
            i15 = this.f44393t[1];
            i14 = i16;
        } else {
            i14 = i10;
            i15 = 0;
        }
        int scrollY = getScrollY();
        int iD = D();
        boolean z12 = j() && !z10;
        int i17 = i14;
        boolean z13 = S(0, i14, 0, scrollY, 0, iD, 0, 0, true) && !f(i13);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            C().c(motionEvent.getDeviceId(), motionEvent.getSource(), i11, scrollY2);
        }
        int[] iArr = this.f44394u;
        iArr[1] = 0;
        e(0, scrollY2, 0, i17 - scrollY2, this.f44393t, i13, iArr);
        int i18 = i15 + this.f44393t[1];
        int i19 = i17 - this.f44394u[1];
        int i20 = scrollY + i19;
        if (i20 < 0) {
            if (z12) {
                i.j(this.f44378e, (-i19) / getHeight(), i12 / getWidth());
                if (motionEvent != null) {
                    C().b(motionEvent.getDeviceId(), motionEvent.getSource(), i11, true);
                }
                if (!this.f44379f.isFinished()) {
                    this.f44379f.onRelease();
                }
            }
        } else if (i20 > iD && z12) {
            i.j(this.f44379f, i19 / getHeight(), 1.0f - (i12 / getWidth()));
            if (motionEvent != null) {
                C().b(motionEvent.getDeviceId(), motionEvent.getSource(), i11, false);
            }
            if (!this.f44378e.isFinished()) {
                this.f44378e.onRelease();
            }
        }
        if (this.f44378e.isFinished() && this.f44379f.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
        }
        if (z11 && i13 == 0 && (velocityTracker = this.f44386m) != null) {
            velocityTracker.clear();
        }
        if (i13 == 1) {
            b(i13);
            this.f44378e.onRelease();
            this.f44379f.onRelease();
        }
        return i18;
    }

    @Override // androidx.core.view.v0
    public boolean a(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.f44399z.d(i10, i11, iArr, iArr2, i12);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // androidx.core.view.v0
    public void b(int i10) {
        this.f44399z.u(i10);
    }

    public void c0(boolean z10) {
        if (z10 != this.f44387n) {
            this.f44387n = z10;
            requestLayout();
        }
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        int i10;
        if (this.f44377d.isFinished()) {
            return;
        }
        this.f44377d.computeScrollOffset();
        int currY = this.f44377d.getCurrY();
        int iN = n(currY - this.f44396w);
        this.f44396w = currY;
        int[] iArr = this.f44394u;
        iArr[1] = 0;
        a(0, iN, iArr, null, 1);
        int i11 = iN - this.f44394u[1];
        int iD = D();
        if (Build.VERSION.SDK_INT >= 35) {
            c.a(this, Math.abs(this.f44377d.getCurrVelocity()));
        }
        if (i11 != 0) {
            int scrollY = getScrollY();
            S(0, i11, getScrollX(), scrollY, 0, iD, 0, 0, false);
            i10 = iD;
            int scrollY2 = getScrollY() - scrollY;
            int i12 = i11 - scrollY2;
            int[] iArr2 = this.f44394u;
            iArr2[1] = 0;
            e(0, scrollY2, 0, i12, this.f44393t, 1, iArr2);
            i11 = i12 - this.f44394u[1];
        } else {
            i10 = iD;
        }
        if (i11 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i10 > 0)) {
                if (i11 < 0) {
                    if (this.f44378e.isFinished()) {
                        this.f44378e.onAbsorb((int) this.f44377d.getCurrVelocity());
                    }
                } else if (this.f44379f.isFinished()) {
                    this.f44379f.onAbsorb((int) this.f44377d.getCurrVelocity());
                }
            }
            c();
        }
        if (this.f44377d.isFinished()) {
            b(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.k1
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public void d0(e eVar) {
        this.B = eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || v(keyEvent);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f44399z.a(f10, f11, z10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f44399z.b(f10, f11);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return a(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f44399z.f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f44378e.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f44378e.setSize(width, height);
            if (this.f44378e.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f44379f.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(D(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f44379f.setSize(width2, height2);
        if (this.f44379f.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // androidx.core.view.w0
    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        this.f44399z.e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void e0(boolean z10) {
        this.f44388o = z10;
    }

    @Override // androidx.core.view.v0
    public boolean f(int i10) {
        return this.f44399z.l(i10);
    }

    @Override // androidx.core.view.v0
    public boolean g(int i10, int i11) {
        return this.f44399z.s(i10, i11);
    }

    public final void g0(int i10, int i11) {
        i0(i10, i11, 250, false);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.ViewGroup, androidx.core.view.b1
    public int getNestedScrollAxes() {
        return this.f44398y.a();
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // androidx.core.view.v0
    public boolean h(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return this.f44399z.g(i10, i11, i12, i13, iArr, i14);
    }

    public final void h0(int i10, int i11, int i12) {
        i0(i10, i11, i12, false);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean hasNestedScrollingParent() {
        return f(0);
    }

    public boolean i(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int iB = B();
        if (viewFindNextFocus == null || !P(viewFindNextFocus, iB, getHeight())) {
            if (i10 == 33 && getScrollY() < iB) {
                iB = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                iB = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), iB);
            }
            if (iB == 0) {
                return false;
            }
            if (i10 != 130) {
                iB = -iB;
            }
            Y(iB, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f44376c);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f44376c);
            Y(m(this.f44376c), 0, 1, true);
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && M(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean isNestedScrollingEnabled() {
        return this.f44399z.m();
    }

    public final void j0(int i10, int i11) {
        l0(i10, i11, 250, false);
    }

    public final void k0(int i10, int i11, int i12) {
        l0(i10, i11, i12, false);
    }

    void l0(int i10, int i11, int i12, boolean z10) {
        i0(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    protected int m(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    void m0(int i10, int i11, boolean z10) {
        l0(i10, i11, 250, z10);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    int n(int i10) {
        int height = getHeight();
        if (i10 > 0 && i.d(this.f44378e) != 0.0f) {
            int iRound = Math.round(i.j(this.f44378e, ((-i10) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (iRound != i10) {
                this.f44378e.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || i.d(this.f44379f) == 0.0f) {
            return i10;
        }
        float f10 = height;
        int iRound2 = Math.round(i.j(this.f44379f, (i10 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
        if (iRound2 != i10) {
            this.f44379f.finish();
        }
        return i10 - iRound2;
    }

    @Override // androidx.core.view.z0
    public void o(View view, View view2, int i10, int i11) {
        this.f44398y.c(view, view2, i10, i11);
        g(2, i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f44383j = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i10;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f44385l) {
            if (u0.l(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i10 = 9;
                width = (int) motionEvent.getX();
            } else if (u0.l(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i10 = 26;
                axisValue = axisValue2;
            } else {
                i10 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                Z(-((int) (axisValue * F())), i10, motionEvent, width, 1, u0.l(motionEvent, 8194));
                if (i10 == 0) {
                    return true;
                }
                this.D.g(motionEvent, i10);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f44385l) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            if (G((int) motionEvent.getX(), y10)) {
                this.f44381h = y10;
                this.f44392s = motionEvent.getPointerId(0);
                H();
                this.f44386m.addMovement(motionEvent);
                this.f44377d.computeScrollOffset();
                if (!n0(motionEvent) && this.f44377d.isFinished()) {
                    z10 = false;
                }
                this.f44385l = z10;
                g(2, 0);
            } else {
                if (!n0(motionEvent) && this.f44377d.isFinished()) {
                    z10 = false;
                }
                this.f44385l = z10;
                U();
            }
        } else if (i10 == 1) {
            this.f44385l = false;
            this.f44392s = -1;
            U();
            if (this.f44377d.springBack(getScrollX(), getScrollY(), 0, 0, 0, D())) {
                postInvalidateOnAnimation();
            }
            b(0);
        } else if (i10 == 2) {
            int i11 = this.f44392s;
            if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.f44381h) > this.f44389p && (2 & getNestedScrollAxes()) == 0) {
                    this.f44385l = true;
                    this.f44381h = y11;
                    J();
                    this.f44386m.addMovement(motionEvent);
                    this.f44395v = 0;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (i10 != 3) {
            if (i10 == 6) {
                R(motionEvent);
            }
        }
        return this.f44385l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int measuredHeight = 0;
        this.f44382i = false;
        View view = this.f44384k;
        if (view != null && O(view, this)) {
            a0(this.f44384k);
        }
        this.f44384k = null;
        if (!this.f44383j) {
            if (this.f44397x != null) {
                scrollTo(getScrollX(), this.f44397x.f44400a);
                this.f44397x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iL = l(scrollY, paddingTop, measuredHeight);
            if (iL != scrollY) {
                scrollTo(getScrollX(), iL);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f44383j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f44387n && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        z((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        u(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        Q(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        o(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus == null || M(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f44397x = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f44400a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        e eVar = this.B;
        if (eVar != null) {
            eVar.a(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !P(viewFindFocus, 0, i13)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f44376c);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f44376c);
        q(m(this.f44376c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return x(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onStopNestedScroll(View view) {
        p(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        J();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f44395v = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f44395v);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.f44385l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.f44377d.isFinished()) {
                c();
            }
            K((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f44392s);
                if (iFindPointerIndex != -1) {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.f44381h - y10;
                    int iV = i10 - V(i10, motionEvent.getX(iFindPointerIndex));
                    if (!this.f44385l && Math.abs(iV) > this.f44389p) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f44385l = true;
                        iV = iV > 0 ? iV - this.f44389p : iV + this.f44389p;
                    }
                    int i11 = iV;
                    if (this.f44385l) {
                        nestedScrollView = this;
                        int iZ = nestedScrollView.Z(i11, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.f44381h = y10 - iZ;
                        nestedScrollView.f44395v += iZ;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f44385l && getChildCount() > 0 && this.f44377d.springBack(getScrollX(), getScrollY(), 0, 0, 0, D())) {
                    postInvalidateOnAnimation();
                }
                t();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f44381h = (int) motionEvent.getY(actionIndex);
                this.f44392s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                R(motionEvent);
                this.f44381h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f44392s));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.f44386m;
            velocityTracker.computeCurrentVelocity(1000, nestedScrollView.f44391r);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.f44392s);
            if (Math.abs(yVelocity) >= nestedScrollView.f44390q) {
                if (!r(yVelocity)) {
                    int i12 = -yVelocity;
                    float f10 = i12;
                    if (!dispatchNestedPreFling(0.0f, f10)) {
                        dispatchNestedFling(0.0f, f10, true);
                        z(i12);
                    }
                }
            } else if (nestedScrollView.f44377d.springBack(getScrollX(), getScrollY(), 0, 0, 0, D())) {
                postInvalidateOnAnimation();
            }
            t();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.f44386m;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // androidx.core.view.z0
    public void p(View view, int i10) {
        this.f44398y.e(view, i10);
        b(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f44382i) {
            this.f44384k = view2;
        } else {
            a0(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return b0(rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            U();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f44382i = true;
        super.requestLayout();
    }

    @Override // androidx.core.view.z0
    public void s(View view, int i10, int i11, int i12, int i13, int i14) {
        Q(i13, i14, null);
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iL = l(i10, width, width2);
            int iL2 = l(i11, height, height2);
            if (iL == getScrollX() && iL2 == getScrollY()) {
                return;
            }
            super.scrollTo(iL, iL2);
        }
    }

    @Override // android.view.View, androidx.core.view.x0
    public void setNestedScrollingEnabled(boolean z10) {
        this.f44399z.p(z10);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean startNestedScroll(int i10) {
        return g(i10, 0);
    }

    @Override // android.view.View, androidx.core.view.x0
    public void stopNestedScroll() {
        b(0);
    }

    @Override // androidx.core.view.z0
    public void u(View view, int i10, int i11, int[] iArr, int i12) {
        a(i10, i11, iArr, null, i12);
    }

    public boolean v(KeyEvent keyEvent) {
        this.f44376c.setEmpty();
        if (!k()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? A(33) : i(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? A(130) : i(130);
            }
            if (keyCode == 62) {
                T(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return A(33);
            }
            if (keyCode == 93) {
                return A(130);
            }
            if (keyCode == 122) {
                T(33);
                return false;
            }
            if (keyCode == 123) {
                T(130);
                return false;
            }
        }
        return false;
    }

    @Override // androidx.core.view.a1
    public void w(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        Q(i13, i14, iArr);
    }

    @Override // androidx.core.view.z0
    public boolean x(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    public void z(int i10) {
        if (getChildCount() > 0) {
            this.f44377d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            W(true);
            if (Build.VERSION.SDK_INT >= 35) {
                c.a(this, Math.abs(this.f44377d.getCurrVelocity()));
            }
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C1154a.f104204o);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f44376c = new Rect();
        this.f44382i = true;
        this.f44383j = false;
        this.f44384k = null;
        this.f44385l = false;
        this.f44388o = true;
        this.f44392s = -1;
        this.f44393t = new int[2];
        this.f44394u = new int[2];
        d dVar = new d();
        this.C = dVar;
        this.D = new androidx.core.view.v(getContext(), dVar);
        this.f44378e = i.a(context, attributeSet);
        this.f44379f = i.a(context, attributeSet);
        this.f44374a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        I();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q1, i10, 0);
        c0(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f44398y = new androidx.core.view.c1();
        this.f44399z = new y0(this);
        setNestedScrollingEnabled(true);
        y1.I1(this, f44373p1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}