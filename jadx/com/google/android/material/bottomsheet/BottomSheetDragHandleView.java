package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.y1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f78240o = a.n.Ke;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final AccessibilityManager f78241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private BottomSheetBehavior<?> f78242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GestureDetector f78243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f78244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f78245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f78247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f78248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f78249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final BottomSheetBehavior.g f78250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final GestureDetector.OnGestureListener f78251n;

    class a extends BottomSheetBehavior.g {
        a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@o0 View view, float f10) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@o0 View view, int i10) {
            BottomSheetDragHandleView.this.w(i10);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@o0 MotionEvent motionEvent) {
            if (BottomSheetDragHandleView.this.f78242e == null || !BottomSheetDragHandleView.this.f78242e.d1()) {
                return super.onDoubleTap(motionEvent);
            }
            BottomSheetDragHandleView.this.f78242e.h(5);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@o0 MotionEvent motionEvent) {
            return BottomSheetDragHandleView.this.isClickable();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@o0 MotionEvent motionEvent) {
            BottomSheetDragHandleView.this.performLongClick(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@o0 MotionEvent motionEvent) {
            return BottomSheetDragHandleView.this.q();
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@o0 View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            if (BottomSheetDragHandleView.this.v()) {
                CharSequence contentDescription = BottomSheetDragHandleView.this.getContentDescription();
                int state = BottomSheetDragHandleView.this.f78242e.getState();
                String string = state != 3 ? state != 4 ? state != 6 ? null : BottomSheetDragHandleView.this.getResources().getString(a.m.f105898l) : BottomSheetDragHandleView.this.getResources().getString(a.m.f105892j) : BottomSheetDragHandleView.this.getResources().getString(a.m.f105895k);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                if (!TextUtils.isEmpty(contentDescription)) {
                    string = string + ". " + ((Object) contentDescription);
                }
                b0Var.p1(string);
            }
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(View view, @o0 AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.q();
            }
        }
    }

    public BottomSheetDragHandleView(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        if (!v()) {
            return false;
        }
        int iS = s();
        if (iS == -1) {
            return true;
        }
        this.f78242e.h(iS);
        return true;
    }

    @q0
    private BottomSheetBehavior<?> r() {
        View viewU = this;
        while (true) {
            viewU = u(viewU);
            if (viewU == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = viewU.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) layoutParams).f();
                if (behaviorF instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) behaviorF;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int s() {
        boolean z10;
        if (!v()) {
            return -1;
        }
        if (this.f78242e.b1()) {
            z10 = false;
        } else {
            this.f78242e.getClass();
            z10 = true;
        }
        int state = this.f78242e.getState();
        if (state == 3) {
            if (!z10) {
                if (!this.f78242e.t0()) {
                    return -1;
                }
            }
            return 6;
        }
        if (state != 4) {
            if (state != 6) {
                return -1;
            }
            if (!this.f78244g) {
                return this.f78242e.t0() ? 4 : -1;
            }
        } else if (z10) {
            return 6;
        }
        return 3;
    }

    @q0
    private static View u(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v() {
        return this.f78242e != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i10) {
        if (i10 == 4) {
            this.f78244g = true;
        } else if (i10 == 3) {
            this.f78244g = false;
        }
        int iS = s();
        y1.B1(this, b0.a.f43788j, iS != 3 ? iS != 4 ? iS != 6 ? null : this.f78248k : this.f78249l : this.f78247j, new i0() { // from class: com.google.android.material.bottomsheet.e
            @Override // androidx.core.view.accessibility.i0
            public final boolean a(View view, i0.a aVar) {
                return this.f78280a.q();
            }
        });
    }

    private void x(@q0 BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.f78242e;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.m1(this.f78250m);
            this.f78242e.r1(null);
            this.f78242e.u1(null);
        }
        this.f78242e = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.r1(this);
            this.f78242e.u1(this);
            w(this.f78242e.getState());
            this.f78242e.k0(this.f78250m);
        }
        setClickable(v());
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z10) {
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        x(r());
        AccessibilityManager accessibilityManager = this.f78241d;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            this.f78241d.isEnabled();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f78241d;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        x(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, @o0 KeyEvent keyEvent) {
        return !isEnabled() ? super.onKeyDown(i10, keyEvent) : (i10 == 23 || i10 == 66) ? this.f78246i ? performClick() : q() : super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.f78246i || this.f78245h) ? super.onTouchEvent(motionEvent) : this.f78243f.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(@q0 View.OnClickListener onClickListener) {
        this.f78246i = onClickListener != null;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f78245h = onTouchListener != null;
        super.setOnTouchListener(onTouchListener);
    }

    public BottomSheetDragHandleView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104482f0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public BottomSheetDragHandleView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, f78240o), attributeSet, i10);
        this.f78245h = false;
        this.f78246i = false;
        this.f78247j = getResources().getString(a.m.f105880f);
        this.f78248k = getResources().getString(a.m.f105886h);
        this.f78249l = getResources().getString(a.m.f105874d);
        this.f78250m = new a();
        b bVar = new b();
        this.f78251n = bVar;
        Context context2 = getContext();
        setTooltipText(getResources().getString(a.m.f105889i));
        this.f78243f = new GestureDetector(context2, bVar, new Handler(Looper.getMainLooper()));
        this.f78241d = (AccessibilityManager) context2.getSystemService("accessibility");
        y1.I1(this, new c());
    }
}