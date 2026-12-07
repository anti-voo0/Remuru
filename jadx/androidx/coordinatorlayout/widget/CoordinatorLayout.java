package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x;
import androidx.camera.camera2.internal.q2;
import androidx.core.util.s;
import androidx.core.view.a1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import androidx.core.view.f0;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.core.view.z0;
import androidx.customview.view.AbsSavedState;
import j1.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.io.j;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes2.dex */
public class CoordinatorLayout extends ViewGroup implements z0, a1 {
    static final int A = 0;
    static final int B = 1;
    static final int C = 2;
    static final Comparator<View> D;
    private static final s.a<Rect> E;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f41994u = "CoordinatorLayout";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f41995v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f41996w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f41997x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Class<?>[] f41998y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final ThreadLocal<Map<String, Constructor<Behavior>>> f41999z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<View> f42000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.b<View> f42001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<View> f42002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f42003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f42004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f42005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f42006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f42007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f42009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f42010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f42011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f42012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f42013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o3 f42014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f42015p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f42016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f42017r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d1 f42018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c1 f42019t;

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        public static void M(@o0 View view, @q0 Object obj) {
            ((f) view.getLayoutParams()).f42040r = obj;
        }

        @q0
        public static Object l(@o0 View view) {
            return ((f) view.getLayoutParams()).f42040r;
        }

        @Deprecated
        public void A(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13, int i14) {
        }

        public void B(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13, int i14, @o0 int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            A(coordinatorLayout, v10, view, i10, i11, i12, i13, i14);
        }

        @Deprecated
        public void C(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10) {
        }

        public void D(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10, int i11) {
        }

        public boolean E(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Rect rect, boolean z10) {
            return false;
        }

        public void F(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Parcelable parcelable) {
        }

        @q0
        public Parcelable G(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean H(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10) {
            return false;
        }

        public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, @o0 View view2, int i10, int i11) {
            return false;
        }

        @Deprecated
        public void J(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view) {
        }

        public void K(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10) {
        }

