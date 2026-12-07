package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.compose.runtime.l2;
import androidx.core.view.accessibility.b0;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes3.dex */
public class ViewPager extends ViewGroup {
    private static final boolean M2 = false;
    private static final boolean N2 = false;
    private static final int O2 = 1;
    private static final int P2 = 600;
    private static final int Q2 = 25;
    private static final int R2 = 16;
    private static final int S2 = 400;
    private static final int W2 = -1;
    private static final int X2 = 2;
    private static final int Y2 = 0;
    private static final int Z2 = 1;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final int f63967a3 = 2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final int f63969c3 = 0;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final int f63970d3 = 1;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final int f63971e3 = 2;
    private int A;
    private int A2;
    private int B;
    private List<i> B2;
    private int C;
    private i C2;
    private float D;
    private i D2;
    private float E;
    private List<h> E2;
    private float F;
    private j F2;
    private float G;
    private int G2;
    private int H;
    private int H2;
    private VelocityTracker I;
    private ArrayList<View> I2;
    private final Runnable J2;
    private int K2;
    private int L;
    private int M;
    private int Q;
    private long Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f63972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<f> f63973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f63974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f63975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f63976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f63977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Parcelable f63979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ClassLoader f63980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Scroller f63981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k f63983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f63984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f63985n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f63986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f63987p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f63988p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f63989p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private EdgeEffect f63990p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f63991q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f63992r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63993s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f63994t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f63995u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f63996v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f63997w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private EdgeEffect f63998w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f63999x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f64000x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f64001y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f64002y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f64003z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f64004z2;
    private static final String L2 = "ViewPager";
    static final int[] T2 = {R.attr.layout_gravity};
    private static final Comparator<f> U2 = new a();
    private static final Interpolator V2 = new b();

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final m f63968b3 = new m();

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Parcelable f64012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ClassLoader f64013e;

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

