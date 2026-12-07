package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.o3;
import androidx.camera.core.impl.r3;
import androidx.compose.material3.ob;
import androidx.core.view.accessibility.b0;
import androidx.core.view.k1;
import androidx.core.view.v0;
import androidx.core.view.w0;
import androidx.core.view.y0;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.g;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import m3.a;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerView extends ViewGroup implements k1, v0, w0 {
    public static final long A3 = -1;
    public static final int B3 = -1;
    public static final int C3 = 0;
    public static final int D3 = 1;
    public static final int E3 = Integer.MIN_VALUE;
    static final int F3 = 2000;
    private static final Class<?>[] O3;
    private static final int P3 = -1;
    public static final int Q3 = 0;
    public static final int R3 = 1;
    public static final int S3 = 2;
    static final long T3 = Long.MAX_VALUE;
    static final Interpolator U3;
    static final b0 V3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    static boolean f61308h3 = false;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    static boolean f61309i3 = false;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    static final boolean f61310j3 = false;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final float f61312l3 = 0.015f;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final float f61313m3 = 0.35f;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final float f61321u3 = 4.0f;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    static final boolean f61322v3 = false;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final int f61323w3 = 0;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public static final int f61324x3 = 1;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    static final int f61325y3 = 1;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public static final int f61326z3 = -1;
    private boolean A;
    private int A2;
    private int B;
    private int B2;
    boolean C;
    private int C2;
    private final AccessibilityManager D;
    private q D2;
    private List<p> E;
    private final int E2;
    boolean F;
    private final int F2;
    boolean G;
    private float G2;
    private int H;
    private float H2;
    private int I;
    private boolean I2;
    final d0 J2;
    androidx.recyclerview.widget.n K2;

    @o0
    private l L;
    n.b L2;
    private EdgeEffect M;
    final a0 M2;
    private s N2;
    private List<s> O2;
    boolean P2;
    private EdgeEffect Q;
    m Q1;
    boolean Q2;
    private m.c R2;
    boolean S2;
    androidx.recyclerview.widget.b0 T2;
    private k U2;
    private final int[] V2;
    private y0 W2;
    private final int[] X2;
    private final int[] Y2;
    final int[] Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f61327a;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    @m1
    final List<e0> f61328a3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f61329b;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private Runnable f61330b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final v f61331c;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private boolean f61332c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SavedState f61333d;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private int f61334d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.recyclerview.widget.a f61335e;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private int f61336e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.recyclerview.widget.g f61337f;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private final l0.b f61338f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final l0 f61339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f61340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f61341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f61342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f61343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f61344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f61345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m1
    LayoutManager f61346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    w f61347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final List<w> f61348p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private EdgeEffect f61349p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private EdgeEffect f61350p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f61351p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList<o> f61352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<r> f61353r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private r f61354s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f61355t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f61356u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f61357v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @m1
    boolean f61358w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f61359w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f61360x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private VelocityTracker f61361x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f61362y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f61363y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f61364z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f61365z2;
    static final String N3 = "RV CreateView";
    static final String M3 = "RV Nested Prefetch";
    static final String L3 = "RV Prefetch";
    static final String K3 = "RV OnBindView";
    private static final String J3 = "RV PartialInvalidate";
    private static final String I3 = "RV FullInvalidate";
    private static final String H3 = "RV OnLayout";
    static final String G3 = "RV Scroll";

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    static final String f61307g3 = "RecyclerView";

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final int[] f61311k3 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private static final float f61314n3 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    static final boolean f61315o3 = false;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    static final boolean f61316p3 = true;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    static final boolean f61317q3 = true;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    static final boolean f61318r3 = true;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final boolean f61319s3 = false;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final boolean f61320t3 = false;

    public static abstract class LayoutManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.g f61366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f61367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k0.b f61368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k0.b f61369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        k0 f61370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        k0 f61371f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        z f61372g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f61373h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f61374i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f61375j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f61376k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f61377l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f61378m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f61379n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f61380o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f61381p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f61382q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f61383r;

        public static class Properties {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f61384a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f61385b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f61386c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f61387d;
        }

        class a implements k0.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.k0.b
            public View a(int i10) {
                return LayoutManager.this.U(i10);
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int b() {
                return LayoutManager.this.s0();
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int c() {
                return LayoutManager.this.D0() - LayoutManager.this.t0();
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int d(View view) {
                return LayoutManager.this.d0(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int e(View view) {
                return LayoutManager.this.g0(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements k0.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.k0.b
            public View a(int i10) {
                return LayoutManager.this.U(i10);
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int b() {
                return LayoutManager.this.v0();
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int c() {
                return LayoutManager.this.j0() - LayoutManager.this.q0();
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int d(View view) {
                return LayoutManager.this.h0(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.k0.b
            public int e(View view) {
                return LayoutManager.this.b0(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i10, int i11);
        }

        public LayoutManager() {
            a aVar = new a();
            this.f61368c = aVar;
            b bVar = new b();
            this.f61369d = bVar;
            this.f61370e = new k0(aVar);
            this.f61371f = new k0(bVar);
            this.f61373h = false;
            this.f61374i = false;
            this.f61375j = false;
            this.f61376k = true;
            this.f61377l = true;
        }

        private void J(int i10, @o0 View view) {
            this.f61366a.d(i10);
        }

        private boolean L0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iS0 = s0();
            int iV0 = v0();
            int iD0 = D0() - t0();
            int iJ0 = j0() - q0();
            Rect rect = this.f61367b.f61342j;
            c0(focusedChild, rect);
            return rect.left - i10 < iD0 && rect.right - i10 > iS0 && rect.top - i11 < iJ0 && rect.bottom - i11 > iV0;
        }

        private static boolean P0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void T1(v vVar, int i10, View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0.shouldIgnore()) {
                if (RecyclerView.f61309i3) {
                    e0VarB0.toString();
                }
            } else if (e0VarB0.isInvalid() && !e0VarB0.isRemoved() && !this.f61367b.f61345m.hasStableIds()) {
                O1(i10);
                vVar.I(e0VarB0);
            } else {
                I(i10);
                vVar.J(view);
                this.f61367b.f61339g.k(e0VarB0);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int W(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 < 0) {
                    if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                        i11 = 0;
                        i13 = 0;
                    } else {
                        i13 = iMax;
                    }
                }
                i11 = 1073741824;
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 != -1) {
                if (i13 == -2) {
                    if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                        i13 = iMax;
                        i11 = Integer.MIN_VALUE;
                    } else {
                        i13 = iMax;
                        i11 = 0;
                    }
                }
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x000c A[PHI: r3
          0x000c: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:7:0x0010, B:11:0x0016, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
        @Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int X(int i10, int i11, int i12, boolean z10) {
            int i13 = i10 - i11;
            int i14 = 0;
            int iMax = Math.max(0, i13);
            if (z10) {
                if (i12 >= 0) {
                    i14 = 1073741824;
                } else {
                    i12 = 0;
                }
            } else if (i12 < 0) {
                if (i12 == -1) {
                    i12 = iMax;
                    i14 = 1073741824;
                } else if (i12 == -2) {
                    i14 = Integer.MIN_VALUE;
                    i12 = iMax;
                }
            }
            return View.MeasureSpec.makeMeasureSpec(i12, i14);
        }

        private int[] Y(View view, Rect rect) {
            int iS0 = s0();
            int iV0 = v0();
            int iD0 = D0() - t0();
            int iJ0 = j0() - q0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iS0;
            int iMin = Math.min(0, i10);
            int i11 = top - iV0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iD0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iJ0);
            if (m0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        private void l(View view, int i10, boolean z10) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (z10 || e0VarB0.isRemoved()) {
                this.f61367b.f61339g.b(e0VarB0);
            } else {
                this.f61367b.f61339g.p(e0VarB0);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (e0VarB0.wasReturnedFromScrap() || e0VarB0.isScrap()) {
                if (e0VarB0.isScrap()) {
                    e0VarB0.unScrap();
                } else {
                    e0VarB0.clearReturnedFromScrapFlag();
                }
                this.f61366a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f61367b) {
                int iM = this.f61366a.m(view);
                if (i10 == -1) {
                    i10 = this.f61366a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f61367b.indexOfChild(view) + this.f61367b.e0());
                }
                if (iM != i10) {
                    this.f61367b.f61346n.W0(iM, i10);
                }
            } else {
                this.f61366a.a(view, i10, false);
                layoutParams.f61392c = true;
                z zVar = this.f61372g;
                if (zVar != null && zVar.i()) {
                    this.f61372g.l(view);
                }
            }
            if (layoutParams.f61393d) {
                if (RecyclerView.f61309i3) {
                    Objects.toString(layoutParams.f61390a);
                }
                e0VarB0.itemView.invalidate();
                layoutParams.f61393d = false;
            }
        }

        public static int v(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i11, i12) : size : Math.min(size, Math.max(i11, i12));
        }

        public static Properties x0(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
            Properties properties = new Properties();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.d.f111254a, i10, i11);
            properties.f61384a = typedArrayObtainStyledAttributes.getInt(a.d.f111255b, 1);
            properties.f61385b = typedArrayObtainStyledAttributes.getInt(a.d.f111265l, 1);
            properties.f61386c = typedArrayObtainStyledAttributes.getBoolean(a.d.f111264k, false);
            properties.f61387d = typedArrayObtainStyledAttributes.getBoolean(a.d.f111266m, false);
            typedArrayObtainStyledAttributes.recycle();
            return properties;
        }

        public int A(@o0 a0 a0Var) {
            return 0;
        }

        public int A0(@o0 v vVar, @o0 a0 a0Var) {
            return 0;
        }

        void A1(z zVar) {
            if (this.f61372g == zVar) {
                this.f61372g = null;
            }
        }

        public int B(@o0 a0 a0Var) {
            return 0;
        }

        public int B0(@o0 View view) {
            return ((LayoutParams) view.getLayoutParams()).f61391b.top;
        }

        boolean B1(int i10, @q0 Bundle bundle) {
            RecyclerView recyclerView = this.f61367b;
            return C1(recyclerView.f61331c, recyclerView.M2, i10, bundle);
        }

        public int C(@o0 a0 a0Var) {
            return 0;
        }

        public void C0(@o0 View view, boolean z10, @o0 Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f61391b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f61367b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f61367b.f61344l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean C1(@o0 v vVar, @o0 a0 a0Var, int i10, @q0 Bundle bundle) {
            int iV0;
            int iS0;
            int i11;
            int i12;
            if (this.f61367b != null) {
                int iJ0 = j0();
                int iD0 = D0();
                Rect rect = new Rect();
                if (this.f61367b.getMatrix().isIdentity() && this.f61367b.getGlobalVisibleRect(rect)) {
                    iJ0 = rect.height();
                    iD0 = rect.width();
                }
                if (i10 == 4096) {
                    iV0 = this.f61367b.canScrollVertically(1) ? (iJ0 - v0()) - q0() : 0;
                    if (this.f61367b.canScrollHorizontally(1)) {
                        iS0 = (iD0 - s0()) - t0();
                        i11 = iV0;
                        i12 = iS0;
                    }
                    i11 = iV0;
                    i12 = 0;
                } else if (i10 != 8192) {
                    i12 = 0;
                    i11 = 0;
                } else {
                    iV0 = this.f61367b.canScrollVertically(-1) ? -((iJ0 - v0()) - q0()) : 0;
                    if (this.f61367b.canScrollHorizontally(-1)) {
                        iS0 = -((iD0 - s0()) - t0());
                        i11 = iV0;
                        i12 = iS0;
                    }
                    i11 = iV0;
                    i12 = 0;
                }
                if (i11 != 0 || i12 != 0) {
                    this.f61367b.E2(i12, i11, null, Integer.MIN_VALUE, true);
                    return true;
                }
            }
            return false;
        }

        public int D(@o0 a0 a0Var) {
            return 0;
        }

        @u0
        public int D0() {
            return this.f61382q;
        }

        boolean D1(@o0 View view, int i10, @q0 Bundle bundle) {
            v vVar = this.f61367b.f61331c;
            return false;
        }

        public void E(@o0 v vVar) {
            for (int iV = V() - 1; iV >= 0; iV--) {
                T1(vVar, iV, U(iV));
            }
        }

        public int E0() {
            return this.f61380o;
        }

        public boolean E1(@o0 v vVar, @o0 a0 a0Var, @o0 View view, int i10, @q0 Bundle bundle) {
            return false;
        }

        public void F(@o0 View view, @o0 v vVar) {
            T1(vVar, this.f61366a.m(view), view);
        }

        boolean F0() {
            int iV = V();
            for (int i10 = 0; i10 < iV; i10++) {
                ViewGroup.LayoutParams layoutParams = U(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void F1(Runnable runnable) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                y1.w1(recyclerView, runnable);
            }
        }

        public void G(int i10, @o0 v vVar) {
            T1(vVar, i10, U(i10));
        }

        public boolean G0() {
            RecyclerView recyclerView = this.f61367b;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void G1() {
            for (int iV = V() - 1; iV >= 0; iV--) {
                this.f61366a.q(iV);
            }
        }

        public void H(@o0 View view) {
            int iM = this.f61366a.m(view);
            if (iM >= 0) {
                J(iM, view);
            }
        }

        public void H0(@o0 View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.f61367b;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.f61367b.e0());
            }
            e0 e0VarB0 = RecyclerView.B0(view);
            e0VarB0.addFlags(128);
            this.f61367b.f61339g.q(e0VarB0);
        }

        public void H1(@o0 v vVar) {
            for (int iV = V() - 1; iV >= 0; iV--) {
                if (!RecyclerView.B0(U(iV)).shouldIgnore()) {
                    K1(iV, vVar);
                }
            }
        }

        public void I(int i10) {
            J(i10, U(i10));
        }

        public boolean I0() {
            return this.f61374i;
        }

        void I1(v vVar) {
            int size = vVar.f61447a.size();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                View viewO = vVar.o(i10);
                e0 e0VarB0 = RecyclerView.B0(viewO);
                if (!e0VarB0.shouldIgnore()) {
                    e0VarB0.setIsRecyclable(false);
                    if (e0VarB0.isTmpDetached()) {
                        this.f61367b.removeDetachedView(viewO, false);
                    }
                    m mVar = this.f61367b.Q1;
                    if (mVar != null) {
                        mVar.endAnimation(e0VarB0);
                    }
                    e0VarB0.setIsRecyclable(true);
                    vVar.E(viewO);
                }
            }
            vVar.f();
            if (size > 0) {
                this.f61367b.invalidate();
            }
        }

        public boolean J0() {
            return this.f61375j;
        }

        public void J1(@o0 View view, @o0 v vVar) {
            N1(view);
            vVar.H(view);
        }

        void K(RecyclerView recyclerView) {
            this.f61374i = true;
            b1(recyclerView);
        }

        public boolean K0() {
            RecyclerView recyclerView = this.f61367b;
            return recyclerView != null && recyclerView.isFocused();
        }

        public void K1(int i10, @o0 v vVar) {
            View viewU = U(i10);
            O1(i10);
            vVar.H(viewU);
        }

        void L(RecyclerView recyclerView, v vVar) {
            this.f61374i = false;
            d1(recyclerView, vVar);
        }

        public boolean L1(Runnable runnable) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void M(View view) {
            m mVar = this.f61367b.Q1;
            if (mVar != null) {
                mVar.endAnimation(RecyclerView.B0(view));
            }
        }

        public final boolean M0() {
            return this.f61377l;
        }

        public void M1(@o0 View view) {
            this.f61367b.removeDetachedView(view, false);
        }

        @q0
        public View N(@o0 View view) {
            View viewH0;
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView == null || (viewH0 = recyclerView.h0(view)) == null || this.f61366a.n(viewH0)) {
                return null;
            }
            return viewH0;
        }

        public boolean N0(@o0 v vVar, @o0 a0 a0Var) {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void N1(View view) {
            this.f61366a.p(view);
        }

        @q0
        public View O(int i10) {
            int iV = V();
            for (int i11 = 0; i11 < iV; i11++) {
                View viewU = U(i11);
                e0 e0VarB0 = RecyclerView.B0(viewU);
                if (e0VarB0 != null && e0VarB0.getLayoutPosition() == i10 && !e0VarB0.shouldIgnore() && (this.f61367b.M2.j() || !e0VarB0.isRemoved())) {
                    return viewU;
                }
            }
            return null;
        }

        public boolean O0() {
            return this.f61376k;
        }

        public void O1(int i10) {
            if (U(i10) != null) {
                this.f61366a.q(i10);
            }
        }

        @SuppressLint({"UnknownNullness"})
        public abstract LayoutParams P();

        public boolean P1(@o0 RecyclerView recyclerView, @o0 View view, @o0 Rect rect, boolean z10) {
            return Q1(recyclerView, view, rect, z10, false);
        }

        @SuppressLint({"UnknownNullness"})
        public LayoutParams Q(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public boolean Q0() {
            z zVar = this.f61372g;
            return zVar != null && zVar.i();
        }

        public boolean Q1(@o0 RecyclerView recyclerView, @o0 View view, @o0 Rect rect, boolean z10, boolean z11) {
            int[] iArrY = Y(view, rect);
            int i10 = iArrY[0];
            int i11 = iArrY[1];
            if ((z11 && !L0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
                return true;
            }
            recyclerView.B2(i10, i11);
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public LayoutParams R(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public boolean R0(@o0 View view, boolean z10, boolean z11) {
            boolean z12 = this.f61370e.b(view, 24579) && this.f61371f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public void R1() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int S() {
            return -1;
        }

        public void S0(@o0 View view, int i10, int i11, int i12, int i13) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f61391b;
            view.layout(i10 + rect.left, i11 + rect.top, i12 - rect.right, i13 - rect.bottom);
        }

        public void S1() {
            this.f61373h = true;
        }

        public int T(@o0 View view) {
            return ((LayoutParams) view.getLayoutParams()).f61391b.bottom;
        }

        public void T0(@o0 View view, int i10, int i11, int i12, int i13) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f61391b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        @q0
        public View U(int i10) {
            androidx.recyclerview.widget.g gVar = this.f61366a;
            if (gVar != null) {
                return gVar.f(i10);
            }
            return null;
        }

        public void U0(@o0 View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectJ0 = this.f61367b.J0(view);
            int i12 = rectJ0.left + rectJ0.right + i10;
            int i13 = rectJ0.top + rectJ0.bottom + i11;
            int iW = W(D0(), E0(), t0() + s0() + i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, s());
            int iW2 = W(j0(), k0(), q0() + v0() + i13, ((ViewGroup.MarginLayoutParams) layoutParams).height, t());
            if (g2(view, iW, iW2, layoutParams)) {
                view.measure(iW, iW2);
            }
        }

        @SuppressLint({"UnknownNullness"})
        public int U1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        public int V() {
            androidx.recyclerview.widget.g gVar = this.f61366a;
            if (gVar != null) {
                return gVar.g();
            }
            return 0;
        }

        public void V0(@o0 View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectJ0 = this.f61367b.J0(view);
            int i12 = rectJ0.left + rectJ0.right + i10;
            int i13 = rectJ0.top + rectJ0.bottom + i11;
            int iW = W(D0(), E0(), t0() + s0() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, s());
            int iW2 = W(j0(), k0(), q0() + v0() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) layoutParams).height, t());
            if (g2(view, iW, iW2, layoutParams)) {
                view.measure(iW, iW2);
            }
        }

        public void V1(int i10) {
            boolean z10 = RecyclerView.f61309i3;
        }

        public void W0(int i10, int i11) {
            View viewU = U(i10);
            if (viewU != null) {
                I(i10);
                p(viewU, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f61367b.toString());
            }
        }

        @SuppressLint({"UnknownNullness"})
        public int W1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        public void X0(@u0 int i10) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                recyclerView.q1(i10);
            }
        }

        @Deprecated
        public void X1(boolean z10) {
            this.f61375j = z10;
        }

        public void Y0(@u0 int i10) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                recyclerView.r1(i10);
            }
        }

        void Y1(RecyclerView recyclerView) {
            a2(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public boolean Z() {
            RecyclerView recyclerView = this.f61367b;
            return recyclerView != null && recyclerView.f61340h;
        }

        public void Z0(@q0 h hVar, @q0 h hVar2) {
        }

        public final void Z1(boolean z10) {
            if (z10 != this.f61377l) {
                this.f61377l = z10;
                this.f61378m = 0;
                RecyclerView recyclerView = this.f61367b;
                if (recyclerView != null) {
                    recyclerView.f61331c.Q();
                }
            }
        }

        public int a() {
            RecyclerView recyclerView = this.f61367b;
            h hVarT0 = recyclerView != null ? recyclerView.t0() : null;
            if (hVarT0 != null) {
                return hVarT0.getItemCount();
            }
            return 0;
        }

        public int a0(@o0 v vVar, @o0 a0 a0Var) {
            return -1;
        }

        public boolean a1(@o0 RecyclerView recyclerView, @o0 ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        void a2(int i10, int i11) {
            this.f61382q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f61380o = mode;
            if (mode == 0 && !RecyclerView.f61316p3) {
                this.f61382q = 0;
            }
            this.f61383r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f61381p = mode2;
            if (mode2 != 0 || RecyclerView.f61316p3) {
                return;
            }
            this.f61383r = 0;
        }

        public int b0(@o0 View view) {
            return T(view) + view.getBottom();
        }

        @androidx.annotation.i
        public void b1(RecyclerView recyclerView) {
        }

        public void b2(int i10, int i11) {
            this.f61367b.setMeasuredDimension(i10, i11);
        }

        public void c0(@o0 View view, @o0 Rect rect) {
            RecyclerView.E0(view, rect);
        }

        @Deprecated
        public void c1(RecyclerView recyclerView) {
        }

        public void c2(Rect rect, int i10, int i11) {
            b2(v(i10, t0() + s0() + rect.width(), p0()), v(i11, q0() + v0() + rect.height(), o0()));
        }

        public int d0(@o0 View view) {
            return view.getLeft() - n0(view);
        }

        @androidx.annotation.i
        @SuppressLint({"UnknownNullness"})
        public void d1(RecyclerView recyclerView, v vVar) {
        }

        void d2(int i10, int i11) {
            int iV = V();
            if (iV == 0) {
                this.f61367b.N(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iV; i16++) {
                View viewU = U(i16);
                Rect rect = this.f61367b.f61342j;
                c0(viewU, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f61367b.f61342j.set(i15, i13, i12, i14);
            c2(this.f61367b.f61342j, i10, i11);
        }

        public int e0(@o0 View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f61391b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        @q0
        public View e1(@o0 View view, int i10, @o0 v vVar, @o0 a0 a0Var) {
            return null;
        }

        public void e2(boolean z10) {
            this.f61376k = z10;
        }

        public int f0(@o0 View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f61391b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void f1(@o0 AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f61367b;
            g1(recyclerView.f61331c, recyclerView.M2, accessibilityEvent);
        }

        void f2(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f61367b = null;
                this.f61366a = null;
                this.f61382q = 0;
                this.f61383r = 0;
            } else {
                this.f61367b = recyclerView;
                this.f61366a = recyclerView.f61337f;
                this.f61382q = recyclerView.getWidth();
                this.f61383r = recyclerView.getHeight();
            }
            this.f61380o = 1073741824;
            this.f61381p = 1073741824;
        }

        @SuppressLint({"UnknownNullness"})
        public void g(View view) {
            h(view, -1);
        }

        public int g0(@o0 View view) {
            return y0(view) + view.getRight();
        }

        public void g1(@o0 v vVar, @o0 a0 a0Var, @o0 AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f61367b.canScrollVertically(-1) && !this.f61367b.canScrollHorizontally(-1) && !this.f61367b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            h hVar = this.f61367b.f61345m;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.getItemCount());
            }
        }

        boolean g2(View view, int i10, int i11, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.f61376k && P0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width) && P0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public void h(View view, int i10) {
            l(view, i10, true);
        }

        public int h0(@o0 View view) {
            return view.getTop() - B0(view);
        }

        void h1(androidx.core.view.accessibility.b0 b0Var) {
            RecyclerView recyclerView = this.f61367b;
            i1(recyclerView.f61331c, recyclerView.M2, b0Var);
        }

        boolean h2() {
            return false;
        }

        @q0
        public View i0() {
            View focusedChild;
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f61366a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void i1(@o0 v vVar, @o0 a0 a0Var, @o0 androidx.core.view.accessibility.b0 b0Var) {
            if (this.f61367b.canScrollVertically(-1) || this.f61367b.canScrollHorizontally(-1)) {
                b0Var.a(8192);
                b0Var.Z1(true);
            }
            if (this.f61367b.canScrollVertically(1) || this.f61367b.canScrollHorizontally(1)) {
                b0Var.a(4096);
                b0Var.Z1(true);
            }
            b0Var.m1(b0.f.h(z0(vVar, a0Var), a0(vVar, a0Var), false, 0));
        }

        boolean i2(View view, int i10, int i11, LayoutParams layoutParams) {
            return (this.f61376k && P0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width) && P0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public void j(View view) {
            k(view, -1);
        }

        @u0
        public int j0() {
            return this.f61383r;
        }

        void j1(View view, androidx.core.view.accessibility.b0 b0Var) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0 == null || e0VarB0.isRemoved() || this.f61366a.n(e0VarB0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f61367b;
            k1(recyclerView.f61331c, recyclerView.M2, view, b0Var);
        }

        @SuppressLint({"UnknownNullness"})
        public void j2(RecyclerView recyclerView, a0 a0Var, int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void k(View view, int i10) {
            l(view, i10, false);
        }

        public int k0() {
            return this.f61381p;
        }

        public void k1(@o0 v vVar, @o0 a0 a0Var, @o0 View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
        }

        @SuppressLint({"UnknownNullness"})
        public void k2(z zVar) {
            z zVar2 = this.f61372g;
            if (zVar2 != null && zVar != zVar2 && zVar2.i()) {
                this.f61372g.s();
            }
            this.f61372g = zVar;
            zVar.r(this.f61367b, this);
        }

        public int l0(@o0 View view) {
            return RecyclerView.B0(view).getItemViewType();
        }

        @q0
        public View l1(@o0 View view, int i10) {
            return null;
        }

        public void l2(@o0 View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            e0VarB0.stopIgnoring();
            e0VarB0.resetInternal();
            e0VarB0.addFlags(4);
        }

        public void m(String str) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                recyclerView.z(str);
            }
        }

        public int m0() {
            return y1.e0(this.f61367b);
        }

        public void m1(@o0 RecyclerView recyclerView, int i10, int i11) {
        }

        void m2() {
            z zVar = this.f61372g;
            if (zVar != null) {
                zVar.s();
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void n(String str) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                recyclerView.A(str);
            }
        }

        public int n0(@o0 View view) {
            return ((LayoutParams) view.getLayoutParams()).f61391b.left;
        }

        public void n1(@o0 RecyclerView recyclerView) {
        }

        public boolean n2() {
            return false;
        }

        public void o(@o0 View view) {
            p(view, -1);
        }

        @u0
        public int o0() {
            return y1.j0(this.f61367b);
        }

        public void o1(@o0 RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public void p(@o0 View view, int i10) {
            q(view, i10, (LayoutParams) view.getLayoutParams());
        }

        @u0
        public int p0() {
            return y1.k0(this.f61367b);
        }

        public void p1(@o0 RecyclerView recyclerView, int i10, int i11) {
        }

        public void q(@o0 View view, int i10, LayoutParams layoutParams) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0.isRemoved()) {
                this.f61367b.f61339g.b(e0VarB0);
            } else {
                this.f61367b.f61339g.p(e0VarB0);
            }
            this.f61366a.c(view, i10, layoutParams, e0VarB0.isRemoved());
        }

        @u0
        public int q0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public void q1(@o0 RecyclerView recyclerView, int i10, int i11) {
        }

        public void r(@o0 View view, @o0 Rect rect) {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.J0(view));
            }
        }

        @u0
        public int r0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return y1.o0(recyclerView);
            }
            return 0;
        }

        public void r1(@o0 RecyclerView recyclerView, int i10, int i11, @q0 Object obj) {
        }

        public boolean s() {
            return false;
        }

        @u0
        public int s0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public void s1(v vVar, a0 a0Var) {
        }

        public boolean t() {
            return false;
        }

        @u0
        public int t0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public void t1(a0 a0Var) {
        }

        public boolean u(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        @u0
        public int u0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return y1.p0(recyclerView);
            }
            return 0;
        }

        public void u1(@o0 v vVar, @o0 a0 a0Var, int i10, int i11) {
            this.f61367b.N(i10, i11);
        }

        @u0
        public int v0() {
            RecyclerView recyclerView = this.f61367b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        @Deprecated
        public boolean v1(@o0 RecyclerView recyclerView, @o0 View view, @q0 View view2) {
            return Q0() || recyclerView.i1();
        }

        @SuppressLint({"UnknownNullness"})
        public void w(int i10, int i11, a0 a0Var, c cVar) {
        }

        public int w0(@o0 View view) {
            return ((LayoutParams) view.getLayoutParams()).d();
        }

        public boolean w1(@o0 RecyclerView recyclerView, @o0 a0 a0Var, @o0 View view, @q0 View view2) {
            return v1(recyclerView, view, view2);
        }

        @SuppressLint({"UnknownNullness"})
        public void x(int i10, c cVar) {
        }

        @SuppressLint({"UnknownNullness"})
        public void x1(Parcelable parcelable) {
        }

        public int y(@o0 a0 a0Var) {
            return 0;
        }

        public int y0(@o0 View view) {
            return ((LayoutParams) view.getLayoutParams()).f61391b.right;
        }

        @q0
        public Parcelable y1() {
            return null;
        }

        public int z(@o0 a0 a0Var) {
            return 0;
        }

        public int z0(@o0 v vVar, @o0 a0 a0Var) {
            return -1;
        }

        public void z1(int i10) {
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f61358w || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f61355t) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f61364z) {
                recyclerView2.f61362y = true;
            } else {
                recyclerView2.L();
            }
        }
    }

    public static class a0 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f61396r = 1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f61397s = 2;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final int f61398t = 4;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f61400b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f61411m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f61412n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f61413o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f61414p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f61415q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61399a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61401c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61402d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f61403e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f61404f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f61405g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f61406h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f61407i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f61408j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f61409k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f61410l = false;

        void a(int i10) {
            if ((this.f61403e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f61403e));
        }

        public boolean b() {
            return this.f61405g;
        }

        public <T> T c(int i10) {
            SparseArray<Object> sparseArray = this.f61400b;
            if (sparseArray == null) {
                return null;
            }
            return (T) sparseArray.get(i10);
        }

        public int d() {
            return this.f61406h ? this.f61401c - this.f61402d : this.f61404f;
        }

        public int e() {
            return this.f61414p;
        }

        public int f() {
            return this.f61415q;
        }

        public int g() {
            return this.f61399a;
        }

        public boolean h() {
            return this.f61399a != -1;
        }

        public boolean i() {
            return this.f61408j;
        }

        public boolean j() {
            return this.f61406h;
        }

        void k(h hVar) {
            this.f61403e = 1;
            this.f61404f = hVar.getItemCount();
            this.f61406h = false;
            this.f61407i = false;
            this.f61408j = false;
        }

        public void l(int i10, Object obj) {
            if (this.f61400b == null) {
                this.f61400b = new SparseArray<>();
            }
            this.f61400b.put(i10, obj);
        }

        public void m(int i10) {
            SparseArray<Object> sparseArray = this.f61400b;
            if (sparseArray == null) {
                return;
            }
            sparseArray.remove(i10);
        }

        public boolean n() {
            return this.f61410l;
        }

        public boolean o() {
            return this.f61409k;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
            sb2.append(this.f61399a);
            sb2.append(", mData=");
            sb2.append(this.f61400b);
            sb2.append(", mItemCount=");
            sb2.append(this.f61404f);
            sb2.append(", mIsMeasuring=");
            sb2.append(this.f61408j);
            sb2.append(", mPreviousLayoutItemCount=");
            sb2.append(this.f61401c);
            sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb2.append(this.f61402d);
            sb2.append(", mStructureChanged=");
            sb2.append(this.f61405g);
            sb2.append(", mInPreLayout=");
            sb2.append(this.f61406h);
            sb2.append(", mRunSimpleAnimations=");
            sb2.append(this.f61409k);
            sb2.append(", mRunPredictiveAnimations=");
            return r3.a(sb2, this.f61410l, '}');
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.Q1;
            if (mVar != null) {
                mVar.runPendingAnimations();
            }
            RecyclerView.this.S2 = false;
        }
    }

    static class b0 extends l {
        b0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        @o0
        protected EdgeEffect a(@o0 RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public static abstract class c0 {
        @q0
        public abstract View a(@o0 v vVar, int i10, int i11);
    }

    class d implements l0.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.l0.b
        public void a(e0 e0Var, m.d dVar, m.d dVar2) {
            RecyclerView.this.w(e0Var, dVar, dVar2);
        }

        @Override // androidx.recyclerview.widget.l0.b
        public void b(e0 e0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f61346n.J1(e0Var.itemView, recyclerView.f61331c);
        }

        @Override // androidx.recyclerview.widget.l0.b
        public void c(e0 e0Var, @o0 m.d dVar, @q0 m.d dVar2) {
            RecyclerView.this.f61331c.P(e0Var);
            RecyclerView.this.y(e0Var, dVar, dVar2);
        }

        @Override // androidx.recyclerview.widget.l0.b
        public void d(e0 e0Var, @o0 m.d dVar, @o0 m.d dVar2) {
            e0Var.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.F) {
                if (recyclerView.Q1.animateChange(e0Var, e0Var, dVar, dVar2)) {
                    RecyclerView.this.D1();
                }
            } else if (recyclerView.Q1.animatePersistence(e0Var, dVar, dVar2)) {
                RecyclerView.this.D1();
            }
        }
    }

    class d0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f61418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f61419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f61420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f61421d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f61422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f61423f;

        d0() {
            Interpolator interpolator = RecyclerView.U3;
            this.f61421d = interpolator;
            this.f61422e = false;
            this.f61423f = false;
            this.f61420c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            y1.w1(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.v2(2);
            this.f61419b = 0;
            this.f61418a = 0;
            Interpolator interpolator = this.f61421d;
            Interpolator interpolator2 = RecyclerView.U3;
            if (interpolator != interpolator2) {
                this.f61421d = interpolator2;
                this.f61420c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f61420c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f61422e) {
                this.f61423f = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, @q0 Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.U3;
            }
            if (this.f61421d != interpolator) {
                this.f61421d = interpolator;
                this.f61420c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f61419b = 0;
            this.f61418a = 0;
            RecyclerView.this.v2(2);
            this.f61420c.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f61420c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f61346n == null) {
                f();
                return;
            }
            this.f61423f = false;
            this.f61422e = true;
            recyclerView.L();
            OverScroller overScroller = this.f61420c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i12 = currX - this.f61418a;
                int i13 = currY - this.f61419b;
                this.f61418a = currX;
                this.f61419b = currY;
                int I = RecyclerView.this.I(i12);
                int iK = RecyclerView.this.K(i13);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.Z2;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.a(I, iK, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.Z2;
                    I -= iArr2[0];
                    iK -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.H(I, iK);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f61345m != null) {
                    int[] iArr3 = recyclerView3.Z2;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.c2(I, iK, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.Z2;
                    int i14 = iArr4[0];
                    int i15 = iArr4[1];
                    I -= i14;
                    iK -= i15;
                    z zVar = recyclerView4.f61346n.f61372g;
                    if (zVar != null && !zVar.h() && zVar.i()) {
                        int iD = RecyclerView.this.M2.d();
                        if (iD == 0) {
                            zVar.s();
                        } else if (zVar.f() >= iD) {
                            zVar.q(iD - 1);
                            zVar.k(i14, i15);
                        } else {
                            zVar.k(i14, i15);
                        }
                    }
                    i11 = i15;
                    i10 = i14;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i16 = I;
                int i17 = iK;
                if (!RecyclerView.this.f61352q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.Z2;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.e(i10, i11, i16, i17, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.Z2;
                int i18 = i16 - iArr6[0];
                int i19 = i17 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.X(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i18 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i19 != 0));
                z zVar2 = RecyclerView.this.f61346n.f61372g;
                if ((zVar2 == null || !zVar2.h()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i20 = i18 < 0 ? -currVelocity : i18 > 0 ? currVelocity : 0;
                        if (i19 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i19 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.i(i20, currVelocity);
                    }
                    if (RecyclerView.f61318r3) {
                        RecyclerView.this.L2.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.n nVar = recyclerView7.K2;
                    if (nVar != null) {
                        nVar.f(recyclerView7, i10, i11);
                    }
                }
            }
            z zVar3 = RecyclerView.this.f61346n.f61372g;
            if (zVar3 != null && zVar3.h()) {
                zVar3.k(0, 0);
            }
            this.f61422e = false;
            if (this.f61423f) {
                c();
            } else {
                RecyclerView.this.v2(0);
                RecyclerView.this.b(1);
            }
        }
    }

    class e implements g.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.g.b
        public View a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.g.b
        public void b(View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0 != null) {
                e0VarB0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.g.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.g.b
        public e0 d(View view) {
            return RecyclerView.B0(view);
        }

        @Override // androidx.recyclerview.widget.g.b
        public void e(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.P(view);
        }

        @Override // androidx.recyclerview.widget.g.b
        public void f() {
            int iC = c();
            for (int i10 = 0; i10 < iC; i10++) {
                View viewA = a(i10);
                RecyclerView.this.Q(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.g.b
        public void g(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0 != null) {
                if (!e0VarB0.isTmpDetached() && !e0VarB0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + e0VarB0 + RecyclerView.this.e0());
                }
                if (RecyclerView.f61309i3) {
                    e0VarB0.toString();
                }
                e0VarB0.clearTmpDetachFlag();
            } else if (RecyclerView.f61308h3) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i10 + RecyclerView.this.e0());
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }

        @Override // androidx.recyclerview.widget.g.b
        public void h(int i10) {
            View viewA = a(i10);
            if (viewA != null) {
                e0 e0VarB0 = RecyclerView.B0(viewA);
                if (e0VarB0 != null) {
                    if (e0VarB0.isTmpDetached() && !e0VarB0.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + e0VarB0 + RecyclerView.this.e0());
                    }
                    if (RecyclerView.f61309i3) {
                        e0VarB0.toString();
                    }
                    e0VarB0.addFlags(256);
                }
            } else if (RecyclerView.f61308h3) {
                throw new IllegalArgumentException("No view at offset " + i10 + RecyclerView.this.e0());
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.g.b
        public int i(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.g.b
        public void j(View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0 != null) {
                e0VarB0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.g.b
        public void k(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.Q(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }
    }

    public static abstract class e0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;

        @o0
        public final View itemView;
        h<? extends e0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        e0 mShadowedHolder = null;
        e0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        v mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;

        @m1
        int mPendingAccessibilityState = -1;

        public e0(@o0 View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && y1.R0(this.itemView);
        }

        void flagRemovedAndOffsetPosition(int i10, int i11, boolean z10) {
            addFlags(8);
            offsetPosition(i11, z10);
            this.mPosition = i10;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.u0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        @q0
        public final h<? extends e0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            h hVarT0;
            int iU0;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (hVarT0 = recyclerView.t0()) == null || (iU0 = this.mOwnerRecyclerView.u0(this)) == -1) {
                return -1;
            }
            return hVarT0.findRelativeAdapterPositionIn(this.mBindingAdapter, this, iU0);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        boolean hasAnyOfTheFlags(int i10) {
            return (i10 & this.mFlags) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !y1.R0(this.itemView);
        }

        boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        void offsetPosition(int i10, boolean z10) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z10) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).f61392c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i10 = this.mPendingAccessibilityState;
            if (i10 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i10;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = y1.Z(this.itemView);
            }
            recyclerView.i2(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.i2(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            if (RecyclerView.f61308h3 && isTmpDetached()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.D(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public final void setIsRecyclable(boolean z10) {
            int i10 = this.mIsRecyclableCount;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.mIsRecyclableCount = i11;
            if (i11 < 0) {
                this.mIsRecyclableCount = 0;
                if (RecyclerView.f61308h3) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                toString();
            } else if (!z10 && i11 == 1) {
                this.mFlags |= 16;
            } else if (z10 && i11 == 0) {
                this.mFlags &= -17;
            }
            if (RecyclerView.f61309i3) {
                toString();
            }
        }

        void setScrapContainer(v vVar, boolean z10) {
            this.mScrapContainer = vVar;
            this.mInChangeScrap = z10;
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbA.append(Integer.toHexString(hashCode()));
            sbA.append(" position=");
            sbA.append(this.mPosition);
            sbA.append(" id=");
            sbA.append(this.mItemId);
            sbA.append(", oldPos=");
            sbA.append(this.mOldPosition);
            sbA.append(", pLpos:");
            sbA.append(this.mPreLayoutPosition);
            StringBuilder sb2 = new StringBuilder(sbA.toString());
            if (isScrap()) {
                sb2.append(" scrap ");
                sb2.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb2.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        void unScrap() {
            this.mScrapContainer.P(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    class f implements a.InterfaceC0570a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void a(int i10, int i11) {
            RecyclerView.this.t1(i10, i11);
            RecyclerView.this.P2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void c(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public e0 d(int i10) {
            e0 e0VarR0 = RecyclerView.this.r0(i10, true);
            if (e0VarR0 == null) {
                return null;
            }
            if (!RecyclerView.this.f61337f.n(e0VarR0.itemView)) {
                return e0VarR0;
            }
            boolean z10 = RecyclerView.f61309i3;
            return null;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void e(int i10, int i11) {
            RecyclerView.this.s1(i10, i11);
            RecyclerView.this.P2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void f(int i10, int i11) {
            RecyclerView.this.u1(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.P2 = true;
            recyclerView.M2.f61402d += i11;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void g(int i10, int i11) {
            RecyclerView.this.u1(i10, i11, false);
            RecyclerView.this.P2 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0570a
        public void h(int i10, int i11, Object obj) {
            RecyclerView.this.M2(i10, i11, obj);
            RecyclerView.this.Q2 = true;
        }

        void i(a.b bVar) {
            int i10 = bVar.f61533a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f61346n.m1(recyclerView, bVar.f61534b, bVar.f61536d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f61346n.p1(recyclerView2, bVar.f61534b, bVar.f61536d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f61346n.r1(recyclerView3, bVar.f61534b, bVar.f61536d, bVar.f61535c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f61346n.o1(recyclerView4, bVar.f61534b, bVar.f61536d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f61427a;

        static {
            int[] iArr = new int[h.a.values().length];
            f61427a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61427a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class h<VH extends e0> {
        private final i mObservable = new i();
        private boolean mHasStableIds = false;
        private a mStateRestorationPolicy = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(@o0 VH vh, int i10) {
            boolean z10 = vh.mBindingAdapter == null;
            if (z10) {
                vh.mPosition = i10;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i10);
                }
                vh.setFlags(1, 519);
                androidx.core.os.q0.b("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            if (RecyclerView.f61308h3) {
                if (vh.itemView.getParent() == null && y1.T0(vh.itemView) != vh.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vh.isTmpDetached() + ", attached to window: " + vh.itemView.isAttachedToWindow() + ", holder: " + vh);
                }
                if (vh.itemView.getParent() == null && y1.T0(vh.itemView)) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vh);
                }
            }
            onBindViewHolder(vh, i10, vh.getUnmodifiedPayloads());
            if (z10) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).f61392c = true;
                }
                androidx.core.os.q0.d();
            }
        }

        boolean canRestoreState() {
            int i10 = g.f61427a[this.mStateRestorationPolicy.ordinal()];
            if (i10 != 1) {
                return i10 != 2 || getItemCount() > 0;
            }
            return false;
        }

        @o0
        public final VH createViewHolder(@o0 ViewGroup viewGroup, int i10) {
            try {
                androidx.core.os.q0.b("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i10);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i10;
                Trace.endSection();
                return vh;
            } catch (Throwable th) {
                androidx.core.os.q0.d();
                throw th;
            }
        }

        public int findRelativeAdapterPositionIn(@o0 h<? extends e0> hVar, @o0 e0 e0Var, int i10) {
            if (hVar == this) {
                return i10;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i10) {
            return -1L;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        @o0
        public final a getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i10) {
            this.mObservable.d(i10, 1);
        }

        public final void notifyItemInserted(int i10) {
            this.mObservable.f(i10, 1);
        }

        public final void notifyItemMoved(int i10, int i11) {
            this.mObservable.c(i10, i11);
        }

        public final void notifyItemRangeChanged(int i10, int i11) {
            this.mObservable.d(i10, i11);
        }

        public final void notifyItemRangeInserted(int i10, int i11) {
            this.mObservable.f(i10, i11);
        }

        public final void notifyItemRangeRemoved(int i10, int i11) {
            this.mObservable.g(i10, i11);
        }

        public final void notifyItemRemoved(int i10) {
            this.mObservable.g(i10, 1);
        }

        public void onAttachedToRecyclerView(@o0 RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(@o0 VH vh, int i10);

        public void onBindViewHolder(@o0 VH vh, int i10, @o0 List<Object> list) {
            onBindViewHolder(vh, i10);
        }

        @o0
        public abstract VH onCreateViewHolder(@o0 ViewGroup viewGroup, int i10);

        public void onDetachedFromRecyclerView(@o0 RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(@o0 VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(@o0 VH vh) {
        }

        public void onViewDetachedFromWindow(@o0 VH vh) {
        }

        public void onViewRecycled(@o0 VH vh) {
        }

        public void registerAdapterDataObserver(@o0 j jVar) {
            this.mObservable.registerObserver(jVar);
        }

        public void setHasStableIds(boolean z10) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z10;
        }

        public void setStateRestorationPolicy(@o0 a aVar) {
            this.mStateRestorationPolicy = aVar;
            this.mObservable.h();
        }

        public void unregisterAdapterDataObserver(@o0 j jVar) {
            this.mObservable.unregisterObserver(jVar);
        }

        public final void notifyItemChanged(int i10, @q0 Object obj) {
            this.mObservable.e(i10, 1, obj);
        }

        public final void notifyItemRangeChanged(int i10, int i11, @q0 Object obj) {
            this.mObservable.e(i10, i11, obj);
        }
    }

    static class i extends Observable<j> {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i10, i11, 1);
            }
        }

        public void d(int i10, int i11) {
            e(i10, i11, null);
        }

        public void e(int i10, int i11, @q0 Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i10, i11, obj);
            }
        }

        public void f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i10, i11);
            }
        }

        public void g(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i10, i11);
            }
        }

        public void h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).g();
            }
        }
    }

    public static abstract class j {
        public void a() {
        }

        public void b(int i10, int i11) {
        }

        public void c(int i10, int i11, @q0 Object obj) {
            b(i10, i11);
        }

        public void d(int i10, int i11) {
        }

        public void e(int i10, int i11, int i12) {
        }

        public void f(int i10, int i11) {
        }

        public void g() {
        }
    }

    public interface k {
        int a(int i10, int i11);
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f61428a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f61429b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f61430c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f61431d = 3;

        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @o0
        protected EdgeEffect a(@o0 RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class m {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private c mListener = null;
        private ArrayList<b> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public interface b {
            void a();
        }

        interface c {
            void a(@o0 e0 e0Var);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f61432a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f61433b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f61434c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f61435d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f61436e;

            @o0
            public d a(@o0 e0 e0Var) {
                return b(e0Var, 0);
            }

            @o0
            public d b(@o0 e0 e0Var, int i10) {
                View view = e0Var.itemView;
                this.f61432a = view.getLeft();
                this.f61433b = view.getTop();
                this.f61434c = view.getRight();
                this.f61435d = view.getBottom();
                return this;
            }
        }

        static int buildAdapterChangeFlagsForAnimations(e0 e0Var) {
            int i10 = e0Var.mFlags;
            int i11 = i10 & 14;
            if (e0Var.isInvalid()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int oldPosition = e0Var.getOldPosition();
                int absoluteAdapterPosition = e0Var.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        public abstract boolean animateAppearance(@o0 e0 e0Var, @q0 d dVar, @o0 d dVar2);

        public abstract boolean animateChange(@o0 e0 e0Var, @o0 e0 e0Var2, @o0 d dVar, @o0 d dVar2);

        public abstract boolean animateDisappearance(@o0 e0 e0Var, @o0 d dVar, @q0 d dVar2);

        public abstract boolean animatePersistence(@o0 e0 e0Var, @o0 d dVar, @o0 d dVar2);

        public boolean canReuseUpdatedViewHolder(@o0 e0 e0Var) {
            return true;
        }

        public final void dispatchAnimationFinished(@o0 e0 e0Var) {
            onAnimationFinished(e0Var);
            c cVar = this.mListener;
            if (cVar != null) {
                cVar.a(e0Var);
            }
        }

        public final void dispatchAnimationStarted(@o0 e0 e0Var) {
            onAnimationStarted(e0Var);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.mFinishedListeners.get(i10).a();
            }
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(@o0 e0 e0Var);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(@q0 b bVar) {
            boolean zIsRunning = isRunning();
            if (bVar != null) {
                if (!zIsRunning) {
                    bVar.a();
                    return zIsRunning;
                }
                this.mFinishedListeners.add(bVar);
            }
            return zIsRunning;
        }

        @o0
        public d obtainHolderInfo() {
            return new d();
        }

        public void onAnimationFinished(@o0 e0 e0Var) {
        }

        public void onAnimationStarted(@o0 e0 e0Var) {
        }

        @o0
        public d recordPostLayoutInformation(@o0 a0 a0Var, @o0 e0 e0Var) {
            return obtainHolderInfo().a(e0Var);
        }

        @o0
        public d recordPreLayoutInformation(@o0 a0 a0Var, @o0 e0 e0Var, int i10, @o0 List<Object> list) {
            return obtainHolderInfo().a(e0Var);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j10) {
            this.mAddDuration = j10;
        }

        public void setChangeDuration(long j10) {
            this.mChangeDuration = j10;
        }

        void setListener(c cVar) {
            this.mListener = cVar;
        }

        public void setMoveDuration(long j10) {
            this.mMoveDuration = j10;
        }

        public void setRemoveDuration(long j10) {
            this.mRemoveDuration = j10;
        }

        public boolean canReuseUpdatedViewHolder(@o0 e0 e0Var, @o0 List<Object> list) {
            return canReuseUpdatedViewHolder(e0Var);
        }
    }

    private class n implements m.c {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.c
        public void a(e0 e0Var) {
            e0Var.setIsRecyclable(true);
            if (e0Var.mShadowedHolder != null && e0Var.mShadowingHolder == null) {
                e0Var.mShadowedHolder = null;
            }
            e0Var.mShadowingHolder = null;
            if (e0Var.shouldBeKeptAsChild() || RecyclerView.this.O1(e0Var.itemView) || !e0Var.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(e0Var.itemView, false);
        }
    }

    public static abstract class o {
        @Deprecated
        public void getItemOffsets(@o0 Rect rect, int i10, @o0 RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(@o0 Canvas canvas, @o0 RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(@o0 Canvas canvas, @o0 RecyclerView recyclerView) {
        }

        public void getItemOffsets(@o0 Rect rect, @o0 View view, @o0 RecyclerView recyclerView, @o0 a0 a0Var) {
            getItemOffsets(rect, ((LayoutParams) view.getLayoutParams()).d(), recyclerView);
        }

        public void onDraw(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 a0 a0Var) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 a0 a0Var) {
            onDrawOver(canvas, recyclerView);
        }
    }

    public interface p {
        void b(@o0 View view);

        void d(@o0 View view);
    }

    public static abstract class q {
        public abstract boolean a(int i10, int i11);
    }

    public interface r {
        void a(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent);

        boolean c(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent);

        void e(boolean z10);
    }

    public static abstract class s {
        public void onScrollStateChanged(@o0 RecyclerView recyclerView, int i10) {
        }

        public void onScrolled(@o0 RecyclerView recyclerView, int i10, int i11) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface t {
    }

    public static class u {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f61438d = 5;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f61439a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61440b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<h<?>> f61441c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<e0> f61442a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f61443b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f61444c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f61445d = 0;

            a() {
            }
        }

        private a j(int i10) {
            a aVar = this.f61439a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f61439a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f61440b++;
        }

        void b(@o0 h<?> hVar) {
            this.f61441c.add(hVar);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f61439a.size(); i10++) {
                a aVarValueAt = this.f61439a.valueAt(i10);
                ArrayList<e0> arrayList = aVarValueAt.f61442a;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    e0 e0Var = arrayList.get(i11);
                    i11++;
                    androidx.customview.poolingcontainer.a.b(e0Var.itemView);
                }
                aVarValueAt.f61442a.clear();
            }
        }

        void d() {
            this.f61440b--;
        }

        void e(@o0 h<?> hVar, boolean z10) {
            this.f61441c.remove(hVar);
            if (this.f61441c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f61439a.size(); i10++) {
                SparseArray<a> sparseArray = this.f61439a;
                ArrayList<e0> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f61442a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    androidx.customview.poolingcontainer.a.b(arrayList.get(i11).itemView);
                }
            }
        }

        void f(int i10, long j10) {
            a aVarJ = j(i10);
            aVarJ.f61445d = m(aVarJ.f61445d, j10);
        }

        void g(int i10, long j10) {
            a aVarJ = j(i10);
            aVarJ.f61444c = m(aVarJ.f61444c, j10);
        }

        @q0
        public e0 h(int i10) {
            a aVar = this.f61439a.get(i10);
            if (aVar == null || aVar.f61442a.isEmpty()) {
                return null;
            }
            ArrayList<e0> arrayList = aVar.f61442a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        public int i(int i10) {
            return j(i10).f61442a.size();
        }

        void k(h<?> hVar, h<?> hVar2, boolean z10) {
            if (hVar != null) {
                d();
            }
            if (!z10 && this.f61440b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void l(e0 e0Var) {
            int itemViewType = e0Var.getItemViewType();
            ArrayList<e0> arrayList = j(itemViewType).f61442a;
            if (this.f61439a.get(itemViewType).f61443b <= arrayList.size()) {
                androidx.customview.poolingcontainer.a.b(e0Var.itemView);
            } else {
                if (RecyclerView.f61308h3 && arrayList.contains(e0Var)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                e0Var.resetInternal();
                arrayList.add(e0Var);
            }
        }

        long m(long j10, long j11) {
            if (j10 == 0) {
                return j11;
            }
            return (j11 / 4) + ((j10 / 4) * 3);
        }

        public void n(int i10, int i11) {
            a aVarJ = j(i10);
            aVarJ.f61443b = i11;
            ArrayList<e0> arrayList = aVarJ.f61442a;
            while (arrayList.size() > i11) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        int o() {
            int size = 0;
            for (int i10 = 0; i10 < this.f61439a.size(); i10++) {
                ArrayList<e0> arrayList = this.f61439a.valueAt(i10).f61442a;
                if (arrayList != null) {
                    size = arrayList.size() + size;
                }
            }
            return size;
        }

        boolean p(int i10, long j10, long j11) {
            long j12 = j(i10).f61445d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean q(int i10, long j10, long j11) {
            long j12 = j(i10).f61444c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    public final class v {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f61446j = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<e0> f61447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<e0> f61448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<e0> f61449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<e0> f61450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f61451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f61452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        u f61453g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c0 f61454h;

        public v() {
            ArrayList<e0> arrayList = new ArrayList<>();
            this.f61447a = arrayList;
            this.f61448b = null;
            this.f61449c = new ArrayList<>();
            this.f61450d = Collections.unmodifiableList(arrayList);
            this.f61451e = 2;
            this.f61452f = 2;
        }

        private void C(h<?> hVar) {
            D(hVar, false);
        }

        private void D(h<?> hVar, boolean z10) {
            u uVar = this.f61453g;
            if (uVar != null) {
                uVar.e(hVar, z10);
            }
        }

        private boolean N(@o0 e0 e0Var, int i10, int i11, long j10) {
            e0Var.mBindingAdapter = null;
            e0Var.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = e0Var.getItemViewType();
            long jP0 = RecyclerView.this.P0();
            boolean z10 = false;
            if (j10 != Long.MAX_VALUE && !this.f61453g.p(itemViewType, jP0, j10)) {
                return false;
            }
            if (e0Var.isTmpDetached()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(e0Var.itemView, recyclerView.getChildCount(), e0Var.itemView.getLayoutParams());
                z10 = true;
            }
            RecyclerView.this.f61345m.bindViewHolder(e0Var, i10);
            if (z10) {
                RecyclerView.this.detachViewFromParent(e0Var.itemView);
            }
            this.f61453g.f(e0Var.getItemViewType(), RecyclerView.this.P0() - jP0);
            b(e0Var);
            if (RecyclerView.this.M2.j()) {
                e0Var.mPreLayoutPosition = i11;
            }
            return true;
        }

        private void b(e0 e0Var) {
            if (RecyclerView.this.g1()) {
                View view = e0Var.itemView;
                if (y1.Z(view) == 0) {
                    view.setImportantForAccessibility(1);
                }
                androidx.recyclerview.widget.b0 b0Var = RecyclerView.this.T2;
                if (b0Var == null) {
                    return;
                }
                androidx.core.view.a aVarA = b0Var.a();
                if (aVarA != null) {
                    ((b0.a) aVarA).b(view);
                }
                y1.I1(view, aVarA);
            }
        }

        private void r(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    r((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void s(e0 e0Var) {
            View view = e0Var.itemView;
            if (view instanceof ViewGroup) {
                r((ViewGroup) view, false);
            }
        }

        private void v() {
            if (this.f61453g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f61345m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f61453g.b(RecyclerView.this.f61345m);
            }
        }

        void A() {
            v();
        }

        void B() {
            for (int i10 = 0; i10 < this.f61449c.size(); i10++) {
                androidx.customview.poolingcontainer.a.b(this.f61449c.get(i10).itemView);
            }
            D(RecyclerView.this.f61345m, false);
        }

        void E(View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            e0VarB0.mScrapContainer = null;
            e0VarB0.mInChangeScrap = false;
            e0VarB0.clearReturnedFromScrapFlag();
            I(e0VarB0);
        }

        void F() {
            for (int size = this.f61449c.size() - 1; size >= 0; size--) {
                G(size);
            }
            this.f61449c.clear();
            if (RecyclerView.f61318r3) {
                RecyclerView.this.L2.b();
            }
        }

        void G(int i10) {
            boolean z10 = RecyclerView.f61309i3;
            e0 e0Var = this.f61449c.get(i10);
            if (RecyclerView.f61309i3) {
                Objects.toString(e0Var);
            }
            a(e0Var, true);
            this.f61449c.remove(i10);
        }

        public void H(@o0 View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (e0VarB0.isScrap()) {
                e0VarB0.unScrap();
            } else if (e0VarB0.wasReturnedFromScrap()) {
                e0VarB0.clearReturnedFromScrapFlag();
            }
            I(e0VarB0);
            if (RecyclerView.this.Q1 == null || e0VarB0.isRecyclable()) {
                return;
            }
            RecyclerView.this.Q1.endAnimation(e0VarB0);
        }

        void I(e0 e0Var) {
            boolean z10;
            boolean z11 = true;
            if (e0Var.isScrap() || e0Var.itemView.getParent() != null) {
                StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(e0Var.isScrap());
                sb2.append(" isAttached:");
                sb2.append(e0Var.itemView.getParent() != null);
                sb2.append(RecyclerView.this.e0());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (e0Var.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + e0Var + RecyclerView.this.e0());
            }
            if (e0Var.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.e0());
            }
            boolean zDoesTransientStatePreventRecycling = e0Var.doesTransientStatePreventRecycling();
            h hVar = RecyclerView.this.f61345m;
            boolean z12 = hVar != null && zDoesTransientStatePreventRecycling && hVar.onFailedToRecycleView(e0Var);
            if (RecyclerView.f61308h3 && this.f61449c.contains(e0Var)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + e0Var + RecyclerView.this.e0());
            }
            if (z12 || e0Var.isRecyclable()) {
                if (this.f61452f <= 0 || e0Var.hasAnyOfTheFlags(526)) {
                    z10 = false;
                } else {
                    int size = this.f61449c.size();
                    if (size >= this.f61452f && size > 0) {
                        G(0);
                        size--;
                    }
                    if (RecyclerView.f61318r3 && size > 0 && !RecyclerView.this.L2.d(e0Var.mPosition)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.L2.d(this.f61449c.get(i10).mPosition)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f61449c.add(size, e0Var);
                    z10 = true;
                }
                if (z10) {
                    z11 = false;
                } else {
                    a(e0Var, true);
                }
                z = z10;
            } else {
                if (RecyclerView.f61309i3) {
                    RecyclerView.this.e0();
                }
                z11 = false;
            }
            RecyclerView.this.f61339g.q(e0Var);
            if (z || z11 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            androidx.customview.poolingcontainer.a.b(e0Var.itemView);
            e0Var.mBindingAdapter = null;
            e0Var.mOwnerRecyclerView = null;
        }

        void J(View view) {
            e0 e0VarB0 = RecyclerView.B0(view);
            if (!e0VarB0.hasAnyOfTheFlags(12) && e0VarB0.isUpdated() && !RecyclerView.this.B(e0VarB0)) {
                if (this.f61448b == null) {
                    this.f61448b = new ArrayList<>();
                }
                e0VarB0.setScrapContainer(this, true);
                this.f61448b.add(e0VarB0);
                return;
            }
            if (!e0VarB0.isInvalid() || e0VarB0.isRemoved() || RecyclerView.this.f61345m.hasStableIds()) {
                e0VarB0.setScrapContainer(this, false);
                this.f61447a.add(e0VarB0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.e0());
            }
        }

        void K(u uVar) {
            D(RecyclerView.this.f61345m, false);
            u uVar2 = this.f61453g;
            if (uVar2 != null) {
                uVar2.d();
            }
            this.f61453g = uVar;
            if (uVar != null && RecyclerView.this.t0() != null) {
                this.f61453g.a();
            }
            v();
        }

        void L(c0 c0Var) {
            this.f61454h = c0Var;
        }

        public void M(int i10) {
            this.f61451e = i10;
            Q();
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0236 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0239  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01b9  */
        @q0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        e0 O(int i10, boolean z10, long j10) {
            e0 e0VarCreateViewHolder;
            boolean z11;
            e0 e0Var;
            boolean z12;
            boolean zN;
            ViewGroup.LayoutParams layoutParams;
            LayoutParams layoutParams2;
            RecyclerView recyclerViewL0;
            c0 c0Var;
            View viewA;
            if (i10 < 0 || i10 >= RecyclerView.this.M2.d()) {
                StringBuilder sbA = i1.a("Invalid item position ", i10, "(", i10, "). Item count:");
                sbA.append(RecyclerView.this.M2.d());
                sbA.append(RecyclerView.this.e0());
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            if (RecyclerView.this.M2.j()) {
                e0VarCreateViewHolder = i(i10);
                if (e0VarCreateViewHolder != null) {
                    z11 = true;
                }
                if (e0VarCreateViewHolder == null && (e0VarCreateViewHolder = n(i10, z10)) != null) {
                    if (R(e0VarCreateViewHolder)) {
                        if (!z10) {
                            e0VarCreateViewHolder.addFlags(4);
                            if (e0VarCreateViewHolder.isScrap()) {
                                RecyclerView.this.removeDetachedView(e0VarCreateViewHolder.itemView, false);
                                e0VarCreateViewHolder.unScrap();
                            } else if (e0VarCreateViewHolder.wasReturnedFromScrap()) {
                                e0VarCreateViewHolder.clearReturnedFromScrapFlag();
                            }
                            I(e0VarCreateViewHolder);
                        }
                        e0VarCreateViewHolder = null;
                    } else {
                        z11 = true;
                    }
                }
                if (e0VarCreateViewHolder == null) {
                    int iO = RecyclerView.this.f61335e.o(i10, 0);
                    if (iO < 0 || iO >= RecyclerView.this.f61345m.getItemCount()) {
                        StringBuilder sbA2 = i1.a("Inconsistency detected. Invalid item position ", i10, "(offset:", iO, ").state:");
                        sbA2.append(RecyclerView.this.M2.d());
                        sbA2.append(RecyclerView.this.e0());
                        throw new IndexOutOfBoundsException(sbA2.toString());
                    }
                    int itemViewType = RecyclerView.this.f61345m.getItemViewType(iO);
                    if (RecyclerView.this.f61345m.hasStableIds() && (e0VarCreateViewHolder = m(RecyclerView.this.f61345m.getItemId(iO), itemViewType, z10)) != null) {
                        e0VarCreateViewHolder.mPosition = iO;
                        z11 = true;
                    }
                    if (e0VarCreateViewHolder == null && (c0Var = this.f61454h) != null && (viewA = c0Var.a(this, i10, itemViewType)) != null) {
                        e0VarCreateViewHolder = RecyclerView.this.A0(viewA);
                        if (e0VarCreateViewHolder == null) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.e0());
                        }
                        if (e0VarCreateViewHolder.shouldIgnore()) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.e0());
                        }
                    }
                    if (e0VarCreateViewHolder == null) {
                        boolean z13 = RecyclerView.f61309i3;
                        e0 e0VarH = j().h(itemViewType);
                        if (e0VarH != null) {
                            e0VarH.resetInternal();
                            if (RecyclerView.f61315o3) {
                                s(e0VarH);
                            }
                        }
                        e0VarCreateViewHolder = e0VarH;
                    }
                    if (e0VarCreateViewHolder == null) {
                        long jP0 = RecyclerView.this.P0();
                        if (j10 != Long.MAX_VALUE && !this.f61453g.q(itemViewType, jP0, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        e0VarCreateViewHolder = recyclerView.f61345m.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.f61318r3 && (recyclerViewL0 = RecyclerView.l0(e0VarCreateViewHolder.itemView)) != null) {
                            e0VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewL0);
                        }
                        this.f61453g.g(itemViewType, RecyclerView.this.P0() - jP0);
                        boolean z14 = RecyclerView.f61309i3;
                    }
                }
                e0Var = e0VarCreateViewHolder;
                z12 = z11;
                if (z12 && !RecyclerView.this.M2.j() && e0Var.hasAnyOfTheFlags(8192)) {
                    e0Var.setFlags(0, 8192);
                    if (RecyclerView.this.M2.f61409k) {
                        int iBuildAdapterChangeFlagsForAnimations = m.buildAdapterChangeFlagsForAnimations(e0Var) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.I1(e0Var, recyclerView2.Q1.recordPreLayoutInformation(recyclerView2.M2, e0Var, iBuildAdapterChangeFlagsForAnimations, e0Var.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.M2.j() || !e0Var.isBound()) {
                    if (e0Var.isBound() || e0Var.needsUpdate() || e0Var.isInvalid()) {
                        if (!RecyclerView.f61308h3 && e0Var.isRemoved()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + e0Var + RecyclerView.this.e0());
                        }
                        zN = N(e0Var, RecyclerView.this.f61335e.o(i10, 0), i10, j10);
                    }
                    layoutParams = e0Var.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                        e0Var.itemView.setLayoutParams(layoutParams2);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        layoutParams2 = (LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                        e0Var.itemView.setLayoutParams(layoutParams2);
                    }
                    layoutParams2.f61390a = e0Var;
                    layoutParams2.f61393d = z12 && zN;
                    return e0Var;
                }
                e0Var.mPreLayoutPosition = i10;
                zN = false;
                layoutParams = e0Var.itemView.getLayoutParams();
                if (layoutParams == null) {
                }
                layoutParams2.f61390a = e0Var;
                layoutParams2.f61393d = z12 && zN;
                return e0Var;
            }
            e0VarCreateViewHolder = null;
            z11 = false;
            if (e0VarCreateViewHolder == null) {
                if (R(e0VarCreateViewHolder)) {
                }
            }
            if (e0VarCreateViewHolder == null) {
            }
            e0Var = e0VarCreateViewHolder;
            z12 = z11;
            if (z12) {
                e0Var.setFlags(0, 8192);
                if (RecyclerView.this.M2.f61409k) {
                }
            }
            if (RecyclerView.this.M2.j()) {
                if (e0Var.isBound()) {
                }
                if (!RecyclerView.f61308h3) {
                }
                zN = N(e0Var, RecyclerView.this.f61335e.o(i10, 0), i10, j10);
            }
            layoutParams = e0Var.itemView.getLayoutParams();
            if (layoutParams == null) {
            }
            layoutParams2.f61390a = e0Var;
            layoutParams2.f61393d = z12 && zN;
            return e0Var;
        }

        void P(e0 e0Var) {
            if (e0Var.mInChangeScrap) {
                this.f61448b.remove(e0Var);
            } else {
                this.f61447a.remove(e0Var);
            }
            e0Var.mScrapContainer = null;
            e0Var.mInChangeScrap = false;
            e0Var.clearReturnedFromScrapFlag();
        }

        void Q() {
            LayoutManager layoutManager = RecyclerView.this.f61346n;
            this.f61452f = this.f61451e + (layoutManager != null ? layoutManager.f61378m : 0);
            for (int size = this.f61449c.size() - 1; size >= 0 && this.f61449c.size() > this.f61452f; size--) {
                G(size);
            }
        }

        boolean R(e0 e0Var) {
            if (e0Var.isRemoved()) {
                if (!RecyclerView.f61308h3 || RecyclerView.this.M2.j()) {
                    return RecyclerView.this.M2.j();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.e0());
            }
            int i10 = e0Var.mPosition;
            if (i10 < 0 || i10 >= RecyclerView.this.f61345m.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + e0Var + RecyclerView.this.e0());
            }
            if (RecyclerView.this.M2.j() || RecyclerView.this.f61345m.getItemViewType(e0Var.mPosition) == e0Var.getItemViewType()) {
                return !RecyclerView.this.f61345m.hasStableIds() || e0Var.getItemId() == RecyclerView.this.f61345m.getItemId(e0Var.mPosition);
            }
            return false;
        }

        void S(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f61449c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f61449c.get(size);
                if (e0Var != null && (i12 = e0Var.mPosition) >= i10 && i12 < i13) {
                    e0Var.addFlags(2);
                    G(size);
                }
            }
        }

        void a(@o0 e0 e0Var, boolean z10) {
            RecyclerView.D(e0Var);
            View view = e0Var.itemView;
            androidx.recyclerview.widget.b0 b0Var = RecyclerView.this.T2;
            if (b0Var != null) {
                androidx.core.view.a aVarA = b0Var.a();
                y1.I1(view, aVarA != null ? ((b0.a) aVarA).a(view) : null);
            }
            if (z10) {
                h(e0Var);
            }
            e0Var.mBindingAdapter = null;
            e0Var.mOwnerRecyclerView = null;
            j().l(e0Var);
        }

        public void c(@o0 View view, int i10) {
            LayoutParams layoutParams;
            e0 e0VarB0 = RecyclerView.B0(view);
            if (e0VarB0 == null) {
                throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + RecyclerView.this.e0());
            }
            int iO = RecyclerView.this.f61335e.o(i10, 0);
            if (iO < 0 || iO >= RecyclerView.this.f61345m.getItemCount()) {
                StringBuilder sbA = i1.a("Inconsistency detected. Invalid item position ", i10, "(offset:", iO, ").state:");
                sbA.append(RecyclerView.this.M2.d());
                sbA.append(RecyclerView.this.e0());
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            N(e0VarB0, iO, i10, Long.MAX_VALUE);
            ViewGroup.LayoutParams layoutParams2 = e0VarB0.itemView.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                e0VarB0.itemView.setLayoutParams(layoutParams);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams2)) {
                layoutParams = (LayoutParams) layoutParams2;
            } else {
                layoutParams = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams2);
                e0VarB0.itemView.setLayoutParams(layoutParams);
            }
            layoutParams.f61392c = true;
            layoutParams.f61390a = e0VarB0;
            layoutParams.f61393d = e0VarB0.itemView.getParent() == null;
        }

        public void d() {
            this.f61447a.clear();
            F();
        }

        void e() {
            int size = this.f61449c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f61449c.get(i10).clearOldPosition();
            }
            int size2 = this.f61447a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f61447a.get(i11).clearOldPosition();
            }
            ArrayList<e0> arrayList = this.f61448b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f61448b.get(i12).clearOldPosition();
                }
            }
        }

        void f() {
            this.f61447a.clear();
            ArrayList<e0> arrayList = this.f61448b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int g(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.M2.d()) {
                return !RecyclerView.this.M2.j() ? i10 : RecyclerView.this.f61335e.o(i10, 0);
            }
            StringBuilder sbA = o3.a("invalid position ", i10, ". State item count is ");
            sbA.append(RecyclerView.this.M2.d());
            sbA.append(RecyclerView.this.e0());
            throw new IndexOutOfBoundsException(sbA.toString());
        }

        void h(@o0 e0 e0Var) {
            w wVar = RecyclerView.this.f61347o;
            if (wVar != null) {
                wVar.a(e0Var);
            }
            int size = RecyclerView.this.f61348p.size();
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.this.f61348p.get(i10).a(e0Var);
            }
            h hVar = RecyclerView.this.f61345m;
            if (hVar != null) {
                hVar.onViewRecycled(e0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.M2 != null) {
                recyclerView.f61339g.q(e0Var);
            }
            if (RecyclerView.f61309i3) {
                Objects.toString(e0Var);
            }
        }

        e0 i(int i10) {
            int size;
            int iO;
            ArrayList<e0> arrayList = this.f61448b;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            for (int i11 = 0; i11 < size; i11++) {
                e0 e0Var = this.f61448b.get(i11);
                if (!e0Var.wasReturnedFromScrap() && e0Var.getLayoutPosition() == i10) {
                    e0Var.addFlags(32);
                    return e0Var;
                }
            }
            if (!RecyclerView.this.f61345m.hasStableIds() || (iO = RecyclerView.this.f61335e.o(i10, 0)) <= 0 || iO >= RecyclerView.this.f61345m.getItemCount()) {
                return null;
            }
            long itemId = RecyclerView.this.f61345m.getItemId(iO);
            for (int i12 = 0; i12 < size; i12++) {
                e0 e0Var2 = this.f61448b.get(i12);
                if (!e0Var2.wasReturnedFromScrap() && e0Var2.getItemId() == itemId) {
                    e0Var2.addFlags(32);
                    return e0Var2;
                }
            }
            return null;
        }

        u j() {
            if (this.f61453g == null) {
                this.f61453g = new u();
                v();
            }
            return this.f61453g;
        }

        int k() {
            return this.f61447a.size();
        }

        @o0
        public List<e0> l() {
            return this.f61450d;
        }

        e0 m(long j10, int i10, boolean z10) {
            for (int size = this.f61447a.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f61447a.get(size);
                if (e0Var.getItemId() == j10 && !e0Var.wasReturnedFromScrap()) {
                    if (i10 == e0Var.getItemViewType()) {
                        e0Var.addFlags(32);
                        if (e0Var.isRemoved() && !RecyclerView.this.M2.j()) {
                            e0Var.setFlags(2, 14);
                        }
                        return e0Var;
                    }
                    if (!z10) {
                        this.f61447a.remove(size);
                        RecyclerView.this.removeDetachedView(e0Var.itemView, false);
                        E(e0Var.itemView);
                    }
                }
            }
            int size2 = this.f61449c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                e0 e0Var2 = this.f61449c.get(size2);
                if (e0Var2.getItemId() == j10 && !e0Var2.isAttachedToTransitionOverlay()) {
                    if (i10 == e0Var2.getItemViewType()) {
                        if (!z10) {
                            this.f61449c.remove(size2);
                        }
                        return e0Var2;
                    }
                    if (!z10) {
                        G(size2);
                        return null;
                    }
                }
            }
        }

        e0 n(int i10, boolean z10) {
            View viewE;
            int size = this.f61447a.size();
            for (int i11 = 0; i11 < size; i11++) {
                e0 e0Var = this.f61447a.get(i11);
                if (!e0Var.wasReturnedFromScrap() && e0Var.getLayoutPosition() == i10 && !e0Var.isInvalid() && (RecyclerView.this.M2.f61406h || !e0Var.isRemoved())) {
                    e0Var.addFlags(32);
                    return e0Var;
                }
            }
            if (!z10 && (viewE = RecyclerView.this.f61337f.e(i10)) != null) {
                e0 e0VarB0 = RecyclerView.B0(viewE);
                RecyclerView.this.f61337f.s(viewE);
                int iM = RecyclerView.this.f61337f.m(viewE);
                if (iM != -1) {
                    RecyclerView.this.f61337f.d(iM);
                    J(viewE);
                    e0VarB0.addFlags(8224);
                    return e0VarB0;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + e0VarB0 + RecyclerView.this.e0());
            }
            int size2 = this.f61449c.size();
            for (int i12 = 0; i12 < size2; i12++) {
                e0 e0Var2 = this.f61449c.get(i12);
                if (!e0Var2.isInvalid() && e0Var2.getLayoutPosition() == i10 && !e0Var2.isAttachedToTransitionOverlay()) {
                    if (!z10) {
                        this.f61449c.remove(i12);
                    }
                    if (RecyclerView.f61309i3) {
                        e0Var2.toString();
                    }
                    return e0Var2;
                }
            }
            return null;
        }

        View o(int i10) {
            return this.f61447a.get(i10).itemView;
        }

        @o0
        public View p(int i10) {
            return q(i10, false);
        }

        View q(int i10, boolean z10) {
            return O(i10, z10, Long.MAX_VALUE).itemView;
        }

        void t() {
            int size = this.f61449c.size();
            for (int i10 = 0; i10 < size; i10++) {
                LayoutParams layoutParams = (LayoutParams) this.f61449c.get(i10).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f61392c = true;
                }
            }
        }

        void u() {
            int size = this.f61449c.size();
            for (int i10 = 0; i10 < size; i10++) {
                e0 e0Var = this.f61449c.get(i10);
                if (e0Var != null) {
                    e0Var.addFlags(6);
                    e0Var.addChangePayload(null);
                }
            }
            h hVar = RecyclerView.this.f61345m;
            if (hVar == null || !hVar.hasStableIds()) {
                F();
            }
        }

        void w(int i10, int i11) {
            int size = this.f61449c.size();
            for (int i12 = 0; i12 < size; i12++) {
                e0 e0Var = this.f61449c.get(i12);
                if (e0Var != null && e0Var.mPosition >= i10) {
                    if (RecyclerView.f61309i3) {
                        e0Var.toString();
                    }
                    e0Var.offsetPosition(i11, false);
                }
            }
        }

        void x(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f61449c.size();
            for (int i16 = 0; i16 < size; i16++) {
                e0 e0Var = this.f61449c.get(i16);
                if (e0Var != null && (i15 = e0Var.mPosition) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        e0Var.offsetPosition(i11 - i10, false);
                    } else {
                        e0Var.offsetPosition(i12, false);
                    }
                    if (RecyclerView.f61309i3) {
                        e0Var.toString();
                    }
                }
            }
        }

        void y(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f61449c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f61449c.get(size);
                if (e0Var != null) {
                    int i13 = e0Var.mPosition;
                    if (i13 >= i12) {
                        if (RecyclerView.f61309i3) {
                            e0Var.toString();
                        }
                        e0Var.offsetPosition(-i11, z10);
                    } else if (i13 >= i10) {
                        e0Var.addFlags(8);
                        G(size);
                    }
                }
            }
        }

        void z(h<?> hVar, h<?> hVar2, boolean z10) {
            d();
            D(hVar, true);
            j().k(hVar, hVar2, z10);
            v();
        }
    }

    public interface w {
        void a(@o0 e0 e0Var);
    }

    private class x extends j {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.A(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.M2.f61405g = true;
            recyclerView.G1(true);
            if (RecyclerView.this.f61335e.q()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.A(null);
            if (RecyclerView.this.f61335e.s(i10, i11, obj)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            RecyclerView.this.A(null);
            if (RecyclerView.this.f61335e.t(i10, i11)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i10, int i11, int i12) {
            RecyclerView.this.A(null);
            if (RecyclerView.this.f61335e.u(i10, i11, i12)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i10, int i11) {
            RecyclerView.this.A(null);
            if (RecyclerView.this.f61335e.v(i10, i11)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void g() {
            h hVar;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f61333d == null || (hVar = recyclerView.f61345m) == null || !hVar.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        void h() {
            if (RecyclerView.f61317q3) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f61356u && recyclerView.f61355t) {
                    y1.w1(recyclerView, recyclerView.f61341i);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.C = true;
            recyclerView2.requestLayout();
        }
    }

    public static class y implements r {
        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void a(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public boolean c(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void e(boolean z10) {
        }
    }

    public static abstract class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f61458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LayoutManager f61459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f61460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f61461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f61462f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f61464h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f61457a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f61463g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f61465h = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f61466a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f61467b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f61468c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f61469d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f61470e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f61471f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f61472g;

            public a(@u0 int i10, @u0 int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            private void m() {
                if (this.f61470e != null && this.f61468c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f61468c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public int a() {
                return this.f61468c;
            }

            @u0
            public int b() {
                return this.f61466a;
            }

            @u0
            public int c() {
                return this.f61467b;
            }

            @q0
            public Interpolator d() {
                return this.f61470e;
            }

            boolean e() {
                return this.f61469d >= 0;
            }

            public void f(int i10) {
                this.f61469d = i10;
            }

            void g(RecyclerView recyclerView) {
                int i10 = this.f61469d;
                if (i10 >= 0) {
                    this.f61469d = -1;
                    recyclerView.l1(i10);
                    this.f61471f = false;
                } else {
                    if (!this.f61471f) {
                        this.f61472g = 0;
                        return;
                    }
                    m();
                    recyclerView.J2.e(this.f61466a, this.f61467b, this.f61468c, this.f61470e);
                    this.f61472g++;
                    this.f61471f = false;
                }
            }

            public void h(int i10) {
                this.f61471f = true;
                this.f61468c = i10;
            }

            public void i(@u0 int i10) {
                this.f61471f = true;
                this.f61466a = i10;
            }

            public void j(@u0 int i10) {
                this.f61471f = true;
                this.f61467b = i10;
            }

            public void k(@q0 Interpolator interpolator) {
                this.f61471f = true;
                this.f61470e = interpolator;
            }

            public void l(@u0 int i10, @u0 int i11, int i12, @q0 Interpolator interpolator) {
                this.f61466a = i10;
                this.f61467b = i11;
                this.f61468c = i12;
                this.f61470e = interpolator;
                this.f61471f = true;
            }

            public a(@u0 int i10, @u0 int i11, int i12) {
                this(i10, i11, i12, null);
            }

            public a(@u0 int i10, @u0 int i11, int i12, @q0 Interpolator interpolator) {
                this.f61469d = -1;
                this.f61471f = false;
                this.f61472g = 0;
                this.f61466a = i10;
                this.f61467b = i11;
                this.f61468c = i12;
                this.f61470e = interpolator;
            }
        }

        public interface b {
            @q0
            PointF c(int i10);
        }

        @q0
        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).c(i10);
            }
            return null;
        }

        public View b(int i10) {
            return this.f61458b.f61346n.O(i10);
        }

        public int c() {
            return this.f61458b.f61346n.V();
        }

        public int d(View view) {
            return this.f61458b.y0(view);
        }

        @q0
        public LayoutManager e() {
            return this.f61459c;
        }

        public int f() {
            return this.f61457a;
        }

        @Deprecated
        public void g(int i10) {
            this.f61458b.d2(i10);
        }

        public boolean h() {
            return this.f61460d;
        }

        public boolean i() {
            return this.f61461e;
        }

        protected void j(@o0 PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void k(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f61458b;
            if (this.f61457a == -1 || recyclerView == null) {
                s();
            }
            if (this.f61460d && this.f61462f == null && this.f61459c != null && (pointFA = a(this.f61457a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.c2((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f61460d = false;
            View view = this.f61462f;
            if (view != null) {
                if (d(view) == this.f61457a) {
                    p(this.f61462f, recyclerView.M2, this.f61463g);
                    this.f61463g.g(recyclerView);
                    s();
                } else {
                    this.f61462f = null;
                }
            }
            if (this.f61461e) {
                m(i10, i11, recyclerView.M2, this.f61463g);
                boolean zE = this.f61463g.e();
                this.f61463g.g(recyclerView);
                if (zE && this.f61461e) {
                    this.f61460d = true;
                    recyclerView.J2.d();
                }
            }
        }

        protected void l(View view) {
            if (d(view) == f()) {
                this.f61462f = view;
                boolean z10 = RecyclerView.f61309i3;
            }
        }

        protected abstract void m(@u0 int i10, @u0 int i11, @o0 a0 a0Var, @o0 a aVar);

        protected abstract void n();

        protected abstract void o();

        protected abstract void p(@o0 View view, @o0 a0 a0Var, @o0 a aVar);

        public void q(int i10) {
            this.f61457a = i10;
        }

        void r(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.J2.f();
            this.f61458b = recyclerView;
            this.f61459c = layoutManager;
            int i10 = this.f61457a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.M2.f61399a = i10;
            this.f61461e = true;
            this.f61460d = true;
            this.f61462f = b(f());
            this.f61458b.J2.d();
            this.f61464h = true;
        }

        protected final void s() {
            if (this.f61461e) {
                this.f61461e = false;
                o();
                this.f61458b.M2.f61399a = -1;
                this.f61462f = null;
                this.f61457a = -1;
                this.f61460d = false;
                this.f61459c.A1(this);
                this.f61459c = null;
                this.f61458b = null;
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        O3 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        U3 = new c();
        V3 = new b0();
    }

    public RecyclerView(@o0 Context context) {
        this(context, null);
    }

    private void A1(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f61359w2) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f61359w2 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.A2 = x10;
            this.f61363y2 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.B2 = y10;
            this.f61365z2 = y10;
        }
    }

    static e0 B0(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f61390a;
    }

    private void C() {
        Y1();
        v2(0);
    }

    static void D(@o0 e0 e0Var) {
        WeakReference<RecyclerView> weakReference = e0Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == e0Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            e0Var.mNestedRecyclerView = null;
        }
    }

    static void E0(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f61391b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private boolean E1() {
        return this.Q1 != null && this.f61346n.n2();
    }

    private int F0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private void F1() {
        boolean z10;
        if (this.F) {
            this.f61335e.z();
            if (this.G) {
                this.f61346n.n1(this);
            }
        }
        if (E1()) {
            this.f61335e.x();
        } else {
            this.f61335e.k();
        }
        boolean z11 = this.P2 || this.Q2;
        this.M2.f61409k = this.f61358w && this.Q1 != null && ((z10 = this.F) || z11 || this.f61346n.f61373h) && (!z10 || this.f61345m.hasStableIds());
        a0 a0Var = this.M2;
        a0Var.f61410l = a0Var.f61409k && z11 && !this.F && E1();
    }

    private String H0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + org.apache.commons.io.j.f116242a + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void H1(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 < 0.0f) {
            b0();
            androidx.core.widget.i.j(this.M, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        } else {
            if (f11 <= 0.0f) {
                z10 = false;
                if (f13 >= 0.0f) {
                    d0();
                    androidx.core.widget.i.j(this.Q, (-f13) / getHeight(), f10 / getWidth());
                } else if (f13 > 0.0f) {
                    a0();
                    androidx.core.widget.i.j(this.f61350p1, f13 / getHeight(), 1.0f - (f10 / getWidth()));
                } else {
                    z11 = z10;
                }
                if (z11 && f11 == 0.0f && f13 == 0.0f) {
                    return;
                }
                y1.u1(this);
            }
            c0();
            androidx.core.widget.i.j(this.f61349p0, f11 / getWidth(), f12 / getHeight());
        }
        z10 = true;
        if (f13 >= 0.0f) {
        }
        if (z11) {
        }
        y1.u1(this);
    }

    private boolean H2(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || androidx.core.widget.i.d(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.i.j(this.M, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f61349p0;
        if (edgeEffect2 != null && androidx.core.widget.i.d(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.i.j(this.f61349p0, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.Q;
        if (edgeEffect3 != null && androidx.core.widget.i.d(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.i.j(this.Q, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f61350p1;
        if (edgeEffect4 == null || androidx.core.widget.i.d(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.i.j(this.f61350p1, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private int J(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.i.d(edgeEffect) != 0.0f) {
            int iRound = Math.round(androidx.core.widget.i.j(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f) * ((-i11) / 4.0f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.i.d(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round(androidx.core.widget.i.j(edgeEffect2, (i10 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    private void J1() {
        View viewFindViewById;
        if (!this.I2 || this.f61345m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f61320t3 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f61337f.n(focusedChild)) {
                    return;
                }
            } else if (this.f61337f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewM0 = null;
        e0 e0VarO0 = (this.M2.f61412n == -1 || !this.f61345m.hasStableIds()) ? null : o0(this.M2.f61412n);
        if (e0VarO0 != null && !this.f61337f.n(e0VarO0.itemView) && e0VarO0.itemView.hasFocusable()) {
            viewM0 = e0VarO0.itemView;
        } else if (this.f61337f.g() > 0) {
            viewM0 = m0();
        }
        if (viewM0 != null) {
            int i10 = this.M2.f61413o;
            if (i10 != -1 && (viewFindViewById = viewM0.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewM0 = viewFindViewById;
            }
            viewM0.requestFocus();
        }
    }

    private void K1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.M.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.Q;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f61349p0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f61349p0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f61350p1;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f61350p1.isFinished();
        }
        if (zIsFinished) {
            y1.u1(this);
        }
    }

    private void K2() {
        this.J2.f();
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.m2();
        }
    }

    private int L1(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.M;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.i.d(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f61349p0;
            if (edgeEffect2 != null && androidx.core.widget.i.d(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f61349p0.onRelease();
                } else {
                    float fJ = androidx.core.widget.i.j(this.f61349p0, width, height);
                    if (androidx.core.widget.i.d(this.f61349p0) == 0.0f) {
                        this.f61349p0.onRelease();
                    }
                    f11 = fJ;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.M.onRelease();
            } else {
                float f12 = -androidx.core.widget.i.j(this.M, -width, 1.0f - height);
                if (androidx.core.widget.i.d(this.M) == 0.0f) {
                    this.M.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private void M(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strH0 = H0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strH0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                try {
                    constructor = clsAsSubclass.getConstructor(O3);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strH0, e11);
                    }
                }
                constructor.setAccessible(true);
                p2((LayoutManager) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strH0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strH0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strH0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strH0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strH0, e16);
            }
        }
    }

    private int M1(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.Q;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.i.d(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f61350p1;
            if (edgeEffect2 != null && androidx.core.widget.i.d(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f61350p1.onRelease();
                } else {
                    float fJ = androidx.core.widget.i.j(this.f61350p1, height, 1.0f - width);
                    if (androidx.core.widget.i.d(this.f61350p1) == 0.0f) {
                        this.f61350p1.onRelease();
                    }
                    f11 = fJ;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.Q.onRelease();
            } else {
                float f12 = -androidx.core.widget.i.j(this.Q, -height, width);
                if (androidx.core.widget.i.d(this.Q) == 0.0f) {
                    this.Q.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private boolean O(int i10, int i11) {
        k0(this.V2);
        int[] iArr = this.V2;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void R() {
        int i10 = this.B;
        this.B = 0;
        if (i10 == 0 || !g1()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        accessibilityEventObtain.setContentChangeTypes(i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void T() {
        this.M2.a(1);
        f0(this.M2);
        this.M2.f61408j = false;
        G2();
        this.f61339g.f();
        x1();
        F1();
        Z1();
        a0 a0Var = this.M2;
        a0Var.f61407i = a0Var.f61409k && this.Q2;
        this.Q2 = false;
        this.P2 = false;
        a0Var.f61406h = a0Var.f61410l;
        a0Var.f61404f = this.f61345m.getItemCount();
        k0(this.V2);
        if (this.M2.f61409k) {
            int iG = this.f61337f.g();
            for (int i10 = 0; i10 < iG; i10++) {
                e0 e0VarB0 = B0(this.f61337f.f(i10));
                if (!e0VarB0.shouldIgnore() && (!e0VarB0.isInvalid() || this.f61345m.hasStableIds())) {
                    this.f61339g.e(e0VarB0, this.Q1.recordPreLayoutInformation(this.M2, e0VarB0, m.buildAdapterChangeFlagsForAnimations(e0VarB0), e0VarB0.getUnmodifiedPayloads()));
                    if (this.M2.f61407i && e0VarB0.isUpdated() && !e0VarB0.isRemoved() && !e0VarB0.shouldIgnore() && !e0VarB0.isInvalid()) {
                        this.f61339g.c(v0(e0VarB0), e0VarB0);
                    }
                }
            }
        }
        if (this.M2.f61410l) {
            a2();
            a0 a0Var2 = this.M2;
            boolean z10 = a0Var2.f61405g;
            a0Var2.f61405g = false;
            this.f61346n.s1(this.f61331c, a0Var2);
            this.M2.f61405g = z10;
            for (int i11 = 0; i11 < this.f61337f.g(); i11++) {
                e0 e0VarB02 = B0(this.f61337f.f(i11));
                if (!e0VarB02.shouldIgnore() && !this.f61339g.i(e0VarB02)) {
                    int iBuildAdapterChangeFlagsForAnimations = m.buildAdapterChangeFlagsForAnimations(e0VarB02);
                    boolean zHasAnyOfTheFlags = e0VarB02.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iBuildAdapterChangeFlagsForAnimations |= 4096;
                    }
                    m.d dVarRecordPreLayoutInformation = this.Q1.recordPreLayoutInformation(this.M2, e0VarB02, iBuildAdapterChangeFlagsForAnimations, e0VarB02.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        I1(e0VarB02, dVarRecordPreLayoutInformation);
                    } else {
                        this.f61339g.a(e0VarB02, dVarRecordPreLayoutInformation);
                    }
                }
            }
            E();
        } else {
            E();
        }
        y1();
        I2(false);
        this.M2.f61403e = 2;
    }

    private void U() {
        G2();
        x1();
        this.M2.a(6);
        this.f61335e.k();
        this.M2.f61404f = this.f61345m.getItemCount();
        this.M2.f61402d = 0;
        if (this.f61333d != null && this.f61345m.canRestoreState()) {
            Parcelable parcelable = this.f61333d.f61394c;
            if (parcelable != null) {
                this.f61346n.x1(parcelable);
            }
            this.f61333d = null;
        }
        a0 a0Var = this.M2;
        a0Var.f61406h = false;
        this.f61346n.s1(this.f61331c, a0Var);
        a0 a0Var2 = this.M2;
        a0Var2.f61405g = false;
        a0Var2.f61409k = a0Var2.f61409k && this.Q1 != null;
        a0Var2.f61403e = 4;
        y1();
        I2(false);
    }

    private y0 U0() {
        if (this.W2 == null) {
            this.W2 = new y0(this);
        }
        return this.W2;
    }

    private void V() {
        RecyclerView recyclerView;
        this.M2.a(4);
        G2();
        x1();
        a0 a0Var = this.M2;
        a0Var.f61403e = 1;
        if (a0Var.f61409k) {
            for (int iG = this.f61337f.g() - 1; iG >= 0; iG--) {
                e0 e0VarB0 = B0(this.f61337f.f(iG));
                if (!e0VarB0.shouldIgnore()) {
                    long jV0 = v0(e0VarB0);
                    m.d dVarRecordPostLayoutInformation = this.Q1.recordPostLayoutInformation(this.M2, e0VarB0);
                    e0 e0VarG = this.f61339g.g(jV0);
                    if (e0VarG == null || e0VarG.shouldIgnore()) {
                        this.f61339g.d(e0VarB0, dVarRecordPostLayoutInformation);
                    } else {
                        boolean zH = this.f61339g.h(e0VarG);
                        boolean zH2 = this.f61339g.h(e0VarB0);
                        if (zH && e0VarG == e0VarB0) {
                            this.f61339g.d(e0VarB0, dVarRecordPostLayoutInformation);
                        } else {
                            m.d dVarN = this.f61339g.n(e0VarG);
                            this.f61339g.d(e0VarB0, dVarRecordPostLayoutInformation);
                            m.d dVarM = this.f61339g.m(e0VarB0);
                            if (dVarN == null) {
                                W0(jV0, e0VarB0, e0VarG);
                            } else {
                                x(e0VarG, e0VarB0, dVarN, dVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f61339g.o(recyclerView.f61338f3);
        } else {
            recyclerView = this;
        }
        recyclerView.f61346n.I1(recyclerView.f61331c);
        a0 a0Var2 = recyclerView.M2;
        a0Var2.f61401c = a0Var2.f61404f;
        recyclerView.F = false;
        recyclerView.G = false;
        a0Var2.f61409k = false;
        a0Var2.f61410l = false;
        recyclerView.f61346n.f61373h = false;
        ArrayList<e0> arrayList = recyclerView.f61331c.f61448b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = recyclerView.f61346n;
        if (layoutManager.f61379n) {
            layoutManager.f61378m = 0;
            layoutManager.f61379n = false;
            recyclerView.f61331c.Q();
        }
        recyclerView.f61346n.t1(recyclerView.M2);
        y1();
        I2(false);
        recyclerView.f61339g.f();
        int[] iArr = recyclerView.V2;
        if (O(iArr[0], iArr[1])) {
            X(0, 0);
        }
        J1();
        X1();
    }

    private float V0(int i10) {
        double dLog = Math.log((Math.abs(i10) * f61313m3) / (this.f61327a * f61312l3));
        float f10 = f61314n3;
        return (float) (Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog) * ((double) (this.f61327a * f61312l3)));
    }

    private void W0(long j10, e0 e0Var, e0 e0Var2) {
        int iG = this.f61337f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            e0 e0VarB0 = B0(this.f61337f.f(i10));
            if (e0VarB0 != e0Var && v0(e0VarB0) == j10) {
                h hVar = this.f61345m;
                if (hVar == null || !hVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + e0VarB0 + " \n View Holder 2:" + e0Var + e0());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + e0VarB0 + " \n View Holder 2:" + e0Var + e0());
            }
        }
        Objects.toString(e0Var2);
        Objects.toString(e0Var);
        e0();
    }

    private void W1(@o0 View view, @q0 View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f61342j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f61392c) {
                Rect rect = layoutParams2.f61391b;
                Rect rect2 = this.f61342j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f61342j);
            offsetRectIntoDescendantCoords(view, this.f61342j);
        }
        this.f61346n.Q1(this, view, this.f61342j, !this.f61358w, view2 == null);
    }

    private void X1() {
        a0 a0Var = this.M2;
        a0Var.f61412n = -1L;
        a0Var.f61411m = -1;
        a0Var.f61413o = -1;
    }

    private void Y1() {
        VelocityTracker velocityTracker = this.f61361x2;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        b(0);
        K1();
    }

    private boolean Z(MotionEvent motionEvent) {
        r rVar = this.f61354s;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return j0(motionEvent);
        }
        rVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f61354s = null;
        }
        return true;
    }

    private boolean Z0() {
        int iG = this.f61337f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            e0 e0VarB0 = B0(this.f61337f.f(i10));
            if (e0VarB0 != null && !e0VarB0.shouldIgnore() && e0VarB0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void Z1() {
        View focusedChild = (this.I2 && hasFocus() && this.f61345m != null) ? getFocusedChild() : null;
        e0 e0VarI0 = focusedChild != null ? i0(focusedChild) : null;
        if (e0VarI0 == null) {
            X1();
            return;
        }
        this.M2.f61412n = this.f61345m.hasStableIds() ? e0VarI0.getItemId() : -1L;
        this.M2.f61411m = this.F ? -1 : e0VarI0.isRemoved() ? e0VarI0.mOldPosition : e0VarI0.getAbsoluteAdapterPosition();
        this.M2.f61413o = F0(e0VarI0.itemView);
    }

    @SuppressLint({"InlinedApi"})
    private void b1() {
        if (y1.a0(this) == 0) {
            y1.c2(this, 8);
        }
    }

    private void c1() {
        this.f61337f = new androidx.recyclerview.widget.g(new e());
    }

    private void g2(@q0 h<?> hVar, boolean z10, boolean z11) {
        h hVar2 = this.f61345m;
        if (hVar2 != null) {
            hVar2.unregisterAdapterDataObserver(this.f61329b);
            this.f61345m.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            N1();
        }
        this.f61335e.z();
        h<?> hVar3 = this.f61345m;
        this.f61345m = hVar;
        if (hVar != null) {
            hVar.registerAdapterDataObserver(this.f61329b);
            hVar.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.Z0(hVar3, this.f61345m);
        }
        this.f61331c.z(hVar3, this.f61345m, z10);
        this.M2.f61405g = true;
    }

    private boolean j0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f61353r.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar = this.f61353r.get(i10);
            if (rVar.c(this, motionEvent) && action != 3) {
                this.f61354s = rVar;
                return true;
            }
        }
        return false;
    }

    public static void j2(boolean z10) {
        f61308h3 = z10;
    }

    private void k0(int[] iArr) {
        int iG = this.f61337f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iG; i12++) {
            e0 e0VarB0 = B0(this.f61337f.f(i12));
            if (!e0VarB0.shouldIgnore()) {
                int layoutPosition = e0VarB0.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    private boolean k1(View view, View view2, int i10) {
        int i11;
        if (view2 != null && view2 != this && view2 != view && h0(view2) != null) {
            if (view != null && h0(view) != null) {
                this.f61342j.set(0, 0, view.getWidth(), view.getHeight());
                this.f61343k.set(0, 0, view2.getWidth(), view2.getHeight());
                offsetDescendantRectToMyCoords(view, this.f61342j);
                offsetDescendantRectToMyCoords(view2, this.f61343k);
                byte b10 = -1;
                int i12 = this.f61346n.m0() == 1 ? -1 : 1;
                Rect rect = this.f61342j;
                int i13 = rect.left;
                Rect rect2 = this.f61343k;
                int i14 = rect2.left;
                if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
                    i11 = 1;
                } else {
                    int i15 = rect.right;
                    int i16 = rect2.right;
                    i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
                }
                int i17 = rect.top;
                int i18 = rect2.top;
                if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
                    b10 = 1;
                } else {
                    int i19 = rect.bottom;
                    int i20 = rect2.bottom;
                    if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                        b10 = 0;
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 17) {
                            if (i10 != 33) {
                                if (i10 != 66) {
                                    if (i10 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i10 + e0());
                                    }
                                    if (b10 > 0) {
                                    }
                                } else if (i11 > 0) {
                                }
                            } else if (b10 < 0) {
                            }
                        } else if (i11 < 0) {
                        }
                    } else if (b10 > 0 || (b10 == 0 && i11 * i12 > 0)) {
                    }
                } else if (b10 < 0 || (b10 == 0 && i11 * i12 < 0)) {
                }
            }
            return true;
        }
        return false;
    }

    @q0
    static RecyclerView l0(@o0 View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewL0 = l0(viewGroup.getChildAt(i10));
            if (recyclerViewL0 != null) {
                return recyclerViewL0;
            }
        }
        return null;
    }

    @q0
    private View m0() {
        a0 a0Var = this.M2;
        int i10 = a0Var.f61411m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iD = a0Var.d();
        for (int i11 = i10; i11 < iD; i11++) {
            e0 e0VarN0 = n0(i11);
            if (e0VarN0 == null) {
                break;
            }
            if (e0VarN0.itemView.hasFocusable()) {
                return e0VarN0.itemView;
            }
        }
        for (int iMin = Math.min(iD, i10) - 1; iMin >= 0; iMin--) {
            e0 e0VarN02 = n0(iMin);
            if (e0VarN02 == null) {
                return null;
            }
            if (e0VarN02.itemView.hasFocusable()) {
                return e0VarN02.itemView;
            }
        }
        return null;
    }

    private void p(e0 e0Var) {
        View view = e0Var.itemView;
        boolean z10 = view.getParent() == this;
        this.f61331c.P(A0(view));
        if (e0Var.isTmpDetached()) {
            this.f61337f.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f61337f.k(view);
        } else {
            this.f61337f.b(view, true);
        }
    }

    private void p1(int i10, int i11, @q0 MotionEvent motionEvent, int i12) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null || this.f61364z) {
            return;
        }
        int[] iArr = this.Z2;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zS = layoutManager.s();
        boolean zT = this.f61346n.t();
        int i13 = zT ? (zS ? 1 : 0) | 2 : zS ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iL1 = i10 - L1(i10, height);
        int iM1 = i11 - M1(i11, width);
        g(i13, i12);
        if (a(zS ? iL1 : 0, zT ? iM1 : 0, this.Z2, this.X2, i12)) {
            int[] iArr2 = this.Z2;
            iL1 -= iArr2[0];
            iM1 -= iArr2[1];
        }
        b2(zS ? iL1 : 0, zT ? iM1 : 0, motionEvent, i12);
        androidx.recyclerview.widget.n nVar = this.K2;
        if (nVar != null && (iL1 != 0 || iM1 != 0)) {
            nVar.f(this, iL1, iM1);
        }
        b(i12);
    }

    private void x(@o0 e0 e0Var, @o0 e0 e0Var2, @o0 m.d dVar, @o0 m.d dVar2, boolean z10, boolean z11) {
        e0Var.setIsRecyclable(false);
        if (z10) {
            p(e0Var);
        }
        if (e0Var != e0Var2) {
            if (z11) {
                p(e0Var2);
            }
            e0Var.mShadowedHolder = e0Var2;
            p(e0Var);
            this.f61331c.P(e0Var);
            e0Var2.setIsRecyclable(false);
            e0Var2.mShadowingHolder = e0Var;
        }
        if (this.Q1.animateChange(e0Var, e0Var2, dVar, dVar2)) {
            D1();
        }
    }

    public static void x2(boolean z10) {
        f61309i3 = z10;
    }

    private boolean z2(@o0 EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return V0(-i10) < androidx.core.widget.i.d(edgeEffect) * ((float) i11);
    }

    void A(String str) {
        if (i1()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + e0());
        }
        if (this.I > 0) {
            new IllegalStateException("" + e0());
        }
    }

    public e0 A0(@o0 View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return B0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean A2(AccessibilityEvent accessibilityEvent) {
        if (!i1()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        this.B |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    boolean B(e0 e0Var) {
        m mVar = this.Q1;
        return mVar == null || mVar.canReuseUpdatedViewHolder(e0Var, e0Var.getUnmodifiedPayloads());
    }

    public void B1(int i10) {
    }

    public void B2(@u0 int i10, @u0 int i11) {
        C2(i10, i11, null);
    }

    @q0
    public androidx.recyclerview.widget.b0 C0() {
        return this.T2;
    }

    public void C1(@u0 int i10, @u0 int i11) {
    }

    public void C2(@u0 int i10, @u0 int i11, @q0 Interpolator interpolator) {
        D2(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public void D0(@o0 View view, @o0 Rect rect) {
        E0(view, rect);
    }

    void D1() {
        if (this.S2 || !this.f61355t) {
            return;
        }
        y1.w1(this, this.f61330b3);
        this.S2 = true;
    }

    public void D2(@u0 int i10, @u0 int i11, @q0 Interpolator interpolator, int i12) {
        E2(i10, i11, interpolator, i12, false);
    }

    void E() {
        int iJ = this.f61337f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            e0 e0VarB0 = B0(this.f61337f.i(i10));
            if (!e0VarB0.shouldIgnore()) {
                e0VarB0.clearOldPosition();
            }
        }
        this.f61331c.e();
    }

    void E2(@u0 int i10, @u0 int i11, @q0 Interpolator interpolator, int i12, boolean z10) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null || this.f61364z) {
            return;
        }
        if (!layoutManager.s()) {
            i10 = 0;
        }
        if (!this.f61346n.t()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            g(i13, 1);
        }
        this.J2.e(i10, i11, i12, interpolator);
    }

    public void F() {
        List<p> list = this.E;
        if (list != null) {
            list.clear();
        }
    }

    public void F2(int i10) {
        LayoutManager layoutManager;
        if (this.f61364z || (layoutManager = this.f61346n) == null) {
            return;
        }
        layoutManager.j2(this, this.M2, i10);
    }

    public void G() {
        List<s> list = this.O2;
        if (list != null) {
            list.clear();
        }
    }

    @o0
    public l G0() {
        return this.L;
    }

    void G1(boolean z10) {
        this.G = z10 | this.G;
        this.F = true;
        n1();
    }

    void G2() {
        int i10 = this.f61360x + 1;
        this.f61360x = i10;
        if (i10 != 1 || this.f61364z) {
            return;
        }
        this.f61362y = false;
    }

    void H(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.M.onRelease();
            zIsFinished = this.M.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f61349p0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f61349p0.onRelease();
            zIsFinished |= this.f61349p0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.Q;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.Q.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f61350p1;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f61350p1.onRelease();
            zIsFinished |= this.f61350p1.isFinished();
        }
        if (zIsFinished) {
            y1.u1(this);
        }
    }

    int I(int i10) {
        return J(i10, this.M, this.f61349p0, getWidth());
    }

    @q0
    public m I0() {
        return this.Q1;
    }

    void I1(e0 e0Var, m.d dVar) {
        e0Var.setFlags(0, 8192);
        if (this.M2.f61407i && e0Var.isUpdated() && !e0Var.isRemoved() && !e0Var.shouldIgnore()) {
            this.f61339g.c(v0(e0Var), e0Var);
        }
        this.f61339g.e(e0Var, dVar);
    }

    void I2(boolean z10) {
        if (this.f61360x < 1) {
            if (f61308h3) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + e0());
            }
            this.f61360x = 1;
        }
        if (!z10 && !this.f61364z) {
            this.f61362y = false;
        }
        if (this.f61360x == 1) {
            if (z10 && this.f61362y && !this.f61364z && this.f61346n != null && this.f61345m != null) {
                S();
            }
            if (!this.f61364z) {
                this.f61362y = false;
            }
        }
        this.f61360x--;
    }

    Rect J0(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f61392c) {
            return layoutParams.f61391b;
        }
        if (this.M2.j() && (layoutParams.f() || layoutParams.h())) {
            return layoutParams.f61391b;
        }
        Rect rect = layoutParams.f61391b;
        rect.set(0, 0, 0, 0);
        int size = this.f61352q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f61342j.set(0, 0, 0, 0);
            this.f61352q.get(i10).getItemOffsets(this.f61342j, view, this, this.M2);
            int i11 = rect.left;
            Rect rect2 = this.f61342j;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f61392c = false;
        return rect;
    }

    public void J2() {
        v2(0);
        K2();
    }

    int K(int i10) {
        return J(i10, this.Q, this.f61350p1, getHeight());
    }

    @o0
    public o K0(int i10) {
        int iL0 = L0();
        if (i10 >= 0 && i10 < iL0) {
            return this.f61352q.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + iL0);
    }

    void L() {
        if (!this.f61358w || this.F) {
            androidx.core.os.q0.b("RV FullInvalidate");
            S();
            Trace.endSection();
            return;
        }
        if (this.f61335e.q()) {
            if (!this.f61335e.p(4) || this.f61335e.p(11)) {
                if (this.f61335e.q()) {
                    androidx.core.os.q0.b("RV FullInvalidate");
                    S();
                    Trace.endSection();
                    return;
                }
                return;
            }
            androidx.core.os.q0.b("RV PartialInvalidate");
            G2();
            x1();
            this.f61335e.x();
            if (!this.f61362y) {
                if (Z0()) {
                    S();
                } else {
                    this.f61335e.j();
                }
            }
            I2(true);
            y1();
            Trace.endSection();
        }
    }

    public int L0() {
        return this.f61352q.size();
    }

    public void L2(@q0 h hVar, boolean z10) {
        o2(false);
        g2(hVar, true, z10);
        G1(true);
        requestLayout();
    }

    @q0
    public LayoutManager M0() {
        return this.f61346n;
    }

    void M2(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f61337f.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f61337f.i(i14);
            e0 e0VarB0 = B0(viewI);
            if (e0VarB0 != null && !e0VarB0.shouldIgnore() && (i12 = e0VarB0.mPosition) >= i10 && i12 < i13) {
                e0VarB0.addFlags(2);
                e0VarB0.addChangePayload(obj);
                ((LayoutParams) viewI.getLayoutParams()).f61392c = true;
            }
        }
        this.f61331c.S(i10, i11);
    }

    void N(int i10, int i11) {
        setMeasuredDimension(LayoutManager.v(i10, getPaddingRight() + getPaddingLeft(), y1.k0(this)), LayoutManager.v(i11, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public int N0() {
        return this.F2;
    }

    void N1() {
        m mVar = this.Q1;
        if (mVar != null) {
            mVar.endAnimations();
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.H1(this.f61331c);
            this.f61346n.I1(this.f61331c);
        }
        this.f61331c.d();
    }

    public int O0() {
        return this.E2;
    }

    boolean O1(View view) {
        G2();
        boolean zR = this.f61337f.r(view);
        if (zR) {
            e0 e0VarB0 = B0(view);
            this.f61331c.P(e0VarB0);
            this.f61331c.I(e0VarB0);
            if (f61309i3) {
                Objects.toString(view);
                toString();
            }
        }
        I2(!zR);
        return zR;
    }

    void P(View view) {
        e0 e0VarB0 = B0(view);
        h hVar = this.f61345m;
        if (hVar != null && e0VarB0 != null) {
            hVar.onViewAttachedToWindow(e0VarB0);
        }
        List<p> list = this.E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.E.get(size).d(view);
            }
        }
    }

    long P0() {
        if (f61318r3) {
            return System.nanoTime();
        }
        return 0L;
    }

    public void P1(@o0 o oVar) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.n("Cannot remove item decoration during a scroll  or layout");
        }
        this.f61352q.remove(oVar);
        if (this.f61352q.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m1();
        requestLayout();
    }

    void Q(View view) {
        e0 e0VarB0 = B0(view);
        h hVar = this.f61345m;
        if (hVar != null && e0VarB0 != null) {
            hVar.onViewDetachedFromWindow(e0VarB0);
        }
        List<p> list = this.E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.E.get(size).b(view);
            }
        }
    }

    @q0
    public q Q0() {
        return this.D2;
    }

    public void Q1(int i10) {
        int iL0 = L0();
        if (i10 >= 0 && i10 < iL0) {
            P1(K0(i10));
            return;
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + iL0);
    }

    public boolean R0() {
        return this.I2;
    }

    public void R1(@o0 p pVar) {
        List<p> list = this.E;
        if (list == null) {
            return;
        }
        list.remove(pVar);
    }

    void S() {
        if (this.f61345m == null || this.f61346n == null) {
            return;
        }
        this.M2.f61408j = false;
        boolean z10 = this.f61332c3 && !(this.f61334d3 == getWidth() && this.f61336e3 == getHeight());
        this.f61334d3 = 0;
        this.f61336e3 = 0;
        this.f61332c3 = false;
        if (this.M2.f61403e == 1) {
            T();
            this.f61346n.Y1(this);
            U();
        } else if (this.f61335e.r() || z10 || this.f61346n.D0() != getWidth() || this.f61346n.j0() != getHeight()) {
            this.f61346n.Y1(this);
            U();
        } else {
            this.f61346n.Y1(this);
        }
        V();
    }

    @o0
    public u S0() {
        return this.f61331c.j();
    }

    public void S1(@o0 r rVar) {
        this.f61353r.remove(rVar);
        if (this.f61354s == rVar) {
            this.f61354s = null;
        }
    }

    public int T0() {
        return this.f61351p2;
    }

    public void T1(@o0 s sVar) {
        List<s> list = this.O2;
        if (list != null) {
            list.remove(sVar);
        }
    }

    public void U1(@o0 w wVar) {
        this.f61348p.remove(wVar);
    }

    void V1() {
        e0 e0Var;
        int iG = this.f61337f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f61337f.f(i10);
            e0 e0VarA0 = A0(viewF);
            if (e0VarA0 != null && (e0Var = e0VarA0.mShadowingHolder) != null) {
                View view = e0Var.itemView;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    void W(int i10) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.z1(i10);
        }
        s sVar = this.N2;
        if (sVar != null) {
            sVar.onScrollStateChanged(this, i10);
        }
        List<s> list = this.O2;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.O2.get(size).onScrollStateChanged(this, i10);
            }
        }
    }

    void X(int i10, int i11) {
        this.I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        s sVar = this.N2;
        if (sVar != null) {
            sVar.onScrolled(this, i10, i11);
        }
        List<s> list = this.O2;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.O2.get(size).onScrolled(this, i10, i11);
            }
        }
        this.I--;
    }

    public boolean X0() {
        return this.f61356u;
    }

    void Y() {
        int i10;
        for (int size = this.f61328a3.size() - 1; size >= 0; size--) {
            e0 e0Var = this.f61328a3.get(size);
            if (e0Var.itemView.getParent() == this && !e0Var.shouldIgnore() && (i10 = e0Var.mPendingAccessibilityState) != -1) {
                y1.a2(e0Var.itemView, i10);
                e0Var.mPendingAccessibilityState = -1;
            }
        }
        this.f61328a3.clear();
    }

    public boolean Y0() {
        return !this.f61358w || this.F || this.f61335e.q();
    }

    @Override // androidx.core.view.v0
    public boolean a(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return U0().d(i10, i11, iArr, iArr2, i12);
    }

    void a0() {
        if (this.f61350p1 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.L.a(this, 3);
        this.f61350p1 = edgeEffectA;
        if (this.f61340h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void a1() {
        this.f61335e = new androidx.recyclerview.widget.a(new f(), false);
    }

    void a2() {
        int iJ = this.f61337f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            e0 e0VarB0 = B0(this.f61337f.i(i10));
            if (f61308h3 && e0VarB0.mPosition == -1 && !e0VarB0.isRemoved()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + e0());
            }
            if (!e0VarB0.shouldIgnore()) {
                e0VarB0.saveOldPosition();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        super.addFocusables(arrayList, i10, i11);
    }

    @Override // androidx.core.view.v0
    public void b(int i10) {
        U0().u(i10);
    }

    void b0() {
        if (this.M != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.L.a(this, 0);
        this.M = edgeEffectA;
        if (this.f61340h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    boolean b2(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        L();
        if (this.f61345m != null) {
            int[] iArr = this.Z2;
            iArr[0] = 0;
            iArr[1] = 0;
            c2(i10, i11, iArr);
            int[] iArr2 = this.Z2;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f61352q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.Z2;
        iArr3[0] = 0;
        iArr3[1] = 0;
        e(i13, i14, i15, i16, this.X2, i12, iArr3);
        int[] iArr4 = this.Z2;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.A2;
        int[] iArr5 = this.X2;
        int i24 = iArr5[0];
        this.A2 = i23 - i24;
        int i25 = this.B2;
        int i26 = iArr5[1];
        this.B2 = i25 - i26;
        int[] iArr6 = this.Y2;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.u0.l(motionEvent, 8194)) {
                H1(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            H(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            X(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    void c0() {
        if (this.f61349p0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.L.a(this, 2);
        this.f61349p0 = edgeEffectA;
        if (this.f61340h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void c2(int i10, int i11, @q0 int[] iArr) {
        G2();
        x1();
        androidx.core.os.q0.b("RV Scroll");
        f0(this.M2);
        int iU1 = i10 != 0 ? this.f61346n.U1(i10, this.f61331c, this.M2) : 0;
        int iW1 = i11 != 0 ? this.f61346n.W1(i11, this.f61331c, this.M2) : 0;
        Trace.endSection();
        V1();
        y1();
        I2(false);
        if (iArr != null) {
            iArr[0] = iU1;
            iArr[1] = iW1;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f61346n.u((LayoutParams) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.s()) {
            return this.f61346n.y(this.M2);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.s()) {
            return this.f61346n.z(this.M2);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.s()) {
            return this.f61346n.A(this.M2);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.t()) {
            return this.f61346n.B(this.M2);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.t()) {
            return this.f61346n.C(this.M2);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.k1
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null && layoutManager.t()) {
            return this.f61346n.D(this.M2);
        }
        return 0;
    }

    void d0() {
        if (this.Q != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.L.a(this, 1);
        this.Q = edgeEffectA;
        if (this.f61340h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @m1
    void d1(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + e0());
        }
        Resources resources = getContext().getResources();
        new androidx.recyclerview.widget.m(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(a.b.f111247a), resources.getDimensionPixelSize(a.b.f111249c), resources.getDimensionPixelOffset(a.b.f111248b));
    }

    public void d2(int i10) {
        if (this.f61364z) {
            return;
        }
        J2();
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null) {
            return;
        }
        layoutManager.V1(i10);
        awakenScrollBars();
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return U0().a(f10, f11, z10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return U0().b(f10, f11);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return U0().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return U0().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f61352q.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.f61352q.get(i10).onDrawOver(canvas, this, this.M2);
        }
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f61340h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.M;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.Q;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f61340h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.Q;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f61349p0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f61340h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f61349p0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f61350p1;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f61340h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f61350p1;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.Q1 == null || this.f61352q.size() <= 0 || !this.Q1.isRunning()) ? z10 : true) {
            y1.u1(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    @Override // androidx.core.view.w0
    public final void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, @o0 int[] iArr2) {
        U0().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    String e0() {
        return " " + super.toString() + ", adapter:" + this.f61345m + ", layout:" + this.f61346n + ", context:" + getContext();
    }

    void e1() {
        this.f61350p1 = null;
        this.Q = null;
        this.f61349p0 = null;
        this.M = null;
    }

    public void e2(@q0 androidx.recyclerview.widget.b0 b0Var) {
        this.T2 = b0Var;
        y1.I1(this, b0Var);
    }

    @Override // androidx.core.view.v0
    public boolean f(int i10) {
        return U0().l(i10);
    }

    final void f0(a0 a0Var) {
        if (T0() != 2) {
            a0Var.f61414p = 0;
            a0Var.f61415q = 0;
        } else {
            OverScroller overScroller = this.J2.f61420c;
            a0Var.f61414p = overScroller.getFinalX() - overScroller.getCurrX();
            a0Var.f61415q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public void f1() {
        if (this.f61352q.size() == 0) {
            return;
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.n("Cannot invalidate item decorations during a scroll or layout");
        }
        m1();
        requestLayout();
    }

    public void f2(@q0 h hVar) {
        o2(false);
        g2(hVar, false, true);
        G1(false);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View focusSearch(View view, int i10) {
        View viewE1;
        boolean z10;
        this.f61346n.getClass();
        boolean z11 = (this.f61345m == null || this.f61346n == null || i1() || this.f61364z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z11 || (i10 != 2 && i10 != 1)) {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                L();
                if (h0(view) != null) {
                    G2();
                    viewE1 = this.f61346n.e1(view, i10, this.f61331c, this.M2);
                    I2(false);
                }
                return null;
            }
            viewE1 = viewFindNextFocus;
            if (viewE1 != null || viewE1.hasFocusable()) {
                return !k1(view, viewE1, i10) ? viewE1 : super.focusSearch(view, i10);
            }
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            W1(viewE1, null);
            return view;
        }
        if (this.f61346n.t()) {
            int i11 = i10 == 2 ? 130 : 33;
            z10 = focusFinder.findNextFocus(this, view, i11) == null;
            if (f61319s3) {
                i10 = i11;
            }
        } else {
            z10 = false;
        }
        if (!z10 && this.f61346n.s()) {
            int i12 = (this.f61346n.m0() == 1) ^ (i10 == 2) ? 66 : 17;
            boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
            if (f61319s3) {
                i10 = i12;
            }
            z10 = z12;
        }
        if (z10) {
            L();
            if (h0(view) != null) {
                G2();
                this.f61346n.e1(view, i10, this.f61331c, this.M2);
                I2(false);
            }
            return null;
        }
        viewE1 = focusFinder.findNextFocus(this, view, i10);
        if (viewE1 != null) {
        }
        if (!k1(view, viewE1, i10)) {
        }
    }

    @Override // androidx.core.view.v0
    public boolean g(int i10, int i11) {
        return U0().s(i10, i11);
    }

    @q0
    public View g0(float f10, float f11) {
        for (int iG = this.f61337f.g() - 1; iG >= 0; iG--) {
            View viewF = this.f61337f.f(iG);
            float translationX = viewF.getTranslationX();
            float translationY = viewF.getTranslationY();
            if (f10 >= viewF.getLeft() + translationX && f10 <= viewF.getRight() + translationX && f11 >= viewF.getTop() + translationY && f11 <= viewF.getBottom() + translationY) {
                return viewF;
            }
        }
        return null;
    }

    boolean g1() {
        AccessibilityManager accessibilityManager = this.D;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            return layoutManager.P();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + e0());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            return layoutManager.Q(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + e0());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Override // android.view.View
    public int getBaseline() {
        if (this.f61346n != null) {
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        k kVar = this.U2;
        return kVar == null ? super.getChildDrawingOrder(i10, i11) : kVar.a(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f61340h;
    }

    @Override // androidx.core.view.v0
    public boolean h(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return U0().g(i10, i11, i12, i13, iArr, i14);
    }

    @q0
    public View h0(@o0 View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public boolean h1() {
        m mVar = this.Q1;
        return mVar != null && mVar.isRunning();
    }

    public void h2(@q0 k kVar) {
        if (kVar == this.U2) {
            return;
        }
        this.U2 = kVar;
        setChildrenDrawingOrderEnabled(kVar != null);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean hasNestedScrollingParent() {
        return U0().k();
    }

    void i(int i10, int i11) {
        if (i10 < 0) {
            b0();
            if (this.M.isFinished()) {
                this.M.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            c0();
            if (this.f61349p0.isFinished()) {
                this.f61349p0.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            d0();
            if (this.Q.isFinished()) {
                this.Q.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            a0();
            if (this.f61350p1.isFinished()) {
                this.f61350p1.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        y1.u1(this);
    }

    @q0
    public e0 i0(@o0 View view) {
        View viewH0 = h0(view);
        if (viewH0 == null) {
            return null;
        }
        return A0(viewH0);
    }

    public boolean i1() {
        return this.H > 0;
    }

    @m1
    boolean i2(e0 e0Var, int i10) {
        if (!i1()) {
            y1.a2(e0Var.itemView, i10);
            return true;
        }
        e0Var.mPendingAccessibilityState = i10;
        this.f61328a3.add(e0Var);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f61355t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f61364z;
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean isNestedScrollingEnabled() {
        return U0().m();
    }

    @Deprecated
    public boolean j1() {
        return isLayoutSuppressed();
    }

    public void k2(@o0 l lVar) {
        lVar.getClass();
        this.L = lVar;
        e1();
    }

    void l1(int i10) {
        if (this.f61346n == null) {
            return;
        }
        v2(2);
        this.f61346n.V1(i10);
        awakenScrollBars();
    }

    public void l2(boolean z10) {
        this.f61356u = z10;
    }

    void m1() {
        int iJ = this.f61337f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((LayoutParams) this.f61337f.i(i10).getLayoutParams()).f61392c = true;
        }
        this.f61331c.t();
    }

    public void m2(@q0 m mVar) {
        m mVar2 = this.Q1;
        if (mVar2 != null) {
            mVar2.endAnimations();
            this.Q1.setListener(null);
        }
        this.Q1 = mVar;
        if (mVar != null) {
            mVar.setListener(this.R2);
        }
    }

    @q0
    public e0 n0(int i10) {
        e0 e0Var = null;
        if (this.F) {
            return null;
        }
        int iJ = this.f61337f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            e0 e0VarB0 = B0(this.f61337f.i(i11));
            if (e0VarB0 != null && !e0VarB0.isRemoved() && u0(e0VarB0) == i10) {
                if (!this.f61337f.n(e0VarB0.itemView)) {
                    return e0VarB0;
                }
                e0Var = e0VarB0;
            }
        }
        return e0Var;
    }

    void n1() {
        int iJ = this.f61337f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            e0 e0VarB0 = B0(this.f61337f.i(i10));
            if (e0VarB0 != null && !e0VarB0.shouldIgnore()) {
                e0VarB0.addFlags(6);
            }
        }
        m1();
        this.f61331c.u();
    }

    public void n2(int i10) {
        this.f61331c.M(i10);
    }

    public e0 o0(long j10) {
        h hVar = this.f61345m;
        e0 e0Var = null;
        if (hVar != null && hVar.hasStableIds()) {
            int iJ = this.f61337f.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                e0 e0VarB0 = B0(this.f61337f.i(i10));
                if (e0VarB0 != null && !e0VarB0.isRemoved() && e0VarB0.getItemId() == j10) {
                    if (!this.f61337f.n(e0VarB0.itemView)) {
                        return e0VarB0;
                    }
                    e0Var = e0VarB0;
                }
            }
        }
        return e0Var;
    }

    public void o1(int i10, int i11) {
        p1(i10, i11, null, 1);
    }

    @Deprecated
    public void o2(boolean z10) {
        suppressLayout(z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.H = 0;
        this.f61355t = true;
        this.f61358w = this.f61358w && !isLayoutRequested();
        this.f61331c.A();
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.K(this);
        }
        this.S2 = false;
        if (f61318r3) {
            ThreadLocal<androidx.recyclerview.widget.n> threadLocal = androidx.recyclerview.widget.n.f61842e;
            androidx.recyclerview.widget.n nVar = threadLocal.get();
            this.K2 = nVar;
            if (nVar == null) {
                this.K2 = new androidx.recyclerview.widget.n();
                Display displayU = y1.U(this);
                if (isInEditMode() || displayU == null) {
                    refreshRate = 60.0f;
                    androidx.recyclerview.widget.n nVar2 = this.K2;
                    nVar2.f61846c = (long) (1.0E9f / refreshRate);
                    threadLocal.set(nVar2);
                } else {
                    refreshRate = displayU.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                    androidx.recyclerview.widget.n nVar22 = this.K2;
                    nVar22.f61846c = (long) (1.0E9f / refreshRate);
                    threadLocal.set(nVar22);
                }
            }
            this.K2.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.n nVar;
        super.onDetachedFromWindow();
        m mVar = this.Q1;
        if (mVar != null) {
            mVar.endAnimations();
        }
        J2();
        this.f61355t = false;
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.L(this, this.f61331c);
        }
        this.f61328a3.clear();
        removeCallbacks(this.f61330b3);
        this.f61339g.j();
        this.f61331c.B();
        androidx.customview.poolingcontainer.a.c(this);
        if (!f61318r3 || (nVar = this.K2) == null) {
            return;
        }
        nVar.j(this);
        this.K2 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f61352q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f61352q.get(i10).onDraw(canvas, this, this.M2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f61346n != null && !this.f61364z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f61346n.t() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f61346n.s() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f10 != 0.0f || axisValue != 0.0f) {
                    p1((int) (axisValue * this.G2), (int) (f10 * this.H2), motionEvent, 1);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f61346n.t()) {
                    f10 = -axisValue2;
                    if (f10 != 0.0f) {
                        p1((int) (axisValue * this.G2), (int) (f10 * this.H2), motionEvent, 1);
                    }
                } else {
                    if (this.f61346n.s()) {
                        axisValue = axisValue2;
                        f10 = 0.0f;
                    } else {
                        f10 = 0.0f;
                        axisValue = 0.0f;
                    }
                    if (f10 != 0.0f) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f61364z) {
            return false;
        }
        this.f61354s = null;
        if (j0(motionEvent)) {
            C();
            return true;
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null) {
            return false;
        }
        boolean zS = layoutManager.s();
        boolean zT = this.f61346n.t();
        if (this.f61361x2 == null) {
            this.f61361x2 = VelocityTracker.obtain();
        }
        this.f61361x2.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.A) {
                this.A = false;
            }
            this.f61359w2 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.A2 = x10;
            this.f61363y2 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.B2 = y10;
            this.f61365z2 = y10;
            if (H2(motionEvent) || this.f61351p2 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                v2(1);
                b(1);
            }
            int[] iArr = this.Y2;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zS;
            if (zT) {
                i10 = (zS ? 1 : 0) | 2;
            }
            g(i10, 0);
        } else if (actionMasked == 1) {
            this.f61361x2.clear();
            b(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f61359w2);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f61351p2 != 1) {
                int i11 = x11 - this.f61363y2;
                int i12 = y11 - this.f61365z2;
                if (!zS || Math.abs(i11) <= this.C2) {
                    z10 = false;
                } else {
                    this.A2 = x11;
                    z10 = true;
                }
                if (zT && Math.abs(i12) > this.C2) {
                    this.B2 = y11;
                    z10 = true;
                }
                if (z10) {
                    v2(1);
                }
            }
        } else if (actionMasked == 3) {
            C();
        } else if (actionMasked == 5) {
            this.f61359w2 = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.A2 = x12;
            this.f61363y2 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.B2 = y12;
            this.f61365z2 = y12;
        } else if (actionMasked == 6) {
            A1(motionEvent);
        }
        return this.f61351p2 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        androidx.core.os.q0.b("RV OnLayout");
        S();
        Trace.endSection();
        this.f61358w = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null) {
            N(i10, i11);
            return;
        }
        boolean z10 = false;
        if (layoutManager.J0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f61346n.u1(this.f61331c, this.M2, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f61332c3 = z10;
            if (z10 || this.f61345m == null) {
                return;
            }
            if (this.M2.f61403e == 1) {
                T();
            }
            this.f61346n.a2(i10, i11);
            this.M2.f61408j = true;
            U();
            this.f61346n.d2(i10, i11);
            if (this.f61346n.h2()) {
                this.f61346n.a2(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.M2.f61408j = true;
                U();
                this.f61346n.d2(i10, i11);
            }
            this.f61334d3 = getMeasuredWidth();
            this.f61336e3 = getMeasuredHeight();
            return;
        }
        if (this.f61356u) {
            this.f61346n.u1(this.f61331c, this.M2, i10, i11);
            return;
        }
        if (this.C) {
            G2();
            x1();
            F1();
            y1();
            a0 a0Var = this.M2;
            if (a0Var.f61410l) {
                a0Var.f61406h = true;
            } else {
                this.f61335e.k();
                this.M2.f61406h = false;
            }
            this.C = false;
            I2(false);
        } else if (this.M2.f61410l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f61345m;
        if (hVar != null) {
            this.M2.f61404f = hVar.getItemCount();
        } else {
            this.M2.f61404f = 0;
        }
        G2();
        this.f61346n.u1(this.f61331c, this.M2, i10, i11);
        I2(false);
        this.M2.f61406h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i1()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f61333d = savedState;
        super.onRestoreInstanceState(savedState.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f61333d;
        if (savedState2 != null) {
            savedState.f61394c = savedState2.f61394c;
            return savedState;
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            savedState.f61394c = layoutManager.y1();
            return savedState;
        }
        savedState.f61394c = null;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        e1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2 A[PHI: r1
      0x00c2: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:40:0x00ab, B:44:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f61364z || this.A) {
            return false;
        }
        if (Z(motionEvent)) {
            C();
            return true;
        }
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null) {
            return false;
        }
        boolean zS = layoutManager.s();
        boolean zT = this.f61346n.t();
        if (this.f61361x2 == null) {
            this.f61361x2 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.Y2;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.Y2;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.f61359w2 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.A2 = x10;
            this.f61363y2 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.B2 = y10;
            this.f61365z2 = y10;
            int i10 = zS;
            if (zT) {
                i10 = (zS ? 1 : 0) | 2;
            }
            g(i10, 0);
        } else {
            if (actionMasked == 1) {
                this.f61361x2.addMovement(motionEventObtain);
                this.f61361x2.computeCurrentVelocity(1000, this.F2);
                float f10 = zS ? -this.f61361x2.getXVelocity(this.f61359w2) : 0.0f;
                float f11 = zT ? -this.f61361x2.getYVelocity(this.f61359w2) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !s0((int) f10, (int) f11)) {
                    v2(0);
                }
                Y1();
                motionEventObtain.recycle();
                return true;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f61359w2);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.A2 - x11;
                int iMax2 = this.B2 - y11;
                if (this.f61351p2 != 1) {
                    if (zS) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.C2) : Math.min(0, iMax + this.C2);
                        if (iMax != 0) {
                            z10 = true;
                        }
                        if (zT) {
                        }
                        if (z10) {
                        }
                    } else {
                        z10 = false;
                        if (zT) {
                            iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.C2) : Math.min(0, iMax2 + this.C2);
                            if (iMax2 != 0) {
                                z10 = true;
                            }
                        }
                        if (z10) {
                            v2(1);
                        }
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                if (this.f61351p2 == 1) {
                    int[] iArr3 = this.Z2;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iL1 = iMax - L1(iMax, motionEvent.getY());
                    int iM1 = iMax2 - M1(iMax2, motionEvent.getX());
                    if (a(zS ? iL1 : 0, zT ? iM1 : 0, this.Z2, this.X2, 0)) {
                        int[] iArr4 = this.Z2;
                        iL1 -= iArr4[0];
                        iM1 -= iArr4[1];
                        int[] iArr5 = this.Y2;
                        int i11 = iArr5[0];
                        int[] iArr6 = this.X2;
                        iArr5[0] = i11 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.X2;
                    this.A2 = x11 - iArr7[0];
                    this.B2 = y11 - iArr7[1];
                    if (b2(zS ? iL1 : 0, zT ? iM1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.n nVar = this.K2;
                    if (nVar != null && (iL1 != 0 || iM1 != 0)) {
                        nVar.f(this, iL1, iM1);
                    }
                }
            } else if (actionMasked == 3) {
                C();
            } else if (actionMasked == 5) {
                this.f61359w2 = motionEvent.getPointerId(actionIndex);
                int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.A2 = x12;
                this.f61363y2 = x12;
                int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.B2 = y12;
                this.f61365z2 = y12;
            } else if (actionMasked == 6) {
                A1(motionEvent);
            }
        }
        this.f61361x2.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @q0
    public e0 p0(int i10) {
        return r0(i10, false);
    }

    public void p2(@q0 LayoutManager layoutManager) {
        if (layoutManager == this.f61346n) {
            return;
        }
        J2();
        if (this.f61346n != null) {
            m mVar = this.Q1;
            if (mVar != null) {
                mVar.endAnimations();
            }
            this.f61346n.H1(this.f61331c);
            this.f61346n.I1(this.f61331c);
            this.f61331c.d();
            if (this.f61355t) {
                this.f61346n.L(this, this.f61331c);
            }
            this.f61346n.f2(null);
            this.f61346n = null;
        } else {
            this.f61331c.d();
        }
        this.f61337f.o();
        this.f61346n = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.f61367b != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f61367b.e0());
            }
            layoutManager.f2(this);
            if (this.f61355t) {
                this.f61346n.K(this);
            }
        }
        this.f61331c.Q();
        requestLayout();
    }

    public void q(@o0 o oVar) {
        r(oVar, -1);
    }

    @q0
    @Deprecated
    public e0 q0(int i10) {
        return r0(i10, false);
    }

    public void q1(@u0 int i10) {
        int iG = this.f61337f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f61337f.f(i11).offsetLeftAndRight(i10);
        }
    }

    public void q2(@q0 q qVar) {
        this.D2 = qVar;
    }

    public void r(@o0 o oVar, int i10) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            layoutManager.n("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f61352q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f61352q.add(oVar);
        } else {
            this.f61352q.add(i10, oVar);
        }
        m1();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    e0 r0(int i10, boolean z10) {
        int iJ = this.f61337f.j();
        e0 e0Var = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            e0 e0VarB0 = B0(this.f61337f.i(i11));
            if (e0VarB0 != null && !e0VarB0.isRemoved()) {
                if (z10) {
                    if (e0VarB0.mPosition != i10) {
                        continue;
                    } else {
                        if (!this.f61337f.n(e0VarB0.itemView)) {
                            return e0VarB0;
                        }
                        e0Var = e0VarB0;
                    }
                } else if (e0VarB0.getLayoutPosition() != i10) {
                    continue;
                }
            }
        }
        return e0Var;
    }

    public void r1(@u0 int i10) {
        int iG = this.f61337f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f61337f.f(i11).offsetTopAndBottom(i10);
        }
    }

    @Deprecated
    public void r2(@q0 s sVar) {
        this.N2 = sVar;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        e0 e0VarB0 = B0(view);
        if (e0VarB0 != null) {
            if (e0VarB0.isTmpDetached()) {
                e0VarB0.clearTmpDetachFlag();
            } else if (!e0VarB0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + e0VarB0 + e0());
            }
        } else if (f61308h3) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + e0());
        }
        view.clearAnimation();
        Q(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f61346n.w1(this, this.M2, view, view2) && view2 != null) {
            W1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f61346n.P1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f61353r.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f61353r.get(i10).e(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f61360x != 0 || this.f61364z) {
            this.f61362y = true;
        } else {
            super.requestLayout();
        }
    }

    public void s(@o0 p pVar) {
        if (this.E == null) {
            this.E = new ArrayList();
        }
        this.E.add(pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean s0(int i10, int i11) {
        int iMax;
        int i12;
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null || this.f61364z) {
            return false;
        }
        int iS = layoutManager.s();
        boolean zT = this.f61346n.t();
        if (iS == 0 || Math.abs(i10) < this.E2) {
            i10 = 0;
        }
        if (!zT || Math.abs(i11) < this.E2) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.M;
            if (edgeEffect == null || androidx.core.widget.i.d(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f61349p0;
                if (edgeEffect2 != null && androidx.core.widget.i.d(edgeEffect2) != 0.0f) {
                    if (z2(this.f61349p0, i10, getWidth())) {
                        this.f61349p0.onAbsorb(i10);
                        i10 = 0;
                    }
                    iMax = i10;
                    i10 = 0;
                }
                iMax = 0;
            } else {
                int i13 = -i10;
                if (z2(this.M, i13, getWidth())) {
                    this.M.onAbsorb(i13);
                    i10 = 0;
                }
                iMax = i10;
                i10 = 0;
            }
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.Q;
            if (edgeEffect3 == null || androidx.core.widget.i.d(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f61350p1;
                if (edgeEffect4 != null && androidx.core.widget.i.d(edgeEffect4) != 0.0f) {
                    if (z2(this.f61350p1, i11, getHeight())) {
                        this.f61350p1.onAbsorb(i11);
                        i11 = 0;
                    }
                    i12 = 0;
                }
                i12 = i11;
                i11 = 0;
            } else {
                int i14 = -i11;
                if (z2(this.Q, i14, getHeight())) {
                    this.Q.onAbsorb(i14);
                    i11 = 0;
                }
                i12 = 0;
            }
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.F2;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.F2;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.J2.b(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iS != 0 || zT;
            dispatchNestedFling(f10, f11, z10);
            q qVar = this.D2;
            if (qVar != null && qVar.a(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zT) {
                    iS = (iS == true ? 1 : 0) | 2;
                }
                g(iS, 1);
                int i17 = this.F2;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.F2;
                this.J2.b(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    void s1(int i10, int i11) {
        int iJ = this.f61337f.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            e0 e0VarB0 = B0(this.f61337f.i(i12));
            if (e0VarB0 != null && !e0VarB0.shouldIgnore() && e0VarB0.mPosition >= i10) {
                if (f61309i3) {
                    e0VarB0.toString();
                }
                e0VarB0.offsetPosition(i11, false);
                this.M2.f61405g = true;
            }
        }
        this.f61331c.w(i10, i11);
        requestLayout();
    }

    public void s2(boolean z10) {
        this.I2 = z10;
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager == null || this.f61364z) {
            return;
        }
        boolean zS = layoutManager.s();
        boolean zT = this.f61346n.t();
        if (zS || zT) {
            if (!zS) {
                i10 = 0;
            }
            if (!zT) {
                i11 = 0;
            }
            b2(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (A2(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f61340h) {
            e1();
        }
        this.f61340h = z10;
        super.setClipToPadding(z10);
        if (this.f61358w) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View, androidx.core.view.x0
    public void setNestedScrollingEnabled(boolean z10) {
        U0().p(z10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public boolean startNestedScroll(int i10) {
        return U0().r(i10);
    }

    @Override // android.view.View, androidx.core.view.x0
    public void stopNestedScroll() {
        U0().t();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f61364z) {
            A("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f61364z = true;
                this.A = true;
                J2();
                return;
            }
            this.f61364z = false;
            if (this.f61362y && this.f61346n != null && this.f61345m != null) {
                requestLayout();
            }
            this.f61362y = false;
        }
    }

    public void t(@o0 r rVar) {
        this.f61353r.add(rVar);
    }

    @q0
    public h t0() {
        return this.f61345m;
    }

    void t1(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f61337f.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            e0 e0VarB0 = B0(this.f61337f.i(i16));
            if (e0VarB0 != null && (i15 = e0VarB0.mPosition) >= i13 && i15 <= i12) {
                if (f61309i3) {
                    e0VarB0.toString();
                }
                if (e0VarB0.mPosition == i10) {
                    e0VarB0.offsetPosition(i11 - i10, false);
                } else {
                    e0VarB0.offsetPosition(i14, false);
                }
                this.M2.f61405g = true;
            }
        }
        this.f61331c.x(i10, i11);
        requestLayout();
    }

    public void t2(@q0 u uVar) {
        this.f61331c.K(uVar);
    }

    public void u(@o0 s sVar) {
        if (this.O2 == null) {
            this.O2 = new ArrayList();
        }
        this.O2.add(sVar);
    }

    int u0(e0 e0Var) {
        if (e0Var.hasAnyOfTheFlags(524) || !e0Var.isBound()) {
            return -1;
        }
        return this.f61335e.f(e0Var.mPosition);
    }

    void u1(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f61337f.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            e0 e0VarB0 = B0(this.f61337f.i(i13));
            if (e0VarB0 != null && !e0VarB0.shouldIgnore()) {
                int i14 = e0VarB0.mPosition;
                if (i14 >= i12) {
                    if (f61309i3) {
                        e0VarB0.toString();
                    }
                    e0VarB0.offsetPosition(-i11, z10);
                    this.M2.f61405g = true;
                } else if (i14 >= i10) {
                    if (f61309i3) {
                        e0VarB0.toString();
                    }
                    e0VarB0.flagRemovedAndOffsetPosition(i10 - 1, -i11, z10);
                    this.M2.f61405g = true;
                }
            }
        }
        this.f61331c.y(i10, i11, z10);
        requestLayout();
    }

    @Deprecated
    public void u2(@q0 w wVar) {
        this.f61347o = wVar;
    }

    public void v(@o0 w wVar) {
        androidx.core.util.t.b(wVar != null, "'listener' arg cannot be null.");
        this.f61348p.add(wVar);
    }

    long v0(e0 e0Var) {
        return this.f61345m.hasStableIds() ? e0Var.getItemId() : e0Var.mPosition;
    }

    public void v1(@o0 View view) {
    }

    void v2(int i10) {
        if (i10 == this.f61351p2) {
            return;
        }
        if (f61309i3) {
            new Exception();
        }
        this.f61351p2 = i10;
        if (i10 != 2) {
            K2();
        }
        W(i10);
    }

    void w(@o0 e0 e0Var, @q0 m.d dVar, @o0 m.d dVar2) {
        e0Var.setIsRecyclable(false);
        if (this.Q1.animateAppearance(e0Var, dVar, dVar2)) {
            D1();
        }
    }

    public int w0(@o0 View view) {
        e0 e0VarB0 = B0(view);
        if (e0VarB0 != null) {
            return e0VarB0.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public void w1(@o0 View view) {
    }

    public void w2(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 1) {
            this.C2 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.C2 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public long x0(@o0 View view) {
        e0 e0VarB0;
        h hVar = this.f61345m;
        if (hVar == null || !hVar.hasStableIds() || (e0VarB0 = B0(view)) == null) {
            return -1L;
        }
        return e0VarB0.getItemId();
    }

    void x1() {
        this.H++;
    }

    void y(@o0 e0 e0Var, @o0 m.d dVar, @q0 m.d dVar2) {
        p(e0Var);
        e0Var.setIsRecyclable(false);
        if (this.Q1.animateDisappearance(e0Var, dVar, dVar2)) {
            D1();
        }
    }

    public int y0(@o0 View view) {
        e0 e0VarB0 = B0(view);
        if (e0VarB0 != null) {
            return e0VarB0.getLayoutPosition();
        }
        return -1;
    }

    void y1() {
        z1(true);
    }

    public void y2(@q0 c0 c0Var) {
        this.f61331c.L(c0Var);
    }

    void z(String str) {
        if (i1()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + e0());
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(e0());
        throw new IllegalStateException(sbA.toString());
    }

    @Deprecated
    public int z0(@o0 View view) {
        return w0(view);
    }

    void z1(boolean z10) {
        int i10 = this.H - 1;
        this.H = i10;
        if (i10 < 1) {
            if (f61308h3 && i10 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + e0());
            }
            this.H = 0;
            if (z10) {
                R();
                Y();
            }
        }
    }

    public RecyclerView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.C1210a.f111243g);
    }

    @c1({c1.a.LIBRARY})
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f61394c;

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
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f61394c = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        void b(SavedState savedState) {
            this.f61394c = savedState.f61394c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f61394c, 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f61329b = new x();
        this.f61331c = new v();
        this.f61339g = new l0();
        this.f61341i = new a();
        this.f61342j = new Rect();
        this.f61343k = new Rect();
        this.f61344l = new RectF();
        this.f61348p = new ArrayList();
        this.f61352q = new ArrayList<>();
        this.f61353r = new ArrayList<>();
        this.f61360x = 0;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.L = V3;
        this.Q1 = new androidx.recyclerview.widget.j();
        this.f61351p2 = 0;
        this.f61359w2 = -1;
        this.G2 = Float.MIN_VALUE;
        this.H2 = Float.MIN_VALUE;
        this.I2 = true;
        this.J2 = new d0();
        this.L2 = f61318r3 ? new n.b() : null;
        this.M2 = new a0();
        this.P2 = false;
        this.Q2 = false;
        this.R2 = new n();
        this.S2 = false;
        this.V2 = new int[2];
        this.X2 = new int[2];
        this.Y2 = new int[2];
        this.Z2 = new int[2];
        this.f61328a3 = new ArrayList();
        this.f61330b3 = new b();
        this.f61334d3 = 0;
        this.f61336e3 = 0;
        this.f61338f3 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.C2 = viewConfiguration.getScaledTouchSlop();
        this.G2 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.H2 = viewConfiguration.getScaledVerticalScrollFactor();
        this.E2 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.F2 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f61327a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.Q1.setListener(this.R2);
        a1();
        c1();
        b1();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.D = (AccessibilityManager) getContext().getSystemService("accessibility");
        e2(new androidx.recyclerview.widget.b0(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.d.f111254a, i10, 0);
        y1.G1(this, context, a.d.f111254a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(a.d.f111263j);
        if (typedArrayObtainStyledAttributes.getInt(a.d.f111257d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f61340h = typedArrayObtainStyledAttributes.getBoolean(a.d.f111256c, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(a.d.f111258e, false);
        this.f61357v = z10;
        if (z10) {
            d1((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.d.f111261h), typedArrayObtainStyledAttributes.getDrawable(a.d.f111262i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.d.f111259f), typedArrayObtainStyledAttributes.getDrawable(a.d.f111260g));
        }
        typedArrayObtainStyledAttributes.recycle();
        M(context, string, attributeSet, i10, 0);
        int[] iArr = f61311k3;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        y1.G1(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        androidx.customview.poolingcontainer.a.h(this, true);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e0 f61390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f61391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f61392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f61393d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61391b = new Rect();
            this.f61392c = true;
            this.f61393d = false;
        }

        public int a() {
            return this.f61390a.getAbsoluteAdapterPosition();
        }

        public int b() {
            return this.f61390a.getBindingAdapterPosition();
        }

        @Deprecated
        public int c() {
            return this.f61390a.getBindingAdapterPosition();
        }

        public int d() {
            return this.f61390a.getLayoutPosition();
        }

        @Deprecated
        public int e() {
            return this.f61390a.getPosition();
        }

        public boolean f() {
            return this.f61390a.isUpdated();
        }

        public boolean g() {
            return this.f61390a.isRemoved();
        }

        public boolean h() {
            return this.f61390a.isInvalid();
        }

        public boolean i() {
            return this.f61390a.needsUpdate();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f61391b = new Rect();
            this.f61392c = true;
            this.f61393d = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f61391b = new Rect();
            this.f61392c = true;
            this.f61393d = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61391b = new Rect();
            this.f61392c = true;
            this.f61393d = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f61391b = new Rect();
            this.f61392c = true;
            this.f61393d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f61346n;
        if (layoutManager != null) {
            return layoutManager.R(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + e0());
    }
}