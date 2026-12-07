package com.google.android.material.bottomsheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import androidx.annotation.x0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.m;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import com.google.android.material.color.u;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements com.google.android.material.motion.b {
    public static final int U2 = 1;
    public static final int V2 = 2;
    public static final int W2 = 3;
    public static final int X2 = 4;
    public static final int Y2 = 5;
    public static final int Z2 = 6;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final int f78169a3 = -1;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final int f78170b3 = 1;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final int f78171c3 = 2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final int f78172d3 = 4;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final int f78173e3 = 8;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final int f78174f3 = -1;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final int f78175g3 = 0;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    @m1
    static final int f78177i3 = 500;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final float f78178j3 = 0.5f;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final float f78179k3 = 0.1f;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final int f78180l3 = 500;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final int f78181m3 = -1;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    @m1
    static final int f78182n3 = 0;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final int f78183o3 = -1;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @m1
    static final int f78184p3 = 1;
    private r A;
    private int A2;
    private boolean B;
    int B2;
    private final BottomSheetBehavior<V>.k C;
    int C2;

    @q0
    private ValueAnimator D;

    @q0
    WeakReference<V> D2;
    int E;

    @q0
    WeakReference<View> E2;
    int F;

    @q0
    WeakReference<View> F2;
    int G;

    @o0
    @m1
    final List<WeakReference<View>> G2;
    float H;

    @o0
    private final ArrayList<g> H2;
    int I;

    @q0
    private VelocityTracker I2;

    @q0
    com.google.android.material.motion.f J2;
    int K2;
    float L;
    private int L2;
    boolean M;
    private WeakReference<View> M2;
    boolean N2;

    @q0
    private Map<View, Integer> O2;

    @m1
    final SparseIntArray P2;
    private boolean Q;
    int Q1;

    @m1
    final SparseIntArray Q2;

    @m1
    final SparseIntArray R2;
    private final Rect S2;
    private final d.AbstractC0380d T2;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f78186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f78189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f78193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.material.shape.k f78196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private ColorStateList f78197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f78198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f78200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f78201p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f78202p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    int f78203p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @q0
    androidx.customview.widget.d f78204p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f78205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f78206r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f78207s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78208t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f78209u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f78210v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f78211w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private boolean f78212w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f78213x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f78214x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f78215y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f78216y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f78217z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private float f78218z2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final String f78176h3 = "BottomSheetBehavior";

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final int f78185q3 = a.n.f106018ed;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f78219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f78220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f78221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f78222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f78223g;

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
            parcel.writeInt(this.f78219c);
            parcel.writeInt(this.f78220d);
            parcel.writeInt(this.f78221e ? 1 : 0);
            parcel.writeInt(this.f78222f ? 1 : 0);
            parcel.writeInt(this.f78223g ? 1 : 0);
        }

        public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f78219c = parcel.readInt();
            this.f78220d = parcel.readInt();
            this.f78221e = parcel.readInt() == 1;
            this.f78222f = parcel.readInt() == 1;
            this.f78223g = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, @o0 BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f78219c = bottomSheetBehavior.f78203p1;
            this.f78220d = ((BottomSheetBehavior) bottomSheetBehavior).f78192g;
            this.f78221e = ((BottomSheetBehavior) bottomSheetBehavior).f78187b;
            this.f78222f = bottomSheetBehavior.M;
            this.f78223g = ((BottomSheetBehavior) bottomSheetBehavior).Q;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f78219c = i10;
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f78225b;

        a(View view, int i10) {
            this.f78224a = view;
            this.f78225b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.U1(this.f78224a, this.f78225b, false);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.M1(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.D2;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.D2.get().requestLayout();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f78196k != null) {
                BottomSheetBehavior.this.f78196k.E0(fFloatValue);
            }
        }
    }

    class d implements g0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78229a;

        d(boolean z10) {
            this.f78229a = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
        @Override // com.google.android.material.internal.g0.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public o3 a(View view, o3 o3Var, g0.f fVar) {
            boolean z10;
            m mVarF = o3Var.f(519);
            m mVarF2 = o3Var.f(32);
            BottomSheetBehavior.this.f78215y = mVarF.f43021b;
            boolean zS = g0.s(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f78205q) {
                BottomSheetBehavior.this.f78213x = o3Var.o();
                paddingBottom = fVar.f79631d + BottomSheetBehavior.this.f78213x;
            }
            if (BottomSheetBehavior.this.f78206r) {
                paddingLeft = (zS ? fVar.f79630c : fVar.f79628a) + mVarF.f43020a;
            }
            if (BottomSheetBehavior.this.f78207s) {
                paddingRight = (zS ? fVar.f79628a : fVar.f79630c) + mVarF.f43022c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f78209u) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = mVarF.f43020a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (BottomSheetBehavior.this.f78210v) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = mVarF.f43022c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f78211w) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = mVarF.f43021b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f78229a) {
                BottomSheetBehavior.this.f78200o = mVarF2.f43023d;
            }
            if (!BottomSheetBehavior.this.f78205q && !this.f78229a) {
                return o3Var;
            }
            BottomSheetBehavior.this.Z1(false);
            return o3Var;
        }
    }

    class e extends d.AbstractC0380d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f78231a;

        e() {
        }

        private boolean n(@o0 View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.G0() + bottomSheetBehavior.C2) / 2;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(@o0 View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int b(@o0 View view, int i10, int i11) {
            return o1.a.e(i10, BottomSheetBehavior.this.G0(), e(view));
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int e(@o0 View view) {
            return BottomSheetBehavior.this.s0() ? BottomSheetBehavior.this.C2 : BottomSheetBehavior.this.I;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.X) {
                BottomSheetBehavior.this.M1(1);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(@o0 View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.z0(i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
        @Override // androidx.customview.widget.d.AbstractC0380d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void l(@o0 View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.M && bottomSheetBehavior.R1(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f78190e) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f78187b || Math.abs(view.getTop() - BottomSheetBehavior.this.G0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.G)) {
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f78187b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.G;
                        if (top < i11) {
                            if (top >= Math.abs(top - bottomSheetBehavior2.I)) {
                                BottomSheetBehavior.this.getClass();
                            }
                        } else if (Math.abs(top - i11) < Math.abs(top - BottomSheetBehavior.this.I)) {
                            BottomSheetBehavior.this.getClass();
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.F) >= Math.abs(top - BottomSheetBehavior.this.I)) {
                        i10 = 4;
                    }
                } else if (!BottomSheetBehavior.this.f78187b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.G) < Math.abs(top2 - BottomSheetBehavior.this.I)) {
                        BottomSheetBehavior.this.getClass();
                    }
                }
            } else if (BottomSheetBehavior.this.f78187b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                SystemClock.uptimeMillis();
                BottomSheetBehavior.this.getClass();
                if (top3 <= BottomSheetBehavior.this.G) {
                }
            }
            BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
            bottomSheetBehavior3.getClass();
            bottomSheetBehavior3.U1(view, i10, true);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(@o0 View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f78203p1;
            if (i11 == 1 || bottomSheetBehavior.N2) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.K2 == i10) {
                View viewR0 = bottomSheetBehavior.f78191f ? BottomSheetBehavior.this.M2 != null ? (View) BottomSheetBehavior.this.M2.get() : null : BottomSheetBehavior.this.R0();
                if (viewR0 != null && viewR0.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f78231a = SystemClock.uptimeMillis();
            WeakReference<V> weakReference = BottomSheetBehavior.this.D2;
            return weakReference != null && weakReference.get() == view;
        }
    }

    class f implements i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78233a;

        f(int i10) {
            this.f78233a = i10;
        }

        @Override // androidx.core.view.accessibility.i0
        public boolean a(@o0 View view, @q0 i0.a aVar) {
            BottomSheetBehavior.this.h(this.f78233a);
            return true;
        }
    }

    public static abstract class g {
        void a(@o0 View view) {
        }

        public abstract void b(@o0 View view, float f10);

        public abstract void c(@o0 View view, int i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    public BottomSheetBehavior() {
        this.f78186a = 0;
        this.f78187b = true;
        this.f78188c = false;
        this.f78198m = -1;
        this.f78199n = -1;
        this.C = new k(this, null);
        this.H = 0.5f;
        this.L = -1.0f;
        this.X = true;
        this.Y = true;
        this.f78202p0 = true;
        this.f78203p1 = 4;
        this.Q1 = 4;
        this.f78218z2 = 0.1f;
        this.G2 = new ArrayList();
        this.H2 = new ArrayList<>();
        this.L2 = -1;
        this.P2 = new SparseIntArray();
        this.Q2 = new SparseIntArray();
        this.R2 = new SparseIntArray();
        this.S2 = new Rect();
        this.T2 = new e();
    }

    @q0
    private View B0(@o0 CoordinatorLayout coordinatorLayout, int i10, int i11) {
        if (this.G2.isEmpty()) {
            return null;
        }
        Iterator<WeakReference<View>> it = this.G2.iterator();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null && coordinatorLayout.P(view, i10, i11)) {
                return view;
            }
        }
        return null;
    }

    @o0
    public static <V extends View> BottomSheetBehavior<V> C0(@o0 V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) layoutParams).f();
        if (behaviorF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behaviorF;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int E0(int i10, int i11, int i12, int i13) {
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

    @o0
    public static androidx.core.view.insets.e F0(@o0 Context context) {
        Integer numF = u.f(context, a.c.f104754x2);
        if (numF == null) {
            numF = Integer.valueOf(u.c(context, a.c.f104679s2, "BottomSheetBehavior"));
        }
        return new androidx.core.view.insets.b(8, numF.intValue());
    }

    private void O1(@o0 View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || c1() || this.f78193h) ? false : true;
        if (this.f78205q || this.f78206r || this.f78207s || this.f78209u || this.f78210v || this.f78211w || z10) {
            g0.h(view, new d(z10));
        }
    }

    private boolean Q1() {
        if (this.f78204p2 != null) {
            return this.X || this.f78203p1 == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @q0
    public View R0() {
        if (this.G2.isEmpty()) {
            return null;
        }
        return this.G2.get(0).get();
    }

    private int T0(int i10) {
        if (i10 == 3) {
            return G0();
        }
        if (i10 == 4) {
            return this.I;
        }
        if (i10 == 5) {
            return this.C2;
        }
        if (i10 == 6) {
            return this.G;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid state to get top offset: ", i10));
    }

    private float U0() {
        VelocityTracker velocityTracker = this.I2;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f78189d);
        return this.I2.getYVelocity(this.K2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1(View view, int i10, boolean z10) {
        int iT0 = T0(i10);
        androidx.customview.widget.d dVar = this.f78204p2;
        if (dVar == null || (!z10 ? dVar.a0(view, view.getLeft(), iT0) : dVar.Y(view.getLeft(), iT0))) {
            M1(i10);
            return;
        }
        M1(2);
        X1(i10, true);
        this.C.c(i10);
    }

    private boolean V0() {
        Iterator<WeakReference<View>> it = this.G2.iterator();
        while (it.hasNext()) {
            if (it.next().get() != null) {
                return true;
            }
        }
        return false;
    }

    private void V1() {
        WeakReference<V> weakReference = this.D2;
        if (weakReference != null) {
            W1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.E2;
        if (weakReference2 != null) {
            W1(weakReference2.get(), 1);
        }
    }

    private boolean W0() {
        WeakReference<V> weakReference = this.D2;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.D2.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private void W1(View view, int i10) {
        if (view == null) {
            return;
        }
        u0(view, i10);
        if (!this.f78187b && this.f78203p1 != 6) {
            this.P2.put(i10, j0(view, a.m.f105883g, 6));
        }
        if (this.M && this.f78203p1 != 5) {
            n1(view, b0.a.f43804z, 5);
        }
        int i11 = this.f78203p1;
        if (i11 == 3) {
            if (t0()) {
                this.R2.put(i10, j0(view, a.m.f105871c, 4));
            }
        } else if (i11 == 4) {
            this.Q2.put(i10, j0(view, a.m.f105877e, 3));
        } else {
            if (i11 != 6) {
                return;
            }
            if (t0()) {
                this.R2.put(i10, j0(view, a.m.f105871c, 4));
            }
            this.Q2.put(i10, j0(view, a.m.f105877e, 3));
        }
    }

    private void X1(int i10, boolean z10) {
        boolean zA1;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.B == (zA1 = a1()) || this.f78196k == null) {
            return;
        }
        this.B = zA1;
        if (!z10 || (valueAnimator = this.D) == null) {
            ValueAnimator valueAnimator2 = this.D;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.D.cancel();
            }
            this.f78196k.E0(this.B ? o0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.D.reverse();
        } else {
            this.D.setFloatValues(this.f78196k.K(), zA1 ? o0() : 1.0f);
            this.D.start();
        }
    }

    private void Y1(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.D2;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.O2 != null) {
                    return;
                } else {
                    this.O2 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.D2.get()) {
                    if (z10) {
                        this.O2.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f78188c) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f78188c && (map = this.O2) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(this.O2.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.O2 = null;
            } else if (this.f78188c) {
                this.D2.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z1(boolean z10) {
        V v10;
        if (this.D2 != null) {
            l0();
            if (this.f78203p1 != 4 || (v10 = this.D2.get()) == null) {
                return;
            }
            if (z10) {
                h(4);
            } else {
                v10.requestLayout();
            }
        }
    }

    private boolean a1() {
        if (this.f78203p1 == 3) {
            return this.f78217z || W0();
        }
        return false;
    }

    private boolean f1(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && v10.isAttachedToWindow();
    }

    private boolean i1(@o0 CoordinatorLayout coordinatorLayout, int i10, int i11) {
        WeakReference<View> weakReference = this.F2;
        View view = weakReference != null ? weakReference.get() : null;
        return view != null && coordinatorLayout.P(view, i10, i11);
    }

    private int j0(View view, @g1 int i10, int i11) {
        return y1.c(view, view.getResources().getString(i10), new f(i11));
    }

    private boolean j1(CoordinatorLayout coordinatorLayout, MotionEvent motionEvent) {
        if (this.f78191f) {
            WeakReference<View> weakReference = this.M2;
            return (weakReference == null || weakReference.get() == null) ? false : true;
        }
        View viewR0 = R0();
        return viewR0 != null && coordinatorLayout.P(viewR0, (int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean k1(View view) {
        Iterator<WeakReference<View>> it = this.G2.iterator();
        while (it.hasNext()) {
            if (it.next().get() == view) {
                return true;
            }
        }
        return false;
    }

    private void l0() {
        int iP0 = p0();
        if (this.f78187b) {
            this.I = Math.max(this.C2 - iP0, this.F);
        } else {
            this.I = this.C2 - iP0;
        }
    }

    @x0(31)
    private float m0(float f10, @q0 RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    private void n0() {
        this.G = (int) ((1.0f - this.H) * this.C2);
    }

    private void n1(View view, b0.a aVar, int i10) {
        y1.B1(view, aVar, null, new f(i10));
    }

    private float o0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.f78196k == null || (weakReference = this.D2) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v10 = this.D2.get();
        if (!W0() || (rootWindowInsets = v10.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m0(this.f78196k.f0(), rootWindowInsets.getRoundedCorner(0)), m0(this.f78196k.g0(), rootWindowInsets.getRoundedCorner(1)));
    }

    private void o1() {
        this.K2 = -1;
        this.L2 = -1;
        this.M2 = null;
        VelocityTracker velocityTracker = this.I2;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I2 = null;
        }
    }

    private int p0() {
        int i10;
        return this.f78193h ? Math.min(Math.max(this.f78194i, this.C2 - ((this.B2 * 9) / 16)), this.A2) + this.f78213x : (this.f78201p || this.f78205q || (i10 = this.f78200o) <= 0) ? this.f78192g + this.f78213x : Math.max(this.f78192g, i10 + this.f78195j);
    }

    private void p1(@o0 SavedState savedState) {
        int i10 = this.f78186a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f78192g = savedState.f78220d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f78187b = savedState.f78221e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.M = savedState.f78222f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.Q = savedState.f78223g;
        }
    }

    private void q1(V v10, Runnable runnable) {
        if (f1(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private float r0(int i10) {
        float f10;
        float fG0;
        int i11 = this.I;
        if (i10 > i11 || i11 == G0()) {
            int i12 = this.I;
            f10 = i12 - i10;
            fG0 = this.C2 - i12;
        } else {
            int i13 = this.I;
            f10 = i13 - i10;
            fG0 = i13 - G0();
        }
        return f10 / fG0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s0() {
        return d1();
    }

    private void u0(View view, int i10) {
        if (view == null) {
            return;
        }
        y1.y1(view, 1048576);
        y1.y1(view, 524288);
        y1.y1(view, 262144);
        int i11 = this.Q2.get(i10, -1);
        if (i11 != -1) {
            y1.y1(view, i11);
            this.Q2.delete(i10);
        }
        int i12 = this.P2.get(i10, -1);
        if (i12 != -1) {
            y1.y1(view, i12);
            this.P2.delete(i10);
        }
        int i13 = this.R2.get(i10, -1);
        if (i13 != -1) {
            y1.y1(view, i13);
            this.R2.delete(i10);
        }
    }

    private i0 v0(int i10) {
        return new f(i10);
    }

    private void w0(@o0 Context context) {
        if (this.A == null) {
            return;
        }
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(this.A);
        this.f78196k = kVar;
        kVar.m0(context);
        ColorStateList colorStateList = this.f78197l;
        if (colorStateList != null) {
            this.f78196k.D0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f78196k.setTint(typedValue.data);
    }

    private void x0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(o0(), 1.0f);
        this.D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.D.addUpdateListener(new c());
    }

    @q0
    @m1
    View A0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewA0 = A0(viewGroup.getChildAt(i10));
            if (viewA0 != null) {
                return viewA0;
            }
        }
        return null;
    }

    public void A1(@x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.H = f10;
        if (this.D2 != null) {
            n0();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void B(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13, int i14, @o0 int[] iArr) {
    }

    public void B1(float f10) {
        this.f78218z2 = f10;
    }

    public void C1(boolean z10) {
        if (this.M != z10) {
            this.M = z10;
            if (!z10 && this.f78203p1 == 5) {
                h(4);
            }
            V1();
        }
    }

    @q0
    @m1
    com.google.android.material.motion.f D0() {
        return this.J2;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void D1(boolean z10) {
        this.M = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean E(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Rect rect, boolean z10) {
        if (!this.f78202p0 || v10.isInTouchMode()) {
            return false;
        }
        int i10 = this.f78203p1;
        if (i10 != 4 && i10 != 6) {
            return false;
        }
        if (v10.getLocalVisibleRect(this.S2)) {
            o3 o3VarT0 = y1.t0(v10);
            if (o3VarT0 != null) {
                this.S2.bottom -= o3VarT0.f(519).f43023d;
            }
            int i11 = rect.top;
            Rect rect2 = this.S2;
            if (i11 >= rect2.top && rect.bottom <= rect2.bottom) {
                return false;
            }
        }
        h(3);
        return true;
    }

    public void E1(@u0 int i10) {
        this.f78199n = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void F(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        savedState.a();
        p1(savedState);
        int i10 = savedState.f78219c;
        if (i10 == 1 || i10 == 2) {
            this.f78203p1 = 4;
            this.Q1 = 4;
        } else {
            this.f78203p1 = i10;
            this.Q1 = i10;
        }
    }

    public void F1(@u0 int i10) {
        this.f78198m = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @o0
    public Parcelable G(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
        return new SavedState((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    public int G0() {
        if (this.f78187b) {
            return this.F;
        }
        return Math.max(this.E, this.f78208t ? 0 : this.f78215y);
    }

    public void G1(int i10) {
        H1(i10, false);
    }

    @x(from = 0.0d, to = 1.0d)
    public float H0() {
        return this.H;
    }

    public final void H1(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f78193h) {
                return;
            } else {
                this.f78193h = true;
            }
        } else {
            if (!this.f78193h && this.f78192g == i10) {
                return;
            }
            this.f78193h = false;
            this.f78192g = Math.max(0, i10);
        }
        Z1(z10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10, int i11) {
        this.f78214x2 = 0;
        this.f78216y2 = false;
        return (i10 & 2) != 0;
    }

    public float I0() {
        return this.f78218z2;
    }

    public void I1(int i10) {
        this.f78186a = i10;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int J0() {
        return this.Q1;
    }

    public void J1(boolean z10) {
        if (this.f78217z != z10) {
            this.f78217z = z10;
            X1(getState(), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void K(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10) {
        int i11 = 3;
        if (v10.getTop() == G0()) {
            M1(3);
            return;
        }
        if (k1(view) && this.f78216y2) {
            if (this.f78214x2 > 0) {
                if (!this.f78187b && v10.getTop() > this.G) {
                    i11 = 6;
                }
            } else if (this.M && R1(v10, U0())) {
                i11 = 5;
            } else if (this.f78214x2 == 0) {
                int top = v10.getTop();
                if (!this.f78187b) {
                    int i12 = this.G;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.I)) {
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.I)) {
                    }
                    i11 = 6;
                } else if (Math.abs(top - this.F) >= Math.abs(top - this.I)) {
                    i11 = 4;
                }
            } else {
                if (!this.f78187b) {
                    int top2 = v10.getTop();
                    if (Math.abs(top2 - this.G) < Math.abs(top2 - this.I)) {
                    }
                }
                i11 = 4;
            }
            U1(v10, i11, false);
            this.f78216y2 = false;
        }
    }

    com.google.android.material.shape.k K0() {
        return this.f78196k;
    }

    public void K1(int i10) {
        this.f78190e = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f78203p1 == 1 && actionMasked == 0) {
            return true;
        }
        if (Q1()) {
            this.f78204p2.O(motionEvent);
        }
        if (actionMasked == 0) {
            o1();
        }
        if (this.I2 == null) {
            this.I2 = VelocityTracker.obtain();
        }
        this.I2.addMovement(motionEvent);
        if (Q1() && actionMasked == 2 && !this.f78212w2 && Math.abs(this.L2 - motionEvent.getY()) > this.f78204p2.G()) {
            this.f78204p2.e(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f78212w2;
    }

    @u0
    public int L0() {
        return this.f78199n;
    }

    public void L1(boolean z10) {
        this.Q = z10;
    }

    @u0
    public int M0() {
        return this.f78198m;
    }

    void M1(int i10) {
        V v10;
        if (this.f78203p1 == i10) {
            return;
        }
        this.f78203p1 = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.M && i10 == 5)) {
            this.Q1 = i10;
        }
        WeakReference<V> weakReference = this.D2;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            Y1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            Y1(false);
        }
        X1(i10, true);
        for (int i11 = 0; i11 < this.H2.size(); i11++) {
            this.H2.get(i11).c(v10, i10);
        }
        V1();
    }

    public int N0() {
        if (this.f78193h) {
            return -1;
        }
        return this.f78192g;
    }

    public void N1(boolean z10) {
        this.f78188c = z10;
    }

    @m1
    int O0() {
        return this.f78194i;
    }

    public int P0() {
        return this.f78186a;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean P1(long j10, @x(from = 0.0d, to = 100.0d) float f10) {
        return false;
    }

    public int Q0() {
        return this.f78190e;
    }

    boolean R1(@o0 View view, float f10) {
        if (this.Q) {
            return true;
        }
        if (view.getTop() < this.I) {
            return false;
        }
        return Math.abs(((f10 * this.f78218z2) + ((float) view.getTop())) - ((float) this.I)) / ((float) p0()) > 0.5f;
    }

    public boolean S0() {
        return this.Q;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean S1() {
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean T1() {
        return true;
    }

    public boolean X0() {
        return this.f78202p0;
    }

    public boolean Y0() {
        return this.X;
    }

    public boolean Z0() {
        return this.Y;
    }

    @Override // com.google.android.material.motion.b
    public void b(@o0 androidx.activity.m mVar) {
        com.google.android.material.motion.f fVar = this.J2;
        if (fVar == null) {
            return;
        }
        fVar.j(mVar);
    }

    public boolean b1() {
        return this.f78187b;
    }

    @Override // com.google.android.material.motion.b
    public void c(@o0 androidx.activity.m mVar) {
        com.google.android.material.motion.f fVar = this.J2;
        if (fVar == null) {
            return;
        }
        fVar.l(mVar);
    }

    public boolean c1() {
        return this.f78201p;
    }

    public boolean d1() {
        return this.M;
    }

    @Override // com.google.android.material.motion.b
    public void e() {
        com.google.android.material.motion.f fVar = this.J2;
        if (fVar == null) {
            return;
        }
        androidx.activity.m mVarC = fVar.c();
        if (mVarC == null || Build.VERSION.SDK_INT < 34) {
            h(this.M ? 5 : 4);
        } else if (this.M) {
            this.J2.h(mVarC, new b());
        } else {
            this.J2.i(mVarC, null);
            h(4);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean e1() {
        return true;
    }

    @Override // com.google.android.material.motion.b
    public void g() {
        com.google.android.material.motion.f fVar = this.J2;
        if (fVar == null) {
            return;
        }
        fVar.f();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean g1() {
        return true;
    }

    public int getState() {
        return this.f78203p1;
    }

    public void h(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.M || i10 != 5) {
            int i11 = (i10 == 6 && this.f78187b && T0(i10) <= this.F) ? 3 : i10;
            WeakReference<V> weakReference = this.D2;
            if (weakReference == null || weakReference.get() == null) {
                M1(i10);
            } else {
                V v10 = this.D2.get();
                q1(v10, new a(v10, i11));
            }
        }
    }

    public boolean h1() {
        return this.f78217z;
    }

    public void k0(@o0 g gVar) {
        if (this.H2.contains(gVar)) {
            return;
        }
        this.H2.add(gVar);
    }

    @m1
    void l1(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view.isNestedScrollingEnabled()) {
            this.G2.add(new WeakReference<>(view));
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                l1(viewGroup.getChildAt(i10));
            }
        }
    }

    public void m1(@o0 g gVar) {
        this.H2.remove(gVar);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void o(@o0 CoordinatorLayout.f fVar) {
        this.D2 = null;
        this.f78204p2 = null;
        this.J2 = null;
    }

    public float q0() {
        WeakReference<V> weakReference = this.D2;
        if (weakReference == null || weakReference.get() == null) {
            return -1.0f;
        }
        return r0(this.D2.get().getTop());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void r() {
        this.D2 = null;
        this.f78204p2 = null;
        this.J2 = null;
    }

    void r1(@q0 View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.E2) == null) {
            this.E2 = new WeakReference<>(view);
            W1(view, 1);
        } else {
            u0(weakReference.get(), 1);
            this.E2 = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        int i10;
        androidx.customview.widget.d dVar;
        if (!v10.isShown() || !this.X) {
            this.f78212w2 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o1();
        }
        if (this.I2 == null) {
            this.I2 = VelocityTracker.obtain();
        }
        this.I2.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.L2 = (int) motionEvent.getY();
            WeakReference<View> weakReference = new WeakReference<>(B0(coordinatorLayout, (int) motionEvent.getX(), (int) motionEvent.getY()));
            this.M2 = weakReference;
            if (this.f78203p1 != 2 && weakReference.get() != null) {
                this.K2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!i1(coordinatorLayout, x10, this.L2)) {
                    this.N2 = true;
                }
            }
            this.f78212w2 = this.K2 == -1 && !coordinatorLayout.P(v10, x10, this.L2);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.N2 = false;
            this.M2 = null;
            this.K2 = -1;
            if (this.f78212w2) {
                this.f78212w2 = false;
                return false;
            }
        }
        return ((this.f78212w2 || (dVar = this.f78204p2) == null || !dVar.Z(motionEvent)) && (actionMasked != 2 || !V0() || this.f78212w2 || this.f78203p1 == 1 || j1(coordinatorLayout, motionEvent) || this.f78204p2 == null || (i10 = this.L2) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f78204p2.G()))) ? false : true;
    }

    public void s1(boolean z10) {
        this.f78202p0 = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        if (this.D2 == null) {
            this.f78194i = coordinatorLayout.getResources().getDimensionPixelSize(a.f.f105470t);
            O1(v10);
            y1.I2(v10, new com.google.android.material.bottomsheet.f(v10));
            this.D2 = new WeakReference<>(v10);
            this.J2 = new com.google.android.material.motion.f(v10);
            com.google.android.material.shape.k kVar = this.f78196k;
            if (kVar != null) {
                v10.setBackground(kVar);
                com.google.android.material.shape.k kVar2 = this.f78196k;
                float elevation = this.L;
                if (elevation == -1.0f) {
                    elevation = v10.getElevation();
                }
                kVar2.C0(elevation);
            } else {
                ColorStateList colorStateList = this.f78197l;
                if (colorStateList != null) {
                    y1.R1(v10, colorStateList);
                }
            }
            V1();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
        }
        if (this.f78204p2 == null) {
            this.f78204p2 = androidx.customview.widget.d.r(coordinatorLayout, this.T2);
        }
        int top = v10.getTop();
        coordinatorLayout.W(v10, i10);
        this.B2 = coordinatorLayout.getWidth();
        this.C2 = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.A2 = height;
        int iMin = this.C2;
        int i11 = iMin - height;
        int i12 = this.f78215y;
        if (i11 < i12) {
            if (this.f78208t) {
                int i13 = this.f78199n;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.A2 = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f78199n;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.A2 = iMin2;
            }
        }
        this.F = Math.max(0, this.C2 - this.A2);
        n0();
        l0();
        int i15 = this.f78203p1;
        if (i15 == 3) {
            y1.k1(v10, G0());
        } else if (i15 == 6) {
            y1.k1(v10, this.G);
        } else if (this.M && i15 == 5) {
            y1.k1(v10, this.C2);
        } else if (i15 == 4) {
            y1.k1(v10, this.I);
        } else if (i15 == 1 || i15 == 2) {
            y1.k1(v10, top - v10.getTop());
        }
        X1(this.f78203p1, false);
        this.G2.clear();
        if (this.f78191f) {
            l1(v10);
        } else {
            this.G2.add(new WeakReference<>(A0(v10)));
        }
        for (int i16 = 0; i16 < this.H2.size(); i16++) {
            this.H2.get(i16).a(v10);
        }
        return true;
    }

    boolean t0() {
        return (this.Q && this.M) ? false : true;
    }

    @Deprecated
    public void t1(g gVar) {
        this.H2.clear();
        if (gVar != null) {
            this.H2.add(gVar);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(E0(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f78198m, marginLayoutParams.width), E0(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f78199n, marginLayoutParams.height));
        return true;
    }

    void u1(@q0 BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.F2 = bottomSheetDragHandleView != null ? new WeakReference<>(bottomSheetDragHandleView) : null;
    }

    public void v1(boolean z10) {
        this.X = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean w(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, float f10, float f11) {
        return V0() && k1(view) && this.f78203p1 != 3 && !this.Z;
    }

    public void w1(boolean z10) {
        this.Y = z10;
    }

    public void x1(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.E = i10;
        X1(this.f78203p1, true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void y(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, @o0 int[] iArr, int i12) {
        boolean zK1;
        if (i12 != 1 && (zK1 = k1(view))) {
            int top = v10.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (!this.f78216y2 && !this.Y && zK1 && view.canScrollVertically(1)) {
                    this.Z = true;
                    return;
                }
                if (i13 < G0()) {
                    int iG0 = top - G0();
                    iArr[1] = iG0;
                    y1.k1(v10, -iG0);
                    M1(3);
                } else {
                    if (!this.X) {
                        return;
                    }
                    iArr[1] = i11;
                    y1.k1(v10, -i11);
                    M1(1);
                }
            } else if (i11 < 0) {
                boolean zCanScrollVertically = view.canScrollVertically(-1);
                if (!this.f78216y2 && !this.Y && zK1 && zCanScrollVertically) {
                    this.Z = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i13 > this.I && !s0()) {
                        int i14 = top - this.I;
                        iArr[1] = i14;
                        y1.k1(v10, -i14);
                        M1(4);
                    } else {
                        if (!this.X) {
                            return;
                        }
                        iArr[1] = i11;
                        y1.k1(v10, -i11);
                        M1(1);
                    }
                }
            }
            z0(v10.getTop());
            this.f78214x2 = i11;
            this.f78216y2 = true;
            this.Z = false;
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void y0() {
        this.D = null;
    }

    public void y1(boolean z10) {
        if (this.f78187b == z10) {
            return;
        }
        this.f78187b = z10;
        if (this.D2 != null) {
            l0();
        }
        M1((this.f78187b && this.f78203p1 == 6) ? 3 : this.f78203p1);
        X1(this.f78203p1, true);
        V1();
    }

    void z0(int i10) {
        V v10 = this.D2.get();
        if (v10 == null || this.H2.isEmpty()) {
            return;
        }
        float fR0 = r0(i10);
        for (int i11 = 0; i11 < this.H2.size(); i11++) {
            this.H2.get(i11).b(v10, fR0);
        }
    }

    public void z1(boolean z10) {
        this.f78201p = z10;
    }

    private class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f78235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f78236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f78237c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f78236b = false;
                androidx.customview.widget.d dVar = BottomSheetBehavior.this.f78204p2;
                if (dVar != null && dVar.p(true)) {
                    k kVar = k.this;
                    kVar.c(kVar.f78235a);
                    return;
                }
                k kVar2 = k.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f78203p1 == 2) {
                    bottomSheetBehavior.M1(kVar2.f78235a);
                }
            }
        }

        private k() {
            this.f78237c = new a();
        }

        void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.D2;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f78235a = i10;
            if (this.f78236b) {
                return;
            }
            BottomSheetBehavior.this.D2.get().postOnAnimation(this.f78237c);
            this.f78236b = true;
        }

        /* synthetic */ k(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    public BottomSheetBehavior(@o0 Context context, @q0 AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f78186a = 0;
        this.f78187b = true;
        this.f78188c = false;
        this.f78198m = -1;
        this.f78199n = -1;
        this.C = new k(this, null);
        this.H = 0.5f;
        this.L = -1.0f;
        this.X = true;
        this.Y = true;
        this.f78202p0 = true;
        this.f78203p1 = 4;
        this.Q1 = 4;
        this.f78218z2 = 0.1f;
        this.G2 = new ArrayList();
        this.H2 = new ArrayList<>();
        this.L2 = -1;
        this.P2 = new SparseIntArray();
        this.Q2 = new SparseIntArray();
        this.R2 = new SparseIntArray();
        this.S2 = new Rect();
        this.T2 = new e();
        this.f78195j = context.getResources().getDimensionPixelSize(a.f.Kg);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.N0);
        if (typedArrayObtainStyledAttributes.hasValue(a.o.R0)) {
            this.f78197l = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.R0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.o.f106514m1)) {
            this.A = r.l(context, attributeSet, a.c.f104497g0, f78185q3, 0).m();
        }
        w0(context);
        x0();
        this.L = typedArrayObtainStyledAttributes.getDimension(a.o.Q0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(a.o.O0)) {
            F1(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.O0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.o.P0)) {
            E1(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.P0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(a.o.f106333a1);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            G1(i10);
        } else {
            G1(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106333a1, -1));
        }
        C1(typedArrayObtainStyledAttributes.getBoolean(a.o.Y0, false));
        z1(typedArrayObtainStyledAttributes.getBoolean(a.o.f106394e1, false));
        y1(typedArrayObtainStyledAttributes.getBoolean(a.o.W0, true));
        L1(typedArrayObtainStyledAttributes.getBoolean(a.o.f106378d1, false));
        v1(typedArrayObtainStyledAttributes.getBoolean(a.o.T0, true));
        w1(typedArrayObtainStyledAttributes.getBoolean(a.o.U0, true));
        I1(typedArrayObtainStyledAttributes.getInt(a.o.f106348b1, 0));
        A1(typedArrayObtainStyledAttributes.getFloat(a.o.X0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(a.o.V0);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            x1(typedValuePeekValue2.data);
        } else {
            x1(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.o.V0, 0));
        }
        K1(typedArrayObtainStyledAttributes.getInt(a.o.f106363c1, 500));
        this.f78191f = typedArrayObtainStyledAttributes.getBoolean(a.o.Z0, false);
        this.f78202p0 = typedArrayObtainStyledAttributes.getBoolean(a.o.S0, true);
        this.f78205q = typedArrayObtainStyledAttributes.getBoolean(a.o.f106454i1, false);
        this.f78206r = typedArrayObtainStyledAttributes.getBoolean(a.o.f106469j1, false);
        this.f78207s = typedArrayObtainStyledAttributes.getBoolean(a.o.f106484k1, false);
        this.f78208t = typedArrayObtainStyledAttributes.getBoolean(a.o.f106499l1, true);
        this.f78209u = typedArrayObtainStyledAttributes.getBoolean(a.o.f106409f1, false);
        this.f78210v = typedArrayObtainStyledAttributes.getBoolean(a.o.f106424g1, false);
        this.f78211w = typedArrayObtainStyledAttributes.getBoolean(a.o.f106439h1, false);
        this.f78217z = typedArrayObtainStyledAttributes.getBoolean(a.o.f106544o1, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f78189d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}