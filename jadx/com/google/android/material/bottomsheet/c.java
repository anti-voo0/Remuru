package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.app.p;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.d1;
import androidx.core.view.insets.ProtectionLayout;
import androidx.core.view.o3;
import androidx.core.view.q2;
import androidx.core.view.r4;
import androidx.core.view.y1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.color.u;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.k;
import java.util.List;
import k5.a;

/* JADX INFO: compiled from: BottomSheetDialog.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BottomSheetBehavior<FrameLayout> f78255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FrameLayout f78256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CoordinatorLayout f78257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private FrameLayout f78258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ProtectionLayout f78259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f78260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f78261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f78262n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f78263o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f78264p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f78265q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private com.google.android.material.motion.c f78266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<androidx.core.view.insets.e> f78267s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @o0
    private BottomSheetBehavior.g f78268t;

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            if (c.this.f78264p != null) {
                c.this.f78255g.m1(c.this.f78264p);
            }
            if (o3Var != null) {
                c cVar = c.this;
                cVar.f78264p = new f(cVar.f78258j, o3Var, null);
                c.this.f78264p.e(c.this.getWindow());
                c.this.f78255g.k0(c.this.f78264p);
            }
            return o3Var;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = c.this;
            if (cVar.f78261m && cVar.isShowing() && c.this.G()) {
                c.this.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class C0830c extends androidx.core.view.a {
        C0830c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            if (!c.this.f78261m) {
                b0Var.s1(false);
            } else {
                b0Var.a(1048576);
                b0Var.s1(true);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                c cVar = c.this;
                if (cVar.f78261m) {
                    cVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class e extends BottomSheetBehavior.g {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@o0 View view, float f10) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@o0 View view, int i10) {
            if (i10 == 5) {
                c.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    private static class f extends BottomSheetBehavior.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private final Boolean f78274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final o3 f78275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private Window f78276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f78277d;

        /* synthetic */ f(View view, o3 o3Var, a aVar) {
            this(view, o3Var);
        }

        private void d(View view) {
            if (view.getTop() < this.f78275b.r()) {
                Window window = this.f78276c;
                if (window != null) {
                    Boolean bool = this.f78274a;
                    com.google.android.material.internal.e.h(window, bool == null ? this.f78277d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f78275b.r() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f78276c;
                if (window2 != null) {
                    com.google.android.material.internal.e.h(window2, this.f78277d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        void a(@o0 View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@o0 View view, float f10) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@o0 View view, int i10) {
            d(view);
        }

        void e(@q0 Window window) {
            if (this.f78276c == window) {
                return;
            }
            this.f78276c = window;
            if (window != null) {
                this.f78277d = new r4(window, window.getDecorView()).f();
            }
        }

        private f(@o0 View view, @o0 o3 o3Var) {
            this.f78275b = o3Var;
            k kVarK0 = BottomSheetBehavior.C0(view).K0();
            ColorStateList colorStateListJ = kVarK0 != null ? kVarK0.J() : view.getBackgroundTintList();
            if (colorStateListJ != null) {
                this.f78274a = Boolean.valueOf(u.q(colorStateListJ.getDefaultColor()));
                return;
            }
            Integer numJ = g0.j(view);
            if (numJ != null) {
                this.f78274a = Boolean.valueOf(u.q(numJ.intValue()));
            } else {
                this.f78274a = null;
            }
        }
    }

    public c(@o0 Context context) {
        this(context, 0);
        B();
    }

    private void B() {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{a.c.Y3});
        this.f78265q = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Deprecated
    public static void E(@o0 View view, boolean z10) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    private void H() {
        com.google.android.material.motion.c cVar = this.f78266r;
        if (cVar == null) {
            return;
        }
        if (this.f78261m) {
            cVar.c();
        } else {
            cVar.f();
        }
    }

    private View I(int i10, @q0 View view, @q0 ViewGroup.LayoutParams layoutParams) {
        x();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f78256h.findViewById(a.h.B);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f78265q) {
            y1.l2(this.f78256h, new a());
        }
        this.f78258j.removeAllViews();
        if (layoutParams == null) {
            this.f78258j.addView(view);
        } else {
            this.f78258j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(a.h.f105664c3).setOnClickListener(new b());
        y1.I1(this.f78258j, new C0830c());
        this.f78258j.setOnTouchListener(new d());
        return this.f78256h;
    }

    private static int q(@o0 Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(a.c.f104467e0, typedValue, true) ? typedValue.resourceId : a.n.S9;
    }

    private FrameLayout x() {
        if (this.f78256h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), a.k.f105820b, null);
            this.f78256h = frameLayout;
            this.f78259k = (ProtectionLayout) frameLayout.findViewById(a.h.f105720o2);
            List<androidx.core.view.insets.e> list = this.f78267s;
            if (list != null) {
                F(list);
            }
            this.f78257i = (CoordinatorLayout) this.f78256h.findViewById(a.h.B);
            FrameLayout frameLayout2 = (FrameLayout) this.f78256h.findViewById(a.h.I);
            this.f78258j = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorC0 = BottomSheetBehavior.C0(frameLayout2);
            this.f78255g = bottomSheetBehaviorC0;
            bottomSheetBehaviorC0.k0(this.f78268t);
            this.f78255g.C1(this.f78261m);
            this.f78266r = new com.google.android.material.motion.c(this.f78255g, this.f78258j);
        }
        return this.f78256h;
    }

    public boolean A() {
        return this.f78265q;
    }

    void C() {
        this.f78255g.m1(this.f78268t);
    }

    public void D(boolean z10) {
        this.f78260l = z10;
    }

    public void F(@o0 List<androidx.core.view.insets.e> list) {
        this.f78267s = list;
        ProtectionLayout protectionLayout = this.f78259k;
        if (protectionLayout != null) {
            protectionLayout.f(list);
            this.f78259k.setVisibility(list.isEmpty() ? 8 : 0);
        }
    }

    boolean G() {
        if (!this.f78263o) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f78262n = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f78263o = true;
        }
        return this.f78262n;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorY = y();
        if (!this.f78260l || bottomSheetBehaviorY.getState() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorY.h(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f78265q && Color.alpha(com.google.android.material.internal.e.d(window)) < 255;
            FrameLayout frameLayout = this.f78256h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f78257i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            q2.c(window, !z10);
            f fVar = this.f78264p;
            if (fVar != null) {
                fVar.e(window);
            }
        }
        H();
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    protected void onCreate(Bundle bundle) {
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
        f fVar = this.f78264p;
        if (fVar != null) {
            fVar.e(null);
        }
        com.google.android.material.motion.c cVar = this.f78266r;
        if (cVar != null) {
            cVar.f();
        }
    }

    @Override // androidx.activity.i0, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f78255g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 5) {
            return;
        }
        this.f78255g.h(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f78261m != z10) {
            this.f78261m = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f78255g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.C1(z10);
            }
            if (getWindow() != null) {
                H();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f78261m) {
            this.f78261m = true;
        }
        this.f78262n = z10;
        this.f78263o = true;
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(@j0 int i10) {
        super.setContentView(I(i10, null, null));
    }

    @o0
    public BottomSheetBehavior<FrameLayout> y() {
        if (this.f78255g == null) {
            x();
        }
        return this.f78255g;
    }

    public boolean z() {
        return this.f78260l;
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(I(0, view, null));
    }

    public c(@o0 Context context, @h1 int i10) {
        super(context, q(context, i10));
        this.f78261m = true;
        this.f78262n = true;
        this.f78268t = new e();
        s(1);
        B();
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(I(0, view, layoutParams));
    }

    protected c(@o0 Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z10, onCancelListener);
        this.f78261m = true;
        this.f78262n = true;
        this.f78268t = new e();
        s(1);
        this.f78261m = z10;
        B();
    }
}