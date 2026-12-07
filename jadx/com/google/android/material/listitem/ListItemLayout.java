package com.google.android.material.listitem;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.accessibility.b0;
import androidx.customview.widget.d;
import com.google.android.material.listitem.ListItemLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ListItemLayout extends FrameLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f79712s = 350;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f79713t = 500;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f79714u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f79715v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f79716w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f79717x = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private int[] f79719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private androidx.customview.widget.d f79720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private GestureDetector f79721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f79724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private View f79725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private View f79726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private com.google.android.material.listitem.e f79727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f79728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private View.AccessibilityDelegate f79729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f79730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f79731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f79732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f79708o = {R.attr.state_first};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f79709p = {R.attr.state_middle};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f79710q = {R.attr.state_last};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f79711r = {R.attr.state_single};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final TimeInterpolator f79718y = new PathInterpolator(0.42f, 1.67f, 0.21f, 0.9f);

    class a extends d.AbstractC0380d {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private int n(@o0 com.google.android.material.listitem.e eVar) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) eVar).getLayoutParams();
            if (eVar.c() == 0) {
                return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart() + eVar.b();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ListItemLayout.this.f79724f.getLayoutParams();
            return ListItemLayout.this.f79724f.getMeasuredWidth() + (com.google.android.material.listitem.c.a((View) eVar) ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin);
        }

        private int o(int i10, @o0 com.google.android.material.listitem.e eVar, float f10, int i11) {
            if (!ListItemLayout.this.O(i10)) {
                return 3;
            }
            if (i10 != 3) {
                f10 = -f10;
            }
            return p(i11, f10, eVar, ListItemLayout.this.A(i10), ListItemLayout.this.C(i10));
        }

        private int p(int i10, float f10, @o0 com.google.android.material.listitem.e eVar, int i11, int i12) {
            boolean z10 = eVar.c() != 0;
            boolean z11 = eVar.c() == 2;
            if (f10 <= 500.0f) {
                if (f10 < -500.0f) {
                    if (!z11 && ListItemLayout.this.f79731m == 5) {
                        return 4;
                    }
                } else if (!z10 || Math.abs(i10 - i12) >= Math.abs(i10 - i11)) {
                    if (z10 && z11) {
                        i11 = i12;
                    }
                    if (Math.abs(i10 - i11) < Math.abs(i10 - ListItemLayout.j(ListItemLayout.this))) {
                        if (!z10 || !z11) {
                            return 4;
                        }
                    }
                }
                return 3;
            }
            if (!z10) {
                return 4;
            }
            if (ListItemLayout.this.f79731m == 3 && !z11) {
                return 4;
            }
            return 5;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int a(@o0 View view, int i10, int i11) {
            if (!(ListItemLayout.this.f79724f instanceof f) || !ListItemLayout.this.N()) {
                return 0;
            }
            f fVar = (f) ListItemLayout.this.f79724f;
            int iD = ListItemLayout.this.f79723e;
            int iD2 = ListItemLayout.this.f79723e;
            if (ListItemLayout.this.f79726h instanceof com.google.android.material.listitem.e) {
                iD = ListItemLayout.this.f79723e - (fVar.d() + n((com.google.android.material.listitem.e) ListItemLayout.this.f79726h));
            }
            if (ListItemLayout.this.f79725g instanceof com.google.android.material.listitem.e) {
                int iN = n((com.google.android.material.listitem.e) ListItemLayout.this.f79725g);
                iD2 = fVar.d() + iN + ListItemLayout.this.f79723e;
            }
            return Math.max(iD, Math.min(i10, iD2));
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public int d(@o0 View view) {
            if (ListItemLayout.this.f79724f instanceof f) {
                f fVar = (f) ListItemLayout.this.f79724f;
                iB = ListItemLayout.this.f79725g instanceof com.google.android.material.listitem.e ? ((com.google.android.material.listitem.e) ListItemLayout.this.f79725g).b() + fVar.d() : 0;
                if (ListItemLayout.this.f79726h instanceof com.google.android.material.listitem.e) {
                    return fVar.d() + ((com.google.android.material.listitem.e) ListItemLayout.this.f79726h).b() + iB;
                }
            }
            return iB;
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void k(@o0 View view, int i10, int i11, int i12, int i13) {
            if (ListItemLayout.this.f79720b != null && (ListItemLayout.this.f79724f instanceof f) && ListItemLayout.this.N()) {
                ListItemLayout.this.S(i10);
                if (ListItemLayout.this.f79720b.H() != 1 || ListItemLayout.this.f79727i == null) {
                    return;
                }
                ListItemLayout listItemLayout = ListItemLayout.this;
                listItemLayout.L(1, listItemLayout.y((View) listItemLayout.f79727i));
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public void l(@o0 View view, float f10, float f11) {
            int left;
            if ((ListItemLayout.this.f79724f instanceof f) && ListItemLayout.this.N() && (left = view.getLeft()) != ListItemLayout.this.f79723e) {
                int i10 = left > ListItemLayout.this.f79723e ? 3 : 5;
                com.google.android.material.listitem.e eVar = i10 == 3 ? (com.google.android.material.listitem.e) ListItemLayout.this.f79725g : (com.google.android.material.listitem.e) ListItemLayout.this.f79726h;
                if (eVar == null) {
                    return;
                }
                int iO = o(i10, eVar, f10, left);
                ListItemLayout listItemLayout = ListItemLayout.this;
                listItemLayout.M(listItemLayout.f79724f, iO, i10);
            }
        }

        @Override // androidx.customview.widget.d.AbstractC0380d
        public boolean m(@o0 View view, int i10) {
            if ((!(ListItemLayout.this.f79724f instanceof f) || ((f) ListItemLayout.this.f79724f).m()) && ListItemLayout.this.N() && ListItemLayout.this.f79724f != null) {
                ListItemLayout.this.f79720b.e(ListItemLayout.this.f79724f, i10);
            }
            return false;
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (ListItemLayout.this.getParent() == null) {
                return false;
            }
            ListItemLayout.this.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    }

    class c extends View.AccessibilityDelegate {
        c() {
        }

        private void a(@q0 View view, b0 b0Var) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (d(childAt)) {
                        b0Var.b(new b0.a(childAt.getId(), childAt.getContentDescription()));
                    }
                }
            }
        }

        private int b(View view) {
            return view.getId();
        }

        private boolean c(@q0 View view, int i10) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (childAt.getId() == i10) {
                        return childAt.performClick();
                    }
                }
            }
            return false;
        }

        private boolean d(View view) {
            return view.isClickable() && view.getContentDescription() != null && view.isEnabled() && view.getVisibility() == 0;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            b0 b0VarT2 = b0.t2(accessibilityNodeInfo);
            a(ListItemLayout.this.f79725g, b0VarT2);
            a(ListItemLayout.this.f79726h, b0VarT2);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (c(ListItemLayout.this.f79725g, i10) || c(ListItemLayout.this.f79726h, i10)) {
                return true;
            }
            return super.performAccessibilityAction(view, i10, bundle);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public ListItemLayout(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int A(int i10) {
        View view = E(i10) ? this.f79725g : this.f79726h;
        if (view == 0) {
            return 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return ((E(i10) ? 1 : -1) * (((com.google.android.material.listitem.e) view).b() + layoutParams.leftMargin + layoutParams.rightMargin)) + this.f79723e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C(int i10) {
        View view = this.f79724f;
        if (view == null) {
            return 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return ((E(i10) ? 1 : -1) * (this.f79724f.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin)) + this.f79723e;
    }

    private int D() {
        return this.f79723e;
    }

    private boolean E(int i10) {
        return x(i10) == 3;
    }

    private void F(@o0 View view, int i10, int i11) {
        int measuredWidth;
        int measuredWidth2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (com.google.android.material.listitem.c.a(view)) {
            measuredWidth2 = i11 - layoutParams.rightMargin;
            measuredWidth = measuredWidth2 - view.getMeasuredWidth();
        } else {
            measuredWidth = i10 + layoutParams.leftMargin;
            measuredWidth2 = view.getMeasuredWidth() + measuredWidth;
        }
        view.layout(measuredWidth, view.getTop(), measuredWidth2, view.getBottom());
    }

    private void G() {
        View view = this.f79725g;
        boolean z10 = false;
        boolean z11 = view != null && com.google.android.material.listitem.c.a(view);
        View view2 = this.f79726h;
        if (view2 != null && !com.google.android.material.listitem.c.a(view2)) {
            z10 = true;
        }
        if (z11 && z10) {
            View view3 = this.f79725g;
            this.f79725g = this.f79726h;
            this.f79726h = view3;
            this.f79722d *= -1;
            return;
        }
        if (z11) {
            if (this.f79726h != null) {
                throw new IllegalStateException("Cannot have more than one RevealableListItem with the same absolute gravity.");
            }
            this.f79726h = this.f79725g;
            this.f79725g = null;
            this.f79722d *= -1;
            return;
        }
        if (z10) {
            if (this.f79725g != null) {
                throw new IllegalStateException("Cannot have more than one RevealableListItem with the same absolute gravity.");
            }
            this.f79725g = this.f79726h;
            this.f79726h = null;
            this.f79722d *= -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void L(int i10, int i11) {
        com.google.android.material.listitem.e eVar;
        int iX = x(i11);
        if (i10 == this.f79730l) {
            Object obj = this.f79727i;
            if (obj == null) {
                return;
            }
            if ((com.google.android.material.listitem.c.a((View) obj) ? 5 : 3) == iX) {
                return;
            }
        }
        if (i10 == 3 || O(iX)) {
            if (i10 == 5 && ((eVar = this.f79727i) == null || eVar.c() == 0)) {
                return;
            }
            com.google.android.material.listitem.e eVar2 = E(iX) ? (com.google.android.material.listitem.e) this.f79725g : (com.google.android.material.listitem.e) this.f79726h;
            this.f79727i = eVar2;
            this.f79730l = i10;
            if (i10 != 1 && i10 != 2) {
                this.f79731m = i10;
            }
            if (eVar2 != 0) {
                iX = ((FrameLayout.LayoutParams) ((View) eVar2).getLayoutParams()).gravity;
            }
            f fVar = (f) this.f79724f;
            View view = (View) this.f79727i;
            if (iX == -1) {
                iX = 8388613;
            }
            fVar.o(i10, view, iX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(View view, int i10, int i11) {
        if (this.f79720b == null) {
            return;
        }
        int iZ = z(i10, i11);
        if (!(i10 == 4 ? this.f79720b.b0(view, iZ, view.getTop(), f79712s, (Interpolator) f79718y) : this.f79720b.a0(view, iZ, view.getTop()))) {
            L(i10, i11);
        } else {
            L(2, i11);
            this.f79732n.c(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        return (this.f79725g instanceof com.google.android.material.listitem.e) || (this.f79726h instanceof com.google.android.material.listitem.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(int i10) {
        G();
        return E(i10) ? this.f79725g instanceof com.google.android.material.listitem.e : this.f79726h instanceof com.google.android.material.listitem.e;
    }

    private void P(int i10, int i11) {
        int i12 = i11 == i10 ? (this.f79723e + i10) / 2 : (i11 + i10) / 2;
        this.f79724f.setAlpha(com.google.android.material.animation.c.a(1.0f, 0.0f, (this.f79722d - i12) / (i10 - i12)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S(int i10) {
        if ((this.f79724f instanceof f) && N()) {
            int i11 = i10 - this.f79723e;
            this.f79722d = i11;
            boolean z10 = i11 > 0;
            boolean z11 = i11 < 0;
            if (z10) {
                KeyEvent.Callback callback = this.f79725g;
                if (callback instanceof com.google.android.material.listitem.e) {
                    this.f79727i = (com.google.android.material.listitem.e) callback;
                } else if (z11) {
                    KeyEvent.Callback callback2 = this.f79726h;
                    if (callback2 instanceof com.google.android.material.listitem.e) {
                        this.f79727i = (com.google.android.material.listitem.e) callback2;
                    }
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f79724f.getLayoutParams();
            View view = this.f79725g;
            if (view instanceof com.google.android.material.listitem.e) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                int iMax = Math.max(0, ((Math.abs(this.f79723e - this.f79724f.getLeft()) - layoutParams.leftMargin) - layoutParams2.getMarginStart()) - layoutParams2.getMarginEnd());
                if (!z10) {
                    iMax = 0;
                }
                ((com.google.android.material.listitem.e) this.f79725g).d(iMax);
            }
            View view2 = this.f79726h;
            if (view2 instanceof com.google.android.material.listitem.e) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                ((com.google.android.material.listitem.e) this.f79726h).d(z11 ? Math.max(0, ((Math.abs(this.f79723e - this.f79724f.getLeft()) - layoutParams.rightMargin) - layoutParams3.getMarginStart()) - layoutParams3.getMarginEnd()) : 0);
            }
            ((f) this.f79724f).a(this.f79722d);
            if (z11 && (this.f79726h instanceof com.google.android.material.listitem.e)) {
                P(C(5), A(5));
            } else if (z10 && (this.f79725g instanceof com.google.android.material.listitem.e)) {
                P(C(3), A(3));
            } else {
                this.f79724f.setAlpha(1.0f);
            }
        }
    }

    public static /* synthetic */ void a(ListItemLayout listItemLayout, boolean z10, int i10, int i11) {
        if (z10) {
            listItemLayout.M(listItemLayout.f79724f, i10, i11);
            return;
        }
        androidx.customview.widget.d dVar = listItemLayout.f79720b;
        if (dVar != null) {
            dVar.a();
        }
        int iZ = listItemLayout.z(i10, i11);
        View view = listItemLayout.f79724f;
        view.offsetLeftAndRight(iZ - view.getLeft());
        listItemLayout.S(iZ);
        listItemLayout.L(i10, i11);
    }

    static int j(ListItemLayout listItemLayout) {
        return listItemLayout.f79723e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends View & com.google.android.material.listitem.e> T s(com.google.android.material.listitem.e eVar) {
        return (T) ((View) eVar);
    }

    private GestureDetector t() {
        return new GestureDetector(getContext(), new b());
    }

    private View.AccessibilityDelegate u() {
        return new c();
    }

    private androidx.customview.widget.d v() {
        return androidx.customview.widget.d.r(this, new a());
    }

    private boolean w() {
        if (!N() || this.f79724f == null) {
            return false;
        }
        if (this.f79720b == null) {
            this.f79720b = v();
        }
        if (this.f79721c == null) {
            this.f79721c = t();
        }
        if (this.f79729k == null) {
            c cVar = new c();
            this.f79729k = cVar;
            this.f79724f.setAccessibilityDelegate(cVar);
        }
        if (!getClipToPadding()) {
            return true;
        }
        this.f79728j = getClipToPadding();
        setClipToPadding(false);
        return true;
    }

    private int x(int i10) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection()) & 7;
        if (absoluteGravity == 3) {
            return 3;
        }
        return (absoluteGravity != 5 && getLayoutDirection() == 1) ? 3 : 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y(@o0 View view) {
        return com.google.android.material.listitem.c.a(view) ? 5 : 3;
    }

    private int z(int i10, int i11) {
        if (!O(i11)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("No RevealableListItem with gravity ", i11));
        }
        if (i10 == 3) {
            return this.f79723e;
        }
        if (i10 == 4) {
            return A(i11);
        }
        if (i10 == 5) {
            return C(i11);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid state to get swipe offset: ", i10));
    }

    public int B() {
        return this.f79730l;
    }

    public void H(int i10, int i11) {
        I(i10, i11, true);
    }

    public void I(final int i10, final int i11, final boolean z10) {
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid swipe state: ", i10));
        }
        if (!(this.f79724f instanceof f) || !N()) {
            throw new IllegalArgumentException("ListItemLayout must have a SwipeableListItem child and a RevealableListItem child to be swiped.");
        }
        if (i10 != 3 && !O(i11)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("No RevealableListItem is defined for the given gravity: ", i11));
        }
        Runnable runnable = new Runnable() { // from class: com.google.android.material.listitem.a
            @Override // java.lang.Runnable
            public final void run() {
                ListItemLayout.a(this.f79752a, z10, i10, i11);
            }
        };
        if (isLaidOut()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    public <T extends View & com.google.android.material.listitem.e> void J(int i10, @o0 T t10) {
        K(i10, t10, true);
    }

    public <T extends View & com.google.android.material.listitem.e> void K(int i10, @o0 T t10, boolean z10) {
        if (t10 != this.f79725g && t10 != this.f79726h) {
            throw new IllegalArgumentException("revealView must be a child of ListItemLayout.");
        }
        I(i10, ((FrameLayout.LayoutParams) t10.getLayoutParams()).gravity, z10);
    }

    public void Q(int i10) {
        if (i10 == 0) {
            this.f79719a = f79708o;
        } else if (i10 == 1) {
            this.f79719a = f79709p;
        } else if (i10 == 2) {
            this.f79719a = f79710q;
        } else if (i10 == 3) {
            this.f79719a = f79711r;
        }
        refreshDrawableState();
    }

    public void R(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            this.f79719a = null;
        } else if (i11 == 1) {
            this.f79719a = f79711r;
        } else if (i10 == 0) {
            this.f79719a = f79708o;
        } else if (i10 == i11 - 1) {
            this.f79719a = f79710q;
        } else {
            this.f79719a = f79709p;
        }
        refreshDrawableState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (!(view instanceof com.google.android.material.listitem.e)) {
            if (this.f79724f != null && (view instanceof f)) {
                throw new UnsupportedOperationException("Only one SwipeableListItem view is allowed in a ListItemLayout.");
            }
            if (view instanceof f) {
                this.f79724f = view;
                return;
            }
            return;
        }
        if (com.google.android.material.listitem.c.a(view)) {
            if (this.f79726h != null) {
                throw new UnsupportedOperationException("Only one RevealableListItem with end gravity is supported.");
            }
            this.f79726h = view;
        } else {
            if (this.f79725g != null) {
                throw new UnsupportedOperationException("Only one RevealableListItem with start gravity is supported.");
            }
            this.f79725g = view;
        }
        ((com.google.android.material.listitem.e) view).d(0);
        view.setElevation(getElevation() - 1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        return this.f79719a == null ? super.onCreateDrawableState(i10) : View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), this.f79719a);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!w()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 1) {
            this.f79720b.d();
            return false;
        }
        this.f79721c.onTouchEvent(motionEvent);
        return this.f79720b.Z(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        G();
        if (this.f79724f != null && N() && w()) {
            this.f79723e = this.f79724f.getLeft();
            int right = this.f79724f.getRight();
            this.f79724f.offsetLeftAndRight(this.f79722d);
            View view = this.f79725g;
            if (view != null) {
                F(view, this.f79723e, right);
            }
            View view2 = this.f79726h;
            if (view2 != null) {
                F(view2, this.f79723e, right);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (w()) {
            this.f79720b.O(motionEvent);
            this.f79721c.onTouchEvent(motionEvent);
            if (this.f79720b.H() == 1) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view == this.f79725g) {
            this.f79725g = null;
        } else if (view == this.f79726h) {
            this.f79726h = null;
        } else if (this.f79724f == view) {
            this.f79724f = null;
        }
        if (!N() || this.f79724f == null) {
            this.f79720b = null;
            this.f79721c = null;
            this.f79729k = null;
            setClipToPadding(this.f79728j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f79736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f79737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f79738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Runnable f79739d;

        private e() {
            this.f79739d = new Runnable() { // from class: com.google.android.material.listitem.b
                @Override // java.lang.Runnable
                public final void run() {
                    ListItemLayout.e.a(this.f79756a);
                }
            };
        }

        public static /* synthetic */ void a(e eVar) {
            eVar.f79738c = false;
            if (ListItemLayout.this.f79720b != null && ListItemLayout.this.f79720b.p(true)) {
                eVar.c(eVar.f79736a, eVar.f79737b);
            } else if (ListItemLayout.this.f79730l == 2) {
                ListItemLayout.this.L(eVar.f79736a, eVar.f79737b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(int i10, int i11) {
            this.f79736a = i10;
            this.f79737b = i11;
            if (this.f79738c) {
                return;
            }
            ListItemLayout.this.post(this.f79739d);
            this.f79738c = true;
        }

        /* synthetic */ e(ListItemLayout listItemLayout, a aVar) {
            this();
        }
    }

    public ListItemLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.R7);
    }

    public ListItemLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, a.n.Lg);
    }

    public ListItemLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79730l = 3;
        this.f79731m = 3;
        this.f79732n = new e(this, null);
        getContext();
    }
}