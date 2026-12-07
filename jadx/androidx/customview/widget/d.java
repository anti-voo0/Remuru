package androidx.customview.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.g0;
import androidx.annotation.u0;
import androidx.core.view.y1;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 4;
    public static final int G = 8;
    public static final int H = 15;
    public static final int I = 1;
    public static final int J = 2;
    public static final int K = 3;
    private static final int L = 20;
    private static final int M = 256;
    private static final int N = 600;
    private static final boolean O = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f44528z = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44530b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f44532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f44533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f44534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f44535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f44536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f44537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f44538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f44539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f44540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f44541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f44542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f44543o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f44544p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final OverScroller f44546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0380d f44547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f44548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f44549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f44550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Interpolator f44551w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f44527y = "ViewDragHelper";
    private static final Interpolator P = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44531c = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f44552x = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.U(0);
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return d.this.f44551w.getInterpolation(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.customview.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC0380d {
        public int a(View view, int i10, int i11) {
            return 0;
        }

        public int b(View view, int i10, int i11) {
            return 0;
        }

        public int c(int i10) {
            return i10;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i10, int i11) {
        }

        public boolean g(int i10) {
            return false;
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }

        public void j(int i10) {
        }

        public void k(View view, int i10, int i11, @u0 int i12, @u0 int i13) {
        }

        public void l(View view, float f10, float f11) {
        }

        public abstract boolean m(View view, int i10);
    }

    private d(Context context, ViewGroup viewGroup, AbstractC0380d abstractC0380d) {
        R(viewGroup, "Parent view may not be null");
        R(abstractC0380d, "Callback may not be null");
        this.f44550v = viewGroup;
        this.f44547s = abstractC0380d;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f44544p = i10;
        this.f44543o = i10;
        this.f44530b = viewConfiguration.getScaledTouchSlop();
        this.f44541m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f44542n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f44551w = P;
        this.f44546r = new OverScroller(context, new c());
    }

    private int E(int i10, int i11) {
        int i12 = i10 < this.f44550v.getLeft() + this.f44543o ? 1 : 0;
        if (i11 < this.f44550v.getTop() + this.f44543o) {
            i12 |= 4;
        }
        if (i10 > this.f44550v.getRight() - this.f44543o) {
            i12 |= 2;
        }
        return i11 > this.f44550v.getBottom() - this.f44543o ? i12 | 8 : i12;
    }

    private boolean M(int i10) {
        return L(i10);
    }

    private void P() {
        this.f44540l.computeCurrentVelocity(1000, this.f44541m);
        s(j(this.f44540l.getXVelocity(this.f44531c), this.f44542n, this.f44541m), j(this.f44540l.getYVelocity(this.f44531c), this.f44542n, this.f44541m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.d$d] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void Q(float f10, float f11, int i10) {
        boolean zF = f(f10, f11, i10, 1);
        ?? r02 = zF;
        if (f(f11, f10, i10, 4)) {
            r02 = (zF ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (f(f10, f11, i10, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (f(f11, f10, i10, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f44537i;
            iArr[i10] = iArr[i10] | r04;
            this.f44547s.f(r04, i10);
        }
    }

    private static <T> T R(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    private void S(float f10, float f11, int i10) {
        v(i10);
        float[] fArr = this.f44532d;
        this.f44534f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f44533e;
        this.f44535g[i10] = f11;
        fArr2[i10] = f11;
        this.f44536h[i10] = E((int) f10, (int) f11);
        this.f44539k |= 1 << i10;
    }

    private void T(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (M(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f44534f[pointerId] = x10;
                this.f44535g[pointerId] = y10;
            }
        }
    }

    private boolean f(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f44536h[i10] & i11) != i11 || (this.f44545q & i11) == 0 || (this.f44538j[i10] & i11) == i11 || (this.f44537i[i10] & i11) == i11) {
            return false;
        }
        float f12 = this.f44530b;
        if (fAbs <= f12 && fAbs2 <= f12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f44547s.getClass();
        }
        return (this.f44537i[i10] & i11) == 0 && fAbs > ((float) this.f44530b);
    }

    private boolean i(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f44547s.d(view) > 0;
        boolean z11 = this.f44547s.e(view) > 0;
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f44530b) : z11 && Math.abs(f11) > ((float) this.f44530b);
        }
        float f12 = (f11 * f11) + (f10 * f10);
        int i10 = this.f44530b;
        return f12 > ((float) (i10 * i10));
    }

    private float j(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        return fAbs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    private int k(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        return iAbs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    private void l() {
        float[] fArr = this.f44532d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f44533e, 0.0f);
        Arrays.fill(this.f44534f, 0.0f);
        Arrays.fill(this.f44535g, 0.0f);
        Arrays.fill(this.f44536h, 0);
        Arrays.fill(this.f44537i, 0);
        Arrays.fill(this.f44538j, 0);
        this.f44539k = 0;
    }

    private void m(int i10) {
        if (this.f44532d == null || !L(i10)) {
            return;
        }
        this.f44532d[i10] = 0.0f;
        this.f44533e[i10] = 0.0f;
        this.f44534f[i10] = 0.0f;
        this.f44535g[i10] = 0.0f;
        this.f44536h[i10] = 0;
        this.f44537i[i10] = 0;
        this.f44538j[i10] = 0;
        this.f44539k = (~(1 << i10)) & this.f44539k;
    }

    private int n(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f44550v.getWidth();
        float f10 = width / 2;
        float fT = (t(Math.min(1.0f, Math.abs(i10) / width)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fT / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int o(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iK = k(i12, (int) this.f44542n, (int) this.f44541m);
        int iK2 = k(i13, (int) this.f44542n, (int) this.f44541m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iK);
        int iAbs4 = Math.abs(iK2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iK != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iK2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((n(i11, iK2, this.f44547s.e(view)) * (f12 / f13)) + (n(i10, iK, this.f44547s.d(view)) * f14));
    }

    public static d q(ViewGroup viewGroup, float f10, AbstractC0380d abstractC0380d) {
        d dVarR = r(viewGroup, abstractC0380d);
        dVarR.f44530b = (int) ((1.0f / f10) * dVarR.f44530b);
        return dVarR;
    }

    public static d r(ViewGroup viewGroup, AbstractC0380d abstractC0380d) {
        return new d(viewGroup.getContext(), viewGroup, abstractC0380d);
    }

    private void s(float f10, float f11) {
        this.f44549u = true;
        this.f44547s.l(this.f44548t, f10, f11);
        this.f44549u = false;
        if (this.f44529a == 1) {
            U(0);
        }
    }

    private float t(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void u(int i10, int i11, int i12, int i13) {
        int left = this.f44548t.getLeft();
        int top = this.f44548t.getTop();
        if (i12 != 0) {
            i10 = this.f44547s.a(this.f44548t, i10, i12);
            y1.j1(this.f44548t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f44547s.b(this.f44548t, i11, i13);
            y1.k1(this.f44548t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f44547s.k(this.f44548t, i14, i15, i14 - left, i15 - top);
    }

    private void v(int i10) {
        float[] fArr = this.f44532d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f44533e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f44534f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f44535g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f44536h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f44537i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f44538j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f44532d = fArr2;
            this.f44533e = fArr3;
            this.f44534f = fArr4;
            this.f44535g = fArr5;
            this.f44536h = iArr;
            this.f44537i = iArr2;
            this.f44538j = iArr3;
        }
    }

    private boolean y(int i10, int i11, int i12, int i13) {
        int left = this.f44548t.getLeft();
        int top = this.f44548t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f44546r.abortAnimation();
            U(0);
            return false;
        }
        int iO = o(this.f44548t, i14, i15, i12, i13);
        this.f44551w = P;
        this.f44546r.startScroll(left, top, i14, i15, iO);
        U(2);
        return true;
    }

    private boolean z(int i10, int i11, int i12, Interpolator interpolator) {
        int left = this.f44548t.getLeft();
        int top = this.f44548t.getTop();
        int i13 = i10 - left;
        int i14 = i11 - top;
        if (i13 == 0 && i14 == 0) {
            this.f44546r.abortAnimation();
            U(0);
            return false;
        }
        if (interpolator != null) {
            this.f44551w = interpolator;
        } else {
            this.f44551w = P;
        }
        this.f44546r.startScroll(left, top, i13, i14, i12);
        U(2);
        return true;
    }

    public int A() {
        return this.f44531c;
    }

    public View B() {
        return this.f44548t;
    }

    @u0
    public int C() {
        return this.f44544p;
    }

    @u0
    public int D() {
        return this.f44543o;
    }

    public float F() {
        return this.f44542n;
    }

    @u0
    public int G() {
        return this.f44530b;
    }

    public int H() {
        return this.f44529a;
    }

    public boolean I(int i10, int i11) {
        return N(this.f44548t, i10, i11);
    }

    public boolean J(int i10) {
        int[] iArr = this.f44536h;
        if (iArr == null) {
            return false;
        }
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (K(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean K(int i10, int i11) {
        int[] iArr;
        return (!L(i11) || (iArr = this.f44536h) == null || (i10 & iArr[i11]) == 0) ? false : true;
    }

    public boolean L(int i10) {
        return ((1 << i10) & this.f44539k) != 0;
    }

    public boolean N(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void O(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            d();
        }
        if (this.f44540l == null) {
            this.f44540l = VelocityTracker.obtain();
        }
        this.f44540l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewW = w((int) x10, (int) y10);
            S(x10, y10, pointerId);
            c0(viewW, pointerId);
            int i12 = this.f44536h[pointerId] & this.f44545q;
            if (i12 != 0) {
                this.f44547s.h(i12, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f44529a == 1) {
                P();
            }
            d();
            return;
        }
        if (actionMasked == 2) {
            if (this.f44529a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i11 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i11);
                    if (M(pointerId2)) {
                        float x11 = motionEvent.getX(i11);
                        float y11 = motionEvent.getY(i11);
                        float f10 = x11 - this.f44532d[pointerId2];
                        float f11 = y11 - this.f44533e[pointerId2];
                        Q(f10, f11, pointerId2);
                        if (this.f44529a != 1) {
                            View viewW2 = w((int) x11, (int) y11);
                            if (i(viewW2, f10, f11) && c0(viewW2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i11++;
                }
            } else {
                if (!M(this.f44531c) || (iFindPointerIndex = motionEvent.findPointerIndex(this.f44531c)) == -1) {
                    return;
                }
                float x12 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f44534f;
                int i13 = this.f44531c;
                int i14 = (int) (x12 - fArr[i13]);
                int i15 = (int) (y12 - this.f44535g[i13]);
                u(this.f44548t.getLeft() + i14, this.f44548t.getTop() + i15, i14, i15);
            }
            T(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f44529a == 1) {
                s(0.0f, 0.0f);
            }
            d();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            S(x13, y13, pointerId3);
            if (this.f44529a != 0) {
                if (I((int) x13, (int) y13)) {
                    c0(this.f44548t, pointerId3);
                    return;
                }
                return;
            } else {
                c0(w((int) x13, (int) y13), pointerId3);
                int i16 = this.f44536h[pointerId3] & this.f44545q;
                if (i16 != 0) {
                    this.f44547s.h(i16, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f44529a == 1 && pointerId4 == this.f44531c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f44531c) {
                    View viewW3 = w((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f44548t;
                    if (viewW3 == view && c0(view, pointerId5)) {
                        i10 = this.f44531c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                P();
            }
        }
        m(pointerId4);
    }

    void U(int i10) {
        this.f44550v.removeCallbacks(this.f44552x);
        if (this.f44529a != i10) {
            this.f44529a = i10;
            this.f44547s.j(i10);
            if (this.f44529a == 0) {
                this.f44548t = null;
            }
        }
    }

    public void V(@u0 @g0(from = 0) int i10) {
        this.f44543o = i10;
    }

    public void W(int i10) {
        this.f44545q = i10;
    }

    public void X(float f10) {
        this.f44542n = f10;
    }

    public boolean Y(int i10, int i11) {
        if (this.f44549u) {
            return y(i10, i11, (int) this.f44540l.getXVelocity(this.f44531c), (int) this.f44540l.getYVelocity(this.f44531c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Z(MotionEvent motionEvent) {
        View viewW;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            d();
        }
        if (this.f44540l == null) {
            this.f44540l = VelocityTracker.obtain();
        }
        this.f44540l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            S(x10, y10, pointerId);
            View viewW2 = w((int) x10, (int) y10);
            if (viewW2 == this.f44548t && this.f44529a == 2) {
                c0(viewW2, pointerId);
            }
            int i10 = this.f44536h[pointerId] & this.f44545q;
            if (i10 != 0) {
                this.f44547s.h(i10, pointerId);
            }
        } else if (actionMasked == 1) {
            d();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    float x11 = motionEvent.getX(actionIndex);
                    float y11 = motionEvent.getY(actionIndex);
                    S(x11, y11, pointerId2);
                    int i11 = this.f44529a;
                    if (i11 == 0) {
                        int i12 = this.f44536h[pointerId2] & this.f44545q;
                        if (i12 != 0) {
                            this.f44547s.h(i12, pointerId2);
                        }
                    } else if (i11 == 2 && (viewW = w((int) x11, (int) y11)) == this.f44548t) {
                        c0(viewW, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    m(motionEvent.getPointerId(actionIndex));
                }
            }
        } else if (this.f44532d != null && this.f44533e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i13 = 0; i13 < pointerCount; i13++) {
                int pointerId3 = motionEvent.getPointerId(i13);
                if (M(pointerId3)) {
                    float x12 = motionEvent.getX(i13);
                    float y12 = motionEvent.getY(i13);
                    float f10 = x12 - this.f44532d[pointerId3];
                    float f11 = y12 - this.f44533e[pointerId3];
                    View viewW3 = w((int) x12, (int) y12);
                    boolean zI = i(viewW3, f10, f11);
                    if (zI) {
                        int left = viewW3.getLeft();
                        int i14 = (int) f10;
                        int iA = this.f44547s.a(viewW3, left + i14, i14);
                        int top = viewW3.getTop();
                        int i15 = (int) f11;
                        int iB = this.f44547s.b(viewW3, top + i15, i15);
                        int iD = this.f44547s.d(viewW3);
                        int iE = this.f44547s.e(viewW3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        Q(f10, f11, pointerId3);
                        if (this.f44529a == 1 || (zI && c0(viewW3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            T(motionEvent);
        }
        return this.f44529a == 1;
    }

    public void a() {
        d();
        if (this.f44529a == 2) {
            int currX = this.f44546r.getCurrX();
            int currY = this.f44546r.getCurrY();
            this.f44546r.abortAnimation();
            int currX2 = this.f44546r.getCurrX();
            int currY2 = this.f44546r.getCurrY();
            this.f44547s.k(this.f44548t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        this.f44551w = P;
        U(0);
    }

    public boolean a0(View view, int i10, int i11) {
        this.f44548t = view;
        this.f44531c = -1;
        boolean zY = y(i10, i11, 0, 0);
        if (!zY && this.f44529a == 0 && this.f44548t != null) {
            this.f44548t = null;
        }
        return zY;
    }

    public boolean b0(View view, int i10, int i11, int i12, Interpolator interpolator) {
        this.f44548t = view;
        this.f44531c = -1;
        boolean z10 = z(i10, i11, i12, interpolator);
        if (!z10 && this.f44529a == 0 && this.f44548t != null) {
            this.f44548t = null;
        }
        return z10;
    }

    protected boolean c(View view, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom() && c(childAt, true, i10, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z10) {
            return view.canScrollHorizontally(-i10) || view.canScrollVertically(-i11);
        }
        return false;
    }

    boolean c0(View view, int i10) {
        if (view == this.f44548t && this.f44531c == i10) {
            return true;
        }
        if (view == null || !this.f44547s.m(view, i10)) {
            return false;
        }
        this.f44531c = i10;
        e(view, i10);
        return true;
    }

    public void d() {
        this.f44531c = -1;
        l();
        VelocityTracker velocityTracker = this.f44540l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f44540l = null;
        }
    }

    public void e(View view, int i10) {
        if (view.getParent() != this.f44550v) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f44550v + ")");
        }
        this.f44548t = view;
        this.f44531c = i10;
        this.f44547s.i(view, i10);
        U(1);
    }

    public boolean g(int i10) {
        float[] fArr = this.f44532d;
        if (fArr == null) {
            return false;
        }
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (h(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(int i10, int i11) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        if (L(i11)) {
            boolean z10 = (i10 & 1) == 1;
            boolean z11 = (i10 & 2) == 2;
            float[] fArr4 = this.f44532d;
            if (fArr4 != null && (fArr = this.f44533e) != null && (fArr2 = this.f44534f) != null && (fArr3 = this.f44535g) != null) {
                float f10 = fArr2[i11] - fArr4[i11];
                float f11 = fArr3[i11] - fArr[i11];
                if (z10 && z11) {
                    float f12 = (f11 * f11) + (f10 * f10);
                    int i12 = this.f44530b;
                    if (f12 > i12 * i12) {
                    }
                } else if (!z10 ? !(!z11 || Math.abs(f11) <= this.f44530b) : Math.abs(f10) > this.f44530b) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(boolean z10) {
        if (this.f44529a == 2) {
            boolean zComputeScrollOffset = this.f44546r.computeScrollOffset();
            int currX = this.f44546r.getCurrX();
            int currY = this.f44546r.getCurrY();
            int left = currX - this.f44548t.getLeft();
            int top = currY - this.f44548t.getTop();
            if (left != 0) {
                y1.j1(this.f44548t, left);
            }
            if (top != 0) {
                y1.k1(this.f44548t, top);
            }
            if (left != 0 || top != 0) {
                this.f44547s.k(this.f44548t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f44546r.getFinalX() && currY == this.f44546r.getFinalY()) {
                this.f44546r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f44550v.post(this.f44552x);
                } else {
                    U(0);
                }
            }
        }
        return this.f44529a == 2;
    }

    public View w(int i10, int i11) {
        for (int childCount = this.f44550v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f44550v.getChildAt(this.f44547s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void x(int i10, int i11, int i12, int i13) {
        if (!this.f44549u) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.f44551w = P;
        this.f44546r.fling(this.f44548t.getLeft(), this.f44548t.getTop(), (int) this.f44540l.getXVelocity(this.f44531c), (int) this.f44540l.getYVelocity(this.f44531c), i10, i12, i11, i13);
        U(2);
    }
}