        public SavedState(@o0 Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return android.support.v4.media.b.a(sb2, this.f64011c, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f64011c);
            parcel.writeParcelable(this.f64012d, i10);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f64011c = parcel.readInt();
            this.f64012d = parcel.readParcelable(classLoader);
            this.f64013e = classLoader;
        }
    }

    static class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f64018b - fVar2.f64018b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.k0(0);
            ViewPager.this.O();
        }
    }

    class d implements d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f64015a = new Rect();

        d() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            o3 o3VarL1 = y1.l1(view, o3Var);
            if (o3VarL1.A()) {
                return o3VarL1;
            }
            Rect rect = this.f64015a;
            rect.left = o3VarL1.p();
            rect.top = o3VarL1.r();
            rect.right = o3VarL1.q();
            rect.bottom = o3VarL1.o();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                o3 o3VarQ = y1.q(ViewPager.this.getChildAt(i10), o3VarL1);
                rect.left = Math.min(o3VarQ.p(), rect.left);
                rect.top = Math.min(o3VarQ.r(), rect.top);
                rect.right = Math.min(o3VarQ.q(), rect.right);
                rect.bottom = Math.min(o3VarQ.o(), rect.bottom);
            }
            return o3VarL1.D(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f64018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f64019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f64020d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f64021e;

        f() {
        }
    }

    class g extends androidx.core.view.a {
        g() {
        }

        private boolean a() {
            return ViewPager.this.f63976e != null;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(a());
            if (accessibilityEvent.getEventType() != 4096 || ViewPager.this.f63976e == null) {
                return;
            }
            accessibilityEvent.setItemCount(z4.f.W);
            accessibilityEvent.setFromIndex(ViewPager.this.f63977f);
            accessibilityEvent.setToIndex(ViewPager.this.f63977f);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.k1(ViewPager.class.getName());
            b0Var.Z1(a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                b0Var.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                b0Var.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            if (i10 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.Y(viewPager.f63977f + 1);
                return true;
            }
            if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.Y(viewPager2.f63977f - 1);
            return true;
        }
    }

    public interface h {
        void c(@o0 ViewPager viewPager, @q0 androidx.viewpager.widget.a aVar, @q0 androidx.viewpager.widget.a aVar2);
    }

    public interface i {
        void a(int i10, float f10, @u0 int i11);

        void b(int i10);

        void d(int i10);
    }

    public interface j {
        void a(@o0 View view, float f10);
    }

    private class k extends DataSetObserver {
        k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.j();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.j();
        }
    }

    public static class l implements i {
        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i10) {
        }
    }

    static class m implements Comparator<View> {
        m() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z10 = layoutParams.f64005a;
            return z10 != layoutParams2.f64005a ? z10 ? 1 : -1 : layoutParams.f64009e - layoutParams2.f64009e;
        }
    }

    public ViewPager(@o0 Context context) {
        super(context);
        this.f63973b = new ArrayList<>();
        this.f63974c = new f();
        this.f63975d = new Rect();
        this.f63978g = -1;
        this.f63979h = null;
        this.f63980i = null;
        this.f63991q = -3.4028235E38f;
        this.f63992r = Float.MAX_VALUE;
        this.f63999x = 1;
        this.H = -1;
        this.f64000x2 = true;
        this.f64002y2 = false;
        this.J2 = new c();
        this.K2 = 0;
        E();
    }

    private f C() {
        int i10;
        int iW = w();
        float f10 = 0.0f;
        float scrollX = iW > 0 ? getScrollX() / iW : 0.0f;
        float f11 = iW > 0 ? this.f63984m / iW : 0.0f;
        boolean z10 = true;
        int i11 = 0;
        f fVar = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (i11 < this.f63973b.size()) {
            f fVar2 = this.f63973b.get(i11);
            if (!z10 && fVar2.f64018b != (i10 = i12 + 1)) {
                fVar2 = this.f63974c;
                fVar2.f64021e = f10 + f12 + f11;
                fVar2.f64018b = i10;
                this.f63976e.getClass();
                fVar2.f64020d = 1.0f;
                i11--;
            }
            f fVar3 = fVar2;
            f10 = fVar3.f64021e;
            float f13 = fVar3.f64020d + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f13 || i11 == this.f63973b.size() - 1) {
                return fVar3;
            }
            int i13 = fVar3.f64018b;
            float f14 = fVar3.f64020d;
            i11++;
            i12 = i13;
            f12 = f14;
            fVar = fVar3;
            z10 = false;
        }
        return fVar;
    }

    private static boolean F(@o0 View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean H(float f10, float f11) {
        if (f10 >= this.B || f11 <= 0.0f) {
            return f10 > ((float) (getWidth() - this.B)) && f11 < 0.0f;
        }
        return true;
    }

    private void J(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i10);
            this.H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean M(int i10) {
        if (this.f63973b.size() == 0) {
            if (this.f64000x2) {
                return false;
            }
            this.f64004z2 = false;
            I(0, 0.0f, 0);
            if (this.f64004z2) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarC = C();
        int iW = w();
        int i11 = this.f63984m;
        int i12 = iW + i11;
        float f10 = iW;
        int i13 = fVarC.f64018b;
        float f11 = ((i10 / f10) - fVarC.f64021e) / (fVarC.f64020d + (i11 / f10));
        this.f64004z2 = false;
        I(i13, f11, (int) (i12 * f11));
        if (this.f64004z2) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean N(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.D - f10;
        this.D = f10;
        float scrollX = getScrollX() + f11;
        float fW = w();
        float f12 = this.f63991q * fW;
        float f13 = this.f63992r * fW;
        boolean z12 = false;
        f fVar = this.f63973b.get(0);
        f fVar2 = (f) l2.a(this.f63973b, 1);
        if (fVar.f64018b != 0) {
            f12 = fVar.f64021e * fW;
            z10 = false;
        } else {
            z10 = true;
        }
        int i10 = fVar2.f64018b;
        this.f63976e.getClass();
        if (i10 != 2400) {
            f13 = fVar2.f64021e * fW;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.f63990p2.onPull(Math.abs(f12 - scrollX) / fW);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.f63998w2.onPull(Math.abs(scrollX - f13) / fW);
                z12 = true;
            }
            scrollX = f13;
        }
        int i11 = (int) scrollX;
        this.D = (scrollX - i11) + this.D;
        scrollTo(i11, getScrollY());
        M(i11);
        return z12;
    }

    private void Q(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.f63973b.isEmpty()) {
            if (!this.f63981j.isFinished()) {
                this.f63981j.setFinalX(x() * w());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        f fVarD = D(this.f63977f);
        int iMin = (int) ((fVarD != null ? Math.min(fVarD.f64021e, this.f63992r) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            i(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void R() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i10).getLayoutParams()).f64005a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void U(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean V() {
        this.H = -1;
        q();
        this.f63990p2.onRelease();
        this.f63998w2.onRelease();
        return this.f63990p2.isFinished() || this.f63998w2.isFinished();
    }

    private void W(int i10, boolean z10, int i11, boolean z11) {
        int iMax;
        f fVarD = D(i10);
        if (fVarD != null) {
            iMax = (int) (Math.max(this.f63991q, Math.min(fVarD.f64021e, this.f63992r)) * w());
        } else {
            iMax = 0;
        }
        if (z10) {
            n0(iMax, 0, i11);
            if (z11) {
                m(i10);
                return;
            }
            return;
        }
        if (z11) {
            m(i10);
        }
        i(false);
        scrollTo(iMax, 0);
        M(iMax);
    }

    private void f(f fVar, int i10, f fVar2) {
        int i11;
        int i12;
        f fVar3;
        f fVar4;
        this.f63976e.getClass();
        int iW = w();
        float f10 = iW > 0 ? this.f63984m / iW : 0.0f;
        if (fVar2 != null) {
            int i13 = fVar2.f64018b;
            int i14 = fVar.f64018b;
            if (i13 < i14) {
                float f11 = fVar2.f64021e + fVar2.f64020d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= fVar.f64018b && i16 < this.f63973b.size()) {
                    f fVar5 = this.f63973b.get(i16);
                    while (true) {
                        fVar4 = fVar5;
                        if (i15 <= fVar4.f64018b || i16 >= this.f63973b.size() - 1) {
                            break;
                        }
                        i16++;
                        fVar5 = this.f63973b.get(i16);
                    }
                    while (i15 < fVar4.f64018b) {
                        this.f63976e.getClass();
                        f11 += 1.0f + f10;
                        i15++;
                    }
                    fVar4.f64021e = f11;
                    f11 += fVar4.f64020d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f63973b.size() - 1;
                float f12 = fVar2.f64021e;
                while (true) {
                    i13--;
                    if (i13 < fVar.f64018b || size < 0) {
                        break;
                    }
                    f fVar6 = this.f63973b.get(size);
                    while (true) {
                        fVar3 = fVar6;
                        if (i13 >= fVar3.f64018b || size <= 0) {
                            break;
                        }
                        size--;
                        fVar6 = this.f63973b.get(size);
                    }
                    while (i13 > fVar3.f64018b) {
                        this.f63976e.getClass();
                        f12 -= 1.0f + f10;
                        i13--;
                    }
                    f12 -= fVar3.f64020d + f10;
                    fVar3.f64021e = f12;
                }
            }
        }
        int size2 = this.f63973b.size();
        float f13 = fVar.f64021e;
        int i17 = fVar.f64018b;
        int i18 = i17 - 1;
        this.f63991q = i17 == 0 ? f13 : -3.4028235E38f;
        this.f63992r = i17 == 2400 ? (fVar.f64020d + f13) - 1.0f : Float.MAX_VALUE;
        int i19 = i10 - 1;
        while (i19 >= 0) {
            f fVar7 = this.f63973b.get(i19);
            while (true) {
                i12 = fVar7.f64018b;
                if (i18 <= i12) {
                    break;
                }
                i18--;
                this.f63976e.getClass();
                f13 -= 1.0f + f10;
            }
            f13 -= fVar7.f64020d + f10;
            fVar7.f64021e = f13;
            if (i12 == 0) {
                this.f63991q = f13;
            }
            i19--;
            i18--;
        }
        float f14 = fVar.f64021e + fVar.f64020d + f10;
        int i20 = fVar.f64018b + 1;
        int i21 = i10 + 1;
        while (i21 < size2) {
            f fVar8 = this.f63973b.get(i21);
            while (true) {
                i11 = fVar8.f64018b;
                if (i20 >= i11) {
                    break;
                }
                i20++;
                this.f63976e.getClass();
                f14 += 1.0f + f10;
            }
            if (i11 == 2400) {
                this.f63992r = (fVar8.f64020d + f14) - 1.0f;
            }
            fVar8.f64021e = f14;
            f14 += fVar8.f64020d + f10;
            i21++;
            i20++;
        }
        this.f64002y2 = false;
    }

    private void i(boolean z10) {
        boolean z11 = this.K2 == 2;
        if (z11) {
            l0(false);
            if (!this.f63981j.isFinished()) {
                this.f63981j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f63981j.getCurrX();
                int currY = this.f63981j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        M(currX);
                    }
                }
            }
        }
        this.f63997w = false;
        for (int i10 = 0; i10 < this.f63973b.size(); i10++) {
            f fVar = this.f63973b.get(i10);
            if (fVar.f64019c) {
                fVar.f64019c = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                y1.w1(this, this.J2);
            } else {
                this.J2.run();
            }
        }
    }

    private int k(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.Q || Math.abs(i11) <= this.L) {
            i10 += (int) (f10 + (i10 >= this.f63977f ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.f63973b.size() > 0) {
            return Math.max(this.f63973b.get(0).f64018b, Math.min(i10, ((f) l2.a(this.f63973b, 1)).f64018b));
        }
        return i10;
    }

    private void l(int i10, float f10, int i11) {
        i iVar = this.C2;
        if (iVar != null) {
            iVar.a(i10, f10, i11);
        }
        List<i> list = this.B2;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                i iVar2 = this.B2.get(i12);
                if (iVar2 != null) {
                    iVar2.a(i10, f10, i11);
                }
            }
        }
        i iVar3 = this.D2;
        if (iVar3 != null) {
            iVar3.a(i10, f10, i11);
        }
    }

    private void l0(boolean z10) {
        if (this.f63996v != z10) {
            this.f63996v = z10;
        }
    }

    private void m(int i10) {
        i iVar = this.C2;
        if (iVar != null) {
            iVar.d(i10);
        }
        List<i> list = this.B2;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = this.B2.get(i11);
                if (iVar2 != null) {
                    iVar2.d(i10);
                }
            }
        }
        i iVar3 = this.D2;
        if (iVar3 != null) {
            iVar3.d(i10);
        }
    }

    private void n(int i10) {
        i iVar = this.C2;
        if (iVar != null) {
            iVar.b(i10);
        }
        List<i> list = this.B2;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = this.B2.get(i11);
                if (iVar2 != null) {
                    iVar2.b(i10);
                }
            }
        }
        i iVar3 = this.D2;
        if (iVar3 != null) {
            iVar3.b(i10);
        }
    }

    private void o0() {
        if (this.H2 != 0) {
            ArrayList<View> arrayList = this.I2;
            if (arrayList == null) {
                this.I2 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.I2.add(getChildAt(i10));
            }
            Collections.sort(this.I2, f63968b3);
        }
    }

    private void p(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).setLayerType(z10 ? this.G2 : 0, null);
        }
    }

    private void q() {
        this.f64001y = false;
        this.f64003z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private Rect v(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private int w() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    f A(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return B(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    f B(View view) {
        for (int i10 = 0; i10 < this.f63973b.size(); i10++) {
            f fVar = this.f63973b.get(i10);
            if (this.f63976e.k(view, fVar.f64017a)) {
                return fVar;
            }
        }
        return null;
    }

    f D(int i10) {
        for (int i11 = 0; i11 < this.f63973b.size(); i11++) {
            f fVar = this.f63973b.get(i11);
            if (fVar.f64018b == i10) {
                return fVar;
            }
        }
        return null;
    }

    void E() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f63981j = new Scroller(context, V2);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.L = (int) (400.0f * f10);
        this.M = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f63990p2 = new EdgeEffect(context);
        this.f63998w2 = new EdgeEffect(context);
        this.Q = (int) (25.0f * f10);
        this.f63988p0 = (int) (2.0f * f10);
        this.A = (int) (f10 * 16.0f);
        y1.I1(this, new g());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        y1.l2(this, new d());
    }

    public boolean G() {
        return this.f63989p1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    @androidx.annotation.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void I(int i10, float f10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.A2 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f64005a) {
                    int i13 = layoutParams.f64006b & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = width;
                }
            }
        }
        l(i10, f10, i11);
        if (this.F2 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!((LayoutParams) childAt2.getLayoutParams()).f64005a) {
                    this.F2.a(childAt2, (childAt2.getLeft() - scrollX2) / w());
                }
            }
        }
        this.f64004z2 = true;
    }

    boolean K() {
        int i10 = this.f63977f;
        if (i10 <= 0) {
            return false;
        }
        Z(i10 - 1, true);
        return true;
    }

    boolean L() {
        int i10;
        if (this.f63976e == null || (i10 = this.f63977f) >= 2400) {
            return false;
        }
        Z(i10 + 1, true);
        return true;
    }

    void O() {
        P(this.f63977f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb A[PHI: r6 r10 r14
      0x00cb: PHI (r6v9 int) = (r6v8 int), (r6v7 int), (r6v12 int) binds: [B:63:0x00ef, B:60:0x00d9, B:52:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00ef, B:60:0x00d9, B:52:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r14v6 float) = (r14v4 float), (r14v5 float), (r14v3 float) binds: [B:63:0x00ef, B:60:0x00d9, B:52:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void P(int i10) {
        f fVarD;
        String hexString;
        f fVarA;
        f fVarB;
        f fVar;
        int i11 = this.f63977f;
        if (i11 != i10) {
            fVarD = D(i11);
            this.f63977f = i10;
        } else {
            fVarD = null;
        }
        if (this.f63976e == null) {
            o0();
            return;
        }
        if (this.f63997w) {
            o0();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f63976e.t(this);
        int i12 = this.f63999x;
        int iMax = Math.max(0, this.f63977f - i12);
        this.f63976e.getClass();
        int iMin = Math.min(2400, this.f63977f + i12);
        if (2401 != this.f63972a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb2 = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            androidx.paging.l2.a(sb2, this.f63972a, ", found: 2401 Pager id: ", hexString, " Pager class: ");
            sb2.append(getClass());
            sb2.append(" Problematic adapter: ");
            sb2.append(this.f63976e.getClass());
            throw new IllegalStateException(sb2.toString());
        }
        int i13 = 0;
        while (true) {
            if (i13 >= this.f63973b.size()) {
                break;
            }
            fVarA = this.f63973b.get(i13);
            int i14 = fVarA.f64018b;
            int i15 = this.f63977f;
            if (i14 >= i15) {
                if (i14 != i15) {
                    break;
                }
            } else {
                i13++;
            }
        }
        if (fVarA == null) {
            fVarA = a(this.f63977f, i13);
        }
        if (fVarA != null) {
            int i16 = i13 - 1;
            f fVar2 = i16 >= 0 ? this.f63973b.get(i16) : null;
            int iW = w();
            float paddingLeft = iW <= 0 ? 0.0f : (getPaddingLeft() / iW) + (2.0f - fVarA.f64020d);
            float f10 = 0.0f;
            for (int i17 = this.f63977f - 1; i17 >= 0; i17--) {
                if (f10 >= paddingLeft && i17 < iMax) {
                    if (fVar2 == null) {
                        break;
                    }
                    if (i17 == fVar2.f64018b && !fVar2.f64019c) {
                        this.f63973b.remove(i16);
                        this.f63976e.b(this, i17, fVar2.f64017a);
                        i16--;
                        i13--;
                        if (i16 >= 0) {
                            fVar = this.f63973b.get(i16);
                        }
                        fVar2 = fVar;
                    }
                } else if (fVar2 == null || i17 != fVar2.f64018b) {
                    f10 += a(i17, i16 + 1).f64020d;
                    i13++;
                    fVar = i16 >= 0 ? this.f63973b.get(i16) : null;
                    fVar2 = fVar;
                } else {
                    f10 += fVar2.f64020d;
                    i16--;
                    if (i16 >= 0) {
                        fVar = this.f63973b.get(i16);
                    }
                    fVar2 = fVar;
                }
            }
            float f11 = fVarA.f64020d;
            int i18 = i13 + 1;
            if (f11 < 2.0f) {
                f fVar3 = i18 < this.f63973b.size() ? this.f63973b.get(i18) : null;
                float paddingRight = iW <= 0 ? 0.0f : (getPaddingRight() / iW) + 2.0f;
                int i19 = this.f63977f;
                while (true) {
                    i19++;
                    if (i19 >= 2401) {
                        break;
                    }
                    if (f11 >= paddingRight && i19 > iMin) {
                        if (fVar3 == null) {
                            break;
                        }
                        if (i19 == fVar3.f64018b && !fVar3.f64019c) {
                            this.f63973b.remove(i18);
                            this.f63976e.b(this, i19, fVar3.f64017a);
                            if (i18 < this.f63973b.size()) {
                                fVar3 = this.f63973b.get(i18);
                            }
                        }
                    } else if (fVar3 == null || i19 != fVar3.f64018b) {
                        f fVarA2 = a(i19, i18);
                        i18++;
                        f11 += fVarA2.f64020d;
                        fVar3 = i18 < this.f63973b.size() ? this.f63973b.get(i18) : null;
                    } else {
                        f11 += fVar3.f64020d;
                        i18++;
                        if (i18 < this.f63973b.size()) {
                            fVar3 = this.f63973b.get(i18);
                        }
                    }
                }
            }
            f(fVarA, i13, fVarD);
            this.f63976e.q(this, this.f63977f, fVarA.f64017a);
        }
        this.f63976e.d(this);
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.f64010f = i20;
            if (!layoutParams.f64005a && layoutParams.f64007c == 0.0f && (fVarB = B(childAt)) != null) {
                layoutParams.f64007c = fVarB.f64020d;
                layoutParams.f64009e = fVarB.f64018b;
            }
        }
        o0();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            f fVarA3 = viewFindFocus != null ? A(viewFindFocus) : null;
            if (fVarA3 == null || fVarA3.f64018b != this.f63977f) {
                for (int i21 = 0; i21 < getChildCount(); i21++) {
                    View childAt2 = getChildAt(i21);
                    f fVarB2 = B(childAt2);
                    if (fVarB2 != null && fVarB2.f64018b == this.f63977f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void S(@o0 h hVar) {
        List<h> list = this.E2;
        if (list != null) {
            list.remove(hVar);
        }
    }

    public void T(@o0 i iVar) {
        List<i> list = this.B2;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void X(@q0 androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f63976e;
        if (aVar2 != null) {
            aVar2.r(null);
            this.f63976e.t(this);
            for (int i10 = 0; i10 < this.f63973b.size(); i10++) {
                f fVar = this.f63973b.get(i10);
                this.f63976e.b(this, fVar.f64018b, fVar.f64017a);
            }
            this.f63976e.d(this);
            this.f63973b.clear();
            R();
            this.f63977f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f63976e;
        this.f63976e = aVar;
        this.f63972a = 0;
        if (aVar != null) {
            if (this.f63983l == null) {
                this.f63983l = new k();
            }
            this.f63976e.r(this.f63983l);
            this.f63997w = false;
            boolean z10 = this.f64000x2;
            this.f64000x2 = true;
            this.f63976e.getClass();
            this.f63972a = z4.f.W;
            if (this.f63978g >= 0) {
                this.f63976e.n(this.f63979h, this.f63980i);
                a0(this.f63978g, false, true);
                this.f63978g = -1;
                this.f63979h = null;
                this.f63980i = null;
            } else if (z10) {
                requestLayout();
            } else {
                O();
            }
        }
        List<h> list = this.E2;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.E2.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.E2.get(i11).c(this, aVar3, aVar);
        }
    }

    public void Y(int i10) {
        this.f63997w = false;
        a0(i10, !this.f64000x2, false);
    }

    public void Z(int i10, boolean z10) {
        this.f63997w = false;
        a0(i10, z10, false);
    }

    f a(int i10, int i11) {
        f fVar = new f();
        fVar.f64018b = i10;
        fVar.f64017a = this.f63976e.j(this, i10);
        this.f63976e.getClass();
        fVar.f64020d = 1.0f;
        if (i11 < 0 || i11 >= this.f63973b.size()) {
            this.f63973b.add(fVar);
            return fVar;
        }
        this.f63973b.add(i11, fVar);
        return fVar;
    }

    void a0(int i10, boolean z10, boolean z11) {
        b0(i10, z10, z11, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f fVarB;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (fVarB = B(childAt)) != null && fVarB.f64018b == this.f63977f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        f fVarB;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarB = B(childAt)) != null && fVarB.f64018b == this.f63977f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zF = layoutParams2.f64005a | F(view);
        layoutParams2.f64005a = zF;
        if (!this.f63995u) {
            super.addView(view, i10, layoutParams);
        } else {
            if (zF) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f64008d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    public void b(@o0 h hVar) {
        if (this.E2 == null) {
            this.E2 = new ArrayList();
        }
        this.E2.add(hVar);
    }

    void b0(int i10, boolean z10, boolean z11, int i11) {
        if (this.f63976e == null) {
            l0(false);
            return;
        }
        if (!z11 && this.f63977f == i10 && this.f63973b.size() != 0) {
            l0(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else {
            this.f63976e.getClass();
            if (i10 >= 2401) {
                this.f63976e.getClass();
                i10 = 2400;
            }
        }
        int i12 = this.f63999x;
        int i13 = this.f63977f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < this.f63973b.size(); i14++) {
                this.f63973b.get(i14).f64019c = true;
            }
        }
        boolean z12 = this.f63977f != i10;
        if (!this.f64000x2) {
            P(i10);
            W(i10, z10, i11, z12);
        } else {
            this.f63977f = i10;
            if (z12) {
                m(i10);
            }
            requestLayout();
        }
    }

    public void c(@o0 i iVar) {
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        this.B2.add(iVar);
    }

    i c0(i iVar) {
        i iVar2 = this.D2;
        this.D2 = iVar;
        return iVar2;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.f63976e == null) {
            return false;
        }
        int iW = w();
        int scrollX = getScrollX();
        return i10 < 0 ? scrollX > ((int) (((float) iW) * this.f63991q)) : i10 > 0 && scrollX < ((int) (((float) iW) * this.f63992r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f63982k = true;
        if (this.f63981j.isFinished() || !this.f63981j.computeScrollOffset()) {
            i(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f63981j.getCurrX();
        int currY = this.f63981j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!M(currX)) {
                this.f63981j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        y1.u1(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(int i10) {
        boolean zK;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(viewFindFocus.getClass().getSimpleName());
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                sb2.append(" => ");
                sb2.append(parent2.getClass().getSimpleName());
            }
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            zK = (i10 == 17 || i10 == 1) ? K() : (i10 == 66 || i10 == 2) ? L() : false;
        } else if (i10 == 17) {
            zK = (viewFindFocus == null || v(this.f63975d, viewFindNextFocus).left < v(this.f63975d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : K();
        } else if (i10 == 66) {
            zK = (viewFindFocus == null || v(this.f63975d, viewFindNextFocus).left > v(this.f63975d, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : L();
        }
        if (zK) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zK;
    }

    public void d0(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 != this.f63999x) {
            this.f63999x = i10;
            O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || s(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarB;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarB = B(childAt)) != null && fVarB.f64018b == this.f63977f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && this.f63976e != null)) {
            if (!this.f63990p2.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f63991q * width);
                this.f63990p2.setSize(height, width);
                zDraw = this.f63990p2.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f63998w2.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f63992r + 1.0f)) * width2);
                this.f63998w2.setSize(height2, width2);
                zDraw |= this.f63998w2.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f63990p2.finish();
            this.f63998w2.finish();
        }
        if (zDraw) {
            y1.u1(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f63985n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public boolean e() {
        if (this.f64001y) {
            return false;
        }
        this.f63989p1 = true;
        k0(1);
        this.D = 0.0f;
        this.F = 0.0f;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker == null) {
            this.I = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.I.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.Q1 = jUptimeMillis;
        return true;
    }

    @Deprecated
    public void e0(i iVar) {
        this.C2 = iVar;
    }

    public void f0(int i10) {
        int i11 = this.f63984m;
        this.f63984m = i10;
        int width = getWidth();
        Q(width, width, i10, i11);
        requestLayout();
    }

    protected boolean g(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && g(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    public void g0(@v int i10) {
        h0(androidx.core.content.e.getDrawable(getContext(), i10));
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        if (this.H2 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((LayoutParams) this.I2.get(i11).getLayoutParams()).f64010f;
    }

    public void h() {
        List<i> list = this.B2;
        if (list != null) {
            list.clear();
        }
    }

    public void h0(@q0 Drawable drawable) {
        this.f63985n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void i0(boolean z10, @q0 j jVar) {
        j0(z10, jVar, 2);
    }

    void j() {
        this.f63976e.getClass();
        this.f63972a = z4.f.W;
        boolean z10 = this.f63973b.size() < (this.f63999x * 2) + 1 && this.f63973b.size() < 2401;
        int iMax = this.f63977f;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < this.f63973b.size()) {
            f fVar = this.f63973b.get(i10);
            int iF = this.f63976e.f(fVar.f64017a);
            if (iF != -1) {
                if (iF == -2) {
                    this.f63973b.remove(i10);
                    i10--;
                    if (!z11) {
                        this.f63976e.t(this);
                        z11 = true;
                    }
                    this.f63976e.b(this, fVar.f64018b, fVar.f64017a);
                    int i11 = this.f63977f;
                    if (i11 == fVar.f64018b) {
                        iMax = Math.max(0, Math.min(i11, 2400));
                    }
                } else {
                    int i12 = fVar.f64018b;
                    if (i12 != iF) {
                        if (i12 == this.f63977f) {
                            iMax = iF;
                        }
                        fVar.f64018b = iF;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.f63976e.d(this);
        }
        Collections.sort(this.f63973b, U2);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i13).getLayoutParams();
                if (!layoutParams.f64005a) {
                    layoutParams.f64007c = 0.0f;
                }
            }
            a0(iMax, false, true);
            requestLayout();
        }
    }

    public void j0(boolean z10, @q0 j jVar, int i10) {
        boolean z11 = jVar != null;
        boolean z12 = z11 != (this.F2 != null);
        this.F2 = jVar;
        setChildrenDrawingOrderEnabled(z11);
        if (z11) {
            this.H2 = z10 ? 2 : 1;
            this.G2 = i10;
        } else {
            this.H2 = 0;
        }
        if (z12) {
            O();
        }
    }

    void k0(int i10) {
        if (this.K2 == i10) {
            return;
        }
        this.K2 = i10;
        if (this.F2 != null) {
            p(i10 != 0);
        }
        n(i10);
    }

    void m0(int i10, int i11) {
        n0(i10, i11, 0);
    }

    void n0(int i10, int i11, int i12) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            l0(false);
            return;
        }
        Scroller scroller = this.f63981j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f63982k ? this.f63981j.getCurrX() : this.f63981j.getStartX();
            this.f63981j.abortAnimation();
            l0(false);
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            i(false);
            O();
            k0(0);
            return;
        }
        l0(true);
        k0(2);
        int iW = w();
        int i16 = iW / 2;
        float f10 = iW;
        float f11 = i16;
        float fO = (o(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11) + f11;
        int iAbs2 = Math.abs(i12);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fO / iAbs2) * 1000.0f) * 4;
        } else {
            this.f63976e.getClass();
            iAbs = (int) (((Math.abs(i14) / ((f10 * 1.0f) + this.f63984m)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f63982k = false;
        this.f63981j.startScroll(i13, scrollY, i14, i15, iMin);
        y1.u1(this);
    }

    float o(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f64000x2 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.J2);
        Scroller scroller = this.f63981j;
        if (scroller != null && !scroller.isFinished()) {
            this.f63981j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        float f10;
        int i11;
        super.onDraw(canvas);
        if (this.f63984m <= 0 || this.f63985n == null || this.f63973b.size() <= 0 || this.f63976e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f11 = this.f63984m / width;
        int i12 = 0;
        f fVar = this.f63973b.get(0);
        float f12 = fVar.f64021e;
        int size = this.f63973b.size();
        int i13 = fVar.f64018b;
        int i14 = this.f63973b.get(size - 1).f64018b;
        while (i13 < i14) {
            while (true) {
                i10 = fVar.f64018b;
                if (i13 <= i10 || i12 >= size) {
                    break;
                }
                i12++;
                fVar = this.f63973b.get(i12);
            }
            if (i13 == i10) {
                float f13 = fVar.f64021e + fVar.f64020d;
                f10 = f13 * width;
                f12 = f13 + f11;
            } else {
                this.f63976e.getClass();
                float f14 = (f12 + 1.0f) * width;
                f12 = 1.0f + f11 + f12;
                f10 = f14;
            }
            if (this.f63984m + f10 > scrollX) {
                i11 = scrollX;
                this.f63985n.setBounds(Math.round(f10), this.f63986o, Math.round(this.f63984m + f10), this.f63987p);
                this.f63985n.draw(canvas);
            } else {
                i11 = scrollX;
            }
            if (f10 > i11 + r2) {
                return;
            }
            i13++;
            scrollX = i11;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            V();
            return false;
        }
        if (action != 0) {
            if (this.f64001y) {
                return true;
            }
            if (this.f64003z) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.F = x10;
            this.D = x10;
            float y10 = motionEvent.getY();
            this.G = y10;
            this.E = y10;
            this.H = motionEvent.getPointerId(0);
            this.f64003z = false;
            this.f63982k = true;
            this.f63981j.computeScrollOffset();
            if (this.K2 != 2 || Math.abs(this.f63981j.getFinalX() - this.f63981j.getCurrX()) <= this.f63988p0) {
                i(false);
                this.f64001y = false;
            } else {
                this.f63981j.abortAnimation();
                this.f63997w = false;
                O();
                this.f64001y = true;
                U(true);
                k0(1);
            }
        } else if (action == 2) {
            int i10 = this.H;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.D;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.G);
                if (f10 != 0.0f && !H(this.D, f10) && g(this, false, (int) f10, (int) x11, (int) y11)) {
                    this.D = x11;
                    this.E = y11;
                    this.f64003z = true;
                    return false;
                }
                int i11 = this.C;
                if (fAbs > i11 && fAbs * 0.5f > fAbs2) {
                    this.f64001y = true;
                    U(true);
                    k0(1);
                    float f11 = this.F;
                    float f12 = this.C;
                    this.D = f10 > 0.0f ? f11 + f12 : f11 - f12;
                    this.E = y11;
                    l0(true);
                } else if (fAbs2 > i11) {
                    this.f64003z = true;
                }
                if (this.f64001y && N(x11)) {
                    y1.u1(this);
                }
            }
        } else if (action == 6) {
            J(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.f64001y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        f fVarB;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f64005a) {
                    int i18 = layoutParams.f64006b;
                    int i19 = i18 & 7;
                    int i20 = i18 & w.Y1;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 == 16) {
                            if (i20 == 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, childAt.getMeasuredHeight() + paddingTop);
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i212 = paddingLeft + scrollX;
                        childAt.layout(i212, paddingTop, childAt.getMeasuredWidth() + i212, childAt.getMeasuredHeight() + paddingTop);
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i23 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i23;
                    if (i20 == 16) {
                    }
                    int i222 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i222;
                    int i2122 = paddingLeft + scrollX;
                    childAt.layout(i2122, paddingTop, childAt.getMeasuredWidth() + i2122, childAt.getMeasuredHeight() + paddingTop);
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i24 = (i14 - paddingLeft) - paddingRight;
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt2 = getChildAt(i25);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f64005a && (fVarB = B(childAt2)) != null) {
                    float f10 = i24;
                    int i26 = ((int) (fVarB.f64021e * f10)) + paddingLeft;
                    if (layoutParams2.f64008d) {
                        layoutParams2.f64008d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * layoutParams2.f64007c), 1073741824), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i26, paddingTop, childAt2.getMeasuredWidth() + i26, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f63986o = paddingTop;
        this.f63987p = i15 - paddingBottom;
        this.A2 = i16;
        if (this.f64000x2) {
            z11 = false;
            W(this.f63977f, false, 0, false);
        } else {
            z11 = false;
        }
        this.f64000x2 = z11;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f64005a) {
                int i15 = layoutParams2.f64006b;
                int i16 = i15 & 7;
                int i17 = i15 & w.Y1;
                boolean z11 = i17 == 48 || i17 == 80;
                if (i16 != 3 && i16 != 5) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.f63993s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f63994t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f63995u = true;
        O();
        this.f63995u = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f64005a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f64007c), 1073741824), this.f63994t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f fVarB;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (fVarB = B(childAt)) != null && fVarB.f64018b == this.f63977f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        androidx.viewpager.widget.a aVar = this.f63976e;
        if (aVar != null) {
            aVar.n(savedState.f64012d, savedState.f64013e);
            a0(savedState.f64011c, false, true);
        } else {
            this.f63978g = savedState.f64011c;
            this.f63979h = savedState.f64012d;
            this.f63980i = savedState.f64013e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f64011c = this.f63977f;
        androidx.viewpager.widget.a aVar = this.f63976e;
        if (aVar != null) {
            savedState.f64012d = aVar.o();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f63984m;
            Q(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f63989p1) {
            boolean zV = false;
            if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.f63976e == null) {
                return false;
            }
            if (this.I == null) {
                this.I = VelocityTracker.obtain();
            }
            this.I.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.f63981j.abortAnimation();
                this.f63997w = false;
                O();
                float x10 = motionEvent.getX();
                this.F = x10;
                this.D = x10;
                float y10 = motionEvent.getY();
                this.G = y10;
                this.E = y10;
                this.H = motionEvent.getPointerId(0);
            } else if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 5) {
                            int actionIndex = motionEvent.getActionIndex();
                            this.D = motionEvent.getX(actionIndex);
                            this.H = motionEvent.getPointerId(actionIndex);
                        } else if (action == 6) {
                            J(motionEvent);
                            this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                        }
                    } else if (this.f64001y) {
                        W(this.f63977f, true, 0, false);
                        zV = V();
                    }
                } else if (!this.f64001y) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.H);
                    if (iFindPointerIndex == -1) {
                        zV = V();
                    } else {
                        float x11 = motionEvent.getX(iFindPointerIndex);
                        float fAbs = Math.abs(x11 - this.D);
                        float y11 = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y11 - this.E);
                        if (fAbs > this.C && fAbs > fAbs2) {
                            this.f64001y = true;
                            U(true);
                            float f10 = this.F;
                            this.D = x11 - f10 > 0.0f ? f10 + this.C : f10 - this.C;
                            this.E = y11;
                            k0(1);
                            l0(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        if (this.f64001y) {
                        }
                    }
                } else if (this.f64001y) {
                    zV = N(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
                }
            } else if (this.f64001y) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, this.M);
                int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                this.f63997w = true;
                int iW = w();
                int scrollX = getScrollX();
                f fVarC = C();
                float f11 = iW;
                b0(k(fVarC.f64018b, ((scrollX / f11) - fVarC.f64021e) / (fVarC.f64020d + (this.f63984m / f11)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)), true, true, xVelocity);
                zV = V();
            }
            if (zV) {
                y1.u1(this);
            }
        }
        return true;
    }

    public void r() {
        if (!this.f63989p1) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.f63976e != null) {
            VelocityTracker velocityTracker = this.I;
            velocityTracker.computeCurrentVelocity(1000, this.M);
            int xVelocity = (int) velocityTracker.getXVelocity(this.H);
            this.f63997w = true;
            int iW = w();
            int scrollX = getScrollX();
            f fVarC = C();
            b0(k(fVarC.f64018b, ((scrollX / iW) - fVarC.f64021e) / fVarC.f64020d, xVelocity, (int) (this.D - this.F)), true, true, xVelocity);
        }
        q();
        this.f63989p1 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f63995u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public boolean s(@o0 KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? K() : d(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? L() : d(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return d(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return d(1);
        }
        return false;
    }

    public void t(float f10) {
        if (!this.f63989p1) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.f63976e == null) {
            return;
        }
        this.D += f10;
        float scrollX = getScrollX() - f10;
        float fW = w();
        float f11 = this.f63991q * fW;
        float f12 = this.f63992r * fW;
        f fVar = this.f63973b.get(0);
        f fVar2 = (f) l2.a(this.f63973b, 1);
        if (fVar.f64018b != 0) {
            f11 = fVar.f64021e * fW;
        }
        int i10 = fVar2.f64018b;
        this.f63976e.getClass();
        if (i10 != 2400) {
            f12 = fVar2.f64021e * fW;
        }
        if (scrollX < f11) {
            scrollX = f11;
        } else if (scrollX > f12) {
            scrollX = f12;
        }
        int i11 = (int) scrollX;
        this.D = (scrollX - i11) + this.D;
        scrollTo(i11, getScrollY());
        M(i11);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.Q1, SystemClock.uptimeMillis(), 2, this.D, 0.0f, 0);
        this.I.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @q0
    public androidx.viewpager.widget.a u() {
        return this.f63976e;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f63985n;
    }

    public int x() {
        return this.f63977f;
    }

    public int y() {
        return this.f63999x;
    }

    public int z() {
        return this.f63984m;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f64005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f64006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f64007c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f64008d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f64009e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f64010f;

        public LayoutParams() {
            super(-1, -1);
            this.f64007c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f64007c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.T2);
            this.f64006b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public ViewPager(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63973b = new ArrayList<>();
        this.f63974c = new f();
        this.f63975d = new Rect();
        this.f63978g = -1;
        this.f63979h = null;
        this.f63980i = null;
        this.f63991q = -3.4028235E38f;
        this.f63992r = Float.MAX_VALUE;
        this.f63999x = 1;
        this.H = -1;
        this.f64000x2 = true;
        this.f64002y2 = false;
        this.J2 = new c();
        this.K2 = 0;
        E();
    }
}