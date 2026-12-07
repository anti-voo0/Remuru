package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.compose.animation.s2;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.core.view.y1;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeRefreshLayout extends ViewGroup implements b1, x0 {
    private static final int A2 = 255;
    private static final int B2 = 76;
    private static final float C2 = 2.0f;
    private static final int D2 = -1;
    private static final float E2 = 0.5f;
    private static final float F2 = 0.8f;
    private static final int G2 = 150;
    private static final int H2 = 300;
    private static final int I2 = 200;
    private static final int J2 = 200;
    private static final int K2 = -328966;
    private static final int L2 = 64;
    public static final int Q1 = 0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f63281p2 = 1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f63282w2 = -1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @m1
    static final int f63283x2 = 40;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @m1
    static final int f63284y2 = 56;
    int A;
    androidx.swiperefreshlayout.widget.b B;
    private Animation C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    boolean H;
    private int I;
    boolean L;
    private i M;
    private Animation.AnimationListener Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f63286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f63287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f63288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f63290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f63291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c1 f63292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y0 f63293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f63294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f63295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f63297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f63298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f63299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f63300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f63301p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Animation f63302p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final Animation f63303p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f63304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f63305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f63306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecelerateInterpolator f63307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f63308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f63309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f63310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f63311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f63312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f63313z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final String f63285z2 = "SwipeRefreshLayout";
    private static final int[] M2 = {R.attr.enabled};

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f63288c) {
                swipeRefreshLayout.A();
                return;
            }
            swipeRefreshLayout.B.setAlpha(255);
            SwipeRefreshLayout.this.B.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.H && (jVar = swipeRefreshLayout2.f63287b) != null) {
                jVar.a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f63298m = swipeRefreshLayout3.f63308u.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.B(f10);
        }
    }

    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.B(1.0f - f10);
        }
    }

    class d extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f63317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f63318b;

        d(int i10, int i11) {
            this.f63317a = i10;
            this.f63318b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.B.setAlpha((int) (((this.f63318b - r0) * f10) + this.f63317a));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f63305r) {
                return;
            }
            swipeRefreshLayout.X(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.L ? swipeRefreshLayout.f63313z - Math.abs(swipeRefreshLayout.f63312y) : swipeRefreshLayout.f63313z;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.S((swipeRefreshLayout2.f63310w + ((int) ((iAbs - r1) * f10))) - swipeRefreshLayout2.f63308u.getTop());
            SwipeRefreshLayout.this.B.v(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.y(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f63311x;
            swipeRefreshLayout.B(((-f11) * f10) + f11);
            SwipeRefreshLayout.this.y(f10);
        }
    }

    public interface i {
        boolean a(@o0 SwipeRefreshLayout swipeRefreshLayout, @q0 View view);
    }

    public interface j {
        void a();
    }

    public SwipeRefreshLayout(@o0 Context context) {
        this(context, null);
    }

    private void F(int i10) {
        this.f63308u.getBackground().setAlpha(i10);
        this.B.setAlpha(i10);
    }

    private void P(boolean z10, boolean z11) {
        if (this.f63288c != z10) {
            this.H = z11;
            k();
            this.f63288c = z10;
            if (z10) {
                c(this.f63298m, this.Q);
            } else {
                X(this.Q);
            }
        }
    }

    private Animation T(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f63308u.b(null);
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(dVar);
        return dVar;
    }

    private void U(float f10) {
        float f11 = this.f63300o;
        float f12 = f10 - f11;
        int i10 = this.f63289d;
        if (f12 <= i10 || this.f63301p) {
            return;
        }
        this.f63299n = f11 + i10;
        this.f63301p = true;
        this.B.setAlpha(B2);
    }

    private void V() {
        this.F = T(this.B.getAlpha(), 255);
    }

    private void W() {
        this.E = T(this.B.getAlpha(), B2);
    }

    private void Y(int i10, Animation.AnimationListener animationListener) {
        this.f63310w = i10;
        this.f63311x = this.f63308u.getScaleX();
        h hVar = new h();
        this.G = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f63308u.b(animationListener);
        }
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(this.G);
    }

    private void Z(Animation.AnimationListener animationListener) {
        this.f63308u.setVisibility(0);
        this.B.setAlpha(255);
        b bVar = new b();
        this.C = bVar;
        bVar.setDuration(this.f63297l);
        if (animationListener != null) {
            this.f63308u.b(animationListener);
        }
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(this.C);
    }

    private void c(int i10, Animation.AnimationListener animationListener) {
        this.f63310w = i10;
        this.f63302p0.reset();
        this.f63302p0.setDuration(200L);
        this.f63302p0.setInterpolator(this.f63307t);
        if (animationListener != null) {
            this.f63308u.b(animationListener);
        }
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(this.f63302p0);
    }

    private void d(int i10, Animation.AnimationListener animationListener) {
        if (this.f63305r) {
            Y(i10, animationListener);
            return;
        }
        this.f63310w = i10;
        this.f63303p1.reset();
        this.f63303p1.setDuration(200L);
        this.f63303p1.setInterpolator(this.f63307t);
        if (animationListener != null) {
            this.f63308u.b(animationListener);
        }
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(this.f63303p1);
    }

    private void j() {
        this.f63308u = new androidx.swiperefreshlayout.widget.a(getContext(), K2);
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.B = bVar;
        bVar.F(1);
        this.f63308u.setImageDrawable(this.B);
        this.f63308u.setVisibility(8);
        addView(this.f63308u);
    }

    private void k() {
        if (this.f63286a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f63308u)) {
                    this.f63286a = childAt;
                    return;
                }
            }
        }
    }

    private void l(float f10) {
        if (f10 > this.f63290e) {
            P(true, true);
            return;
        }
        this.f63288c = false;
        this.B.C(0.0f, 0.0f);
        d(this.f63298m, !this.f63305r ? new e() : null);
        this.B.u(false);
    }

    private boolean r(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void v(float f10) {
        this.B.u(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f63290e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f63290e;
        int i10 = this.A;
        if (i10 <= 0) {
            i10 = this.L ? this.f63313z - this.f63312y : this.f63313z;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f63312y + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f63308u.getVisibility() != 0) {
            this.f63308u.setVisibility(0);
        }
        if (!this.f63305r) {
            this.f63308u.setScaleX(1.0f);
            this.f63308u.setScaleY(1.0f);
        }
        if (this.f63305r) {
            B(Math.min(1.0f, f10 / this.f63290e));
        }
        if (f10 < this.f63290e) {
            if (this.B.getAlpha() > B2 && !r(this.E)) {
                W();
            }
        } else if (this.B.getAlpha() < 255 && !r(this.F)) {
            V();
        }
        this.B.C(0.0f, Math.min(F2, fMax * F2));
        this.B.v(Math.min(1.0f, fMax));
        this.B.z(s2.a(fPow, 2.0f, (fMax * 0.4f) - 0.25f, 0.5f));
        S(i11 - this.f63298m);
    }

    private void z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f63304q) {
            this.f63304q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    void A() {
        this.f63308u.clearAnimation();
        this.B.stop();
        this.f63308u.setVisibility(8);
        F(255);
        if (this.f63305r) {
            B(0.0f);
        } else {
            S(this.f63312y - this.f63298m);
        }
        this.f63298m = this.f63308u.getTop();
    }

    void B(float f10) {
        this.f63308u.setScaleX(f10);
        this.f63308u.setScaleY(f10);
    }

    @Deprecated
    public void C(@n int... iArr) {
        E(iArr);
    }

    public void D(@l int... iArr) {
        k();
        this.B.y(iArr);
    }

    public void E(@n int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.e.getColor(context, iArr[i10]);
        }
        D(iArr2);
    }

    public void G(int i10) {
        this.f63290e = i10;
    }

    public void H(@q0 i iVar) {
        this.M = iVar;
    }

    public void I(@q0 j jVar) {
        this.f63287b = jVar;
    }

    @Deprecated
    public void J(int i10) {
        L(i10);
    }

    public void K(@l int i10) {
        this.f63308u.setBackgroundColor(i10);
    }

    public void L(@n int i10) {
        K(androidx.core.content.e.getColor(getContext(), i10));
    }

    public void M(boolean z10, int i10) {
        this.f63313z = i10;
        this.f63305r = z10;
        this.f63308u.invalidate();
    }

    public void N(boolean z10, int i10, int i11) {
        this.f63305r = z10;
        this.f63312y = i10;
        this.f63313z = i11;
        this.L = true;
        A();
        this.f63288c = false;
    }

    public void O(boolean z10) {
        if (!z10 || this.f63288c == z10) {
            P(z10, false);
            return;
        }
        this.f63288c = z10;
        S((!this.L ? this.f63313z + this.f63312y : this.f63313z) - this.f63298m);
        this.H = false;
        Z(this.Q);
    }

    public void Q(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.I = (int) (displayMetrics.density * 56.0f);
            } else {
                this.I = (int) (displayMetrics.density * 40.0f);
            }
            this.f63308u.setImageDrawable(null);
            this.B.F(i10);
            this.f63308u.setImageDrawable(this.B);
        }
    }

    public void R(@u0 int i10) {
        this.A = i10;
    }

    void S(int i10) {
        this.f63308u.bringToFront();
        y1.k1(this.f63308u, i10);
        this.f63298m = this.f63308u.getTop();
    }

    void X(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.D = cVar;
        cVar.setDuration(150L);
        this.f63308u.b(animationListener);
        this.f63308u.clearAnimation();
        this.f63308u.startAnimation(this.D);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f63293h.a(f10, f11, z10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f63293h.b(f10, f11);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f63293h.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f63293h.f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f63309v;
        return i12 < 0 ? i11 : i11 == i10 + (-1) ? i12 : i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup, androidx.core.view.b1
    public int getNestedScrollAxes() {
        return this.f63292g.a();
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean hasNestedScrollingParent() {
        return this.f63293h.k();
    }

    public boolean i() {
        i iVar = this.M;
        if (iVar != null) {
            return iVar.a(this, this.f63286a);
        }
        View view = this.f63286a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean isNestedScrollingEnabled() {
        return this.f63293h.m();
    }

    public int m() {
        return this.I;
    }

    public int n() {
        return this.f63313z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0051  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        k();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f63306s && actionMasked == 0) {
            this.f63306s = false;
        }
        if (!isEnabled() || this.f63306s || i() || this.f63288c || this.f63296k) {
            return false;
        }
        if (actionMasked == 0) {
            S(this.f63312y - this.f63308u.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f63304q = pointerId;
            this.f63301p = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            this.f63300o = motionEvent.getY(iFindPointerIndex2);
        } else if (actionMasked == 1) {
            this.f63301p = false;
            this.f63304q = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f63304q;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) < 0) {
                return false;
            }
            U(motionEvent.getY(iFindPointerIndex));
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                z(motionEvent);
            }
        }
        return this.f63301p;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f63286a == null) {
            k();
        }
        View view = this.f63286a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f63308u.getMeasuredWidth();
        int measuredHeight2 = this.f63308u.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f63298m;
        this.f63308u.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f63286a == null) {
            k();
        }
        View view = this.f63286a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f63308u.measure(View.MeasureSpec.makeMeasureSpec(this.I, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f63309v = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f63308u) {
                this.f63309v = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f63291f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f63291f = 0.0f;
                } else {
                    this.f63291f = f10 - f11;
                    iArr[1] = i11;
                }
                v(this.f63291f);
            }
        }
        if (this.L && i11 > 0 && this.f63291f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f63308u.setVisibility(8);
        }
        int[] iArr2 = this.f63294i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f63295j);
        if (i13 + this.f63295j[1] >= 0 || i()) {
            return;
        }
        float fAbs = this.f63291f + Math.abs(r11);
        this.f63291f = fAbs;
        v(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f63292g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f63291f = 0.0f;
        this.f63296k = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f63306s || this.f63288c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onStopNestedScroll(View view) {
        this.f63292g.d(view);
        this.f63296k = false;
        float f10 = this.f63291f;
        if (f10 > 0.0f) {
            l(f10);
            this.f63291f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f63306s && actionMasked == 0) {
            this.f63306s = false;
        }
        if (!isEnabled() || this.f63306s || i() || this.f63288c || this.f63296k) {
            return false;
        }
        if (actionMasked == 0) {
            this.f63304q = motionEvent.getPointerId(0);
            this.f63301p = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f63304q);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                if (this.f63301p) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f63299n) * 0.5f;
                    this.f63301p = false;
                    l(y10);
                }
                this.f63304q = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f63304q);
                if (iFindPointerIndex2 < 0) {
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                U(y11);
                if (this.f63301p) {
                    float f10 = (y11 - this.f63299n) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    v(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        return false;
                    }
                    this.f63304q = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    z(motionEvent);
                }
            }
        }
        return true;
    }

    public int q() {
        return this.f63312y;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f63286a;
        if (view == null || y1.c1(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        A();
    }

    @Override // android.view.View, androidx.core.view.x0
    public void setNestedScrollingEnabled(boolean z10) {
        this.f63293h.p(z10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean startNestedScroll(int i10) {
        return this.f63293h.r(i10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public void stopNestedScroll() {
        this.f63293h.t();
    }

    public boolean t() {
        return this.f63288c;
    }

    void y(float f10) {
        S((this.f63310w + ((int) ((this.f63312y - r0) * f10))) - this.f63308u.getTop());
    }

    public SwipeRefreshLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63288c = false;
        this.f63290e = -1.0f;
        this.f63294i = new int[2];
        this.f63295j = new int[2];
        this.f63304q = -1;
        this.f63309v = -1;
        this.Q = new a();
        this.f63302p0 = new f();
        this.f63303p1 = new g();
        this.f63289d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f63297l = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f63307t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.I = (int) (displayMetrics.density * 40.0f);
        j();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f63313z = i10;
        this.f63290e = i10;
        this.f63292g = new c1();
        this.f63293h = new y0(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.I;
        this.f63298m = i11;
        this.f63312y = i11;
        y(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, M2);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }
}