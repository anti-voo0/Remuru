package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class p extends u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f81195s = 50;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f81196t = 67;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f81198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private AutoCompleteTextView f81200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f81201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f81202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f81203k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f81204l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f81205m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f81206n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f81207o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private AccessibilityManager f81208p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f81209q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f81210r;

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f81210r.start();
        }
    }

    p(@o0 t tVar) {
        super(tVar);
        this.f81201i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81191a.J();
            }
        };
        this.f81202j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                p.y(this.f81192a, view, z10);
            }
        };
        this.f81203k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                p.w(this.f81193a, z10);
            }
        };
        this.f81207o = Long.MAX_VALUE;
        this.f81198f = com.google.android.material.resources.b.h(tVar.getContext(), a.c.T9, 67);
        this.f81197e = com.google.android.material.resources.b.h(tVar.getContext(), a.c.T9, 50);
        this.f81199g = com.google.android.material.motion.k.g(tVar.getContext(), a.c.f104446ca, com.google.android.material.animation.c.f77797a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    @o0
    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f81199g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(this.f81188a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f81210r = E(this.f81198f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f81197e, 1.0f, 0.0f);
        this.f81209q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f81207o;
        return jUptimeMillis < 0 || jUptimeMillis > 300;
    }

    private void H(boolean z10) {
        if (this.f81206n != z10) {
            this.f81206n = z10;
            this.f81210r.cancel();
            this.f81209q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void I() {
        this.f81200h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                p.z(this.f81189a, view, motionEvent);
                return false;
            }
        });
        this.f81200h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                p.A(this.f81190a);
            }
        });
        this.f81200h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f81200h == null) {
            return;
        }
        if (G()) {
            this.f81205m = false;
        }
        if (this.f81205m) {
            this.f81205m = false;
            return;
        }
        H(!this.f81206n);
        if (!this.f81206n) {
            this.f81200h.dismissDropDown();
        } else {
            this.f81200h.requestFocus();
            this.f81200h.showDropDown();
        }
    }

    private void K() {
        this.f81205m = true;
        this.f81207o = SystemClock.uptimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f81200h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f81205m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = pVar.f81200h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        pVar.f81247d.setImportantForAccessibility(z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f81247d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z10) {
        pVar.f81204l = z10;
        pVar.r();
        if (z10) {
            return;
        }
        pVar.H(false);
        pVar.f81205m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f81205m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.u
    public void a(Editable editable) {
        if (this.f81208p.isTouchExplorationEnabled() && q.a(this.f81200h) && !this.f81247d.hasFocus()) {
            this.f81200h.dismissDropDown();
        }
        this.f81200h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(this.f81194a);
            }
        });
    }

    @Override // com.google.android.material.textfield.u
    int c() {
        return a.m.f105919s;
    }

    @Override // com.google.android.material.textfield.u
    int d() {
        return a.g.f105607l1;
    }

    @Override // com.google.android.material.textfield.u
    View.OnFocusChangeListener e() {
        return this.f81202j;
    }

    @Override // com.google.android.material.textfield.u
    View.OnClickListener f() {
        return this.f81201i;
    }

    @Override // com.google.android.material.textfield.u
    public AccessibilityManager.TouchExplorationStateChangeListener h() {
        return this.f81203k;
    }

    @Override // com.google.android.material.textfield.u
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.u
    boolean k() {
        return this.f81204l;
    }

    @Override // com.google.android.material.textfield.u
    boolean m() {
        return this.f81206n;
    }

    @Override // com.google.android.material.textfield.u
    public void n(@q0 EditText editText) {
        this.f81200h = D(editText);
        I();
        this.f81244a.x2(null);
        if (!q.a(editText) && this.f81208p.isTouchExplorationEnabled()) {
            this.f81247d.setImportantForAccessibility(2);
        }
        this.f81244a.r2(true);
    }

    @Override // com.google.android.material.textfield.u
    public void o(View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
        if (!q.a(this.f81200h)) {
            b0Var.k1(Spinner.class.getName());
        }
        if (b0Var.K0()) {
            b0Var.C1(null);
        }
    }

    @Override // com.google.android.material.textfield.u
    @SuppressLint({"WrongConstant"})
    public void p(View view, @o0 AccessibilityEvent accessibilityEvent) {
        if (!this.f81208p.isEnabled() || q.a(this.f81200h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f81206n && !this.f81200h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.u
    void s() {
        F();
        this.f81208p = (AccessibilityManager) this.f81246c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.u
    @SuppressLint({"ClickableViewAccessibility"})
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f81200h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f81200h.setOnDismissListener(null);
        }
    }
}