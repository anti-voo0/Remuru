package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import d.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DropDownListView.java */
/* JADX INFO: loaded from: classes.dex */
class u0 extends ListView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f3047n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f3048o = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f3049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f3055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.core.view.l2 f3059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.l f3060l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f3061m;

    /* JADX INFO: compiled from: DropDownListView.java */
    @androidx.annotation.x0(21)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    @androidx.annotation.x0(30)
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f3062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f3063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f3064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f3065d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f3062a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f3063b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f3064c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f3065d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        private b() {
        }

        static boolean a() {
            return f3065d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(u0 u0Var, int i10, View view) {
            try {
                f3062a.invoke(u0Var, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f3063b.invoke(u0Var, Integer.valueOf(i10));
                f3064c.invoke(u0Var, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    @androidx.annotation.x0(33)
    static class c {
        private c() {
        }

        @androidx.annotation.u
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        @androidx.annotation.u
        static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private static class d extends androidx.appcompat.graphics.drawable.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3066b;

        d(Drawable drawable) {
            super(drawable);
            this.f3066b = true;
        }

        void c(boolean z10) {
            this.f3066b = z10;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void draw(@androidx.annotation.o0 Canvas canvas) {
            if (this.f3066b) {
                super.draw(canvas);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f3066b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f3066b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f3066b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f3066b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f3067a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f3067a = declaredField;
        }

        private e() {
        }

        static boolean a(AbsListView absListView) {
            Field field = f3067a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z10) {
            Field field = f3067a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            u0 u0Var = u0.this;
            u0Var.f3061m = null;
            u0Var.removeCallbacks(this);
        }

        public void b() {
            u0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            u0 u0Var = u0.this;
            u0Var.f3061m = null;
            u0Var.drawableStateChanged();
        }
    }

    u0(@androidx.annotation.o0 Context context, boolean z10) {
        super(context, null, a.b.f95595p1);
        this.f3049a = new Rect();
        this.f3050b = 0;
        this.f3051c = 0;
        this.f3052d = 0;
        this.f3053e = 0;
        this.f3057i = z10;
        setCacheColorHint(0);
    }

    private void a() {
        this.f3058j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f3054f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        androidx.core.view.l2 l2Var = this.f3059k;
        if (l2Var != null) {
            l2Var.d();
            this.f3059k = null;
        }
    }

    private void b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f3049a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f3049a);
        selector.draw(canvas);
    }

    private void g(int i10, View view) {
        Rect rect = this.f3049a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f3050b;
        rect.top -= this.f3051c;
        rect.right += this.f3052d;
        rect.bottom += this.f3053e;
        boolean zM = m();
        if (view.isEnabled() != zM) {
            n(!zM);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void h(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        g(i10, view);
        if (z10) {
            Rect rect = this.f3049a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            selector.setHotspot(fExactCenterX, fExactCenterY);
        }
    }

    private void i(int i10, View view, float f10, float f11) {
        h(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        selector.setHotspot(f10, f11);
    }

    private void k(View view, int i10, float f10, float f11) {
        View childAt;
        this.f3058j = true;
        a.a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f3054f;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f3054f = i10;
        a.a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        i(i10, view, f10, f11);
        l(false);
        refreshDrawableState();
    }

    private void l(boolean z10) {
        d dVar = this.f3055g;
        if (dVar != null) {
            dVar.c(z10);
        }
    }

    private boolean m() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void n(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z10);
        } else {
            e.b(this, z10);
        }
    }

    private boolean o() {
        return this.f3058j;
    }

    private void p() {
        Drawable selector = getSelector();
        if (selector != null && this.f3058j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i10, boolean z10) {
        int iMin;
        ListAdapter adapter = getAdapter();
        if (adapter != null && !isInTouchMode()) {
            int count = adapter.getCount();
            if (!getAdapter().areAllItemsEnabled()) {
                if (z10) {
                    iMin = Math.max(0, i10);
                    while (iMin < count && !adapter.isEnabled(iMin)) {
                        iMin++;
                    }
                } else {
                    iMin = Math.min(i10, count - 1);
                    while (iMin >= 0 && !adapter.isEnabled(iMin)) {
                        iMin--;
                    }
                }
                if (iMin < 0 || iMin >= count) {
                    return -1;
                }
                return iMin;
            }
            if (i10 >= 0 && i10 < count) {
                return i10;
            }
        }
        return -1;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f3061m != null) {
            return;
        }
        super.drawableStateChanged();
        l(true);
        p();
    }

    public int e(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean f(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    a();
                }
                if (z10) {
                    androidx.core.widget.l lVar = this.f3060l;
                    if (lVar != null) {
                        lVar.o(false);
                    }
                    return z10;
                }
                if (this.f3060l == null) {
                    this.f3060l = new androidx.core.widget.l(this);
                }
                this.f3060l.o(true);
                this.f3060l.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex >= 0) {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                k(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            a();
        }
        if (z10) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f3057i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f3057i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f3057i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f3057i && this.f3056h) || super.isInTouchMode();
    }

    void j(boolean z10) {
        this.f3056h = z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f3061m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@androidx.annotation.o0 MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3061m == null) {
            f fVar = new f();
            this.f3061m = fVar;
            fVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i10 < 30 || !b.a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.b(this, iPointToPosition, childAt);
                }
            }
            p();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3054f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f3061m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f3055g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3050b = rect.left;
        this.f3051c = rect.top;
        this.f3052d = rect.right;
        this.f3053e = rect.bottom;
    }
}