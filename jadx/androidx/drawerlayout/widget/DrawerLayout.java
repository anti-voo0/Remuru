package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.core.graphics.m;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.f0;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.w;
import x1.a;

/* JADX INFO: loaded from: classes2.dex */
public class DrawerLayout extends ViewGroup implements androidx.customview.widget.c {
    private static final int A2 = 64;
    private static final int B2 = -1728053248;
    private static final int C2 = 160;
    private static final int D2 = 400;
    private static final boolean E2 = false;
    private static final boolean F2 = true;
    private static final float G2 = 1.0f;
    static final boolean I2;
    private static final boolean J2;
    private static boolean L2 = false;
    public static final int Q1 = 1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f45316p1 = 0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f45317p2 = 2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f45318w2 = 0;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f45319x2 = 1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f45320y2 = 2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f45321z2 = 3;
    private CharSequence A;
    private Object B;
    private boolean C;
    private Drawable D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private final ArrayList<View> H;
    private Rect I;
    private Matrix L;
    private final i0 M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f45322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f45323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f45326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f45327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.customview.widget.d f45328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.customview.widget.d f45329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f45330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f45331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f45332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f45333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f45334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f45335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f45336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f45337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f45338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f45339r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private e f45340s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<e> f45341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f45342u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f45343v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f45344w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f45345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f45346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f45347z;
    private static final String Q = "DrawerLayout";
    private static final String K2 = "androidx.drawerlayout.widget.DrawerLayout";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f45315p0 = {R.attr.colorPrimaryDark};
    static final int[] H2 = {R.attr.layout_gravity};

    class a implements i0 {
        a() {
        }

