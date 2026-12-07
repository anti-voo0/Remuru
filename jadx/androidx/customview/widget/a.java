package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.q3;
import androidx.collection.r3;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.g0;
import androidx.core.view.y1;
import androidx.customview.widget.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends androidx.core.view.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f44506k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f44507l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f44508m = "android.view.View";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f44509n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b.a<b0> f44510o = new C0378a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final b.InterfaceC0379b<q3<b0>, b0> f44511p = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AccessibilityManager f44516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f44517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f44518g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f44512a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f44513b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f44514c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f44515d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f44519h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f44520i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f44521j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: androidx.customview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class C0378a implements b.a<b0> {
        C0378a() {
        }

        @Override // androidx.customview.widget.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(b0 b0Var, Rect rect) {
            b0Var.t(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class b implements b.InterfaceC0379b<q3<b0>, b0> {
        b() {
        }

        @Override // androidx.customview.widget.b.InterfaceC0379b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b0 a(q3<b0> q3Var, int i10) {
            return (b0) q3Var.y(i10);
        }

        @Override // androidx.customview.widget.b.InterfaceC0379b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int size(q3<b0> q3Var) {
            return q3Var.x();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends g0 {
        c() {
        }

        @Override // androidx.core.view.accessibility.g0
        public b0 b(int i10) {
            return b0.R0(a.this.y(i10));
        }

        @Override // androidx.core.view.accessibility.g0
        public b0 d(int i10) {
            int i11 = i10 == 2 ? a.this.f44519h : a.this.f44520i;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // androidx.core.view.accessibility.g0
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.G(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f44517f = view;
        this.f44516e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    private boolean H(int i10, int i11, Bundle bundle) {
        return i11 != 1 ? i11 != 2 ? i11 != 64 ? i11 != 128 ? A(i10, i11, bundle) : a(i10) : J(i10) : b(i10) : K(i10);
    }

    private boolean I(int i10, Bundle bundle) {
        return this.f44517f.performAccessibilityAction(i10, bundle);
    }

    private boolean J(int i10) {
        int i11;
        if (!this.f44516e.isEnabled() || !this.f44516e.isTouchExplorationEnabled() || (i11 = this.f44519h) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            a(i11);
        }
        this.f44519h = i10;
        this.f44517f.invalidate();
        L(i10, 32768);
        return true;
    }

    private void N(int i10) {
        int i11 = this.f44521j;
        if (i11 == i10) {
            return;
        }
        this.f44521j = i10;
        L(i10, 128);
        L(i11, 256);
    }

    private boolean a(int i10) {
        if (this.f44519h != i10) {
            return false;
        }
        this.f44519h = Integer.MIN_VALUE;
        this.f44517f.invalidate();
        L(i10, 65536);
        return true;
    }

    private boolean c() {
        int i10 = this.f44520i;
        return i10 != Integer.MIN_VALUE && A(i10, 16, null);
    }

    private AccessibilityEvent d(int i10, int i11) {
        return i10 != -1 ? e(i10, i11) : f(i11);
    }

    private AccessibilityEvent e(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        b0 b0VarY = y(i10);
        accessibilityEventObtain.getText().add(b0VarY.a0());
        accessibilityEventObtain.setContentDescription(b0VarY.D());
        accessibilityEventObtain.setScrollable(b0VarY.I0());
        accessibilityEventObtain.setPassword(b0VarY.G0());
        accessibilityEventObtain.setEnabled(b0VarY.x0());
        accessibilityEventObtain.setChecked(b0VarY.r0());
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(b0VarY.y());
        accessibilityEventObtain.setSource(this.f44517f, i10);
        accessibilityEventObtain.setPackageName(this.f44517f.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent f(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f44517f.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private b0 g(int i10) {
        b0 b0VarO0 = b0.O0();
        b0VarO0.v1(true);
        b0VarO0.y1(true);
        b0VarO0.k1("android.view.View");
        Rect rect = f44509n;
        b0VarO0.e1(rect);
        b0VarO0.f1(rect);
        b0VarO0.R1(this.f44517f);
        E(i10, b0VarO0);
        if (b0VarO0.a0() == null && b0VarO0.D() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        b0VarO0.s(this.f44513b);
        b0VarO0.t(this.f44512a);
        if (this.f44513b.equals(rect) && this.f44512a.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int iP = b0VarO0.p();
        if ((iP & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iP & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        b0VarO0.P1(this.f44517f.getContext().getPackageName());
        b0VarO0.d2(this.f44517f, i10);
        if (this.f44519h == i10) {
            b0VarO0.b1(true);
            b0VarO0.a(128);
        } else {
            b0VarO0.b1(false);
            b0VarO0.a(64);
        }
        boolean z10 = this.f44520i == i10;
        if (z10) {
            b0VarO0.a(2);
        } else if (b0VarO0.z0()) {
            b0VarO0.a(1);
        }
        b0VarO0.z1(z10);
        this.f44517f.getLocationOnScreen(this.f44515d);
        if (this.f44512a.equals(rect)) {
            M(b0VarO0, this.f44513b);
            b0VarO0.t(this.f44512a);
        }
        if (this.f44517f.getLocalVisibleRect(this.f44514c)) {
            this.f44514c.offset(this.f44515d[0] - this.f44517f.getScrollX(), this.f44515d[1] - this.f44517f.getScrollY());
            if (this.f44512a.intersect(this.f44514c)) {
                b0VarO0.f1(this.f44512a);
                if (v(this.f44512a)) {
                    b0VarO0.r2(true);
                }
            }
        }
        return b0VarO0;
    }

    private b0 h() {
        b0 b0VarP0 = b0.P0(this.f44517f);
        y1.n1(this.f44517f, b0VarP0);
        ArrayList arrayList = new ArrayList();
        q(arrayList);
        if (b0VarP0.x() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b0VarP0.d(this.f44517f, ((Integer) arrayList.get(i10)).intValue());
        }
        return b0VarP0;
    }

    private q3<b0> l() {
        ArrayList arrayList = new ArrayList();
        q(arrayList);
        q3<b0> q3Var = new q3<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            q3Var.n(((Integer) arrayList.get(i10)).intValue(), g(((Integer) arrayList.get(i10)).intValue()));
        }
        return q3Var;
    }

    private void m(int i10, Rect rect) {
        y(i10).t(rect);
    }

    private static Rect r(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean v(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f44517f.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f44517f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int w(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean x(int i10, Rect rect) {
        b0 b0Var;
        q3<b0> q3VarL = l();
        int i11 = this.f44520i;
        b0 b0Var2 = i11 == Integer.MIN_VALUE ? null : (b0) r3.g(q3VarL, i11);
        if (i10 == 1 || i10 == 2) {
            b0Var = (b0) androidx.customview.widget.b.d(q3VarL, f44511p, f44510o, b0Var2, i10, this.f44517f.getLayoutDirection() == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f44520i;
            if (i12 != Integer.MIN_VALUE) {
                m(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                r(this.f44517f, i10, rect2);
            }
            b0Var = (b0) androidx.customview.widget.b.c(q3VarL, f44511p, f44510o, b0Var2, rect2, i10);
        }
        return K(b0Var != null ? q3VarL.m(q3VarL.k(b0Var)) : Integer.MIN_VALUE);
    }

    protected abstract boolean A(int i10, int i11, Bundle bundle);

    protected void B(AccessibilityEvent accessibilityEvent) {
    }

    protected void C(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected void D(b0 b0Var) {
    }

    protected abstract void E(int i10, b0 b0Var);

    protected void F(int i10, boolean z10) {
    }

    boolean G(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? H(i10, i11, bundle) : this.f44517f.performAccessibilityAction(i11, bundle);
    }

    public final boolean K(int i10) {
        int i11;
        if ((!this.f44517f.isFocused() && !this.f44517f.requestFocus()) || (i11 = this.f44520i) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            b(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f44520i = i10;
        F(i10, true);
        L(i10, 8);
        return true;
    }

    public final boolean L(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f44516e.isEnabled() || (parent = this.f44517f.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f44517f, d(i10, i11));
    }

    public final void M(b0 b0Var, Rect rect) {
        b0Var.e1(rect);
        Rect rect2 = new Rect();
        rect2.set(rect);
        if (b0Var.f43781b != -1) {
            b0 b0VarO0 = b0.O0();
            Rect rect3 = new Rect();
            for (int i10 = b0Var.f43781b; i10 != -1; i10 = b0VarO0.f43781b) {
                b0VarO0.S1(this.f44517f, -1);
                b0VarO0.e1(f44509n);
                E(i10, b0VarO0);
                b0VarO0.s(rect3);
                rect2.offset(rect3.left, rect3.top);
            }
        }
        this.f44517f.getLocationOnScreen(this.f44515d);
        rect2.offset(this.f44515d[0] - this.f44517f.getScrollX(), this.f44515d[1] - this.f44517f.getScrollY());
        b0Var.f1(rect2);
    }

    public final boolean b(int i10) {
        if (this.f44520i != i10) {
            return false;
        }
        this.f44520i = Integer.MIN_VALUE;
        F(i10, false);
        L(i10, 8);
        return true;
    }

    @Override // androidx.core.view.a
    public g0 getAccessibilityNodeProvider(View view) {
        if (this.f44518g == null) {
            this.f44518g = new c();
        }
        return this.f44518g;
    }

    public final boolean i(MotionEvent motionEvent) {
        if (this.f44516e.isEnabled() && this.f44516e.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f44521j == Integer.MIN_VALUE) {
                    return false;
                }
                N(Integer.MIN_VALUE);
                return true;
            }
            int iP = p(motionEvent.getX(), motionEvent.getY());
            N(iP);
            if (iP != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iW = w(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && x(iW, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                c();
                                return true;
                            }
                            break;
                    }
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return x(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return x(1, null);
                }
            }
        }
        return false;
    }

    public final int k() {
        return this.f44519h;
    }

    @Deprecated
    public int n() {
        return this.f44519h;
    }

    public final int o() {
        return this.f44520i;
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
        super.onInitializeAccessibilityNodeInfo(view, b0Var);
        D(b0Var);
    }

    protected abstract int p(float f10, float f11);

    protected abstract void q(List<Integer> list);

    public final void s() {
        u(-1, 1);
    }

    public final void t(int i10) {
        u(i10, 0);
    }

    public final void u(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f44516e.isEnabled() || (parent = this.f44517f.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventD = d(i10, 2048);
        accessibilityEventD.setContentChangeTypes(i11);
        parent.requestSendAccessibilityEvent(this.f44517f, accessibilityEventD);
    }

    b0 y(int i10) {
        return i10 == -1 ? h() : g(i10);
    }

    public final void z(boolean z10, int i10, Rect rect) {
        int i11 = this.f44520i;
        if (i11 != Integer.MIN_VALUE) {
            b(i11);
        }
        if (z10) {
            x(i10, rect);
        }
    }
}