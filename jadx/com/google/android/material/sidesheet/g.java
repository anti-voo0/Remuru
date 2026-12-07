package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.a0;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.app.p;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.q2;
import androidx.core.view.y1;
import com.google.android.material.sidesheet.d;
import k5.a;

/* JADX INFO: compiled from: SheetDialog.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class g<C extends d> extends p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f80755q = a.h.B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f80756r = a.h.f105664c3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private c<C> f80757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private FrameLayout f80758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private CoordinatorLayout f80759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private FrameLayout f80760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f80761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f80762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f80763m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f80764n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private com.google.android.material.motion.c f80766p;

    /* JADX INFO: compiled from: SheetDialog.java */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            if (!g.this.f80762l) {
                b0Var.s1(false);
            } else {
                b0Var.a(1048576);
                b0Var.s1(true);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                g gVar = g.this;
                if (gVar.f80762l) {
                    gVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i10, bundle);
        }
    }

    g(@o0 Context context, @h1 int i10, @androidx.annotation.f int i11, @h1 int i12) {
        super(context, D(context, i10, i11, i12));
        this.f80762l = true;
        this.f80763m = true;
        this.f80765o = true;
        s(1);
    }

    @o0
    private FrameLayout B() {
        if (this.f80760j == null) {
            v();
        }
        return this.f80760j;
    }

    private static int D(@o0 Context context, @h1 int i10, @androidx.annotation.f int i11, @h1 int i12) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i11, typedValue, true) ? typedValue.resourceId : i12;
    }

    private void F() {
        FrameLayout frameLayout;
        Window window = getWindow();
        if (window == null || (frameLayout = this.f80760j) == null || !(frameLayout.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return;
        }
        window.setWindowAnimations(Gravity.getAbsoluteGravity(((CoordinatorLayout.f) this.f80760j.getLayoutParams()).f42025c, this.f80760j.getLayoutDirection()) == 3 ? a.n.f105988d : a.n.f106004e);
    }

    private boolean J() {
        if (!this.f80764n) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f80763m = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f80764n = true;
        }
        return this.f80763m;
    }

    private void K() {
        FrameLayout frameLayout = this.f80758h;
        if (frameLayout != null) {
            frameLayout.setFitsSystemWindows(this.f80765o);
        }
        CoordinatorLayout coordinatorLayout = this.f80759i;
        if (coordinatorLayout != null) {
            coordinatorLayout.setFitsSystemWindows(this.f80765o);
        }
        Window window = getWindow();
        if (window != null) {
            q2.c(window, this.f80765o);
        }
    }

    private void L() {
        com.google.android.material.motion.c cVar = this.f80766p;
        if (cVar == null) {
            return;
        }
        if (this.f80762l) {
            cVar.c();
        } else {
            cVar.f();
        }
    }

    private View M(int i10, @q0 View view, @q0 ViewGroup.LayoutParams layoutParams) {
        v();
        this.f80759i = (CoordinatorLayout) y().findViewById(f80755q);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) this.f80759i, false);
        }
        FrameLayout frameLayoutB = B();
        frameLayoutB.removeAllViews();
        if (layoutParams == null) {
            frameLayoutB.addView(view);
        } else {
            frameLayoutB.addView(view, layoutParams);
        }
        this.f80759i.findViewById(f80756r).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.sidesheet.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g.t(this.f80754a, view2);
            }
        });
        y1.I1(B(), new a());
        return this.f80758h;
    }

    public static /* synthetic */ void t(g gVar, View view) {
        if (gVar.f80762l && gVar.isShowing() && gVar.J()) {
            gVar.cancel();
        }
    }

    private void v() {
        if (this.f80758h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), A(), null);
            this.f80758h = frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(z());
            this.f80760j = frameLayout2;
            c<C> cVarX = x(frameLayout2);
            this.f80757g = cVarX;
            u(cVarX);
            this.f80766p = new com.google.android.material.motion.c(this.f80757g, this.f80760j);
        }
    }

    @o0
    private FrameLayout y() {
        if (this.f80758h == null) {
            v();
        }
        return this.f80758h;
    }

    @j0
    abstract int A();

    abstract int C();

    public boolean E() {
        return this.f80761k;
    }

    public void G(boolean z10) {
        this.f80761k = z10;
    }

    public void H(boolean z10) {
        this.f80765o = z10;
        K();
    }

    public void I(@a0 int i10) {
        FrameLayout frameLayout = this.f80760j;
        if (frameLayout == null) {
            throw new IllegalStateException("Sheet view reference is null; sheet edge cannot be changed if the sheet view is null.");
        }
        if (frameLayout.isLaidOut()) {
            throw new IllegalStateException("Sheet view has been laid out; sheet edge cannot be changed once the sheet has been laid out.");
        }
        ViewGroup.LayoutParams layoutParams = this.f80760j.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            ((CoordinatorLayout.f) layoutParams).f42025c = i10;
            F();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        c<C> cVarW = w();
        if (!this.f80761k || cVarW.getState() == 5) {
            super.cancel();
        } else {
            cVarW.h(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        F();
        K();
        L();
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    protected void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            com.google.android.material.internal.e.j(window, 0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.google.android.material.motion.c cVar = this.f80766p;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // androidx.activity.i0, android.app.Dialog
    protected void onStart() {
        super.onStart();
        c<C> cVar = this.f80757g;
        if (cVar == null || cVar.getState() != 5) {
            return;
        }
        this.f80757g.h(3);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f80762l != z10) {
            this.f80762l = z10;
        }
        if (getWindow() != null) {
            L();
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f80762l) {
            this.f80762l = true;
        }
        this.f80763m = z10;
        this.f80764n = true;
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(@j0 int i10) {
        super.setContentView(M(i10, null, null));
    }

    abstract void u(c<C> cVar);

    @o0
    c<C> w() {
        if (this.f80757g == null) {
            v();
        }
        return this.f80757g;
    }

    @o0
    abstract c<C> x(@o0 FrameLayout frameLayout);

    @d0
    abstract int z();

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(@q0 View view) {
        super.setContentView(M(0, view, null));
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(@q0 View view, @q0 ViewGroup.LayoutParams layoutParams) {
        super.setContentView(M(0, view, layoutParams));
    }
}