        @Override // androidx.core.view.accessibility.i0
        public boolean a(@o0 View view, @q0 i0.a aVar) {
            if (!DrawerLayout.this.F(view) || DrawerLayout.this.s(view) == 2) {
                return false;
            }
            DrawerLayout.this.f(view);
            return true;
        }
    }

    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).U(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    class c extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f45362a = new Rect();

        c() {
        }

        private void a(b0 b0Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.C(childAt)) {
                    b0Var.c(childAt);
                }
            }
        }

        private void b(b0 b0Var, b0 b0Var2) {
            Rect rect = this.f45362a;
            b0Var2.t(rect);
            b0Var.f1(rect);
            b0Var.r2(b0Var2.N0());
            b0Var.P1(b0Var2.S());
            b0Var.k1(b0Var2.y());
            b0Var.p1(b0Var2.D());
            b0Var.v1(b0Var2.x0());
            b0Var.z1(b0Var2.A0());
            b0Var.b1(b0Var2.p0());
            b0Var.a2(b0Var2.J0());
            b0Var.a(b0Var2.p());
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewP = DrawerLayout.this.p();
            if (viewP == null) {
                return true;
            }
            CharSequence charSequenceT = DrawerLayout.this.t(DrawerLayout.this.u(viewP));
            if (charSequenceT == null) {
                return true;
            }
            text.add(charSequenceT);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            if (DrawerLayout.I2) {
                super.onInitializeAccessibilityNodeInfo(view, b0Var);
            } else {
                b0 b0VarR0 = b0.R0(b0Var);
                super.onInitializeAccessibilityNodeInfo(view, b0VarR0);
                b0Var.c2(view);
                Object objQ0 = y1.q0(view);
                if (objQ0 instanceof View) {
                    b0Var.R1((View) objQ0);
                }
                b(b0Var, b0VarR0);
                a(b0Var, (ViewGroup) view);
            }
            b0Var.k1("androidx.drawerlayout.widget.DrawerLayout");
            b0Var.y1(false);
            b0Var.z1(false);
            b0Var.W0(b0.a.f43784f);
            b0Var.W0(b0.a.f43785g);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.I2 || DrawerLayout.C(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    static final class d extends androidx.core.view.a {
        d() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            if (DrawerLayout.C(view)) {
                return;
            }
            b0Var.R1(null);
        }
    }

    public interface e {
        void a(@o0 View view);

        void b(@o0 View view);

        void c(int i10);

        void d(@o0 View view, float f10);
    }

    public static abstract class f implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(int i10) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void d(View view, float f10) {
        }
    }

    private class g extends d.AbstractC0380d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.customview.widget.d f45365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f45366c = new a();

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.o();
            }
        }

        g(int i10) {
            this.f45364a = i10;
        }

        private void n() {
            View viewN = DrawerLayout.this.n(this.f45364a == 3 ? 5 : 3);
            if (viewN != null) {
                DrawerLayout.this.f(viewN);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(View view, int i10, int i11) {
            if (DrawerLayout.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int d(View view) {
            if (DrawerLayout.this.G(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void f(int i10, int i11) {
            View viewN = (i10 & 1) == 1 ? DrawerLayout.this.n(3) : DrawerLayout.this.n(5);
            if (viewN == null || DrawerLayout.this.s(viewN) != 0) {
                return;
            }
            this.f45365b.e(viewN, i11);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void h(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f45366c, 160L);
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void i(View view, int i10) {
            ((LayoutParams) view.getLayoutParams()).f45353c = false;
            n();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void j(int i10) {
            DrawerLayout.this.k0(i10, this.f45365b.B());
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = (DrawerLayout.this.c(view, 3) ? i10 + r3 : DrawerLayout.this.getWidth() - i10) / view.getWidth();
            DrawerLayout.this.d0(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void l(View view, float f10, float f11) {
            int i10;
            float fV = DrawerLayout.this.v(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fV > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fV > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f45365b.Y(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(View view, int i10) {
            return DrawerLayout.this.G(view) && DrawerLayout.this.c(view, this.f45364a) && DrawerLayout.this.s(view) == 0;
        }

        void o() {
            View viewN;
            int width;
            int iD = this.f45365b.D();
            boolean z10 = this.f45364a == 3;
            if (z10) {
                viewN = DrawerLayout.this.n(3);
                width = (viewN != null ? -viewN.getWidth() : 0) + iD;
            } else {
                viewN = DrawerLayout.this.n(5);
                width = DrawerLayout.this.getWidth() - iD;
            }
            if (viewN != null) {
                if (((!z10 || viewN.getLeft() >= width) && (z10 || viewN.getLeft() <= width)) || DrawerLayout.this.s(viewN) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewN.getLayoutParams();
                this.f45365b.a0(viewN, width, viewN.getTop());
                layoutParams.f45353c = true;
                DrawerLayout.this.invalidate();
                n();
                DrawerLayout.this.b();
            }
        }

        public void p() {
            DrawerLayout.this.removeCallbacks(this.f45366c);
        }

        public void q(androidx.customview.widget.d dVar) {
            this.f45365b = dVar;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        I2 = true;
        J2 = true;
        L2 = i10 >= 29;
    }

    public DrawerLayout(@o0 Context context) {
        this(context, null);
    }

    private boolean A() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).f45353c) {
                return true;
            }
        }
        return false;
    }

    private boolean B() {
        return p() != null;
    }

    static boolean C(View view) {
        return (y1.Z(view) == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    private boolean J(float f10, float f11, View view) {
        if (this.I == null) {
            this.I = new Rect();
        }
        view.getHitRect(this.I);
        return this.I.contains((int) f10, (int) f11);
    }

    private void K(Drawable drawable, int i10) {
        if (drawable == null || !drawable.isAutoMirrored()) {
            return;
        }
        drawable.setLayoutDirection(i10);
    }

    private Drawable R() {
        int iE0 = y1.e0(this);
        if (iE0 == 0) {
            Drawable drawable = this.D;
            if (drawable != null) {
                K(drawable, iE0);
                return this.D;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                K(drawable2, iE0);
                return this.E;
            }
        }
        return this.F;
    }

    private Drawable S() {
        int iE0 = y1.e0(this);
        if (iE0 == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                K(drawable, iE0);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.D;
            if (drawable2 != null) {
                K(drawable2, iE0);
                return this.D;
            }
        }
        return this.G;
    }

    private void T() {
        if (J2) {
            return;
        }
        this.f45345x = R();
        this.f45346y = S();
    }

    private void i0(View view) {
        b0.a aVar = b0.a.f43804z;
        y1.y1(view, aVar.b());
        if (!F(view) || s(view) == 2) {
            return;
        }
        y1.B1(view, aVar, null, this.M);
    }

    private void j0(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || G(childAt)) && !(z10 && childAt == view)) {
                y1.a2(childAt, 4);
            } else {
                y1.a2(childAt, 1);
            }
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventX = x(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventX);
            motionEventX.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent x(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.L == null) {
                this.L = new Matrix();
            }
            matrix.invert(this.L);
            motionEventObtain.transform(this.L);
        }
        return motionEventObtain;
    }

    static String y(int i10) {
        return (i10 & 3) == 3 ? "LEFT" : (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    private static boolean z(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    boolean D(View view) {
        return ((LayoutParams) view.getLayoutParams()).f45351a == 0;
    }

    public boolean E(int i10) {
        View viewN = n(i10);
        if (viewN != null) {
            return F(viewN);
        }
        return false;
    }

    public boolean F(@o0 View view) {
        if (G(view)) {
            return (((LayoutParams) view.getLayoutParams()).f45354d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean G(View view) {
        int absoluteGravity = Gravity.getAbsoluteGravity(((LayoutParams) view.getLayoutParams()).f45351a, y1.e0(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public boolean H(int i10) {
        View viewN = n(i10);
        if (viewN != null) {
            return I(viewN);
        }
        return false;
    }

    public boolean I(@o0 View view) {
        if (G(view)) {
            return ((LayoutParams) view.getLayoutParams()).f45352b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void L(View view, float f10) {
        float fV = v(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fV * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        d0(view, f10);
    }

    public void M(int i10) {
        N(i10, true);
    }

    public void N(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            P(viewN, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + y(i10));
        }
    }

    public void O(@o0 View view) {
        P(view, true);
    }

    public void P(@o0 View view, boolean z10) {
        if (!G(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f45334m) {
            layoutParams.f45352b = 1.0f;
            layoutParams.f45354d = 1;
            j0(view, true);
            i0(view);
        } else if (z10) {
            layoutParams.f45354d |= 2;
            if (c(view, 3)) {
                this.f45328g.a0(view, 0, view.getTop());
            } else {
                this.f45329h.a0(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            L(view, 1.0f);
            k0(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void Q(@o0 e eVar) {
        List<e> list;
        if (eVar == null || (list = this.f45341t) == null) {
            return;
        }
        list.remove(eVar);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void U(Object obj, boolean z10) {
        this.B = obj;
        this.C = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void V(float f10) {
        this.f45323b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (G(childAt)) {
                y1.W1(childAt, this.f45323b);
            }
        }
    }

    @Deprecated
    public void W(e eVar) {
        e eVar2 = this.f45340s;
        if (eVar2 != null) {
            Q(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f45340s = eVar;
    }

    public void X(int i10) {
        Y(i10, 3);
        Y(i10, 5);
    }

    public void Y(int i10, int i11) {
        View viewN;
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, y1.e0(this));
        if (i11 == 3) {
            this.f45335n = i10;
        } else if (i11 == 5) {
            this.f45336o = i10;
        } else if (i11 == 8388611) {
            this.f45337p = i10;
        } else if (i11 == 8388613) {
            this.f45338q = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f45328g : this.f45329h).d();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewN = n(absoluteGravity)) != null) {
                O(viewN);
                return;
            }
            return;
        }
        View viewN2 = n(absoluteGravity);
        if (viewN2 != null) {
            f(viewN2);
        }
    }

    public void Z(int i10, @o0 View view) {
        if (G(view)) {
            Y(i10, ((LayoutParams) view.getLayoutParams()).f45351a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void a(@o0 e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f45341t == null) {
            this.f45341t = new ArrayList();
        }
        this.f45341t.add(eVar);
    }

    public void a0(@v int i10, int i11) {
        b0(androidx.core.content.e.getDrawable(getContext(), i10), i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!G(childAt)) {
                this.H.add(childAt);
            } else if (F(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.H.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = this.H.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (o() != null || G(view)) {
            y1.a2(view, 4);
        } else {
            y1.a2(view, 1);
        }
        if (I2) {
            return;
        }
        y1.I1(view, this.f45322a);
    }

    void b() {
        if (this.f45339r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f45339r = true;
    }

    public void b0(Drawable drawable, int i10) {
        if (J2) {
            return;
        }
        if ((i10 & f0.f43904b) == 8388611) {
            this.D = drawable;
        } else if ((i10 & f0.f43905c) == 8388613) {
            this.E = drawable;
        } else if ((i10 & 3) == 3) {
            this.F = drawable;
        } else if ((i10 & 5) != 5) {
            return;
        } else {
            this.G = drawable;
        }
        T();
        invalidate();
    }

    boolean c(View view, int i10) {
        return (u(view) & i10) == i10;
    }

    public void c0(int i10, @q0 CharSequence charSequence) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, y1.e0(this));
        if (absoluteGravity == 3) {
            this.f45347z = charSequence;
        } else if (absoluteGravity == 5) {
            this.A = charSequence;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // androidx.customview.widget.c
    public void close() {
        d(f0.f43904b);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i10).getLayoutParams()).f45352b);
        }
        this.f45326e = fMax;
        boolean zP = this.f45328g.p(true);
        boolean zP2 = this.f45329h.p(true);
        if (zP || zP2) {
            y1.u1(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    void d0(View view, float f10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f10 == layoutParams.f45352b) {
            return;
        }
        layoutParams.f45352b = f10;
        l(view, f10);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f45326e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (J(x10, y10, childAt) && !D(childAt) && m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zD = D(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zD) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && z(childAt) && G(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f45326e;
        if (f10 > 0.0f && zD) {
            this.f45327f.setColor((this.f45325d & y1.f44346x) | (((int) ((((-16777216) & r14) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f45327f);
            return zDrawChild;
        }
        if (this.f45345x != null && c(view, 3)) {
            int intrinsicWidth = this.f45345x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f45328g.D(), 1.0f));
            this.f45345x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f45345x.setAlpha((int) (fMax * 255.0f));
            this.f45345x.draw(canvas);
            return zDrawChild;
        }
        if (this.f45346y != null && c(view, 5)) {
            int intrinsicWidth2 = this.f45346y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f45329h.D(), 1.0f));
            this.f45346y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f45346y.setAlpha((int) (fMax2 * 255.0f));
            this.f45346y.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            g(viewN, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + y(i10));
        }
    }

    public void e0(@l int i10) {
        this.f45325d = i10;
        invalidate();
    }

    public void f(@o0 View view) {
        g(view, true);
    }

    public void f0(int i10) {
        this.f45344w = i10 != 0 ? androidx.core.content.e.getDrawable(getContext(), i10) : null;
        invalidate();
    }

    public void g(@o0 View view, boolean z10) {
        if (!G(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f45334m) {
            layoutParams.f45352b = 0.0f;
            layoutParams.f45354d = 0;
        } else if (z10) {
            layoutParams.f45354d |= 4;
            if (c(view, 3)) {
                this.f45328g.a0(view, -view.getWidth(), view.getTop());
            } else {
                this.f45329h.a0(view, getWidth(), view.getTop());
            }
        } else {
            L(view, 0.0f);
            k0(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void g0(@q0 Drawable drawable) {
        this.f45344w = drawable;
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public void h() {
        i(false);
    }

    public void h0(@l int i10) {
        this.f45344w = new ColorDrawable(i10);
        invalidate();
    }

    void i(boolean z10) {
        int childCount = getChildCount();
        boolean zA0 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (G(childAt) && (!z10 || layoutParams.f45353c)) {
                zA0 |= c(childAt, 3) ? this.f45328g.a0(childAt, -childAt.getWidth(), childAt.getTop()) : this.f45329h.a0(childAt, getWidth(), childAt.getTop());
                layoutParams.f45353c = false;
            }
        }
        this.f45330i.p();
        this.f45331j.p();
        if (zA0) {
            invalidate();
        }
    }

    @Override // androidx.customview.widget.c
    public boolean isOpen() {
        return E(f0.f43904b);
    }

    void j(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f45354d & 1) == 1) {
            layoutParams.f45354d = 0;
            List<e> list = this.f45341t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f45341t.get(size).b(view);
                }
            }
            j0(view, false);
            i0(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void k(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f45354d & 1) == 0) {
            layoutParams.f45354d = 1;
            List<e> list = this.f45341t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f45341t.get(size).a(view);
                }
            }
            j0(view, true);
            i0(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void k0(int i10, View view) {
        int i11;
        int iH = this.f45328g.H();
        int iH2 = this.f45329h.H();
        if (iH == 1 || iH2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iH != 2 && iH2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((LayoutParams) view.getLayoutParams()).f45352b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i11 != this.f45332k) {
            this.f45332k = i11;
            List<e> list = this.f45341t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f45341t.get(size).getClass();
                }
            }
        }
    }

    void l(View view, float f10) {
        List<e> list = this.f45341t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f45341t.get(size).d(view, f10);
            }
        }
    }

    View n(int i10) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, y1.e0(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((u(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((LayoutParams) childAt.getLayoutParams()).f45354d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f45334m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f45334m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.C || this.f45344w == null) {
            return;
        }
        Object obj = this.B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f45344w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f45344w.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewW;
        int actionMasked = motionEvent.getActionMasked();
        boolean Z = this.f45328g.Z(motionEvent) | this.f45329h.Z(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f45342u = x10;
            this.f45343v = y10;
            z10 = this.f45326e > 0.0f && (viewW = this.f45328g.w((int) x10, (int) y10)) != null && D(viewW);
            this.f45339r = false;
        } else if (actionMasked == 1) {
            i(true);
            this.f45339r = false;
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            } else if (this.f45328g.g(3)) {
                this.f45330i.p();
                this.f45331j.p();
            }
            z10 = false;
        }
        return Z || z10 || A() || this.f45339r;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !B()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewP = p();
        if (viewP != null && s(viewP) == 0) {
            h();
        }
        return viewP != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f45333l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (D(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (layoutParams.f45352b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        f10 = (i15 - r11) / f12;
                        i14 = i15 - ((int) (layoutParams.f45352b * f12));
                    }
                    boolean z12 = f10 != layoutParams.f45352b ? z11 : false;
                    int i18 = layoutParams.f45351a & w.Y1;
                    if (i18 == 16) {
                        int i19 = i13 - i11;
                        int i20 = (i19 - measuredHeight) / 2;
                        int i21 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i20 < i21) {
                            i20 = i21;
                        } else {
                            int i22 = i20 + measuredHeight;
                            int i23 = i19 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i22 > i23) {
                                i20 = i23 - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i20, measuredWidth + i14, measuredHeight + i20);
                    } else if (i18 != 80) {
                        int i24 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i14, i24, measuredWidth + i14, measuredHeight + i24);
                    } else {
                        int i25 = i13 - i11;
                        childAt.layout(i14, (i25 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i25 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z12) {
                        d0(childAt, f10);
                    }
                    int i26 = layoutParams.f45352b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i26) {
                        childAt.setVisibility(i26);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (L2 && (rootWindowInsets = getRootWindowInsets()) != null) {
            m mVarN = o3.L(rootWindowInsets).n();
            androidx.customview.widget.d dVar = this.f45328g;
            dVar.V(Math.max(dVar.C(), mVarN.f43020a));
            androidx.customview.widget.d dVar2 = this.f45329h;
            dVar2.V(Math.max(dVar2.C(), mVarN.f43022c));
        }
        this.f45333l = false;
        this.f45334m = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.B != null && y1.Y(this);
        int iE0 = y1.e0(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.f45351a, iE0);
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.B;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.B;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (D(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!G(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (J2) {
                        float fV = y1.V(childAt);
                        float f10 = this.f45323b;
                        if (fV != f10) {
                            y1.W1(childAt, f10);
                        }
                    }
                    int iU = u(childAt) & 7;
                    boolean z13 = iU == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException(android.support.v4.media.c.a(new StringBuilder("Child drawer has absolute gravity "), y(iU), " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f45324c + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewN;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        int i10 = savedState.f45355c;
        if (i10 != 0 && (viewN = n(i10)) != null) {
            O(viewN);
        }
        int i11 = savedState.f45356d;
        if (i11 != 3) {
            Y(i11, 3);
        }
        int i12 = savedState.f45357e;
        if (i12 != 3) {
            Y(i12, 5);
        }
        int i13 = savedState.f45358f;
        if (i13 != 3) {
            Y(i13, f0.f43904b);
        }
        int i14 = savedState.f45359g;
        if (i14 != 3) {
            Y(i14, f0.f43905c);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        T();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
            int i11 = layoutParams.f45354d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                savedState.f45355c = layoutParams.f45351a;
                break;
            }
        }
        savedState.f45356d = this.f45335n;
        savedState.f45357e = this.f45336o;
        savedState.f45358f = this.f45337p;
        savedState.f45359g = this.f45338q;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View viewO;
        this.f45328g.O(motionEvent);
        this.f45329h.O(motionEvent);
        int action = motionEvent.getAction() & 255;
        boolean z10 = false;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f45342u = x10;
            this.f45343v = y10;
            this.f45339r = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            i(true);
            this.f45339r = false;
            return true;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        View viewW = this.f45328g.w((int) x11, (int) y11);
        if (viewW == null || !D(viewW)) {
            z10 = true;
        } else {
            float f10 = x11 - this.f45342u;
            float f11 = y11 - this.f45343v;
            int iG = this.f45328g.G();
            if ((f11 * f11) + (f10 * f10) >= iG * iG || (viewO = o()) == null || s(viewO) == 2) {
            }
        }
        i(z10);
        return true;
    }

    @Override // androidx.customview.widget.c
    public void open() {
        M(f0.f43904b);
    }

    View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (G(childAt) && I(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public float q() {
        if (J2) {
            return this.f45323b;
        }
        return 0.0f;
    }

    public int r(int i10) {
        int iE0 = y1.e0(this);
        if (i10 == 3) {
            int i11 = this.f45335n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iE0 == 0 ? this.f45337p : this.f45338q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f45336o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iE0 == 0 ? this.f45338q : this.f45337p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f45337p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iE0 == 0 ? this.f45335n : this.f45336o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f45338q;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iE0 == 0 ? this.f45336o : this.f45335n;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f45333l) {
            return;
        }
        super.requestLayout();
    }

    public int s(@o0 View view) {
        if (G(view)) {
            return r(((LayoutParams) view.getLayoutParams()).f45351a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @q0
    public CharSequence t(int i10) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, y1.e0(this));
        if (absoluteGravity == 3) {
            return this.f45347z;
        }
        if (absoluteGravity == 5) {
            return this.A;
        }
        return null;
    }

    int u(View view) {
        return Gravity.getAbsoluteGravity(((LayoutParams) view.getLayoutParams()).f45351a, y1.e0(this));
    }

    float v(View view) {
        return ((LayoutParams) view.getLayoutParams()).f45352b;
    }

    @q0
    public Drawable w() {
        return this.f45344w;
    }

    public DrawerLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.C1337a.f119506b);
    }

    public DrawerLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f45322a = new d();
        this.f45325d = B2;
        this.f45327f = new Paint();
        this.f45334m = true;
        this.f45335n = 3;
        this.f45336o = 3;
        this.f45337p = 3;
        this.f45338q = 3;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.M = new a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f45324c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        g gVar = new g(3);
        this.f45330i = gVar;
        g gVar2 = new g(5);
        this.f45331j = gVar2;
        androidx.customview.widget.d dVarQ = androidx.customview.widget.d.q(this, 1.0f, gVar);
        this.f45328g = dVarQ;
        dVarQ.W(1);
        dVarQ.X(f11);
        gVar.q(dVarQ);
        androidx.customview.widget.d dVarQ2 = androidx.customview.widget.d.q(this, 1.0f, gVar2);
        this.f45329h = dVarQ2;
        dVarQ2.W(2);
        dVarQ2.X(f11);
        gVar2.q(dVarQ2);
        setFocusableInTouchMode(true);
        y1.a2(this, 1);
        y1.I1(this, new c());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f45315p0);
            try {
                this.f45344w = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.j.f119621g, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(a.j.f119622h)) {
                this.f45323b = typedArrayObtainStyledAttributes2.getDimension(a.j.f119622h, 0.0f);
            } else {
                this.f45323b = getResources().getDimension(a.c.f119530h);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.H = new ArrayList<>();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f45348e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f45349f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f45350g = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f45352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f45353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f45354d;

        public LayoutParams(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f45351a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.H2);
            this.f45351a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f45351a = 0;
        }

        public LayoutParams(int i10, int i11, int i12) {
            this(i10, i11);
            this.f45351a = i12;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f45351a = 0;
            this.f45351a = layoutParams.f45351a;
        }

        public LayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f45351a = 0;
        }

        public LayoutParams(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f45351a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f45355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f45356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f45357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f45358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f45359g;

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

        public SavedState(@o0 Parcel parcel, @q0 ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f45355c = 0;
            this.f45355c = parcel.readInt();
            this.f45356d = parcel.readInt();
            this.f45357e = parcel.readInt();
            this.f45358f = parcel.readInt();
            this.f45359g = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f45355c);
            parcel.writeInt(this.f45356d);
            parcel.writeInt(this.f45357e);
            parcel.writeInt(this.f45358f);
            parcel.writeInt(this.f45359g);
        }

        public SavedState(@o0 Parcelable parcelable) {
            super(parcelable);
            this.f45355c = 0;
        }
    }
}