        public boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
            return false;
        }

        public boolean d(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
            return false;
        }

        public boolean i(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 Rect rect) {
            return false;
        }

        @l
        public int j(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
            return -16777216;
        }

        @x(from = 0.0d, to = 1.0d)
        public float k(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10) {
            return 0.0f;
        }

        public boolean m(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view) {
            return false;
        }

        @o0
        public o3 n(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 o3 o3Var) {
            return o3Var;
        }

        public void o(@o0 f fVar) {
        }

        public boolean p(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view) {
            return false;
        }

        public void q(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view) {
        }

        public void r() {
        }

        public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
            return false;
        }

        public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10) {
            return false;
        }

        public boolean u(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, int i10, int i11, int i12, int i13) {
            return false;
        }

        public boolean v(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, float f10, float f11, boolean z10) {
            return false;
        }

        public boolean w(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, float f10, float f11) {
            return false;
        }

        @Deprecated
        public void x(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, @o0 int[] iArr) {
        }

        public void y(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, @o0 int[] iArr, int i12) {
        }

        @Deprecated
        public void z(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 View view, int i10, int i11, int i12, int i13) {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }
    }

    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            return CoordinatorLayout.this.n0(o3Var);
        }
    }

    public interface b {
        @o0
        Behavior d();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface c {
        Class<? extends Behavior> value();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f42017r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.V(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f42017r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.V(0);
            return true;
        }
    }

    static class h implements Comparator<View> {
        h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fK0 = y1.K0(view);
            float fK02 = y1.K0(view2);
            if (fK0 > fK02) {
                return -1;
            }
            return fK0 < fK02 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f41995v = r02 != null ? r02.getName() : null;
        D = new h();
        f41998y = new Class[]{Context.class, AttributeSet.class};
        f41999z = new ThreadLocal<>();
        E = new s.c(12);
    }

    public CoordinatorLayout(@o0 Context context) {
        this(context, null);
    }

    private void H(View view, int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int i13 = fVar.f42025c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int absoluteGravity2 = Gravity.getAbsoluteGravity(g0(fVar.f42026d), i10);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & w.Y1;
        int i16 = absoluteGravity2 & 7;
        int i17 = absoluteGravity2 & w.Y1;
        int iWidth = i16 != 1 ? i16 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i17 != 16 ? i17 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i14 == 1) {
            iWidth -= i11 / 2;
        } else if (i14 != 5) {
            iWidth -= i11;
        }
        if (i15 == 16) {
            iHeight -= i12 / 2;
        } else if (i15 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    private int I(int i10) {
        int[] iArr = this.f42009j;
        if (iArr == null) {
            toString();
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        toString();
        return 0;
    }

    private void N(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator<View> comparator = D;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean O(View view) {
        return this.f42001b.j(view);
    }

    private void Q(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f42014o != null && y1.Y(this) && !view.getFitsSystemWindows()) {
            rectA.left = this.f42014o.p() + rectA.left;
            rectA.top = this.f42014o.r() + rectA.top;
            rectA.right -= this.f42014o.q();
            rectA.bottom -= this.f42014o.o();
        }
        Rect rectA2 = a();
        Gravity.apply(g0(fVar.f42025c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i10);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        rectA.setEmpty();
        s.a<Rect> aVar = E;
        aVar.b(rectA);
        rectA2.setEmpty();
        aVar.b(rectA2);
    }

    private void R(View view, View view2, int i10) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            F(view2, rectA);
            G(view, i10, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            rectA.setEmpty();
            s.a<Rect> aVar = E;
            aVar.b(rectA);
            rectA2.setEmpty();
            aVar.b(rectA2);
        }
    }

    private void S(View view, int i10, int i11) {
        f fVar = (f) view.getLayoutParams();
        int i12 = fVar.f42025c;
        if (i12 == 0) {
            i12 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i11);
        int i13 = absoluteGravity & 7;
        int i14 = absoluteGravity & w.Y1;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int I = I(i10) - measuredWidth;
        if (i13 == 1) {
            I += measuredWidth / 2;
        } else if (i13 == 5) {
            I += measuredWidth;
        }
        int i15 = i14 != 16 ? i14 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(I, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i15, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void T(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (y1.a1(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            Behavior behaviorF = fVar.f();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (behaviorF == null || !behaviorF.i(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            rectA2.setEmpty();
            s.a<Rect> aVar = E;
            aVar.b(rectA2);
            if (rectA.isEmpty()) {
                rectA.setEmpty();
                aVar.b(rectA);
                return;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(fVar.f42030h, i10);
            boolean z12 = true;
            if ((absoluteGravity & 48) != 48 || (i15 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f42032j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                j0(view, i16 - i15);
                z10 = true;
            }
            if ((absoluteGravity & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f42032j) < (i14 = rect.bottom)) {
                j0(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                j0(view, 0);
            }
            if ((absoluteGravity & 3) != 3 || (i12 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f42031i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                i0(view, i13 - i12);
                z11 = true;
            }
            if ((absoluteGravity & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f42031i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                i0(view, width - i11);
            }
            if (!z12) {
                i0(view, 0);
            }
            rectA.setEmpty();
            aVar.b(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Behavior Y(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f41995v;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + j.f116242a + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<Behavior>>> threadLocal = f41999z;
            Map<String, Constructor<Behavior>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f41998y);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException(q2.a("Could not inflate Behavior subclass ", str), e10);
        }
    }

    private boolean Z(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f42002c;
        N(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zS = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = list.get(i11);
            f fVar = (f) view.getLayoutParams();
            Behavior behaviorF = fVar.f();
            if (!(zS || z10) || actionMasked == 0) {
                if (!zS && behaviorF != null) {
                    if (i10 == 0) {
                        zS = behaviorF.s(this, view, motionEvent);
                    } else if (i10 == 1) {
                        zS = behaviorF.L(this, view, motionEvent);
                    }
                    if (zS) {
                        this.f42010k = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zJ = fVar.j(this, view);
                z10 = zJ && !zC;
                if (zJ && !z10) {
                    break;
                }
            } else if (behaviorF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i10 == 0) {
                    behaviorF.s(this, view, motionEventObtain);
                } else if (i10 == 1) {
                    behaviorF.L(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zS;
    }

    @o0
    private static Rect a() {
        Rect rectA = E.a();
        return rectA == null ? new Rect() : rectA;
    }

    private void a0() {
        this.f42000a.clear();
        this.f42001b.c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVarL = L(childAt);
            fVarL.d(this, childAt);
            this.f42001b.b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (fVarL.b(this, childAt, childAt2)) {
                        if (!this.f42001b.d(childAt2)) {
                            this.f42001b.b(childAt2);
                        }
                        this.f42001b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f42000a.addAll(this.f42001b.i());
        Collections.reverse(this.f42000a);
    }

    private static void c0(@o0 Rect rect) {
        rect.setEmpty();
        E.b(rect);
    }

    private void e0(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            Behavior behaviorF = ((f) childAt.getLayoutParams()).f();
            if (behaviorF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    behaviorF.s(this, childAt, motionEventObtain);
                } else {
                    behaviorF.L(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((f) getChildAt(i11).getLayoutParams()).n();
        }
        this.f42010k = null;
        this.f42007h = false;
    }

    private static int f(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
    }

    private static int f0(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    private void g(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    private static int g0(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= f0.f43904b;
        }
        return (i10 & w.Y1) == 0 ? i10 | 48 : i10;
    }

    private static int h0(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    private void i0(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f42031i;
        if (i11 != i10) {
            y1.j1(view, i10 - i11);
            fVar.f42031i = i10;
        }
    }

    private void j0(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f42032j;
        if (i11 != i10) {
            y1.k1(view, i10 - i11);
            fVar.f42032j = i10;
        }
    }

    private o3 l(o3 o3Var) {
        Behavior behaviorF;
        if (o3Var.A()) {
            return o3Var;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (y1.Y(childAt) && (behaviorF = ((f) childAt.getLayoutParams()).f()) != null) {
                o3Var = behaviorF.n(this, childAt, o3Var);
                if (o3Var.A()) {
                    return o3Var;
                }
            }
        }
        return o3Var;
    }

    private void o0() {
        if (!y1.Y(this)) {
            y1.l2(this, null);
            return;
        }
        if (this.f42018s == null) {
            this.f42018s = new a();
        }
        y1.l2(this, this.f42018s);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void B(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            F(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @o0
    public List<View> C(@o0 View view) {
        List<View> listH = this.f42001b.h(view);
        this.f42003d.clear();
        if (listH != null) {
            this.f42003d.addAll(listH);
        }
        return this.f42003d;
    }

    @m1
    final List<View> D() {
        a0();
        return Collections.unmodifiableList(this.f42000a);
    }

    @o0
    public List<View> E(@o0 View view) {
        List listG = this.f42001b.g(view);
        this.f42003d.clear();
        if (listG != null) {
            this.f42003d.addAll(listG);
        }
        return this.f42003d;
    }

    void F(View view, Rect rect) {
        androidx.coordinatorlayout.widget.c.a(this, view, rect);
    }

    void G(View view, int i10, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        H(view, i10, rect, rect2, fVar, measuredWidth, measuredHeight);
        g(fVar, rect2, measuredWidth, measuredHeight);
    }

    void J(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public final o3 K() {
        return this.f42014o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    f L(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f42024b) {
            if (view instanceof b) {
                fVar.q(((b) view).d());
                fVar.f42024b = true;
                return fVar;
            }
            c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (c) superclass.getAnnotation(c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    fVar.q(cVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception unused) {
                    cVar.value().getName();
                }
            }
            fVar.f42024b = true;
        }
        return fVar;
    }

    @q0
    public Drawable M() {
        return this.f42016q;
    }

    public boolean P(@o0 View view, int i10, int i11) {
        Rect rectA = a();
        F(view, rectA);
        try {
            return rectA.contains(i10, i11);
        } finally {
            rectA.setEmpty();
            E.b(rectA);
        }
    }

    void U(View view, int i10) {
        Behavior behaviorF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f42033k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            F(fVar.f42033k, rectA);
            B(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            H(view, i10, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z10 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            g(fVar, rectA3, measuredWidth, measuredHeight);
            int i11 = rectA3.left - rectA2.left;
            int i12 = rectA3.top - rectA2.top;
            if (i11 != 0) {
                y1.j1(view, i11);
            }
            if (i12 != 0) {
                y1.k1(view, i12);
            }
            if (z10 && (behaviorF = fVar.f()) != null) {
                behaviorF.p(this, view, fVar.f42033k);
            }
            rectA.setEmpty();
            s.a<Rect> aVar = E;
            aVar.b(rectA);
            rectA2.setEmpty();
            aVar.b(rectA2);
            rectA3.setEmpty();
            aVar.b(rectA3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void V(int i10) {
        int i11;
        boolean zP;
        int iE0 = y1.e0(this);
        int size = this.f42000a.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f42000a.get(i12);
            f fVar = (f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (fVar.f42034l == this.f42000a.get(i13)) {
                        U(view, iE0);
                    }
                }
                B(view, true, rectA2);
                if (fVar.f42029g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar.f42029g, iE0);
                    int i14 = absoluteGravity & w.Y1;
                    if (i14 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i14 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i15 = absoluteGravity & 7;
                    if (i15 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i15 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar.f42030h != 0 && view.getVisibility() == 0) {
                    T(view, rectA, iE0);
                }
                if (i10 != 2) {
                    J(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        b0(view, rectA2);
                        for (i11 = i12 + 1; i11 < size; i11++) {
                            View view2 = this.f42000a.get(i11);
                            f fVar2 = (f) view2.getLayoutParams();
                            Behavior behaviorF = fVar2.f();
                            if (behaviorF != null && behaviorF.m(this, view2, view)) {
                                if (i10 == 0 && fVar2.g()) {
                                    fVar2.l();
                                } else {
                                    if (i10 != 2) {
                                        zP = behaviorF.p(this, view2, view);
                                    } else {
                                        behaviorF.q(this, view2, view);
                                        zP = true;
                                    }
                                    if (i10 == 1) {
                                        fVar2.r(zP);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i11 < size) {
                    }
                }
            }
        }
        rectA.setEmpty();
        s.a<Rect> aVar = E;
        aVar.b(rectA);
        rectA2.setEmpty();
        aVar.b(rectA2);
        rectA3.setEmpty();
        aVar.b(rectA3);
    }

    public void W(@o0 View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f42033k;
        if (view2 != null) {
            R(view, view2, i10);
            return;
        }
        int i11 = fVar.f42027e;
        if (i11 >= 0) {
            S(view, i11, i10);
        } else {
            Q(view, i10);
        }
    }

    public void X(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    void b0(View view, Rect rect) {
        ((f) view.getLayoutParams()).s(rect);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    void d() {
        if (this.f42008i) {
            if (this.f42012m == null) {
                this.f42012m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f42012m);
        }
        this.f42013n = true;
    }

    void d0() {
        if (this.f42008i && this.f42012m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f42012m);
        }
        this.f42013n = false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        Behavior behavior = ((f) view.getLayoutParams()).f42023a;
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f42016q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.b1
    public int getNestedScrollAxes() {
        return this.f42019t.a();
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public void k0(@q0 Drawable drawable) {
        Drawable drawable2 = this.f42016q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f42016q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f42016q.setState(getDrawableState());
                }
                this.f42016q.setLayoutDirection(y1.e0(this));
                this.f42016q.setVisible(getVisibility() == 0, false);
                this.f42016q.setCallback(this);
            }
            y1.u1(this);
        }
    }

    public void l0(@l int i10) {
        k0(new ColorDrawable(i10));
    }

    public void m(@o0 View view) {
        List listG = this.f42001b.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < listG.size(); i10++) {
            View view2 = (View) listG.get(i10);
            Behavior behaviorF = ((f) view2.getLayoutParams()).f();
            if (behaviorF != null) {
                behaviorF.p(this, view2, view);
            }
        }
    }

    public void m0(@v int i10) {
        k0(i10 != 0 ? androidx.core.content.e.getDrawable(getContext(), i10) : null);
    }

    public boolean n(@o0 View view, @o0 View view2) {
        boolean z10 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect rectA = a();
        B(view, view.getParent() != this, rectA);
        Rect rectA2 = a();
        B(view2, view2.getParent() != this, rectA2);
        try {
            if (rectA.left <= rectA2.right && rectA.top <= rectA2.bottom && rectA.right >= rectA2.left) {
                if (rectA.bottom >= rectA2.top) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            rectA.setEmpty();
            s.a<Rect> aVar = E;
            aVar.b(rectA);
            rectA2.setEmpty();
            aVar.b(rectA2);
        }
    }

    final o3 n0(o3 o3Var) {
        if (Objects.equals(this.f42014o, o3Var)) {
            return o3Var;
        }
        this.f42014o = o3Var;
        boolean z10 = false;
        boolean z11 = o3Var != null && o3Var.r() > 0;
        this.f42015p = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        o3 o3VarL = l(o3Var);
        requestLayout();
        return o3VarL;
    }

    @Override // androidx.core.view.z0
    public void o(View view, View view2, int i10, int i11) {
        Behavior behaviorF;
        View view3;
        View view4;
        int i12;
        int i13;
        this.f42019t.c(view, view2, i10, i11);
        this.f42011l = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.k(i11) && (behaviorF = fVar.f()) != null) {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                behaviorF.D(this, childAt, view3, view4, i12, i13);
            } else {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e0(false);
        if (this.f42013n) {
            if (this.f42012m == null) {
                this.f42012m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f42012m);
        }
        if (this.f42014o == null && y1.Y(this)) {
            y1.C1(this);
        }
        this.f42008i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e0(false);
        if (this.f42013n && this.f42012m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f42012m);
        }
        View view = this.f42011l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f42008i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f42015p || this.f42016q == null) {
            return;
        }
        o3 o3Var = this.f42014o;
        int iR = o3Var != null ? o3Var.r() : 0;
        if (iR > 0) {
            this.f42016q.setBounds(0, 0, getWidth(), iR);
            this.f42016q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            e0(true);
        }
        boolean Z = Z(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return Z;
        }
        e0(true);
        return Z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Behavior behaviorF;
        int iE0 = y1.e0(this);
        int size = this.f42000a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = this.f42000a.get(i14);
            if (view.getVisibility() != 8 && ((behaviorF = ((f) view.getLayoutParams()).f()) == null || !behaviorF.t(this, view, iE0))) {
                W(view, iE0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behaviorF;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        View view;
        int i24;
        int i25;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.a0();
        coordinatorLayout.v();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iE0 = y1.e0(coordinatorLayout);
        boolean z10 = iE0 == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i26 = paddingLeft + paddingRight;
        int i27 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f42014o != null && coordinatorLayout.getFitsSystemWindows();
        int size3 = coordinatorLayout.f42000a.size();
        int i28 = 0;
        int iCombineMeasuredStates = 0;
        while (i28 < size3) {
            View view2 = coordinatorLayout.f42000a.get(i28);
            int i29 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i18 = size3;
                i15 = i28;
                i24 = paddingRight;
                i20 = iE0;
                suggestedMinimumWidth = i29;
                i16 = paddingLeft;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i30 = fVar.f42027e;
                if (i30 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                } else {
                    int I = coordinatorLayout.I(i30);
                    int i31 = fVar.f42025c;
                    if (i31 == 0) {
                        i31 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i31, iE0) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((absoluteGravity == 3 && !z10) || (absoluteGravity == 5 && z10)) {
                        iMax = Math.max(0, (size - paddingRight) - I);
                    } else if ((absoluteGravity == 5 && !z10) || (absoluteGravity == 3 && z10)) {
                        iMax = Math.max(0, I - paddingLeft);
                    }
                    int i32 = i28;
                    i14 = iMax;
                    i13 = i32;
                    if (z11 || view2.getFitsSystemWindows()) {
                        i15 = i13;
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        i15 = i13;
                        int iQ = coordinatorLayout.f42014o.q() + coordinatorLayout.f42014o.p();
                        int iO = coordinatorLayout.f42014o.o() + coordinatorLayout.f42014o.r();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iQ, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iO, mode2);
                    }
                    behaviorF = fVar.f();
                    if (behaviorF == null) {
                        i18 = size3;
                        int i33 = iMakeMeasureSpec;
                        view = view2;
                        i16 = paddingLeft;
                        i17 = i29;
                        i20 = iE0;
                        i21 = i12;
                        i24 = paddingRight;
                        i25 = iCombineMeasuredStates;
                        int i34 = iMakeMeasureSpec2;
                        boolean zU = behaviorF.u(this, view, i33, i14, i34, 0);
                        i23 = i33;
                        i19 = i14;
                        i22 = i34;
                        if (zU) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i17, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax2 = Math.max(i21, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i25, view.getMeasuredState());
                        suggestedMinimumHeight = iMax2;
                    } else {
                        i16 = paddingLeft;
                        i17 = i29;
                        i18 = size3;
                        i19 = i14;
                        i20 = iE0;
                        i21 = i12;
                        i22 = iMakeMeasureSpec2;
                        i23 = iMakeMeasureSpec;
                        view = view2;
                        i24 = paddingRight;
                        i25 = iCombineMeasuredStates;
                    }
                    View view3 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.X(view3, i23, i19, i22, 0);
                    view = view3;
                    suggestedMinimumWidth = Math.max(i17, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax22 = Math.max(i21, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i25, view.getMeasuredState());
                    suggestedMinimumHeight = iMax22;
                }
                i13 = i28;
                i14 = 0;
                if (z11) {
                    i15 = i13;
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                    behaviorF = fVar.f();
                    if (behaviorF == null) {
                    }
                    View view32 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.X(view32, i23, i19, i22, 0);
                    view = view32;
                    suggestedMinimumWidth = Math.max(i17, view.getMeasuredWidth() + i26 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax222 = Math.max(i21, view.getMeasuredHeight() + i27 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i25, view.getMeasuredState());
                    suggestedMinimumHeight = iMax222;
                }
            }
            i28 = i15 + 1;
            paddingLeft = i16;
            paddingRight = i24;
            size3 = i18;
            iE0 = i20;
        }
        int i35 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & i35), View.resolveSizeAndState(suggestedMinimumHeight, i11, i35 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.k(0)) {
                    fVar.f();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onNestedPreFling(View view, float f10, float f11) {
        Behavior behaviorF;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zW = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.k(0) && (behaviorF = fVar.f()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zW |= behaviorF.w(this, childAt, view2, f12, f13);
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zW;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        u(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        s(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        o(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        SparseArray<Parcelable> sparseArray = savedState.f42020c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            Behavior behaviorF = L(childAt).f();
            if (id2 != -1 && behaviorF != null && (parcelable2 = sparseArray.get(id2)) != null) {
                behaviorF.F(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableG;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            Behavior behaviorF = ((f) childAt.getLayoutParams()).f();
            if (id2 != -1 && behaviorF != null && (parcelableG = behaviorF.G(this, childAt)) != null) {
                sparseArray.append(id2, parcelableG);
            }
        }
        savedState.f42020c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return x(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public void onStopNestedScroll(View view) {
        p(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean Z;
        boolean zL;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f42010k == null) {
            Z = Z(motionEvent, 1);
            if (!Z) {
                zL = false;
            }
            motionEventObtain = null;
            if (this.f42010k != null) {
                zL |= super.onTouchEvent(motionEvent);
            } else if (Z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zL;
            }
            e0(false);
            return zL;
        }
        Z = false;
        Behavior behaviorF = ((f) this.f42010k.getLayoutParams()).f();
        if (behaviorF != null) {
            zL = behaviorF.L(this, this.f42010k, motionEvent);
        }
        motionEventObtain = null;
        if (this.f42010k != null) {
        }
        if (motionEventObtain != null) {
        }
        if (actionMasked == 1) {
        }
        e0(false);
        return zL;
    }

    @Override // androidx.core.view.z0
    public void p(View view, int i10) {
        this.f42019t.e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.k(i10)) {
                Behavior behaviorF = fVar.f();
                if (behaviorF != null) {
                    behaviorF.K(this, childAt, view, i10);
                }
                fVar.m(i10);
                fVar.l();
            }
        }
        this.f42011l = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        Behavior behaviorF = ((f) view.getLayoutParams()).f();
        if (behaviorF == null || !behaviorF.E(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f42007h) {
            return;
        }
        e0(false);
        this.f42007h = true;
    }

    @Override // androidx.core.view.z0
    public void s(View view, int i10, int i11, int i12, int i13, int i14) {
        w(view, i10, i11, i12, i13, 0, this.f42006g);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        o0();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f42017r = onHierarchyChangeListener;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f42016q;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f42016q.setVisible(z10, false);
    }

    @Override // androidx.core.view.z0
    public void u(View view, int i10, int i11, int[] iArr, int i12) {
        Behavior behaviorF;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.k(i12) && (behaviorF = fVar.f()) != null) {
                    int[] iArr2 = this.f42005f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorF.y(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f42005f;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f42005f;
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            V(1);
        }
    }

    void v() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            if (this.f42001b.j(getChildAt(i10))) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (z10 != this.f42013n) {
            if (z10) {
                d();
            } else {
                d0();
            }
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f42016q;
    }

    @Override // androidx.core.view.a1
    public void w(@o0 View view, int i10, int i11, int i12, int i13, int i14, @o0 int[] iArr) {
        Behavior behaviorF;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.k(i14) && (behaviorF = fVar.f()) != null) {
                    int[] iArr2 = this.f42005f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorF.B(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f42005f;
                    iMax = i12 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f42005f;
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            V(1);
        }
    }

    @Override // androidx.core.view.z0
    public boolean x(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                Behavior behaviorF = fVar.f();
                if (behaviorF != null) {
                    boolean zI = behaviorF.I(this, childAt, view, view2, i10, i11);
                    z10 |= zI;
                    fVar.t(i11, zI);
                } else {
                    fVar.t(i11, false);
                }
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public CoordinatorLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.C1149a.f103827b);
    }

    public CoordinatorLayout(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i10);
        this.f42000a = new ArrayList();
        this.f42001b = new androidx.coordinatorlayout.widget.b<>();
        this.f42002c = new ArrayList();
        this.f42003d = new ArrayList();
        this.f42005f = new int[2];
        this.f42006g = new int[2];
        this.f42019t = new androidx.core.view.c1();
        if (i10 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f103957g, 0, a.i.f103949h);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f103957g, i10, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, a.j.f103957g, attributeSet, typedArray, 0, a.i.f103949h);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, a.j.f103957g, attributeSet, typedArray, i10, 0);
        }
        int resourceId = typedArray.getResourceId(a.j.f103958h, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f42009j = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f42009j.length;
            for (int i11 = 0; i11 < length; i11++) {
                coordinatorLayout.f42009j[i11] = (int) (r12[i11] * f10);
            }
        }
        coordinatorLayout.f42016q = typedArray.getDrawable(a.j.f103959i);
        typedArray.recycle();
        o0();
        super.setOnHierarchyChangeListener(new e());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray<Parcelable> f42020c;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            public SavedState b(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            public SavedState[] c(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f42020c = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f42020c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f42020c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f42020c.keyAt(i11);
                parcelableArr[i11] = this.f42020c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Behavior f42023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f42024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f42027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f42028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f42029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f42030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f42031i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f42032j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f42033k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f42034l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f42035m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f42036n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f42037o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f42038p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f42039q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f42040r;

        public f(int i10, int i11) {
            super(i10, i11);
            this.f42024b = false;
            this.f42025c = 0;
            this.f42026d = 0;
            this.f42027e = -1;
            this.f42028f = -1;
            this.f42029g = 0;
            this.f42030h = 0;
            this.f42039q = new Rect();
        }

        private void o(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f42028f);
            this.f42033k = viewFindViewById;
            if (viewFindViewById == null) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f42028f) + " to anchor view " + view);
                }
                this.f42034l = null;
                this.f42033k = null;
                return;
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f42034l = null;
                this.f42033k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f42034l = null;
                    this.f42033k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f42034l = viewFindViewById;
        }

        private boolean u(View view, int i10) {
            int absoluteGravity = Gravity.getAbsoluteGravity(((f) view.getLayoutParams()).f42029g, i10);
            return absoluteGravity != 0 && (Gravity.getAbsoluteGravity(this.f42030h, i10) & absoluteGravity) == absoluteGravity;
        }

        private boolean v(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f42033k.getId() != this.f42028f) {
                return false;
            }
            View view2 = this.f42033k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f42034l = null;
                    this.f42033k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f42034l = view2;
            return true;
        }

        boolean a() {
            return this.f42033k == null && this.f42028f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f42034l || u(view2, y1.e0(coordinatorLayout))) {
                return true;
            }
            Behavior behavior = this.f42023a;
            return behavior != null && behavior.m(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f42023a == null) {
                this.f42035m = false;
            }
            return this.f42035m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f42028f == -1) {
                this.f42034l = null;
                this.f42033k = null;
                return null;
            }
            if (this.f42033k == null || !v(view, coordinatorLayout)) {
                o(view, coordinatorLayout);
            }
            return this.f42033k;
        }

        @d0
        public int e() {
            return this.f42028f;
        }

        @q0
        public Behavior f() {
            return this.f42023a;
        }

        boolean g() {
            return this.f42038p;
        }

        Rect h() {
            return this.f42039q;
        }

        void i() {
            this.f42034l = null;
            this.f42033k = null;
        }

        boolean j(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f42035m;
            if (z10) {
                return true;
            }
            Behavior behavior = this.f42023a;
            boolean zD = (behavior != null ? behavior.d(coordinatorLayout, view) : false) | z10;
            this.f42035m = zD;
            return zD;
        }

        boolean k(int i10) {
            if (i10 == 0) {
                return this.f42036n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f42037o;
        }

        void l() {
            this.f42038p = false;
        }

        void m(int i10) {
            t(i10, false);
        }

        void n() {
            this.f42035m = false;
        }

        public void p(@d0 int i10) {
            i();
            this.f42028f = i10;
        }

        public void q(@q0 Behavior behavior) {
            Behavior behavior2 = this.f42023a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.r();
                }
                this.f42023a = behavior;
                this.f42040r = null;
                this.f42024b = true;
                if (behavior != null) {
                    behavior.o(this);
                }
            }
        }

        void r(boolean z10) {
            this.f42038p = z10;
        }

        void s(Rect rect) {
            this.f42039q.set(rect);
        }

        void t(int i10, boolean z10) {
            if (i10 == 0) {
                this.f42036n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f42037o = z10;
            }
        }

        f(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f42024b = false;
            this.f42025c = 0;
            this.f42026d = 0;
            this.f42027e = -1;
            this.f42028f = -1;
            this.f42029g = 0;
            this.f42030h = 0;
            this.f42039q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f103960j);
            this.f42025c = typedArrayObtainStyledAttributes.getInteger(a.j.f103961k, 0);
            this.f42028f = typedArrayObtainStyledAttributes.getResourceId(a.j.f103962l, -1);
            this.f42026d = typedArrayObtainStyledAttributes.getInteger(a.j.f103963m, 0);
            this.f42027e = typedArrayObtainStyledAttributes.getInteger(a.j.f103967q, -1);
            this.f42029g = typedArrayObtainStyledAttributes.getInt(a.j.f103966p, 0);
            this.f42030h = typedArrayObtainStyledAttributes.getInt(a.j.f103965o, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(a.j.f103964n);
            this.f42024b = zHasValue;
            if (zHasValue) {
                this.f42023a = CoordinatorLayout.Y(context, attributeSet, typedArrayObtainStyledAttributes.getString(a.j.f103964n));
            }
            typedArrayObtainStyledAttributes.recycle();
            Behavior behavior = this.f42023a;
            if (behavior != null) {
                behavior.o(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f42024b = false;
            this.f42025c = 0;
            this.f42026d = 0;
            this.f42027e = -1;
            this.f42028f = -1;
            this.f42029g = 0;
            this.f42030h = 0;
            this.f42039q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f42024b = false;
            this.f42025c = 0;
            this.f42026d = 0;
            this.f42027e = -1;
            this.f42028f = -1;
            this.f42029g = 0;
            this.f42030h = 0;
            this.f42039q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f42024b = false;
            this.f42025c = 0;
            this.f42026d = 0;
            this.f42027e = -1;
            this.f42028f = -1;
            this.f42029g = 0;
            this.f42030h = 0;
            this.f42039q = new Rect();
        }
    }
}