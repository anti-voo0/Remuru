package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.a0;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.y4;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import com.google.android.material.shape.r;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements com.google.android.material.sidesheet.c<m> {
    static final int A = 500;
    private static final float B = 0.5f;
    private static final float C = 0.1f;
    private static final int D = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f80714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f80715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private com.google.android.material.shape.k f80716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private ColorStateList f80717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f80718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SideSheetBehavior<V>.c f80719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f80720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f80723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private androidx.customview.widget.d f80724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f80726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f80727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f80728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f80729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f80730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private WeakReference<V> f80731r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private WeakReference<View> f80732s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @d0
    private int f80733t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private VelocityTracker f80734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private com.google.android.material.motion.j f80735v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f80736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @o0
    private final Set<m> f80737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d.AbstractC0380d f80738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f80713z = a.m.W1;
    private static final int E = a.n.Vh;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f80739c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @q0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@o0 Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f80739c);
        }

        public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f80739c = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, @o0 SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f80739c = ((SideSheetBehavior) sideSheetBehavior).f80722i;
        }
    }

    class a extends d.AbstractC0380d {
        a() {
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(@o0 View view, int i10, int i11) {
            return o1.a.e(i10, SideSheetBehavior.this.f80714a.g(), SideSheetBehavior.this.f80714a.f());
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int b(@o0 View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int d(@o0 View view) {
            return SideSheetBehavior.this.f80727n + SideSheetBehavior.this.t0();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f80721h) {
                SideSheetBehavior.this.V0(1);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(@o0 View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewO0 = SideSheetBehavior.this.o0();
            if (viewO0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f80714a.p(marginLayoutParams, view.getLeft(), view.getRight());
                viewO0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.g0(view, i10);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void l(@o0 View view, float f10, float f11) {
            int iC0 = SideSheetBehavior.this.c0(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.getClass();
            sideSheetBehavior.a1(view, iC0, true);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(@o0 View view, int i10) {
            return (SideSheetBehavior.this.f80722i == 1 || SideSheetBehavior.this.f80731r == null || SideSheetBehavior.this.f80731r.get() != view) ? false : true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.V0(5);
            if (SideSheetBehavior.this.f80731r == null || SideSheetBehavior.this.f80731r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f80731r.get()).requestLayout();
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f80742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f80743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f80744c = new Runnable() { // from class: com.google.android.material.sidesheet.l
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(this.f80776a);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.f80743b = false;
            if (SideSheetBehavior.this.f80724k != null && SideSheetBehavior.this.f80724k.p(true)) {
                cVar.b(cVar.f80742a);
            } else if (SideSheetBehavior.this.f80722i == 2) {
                SideSheetBehavior.this.V0(cVar.f80742a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f80731r == null || SideSheetBehavior.this.f80731r.get() == null) {
                return;
            }
            this.f80742a = i10;
            if (this.f80743b) {
                return;
            }
            ((View) SideSheetBehavior.this.f80731r.get()).postOnAnimation(this.f80744c);
            this.f80743b = true;
        }
    }

    public SideSheetBehavior() {
        this.f80719f = new c();
        this.f80721h = true;
        this.f80722i = 5;
        this.f80723j = 5;
        this.f80726m = 0.1f;
        this.f80733t = -1;
        this.f80737x = new LinkedHashSet();
        this.f80738y = new a();
    }

    @q0
    private CoordinatorLayout.f A0() {
        V v10;
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference == null || (v10 = weakReference.get()) == null || !(v10.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) v10.getLayoutParams();
    }

    private boolean C0() {
        CoordinatorLayout.f fVarA0 = A0();
        return fVarA0 != null && ((ViewGroup.MarginLayoutParams) fVarA0).leftMargin > 0;
    }

    private boolean D0() {
        CoordinatorLayout.f fVarA0 = A0();
        return fVarA0 != null && ((ViewGroup.MarginLayoutParams) fVarA0).rightMargin > 0;
    }

    private boolean G0(@o0 MotionEvent motionEvent) {
        return W0() && Math.abs(((float) this.f80736w) - motionEvent.getX()) > ((float) this.f80724k.G());
    }

    private boolean H0(float f10) {
        return this.f80714a.k(f10);
    }

    private boolean I0(@o0 V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && v10.isAttachedToWindow();
    }

    private boolean J0(View view, int i10, boolean z10) {
        int iV0 = v0(i10);
        androidx.customview.widget.d dVarZ0 = z0();
        if (dVarZ0 != null) {
            return z10 ? dVarZ0.Y(iV0, view.getTop()) : dVarZ0.a0(view, iV0, view.getTop());
        }
        return false;
    }

    private void K0(@o0 CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f80732s != null || (i10 = this.f80733t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f80732s = new WeakReference<>(viewFindViewById);
    }

    private void M0(V v10, b0.a aVar, int i10) {
        y1.B1(v10, aVar, null, new j(this, i10));
    }

    public static /* synthetic */ boolean N(SideSheetBehavior sideSheetBehavior, int i10, View view, i0.a aVar) {
        sideSheetBehavior.h(i10);
        return true;
    }

    private void N0() {
        VelocityTracker velocityTracker = this.f80734u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f80734u = null;
        }
    }

    public static /* synthetic */ void O(SideSheetBehavior sideSheetBehavior, int i10) {
        WeakReference<V> weakReference = sideSheetBehavior.f80731r;
        V v10 = weakReference != null ? weakReference.get() : null;
        if (v10 != null) {
            sideSheetBehavior.a1(v10, i10, false);
        }
    }

    private void O0(@o0 V v10, Runnable runnable) {
        if (I0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    public static /* synthetic */ void P(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f80714a.o(marginLayoutParams, com.google.android.material.animation.c.c(i10, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    private void T0(int i10) {
        e eVar = this.f80714a;
        if (eVar == null || eVar.j() != i10) {
            if (i10 == 0) {
                this.f80714a = new com.google.android.material.sidesheet.b(this);
                if (this.f80718e == null || D0()) {
                    return;
                }
                r.b bVarF = this.f80718e.F();
                bVarF.Q(0.0f);
                bVarF.C(0.0f);
                d1(bVarF.m());
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(y4.a("Invalid sheet edge position value: ", i10, ". Must be 0 or 1."));
            }
            this.f80714a = new com.google.android.material.sidesheet.a(this);
            if (this.f80718e == null || C0()) {
                return;
            }
            r.b bVarF2 = this.f80718e.F();
            bVarF2.L(0.0f);
            bVarF2.x(0.0f);
            d1(bVarF2.m());
        }
    }

    private void U0(@o0 V v10, int i10) {
        T0(Gravity.getAbsoluteGravity(((CoordinatorLayout.f) v10.getLayoutParams()).f42025c, i10) == 3 ? 1 : 0);
    }

    private boolean W0() {
        if (this.f80724k != null) {
            return this.f80721h || this.f80722i == 1;
        }
        return false;
    }

    private boolean Y0(@o0 V v10) {
        return (v10.isShown() || y1.L(v10) != null) && this.f80721h;
    }

    private int a0(int i10, V v10) {
        int i11 = this.f80722i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f80714a.h(v10);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f80714a.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f80722i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(View view, int i10, boolean z10) {
        if (!J0(view, i10, z10)) {
            V0(i10);
        } else {
            V0(2);
            this.f80719f.b(i10);
        }
    }

    private float b0(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    private void b1() {
        V v10;
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        y1.y1(v10, 262144);
        y1.y1(v10, 1048576);
        if (this.f80722i != 5) {
            M0(v10, b0.a.f43804z, 5);
        }
        if (this.f80722i != 3) {
            M0(v10, b0.a.f43802x, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c0(@o0 View view, float f10, float f11) {
        if (this.f80714a.k(f10)) {
            return 3;
        }
        if (X0(view, f10)) {
            return (this.f80714a.m(f10, f11) || this.f80714a.l(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && h.a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - p0()) < Math.abs(left - this.f80714a.e()) ? 3 : 5;
    }

    private void c1() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v10 = this.f80731r.get();
        View viewO0 = o0();
        if (viewO0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO0.getLayoutParams()) == null) {
            return;
        }
        this.f80714a.o(marginLayoutParams, (int) ((v10.getScaleX() * this.f80727n) + this.f80730q));
        viewO0.requestLayout();
    }

    private void d0() {
        WeakReference<View> weakReference = this.f80732s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f80732s = null;
    }

    private void d1(@o0 r rVar) {
        com.google.android.material.shape.k kVar = this.f80716c;
        if (kVar != null) {
            kVar.n(rVar);
        }
    }

    private i0 e0(int i10) {
        return new j(this, i10);
    }

    private void e1(@o0 View view) {
        int i10 = this.f80722i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private void f0(@o0 Context context) {
        if (this.f80718e == null) {
            return;
        }
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(this.f80718e);
        this.f80716c = kVar;
        kVar.m0(context);
        ColorStateList colorStateList = this.f80717d;
        if (colorStateList != null) {
            this.f80716c.D0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f80716c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(@o0 View view, int i10) {
        if (this.f80737x.isEmpty()) {
            return;
        }
        this.f80714a.b(i10);
        Iterator<m> it = this.f80737x.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    private void h0(View view) {
        if (y1.L(view) == null) {
            y1.L1(view, view.getResources().getString(f80713z));
        }
    }

    @o0
    public static <V extends View> SideSheetBehavior<V> j0(@o0 V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) layoutParams).f();
        if (behaviorF instanceof SideSheetBehavior) {
            return (SideSheetBehavior) behaviorF;
        }
        throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
    }

    private int l0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    @q0
    private ValueAnimator.AnimatorUpdateListener n0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewO0 = o0();
        if (viewO0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO0.getLayoutParams()) == null) {
            return null;
        }
        final int iC = this.f80714a.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.sidesheet.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.P(this.f80772a, marginLayoutParams, iC, viewO0, valueAnimator);
            }
        };
    }

    @a0
    private int q0() {
        e eVar = this.f80714a;
        return (eVar == null || eVar.j() == 0) ? 5 : 3;
    }

    float B0() {
        VelocityTracker velocityTracker = this.f80734u;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f80715b);
        return this.f80734u.getXVelocity();
    }

    public void E0() {
        h(5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void F(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        savedState.a();
        int i10 = savedState.f80739c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f80722i = i10;
        this.f80723j = i10;
    }

    public boolean F0() {
        return this.f80721h;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @o0
    public Parcelable G(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
        return new SavedState((Parcelable) View.BaseSavedState.EMPTY_STATE, (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f80722i == 1 && actionMasked == 0) {
            return true;
        }
        if (W0()) {
            this.f80724k.O(motionEvent);
        }
        if (actionMasked == 0) {
            N0();
        }
        if (this.f80734u == null) {
            this.f80734u = VelocityTracker.obtain();
        }
        this.f80734u.addMovement(motionEvent);
        if (W0() && actionMasked == 2 && !this.f80725l && G0(motionEvent)) {
            this.f80724k.e(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f80725l;
    }

    @Override // com.google.android.material.sidesheet.c
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void f(@o0 m mVar) {
        this.f80737x.remove(mVar);
    }

    public void P0(@q0 View view) {
        this.f80733t = -1;
        if (view == null) {
            d0();
            return;
        }
        this.f80732s = new WeakReference<>(view);
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference != null) {
            V v10 = weakReference.get();
            if (v10.isLaidOut()) {
                v10.requestLayout();
            }
        }
    }

    public void Q0(@d0 int i10) {
        this.f80733t = i10;
        d0();
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference != null) {
            V v10 = weakReference.get();
            if (i10 == -1 || !v10.isLaidOut()) {
                return;
            }
            v10.requestLayout();
        }
    }

    public void R0(boolean z10) {
        this.f80721h = z10;
    }

    public void S0(float f10) {
        this.f80726m = f10;
    }

    void V0(int i10) {
        V v10;
        if (this.f80722i == i10) {
            return;
        }
        this.f80722i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f80723j = i10;
        }
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        e1(v10);
        Iterator<m> it = this.f80737x.iterator();
        while (it.hasNext()) {
            it.next().a(v10, i10);
        }
        b1();
    }

    boolean X0(@o0 View view, float f10) {
        return this.f80714a.n(view, f10);
    }

    @Override // com.google.android.material.sidesheet.c
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void a(@o0 m mVar) {
        this.f80737x.add(mVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean Z0() {
        return true;
    }

    @Override // com.google.android.material.motion.b
    public void b(@o0 androidx.activity.m mVar) {
        com.google.android.material.motion.j jVar = this.f80735v;
        if (jVar == null) {
            return;
        }
        jVar.j(mVar);
    }

    @Override // com.google.android.material.motion.b
    public void c(@o0 androidx.activity.m mVar) {
        com.google.android.material.motion.j jVar = this.f80735v;
        if (jVar == null) {
            return;
        }
        jVar.l(mVar, q0());
        c1();
    }

    @Override // com.google.android.material.motion.b
    public void e() {
        com.google.android.material.motion.j jVar = this.f80735v;
        if (jVar == null) {
            return;
        }
        androidx.activity.m mVarC = jVar.c();
        if (mVarC == null || Build.VERSION.SDK_INT < 34) {
            h(5);
        } else {
            this.f80735v.h(mVarC, q0(), new b(), n0());
        }
    }

    @Override // com.google.android.material.motion.b
    public void g() {
        com.google.android.material.motion.j jVar = this.f80735v;
        if (jVar == null) {
            return;
        }
        jVar.f();
    }

    @Override // com.google.android.material.sidesheet.c
    public int getState() {
        return this.f80722i;
    }

    @Override // com.google.android.material.sidesheet.c
    public void h(final int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference<V> weakReference = this.f80731r;
        if (weakReference == null || weakReference.get() == null) {
            V0(i10);
        } else {
            O0(this.f80731r.get(), new Runnable() { // from class: com.google.android.material.sidesheet.i
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.O(this.f80768a, i10);
                }
            });
        }
    }

    public void i0() {
        h(3);
    }

    @q0
    @m1
    com.google.android.material.motion.j k0() {
        return this.f80735v;
    }

    int m0() {
        return this.f80727n;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void o(@o0 CoordinatorLayout.f fVar) {
        this.f80731r = null;
        this.f80724k = null;
        this.f80735v = null;
    }

    @q0
    public View o0() {
        WeakReference<View> weakReference = this.f80732s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int p0() {
        return this.f80714a.d();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void r() {
        this.f80731r = null;
        this.f80724k = null;
        this.f80735v = null;
    }

    public float r0() {
        return this.f80726m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        androidx.customview.widget.d dVar;
        if (!Y0(v10)) {
            this.f80725l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            N0();
        }
        if (this.f80734u == null) {
            this.f80734u = VelocityTracker.obtain();
        }
        this.f80734u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f80736w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f80725l) {
            this.f80725l = false;
            return false;
        }
        return (this.f80725l || (dVar = this.f80724k) == null || !dVar.Z(motionEvent)) ? false : true;
    }

    float s0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f80731r == null) {
            this.f80731r = new WeakReference<>(v10);
            this.f80735v = new com.google.android.material.motion.j(v10);
            com.google.android.material.shape.k kVar = this.f80716c;
            if (kVar != null) {
                v10.setBackground(kVar);
                com.google.android.material.shape.k kVar2 = this.f80716c;
                float elevation = this.f80720g;
                if (elevation == -1.0f) {
                    elevation = v10.getElevation();
                }
                kVar2.C0(elevation);
            } else {
                ColorStateList colorStateList = this.f80717d;
                if (colorStateList != null) {
                    y1.R1(v10, colorStateList);
                }
            }
            e1(v10);
            b1();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
            h0(v10);
        }
        U0(v10, i10);
        if (this.f80724k == null) {
            this.f80724k = androidx.customview.widget.d.r(coordinatorLayout, this.f80738y);
        }
        int iH = this.f80714a.h(v10);
        coordinatorLayout.W(v10, i10);
        this.f80728o = coordinatorLayout.getWidth();
        this.f80729p = this.f80714a.i(coordinatorLayout);
        this.f80727n = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        this.f80730q = marginLayoutParams != null ? this.f80714a.a(marginLayoutParams) : 0;
        y1.j1(v10, a0(iH, v10));
        K0(coordinatorLayout);
        for (m mVar : this.f80737x) {
            if (mVar instanceof m) {
                mVar.getClass();
            }
        }
        return true;
    }

    int t0() {
        return this.f80730q;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return true;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int u0() {
        return this.f80723j;
    }

    int v0(int i10) {
        if (i10 == 3) {
            return p0();
        }
        if (i10 == 5) {
            return this.f80714a.e();
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid state to get outer edge offset: ", i10));
    }

    int w0() {
        return this.f80729p;
    }

    int x0() {
        return this.f80728o;
    }

    int y0() {
        return 500;
    }

    @q0
    androidx.customview.widget.d z0() {
        return this.f80724k;
    }

    public SideSheetBehavior(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f80719f = new c();
        this.f80721h = true;
        this.f80722i = 5;
        this.f80723j = 5;
        this.f80726m = 0.1f;
        this.f80733t = -1;
        this.f80737x = new LinkedHashSet();
        this.f80738y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106389dc);
        if (typedArrayObtainStyledAttributes.hasValue(a.o.f106450hc)) {
            this.f80717d = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.f106450hc);
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.o.f106495kc)) {
            this.f80718e = r.l(context, attributeSet, 0, E, 0).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.o.f106480jc)) {
            Q0(typedArrayObtainStyledAttributes.getResourceId(a.o.f106480jc, -1));
        }
        f0(context);
        this.f80720g = typedArrayObtainStyledAttributes.getDimension(a.o.f106435gc, -1.0f);
        R0(typedArrayObtainStyledAttributes.getBoolean(a.o.f106465ic, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f80715b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}