package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.w1;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.g0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: compiled from: EndCompoundLayout.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
class t extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f81214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final FrameLayout f81215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final CheckableImageButton f81216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f81217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuff.Mode f81218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnLongClickListener f81219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final CheckableImageButton f81220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f81221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f81222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.j> f81223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f81224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f81225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81226m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    private ImageView.ScaleType f81227n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnLongClickListener f81228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private CharSequence f81229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private final TextView f81230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f81231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private EditText f81232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private final AccessibilityManager f81233t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private AccessibilityManager.TouchExplorationStateChangeListener f81234u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TextWatcher f81235v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TextInputLayout.i f81236w;

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class a extends com.google.android.material.internal.b0 {
        a() {
        }

        @Override // com.google.android.material.internal.b0, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            t.this.q().a(editable);
        }

        @Override // com.google.android.material.internal.b0, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            t.this.q().b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class b implements TextInputLayout.i {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.i
        public void a(@o0 TextInputLayout textInputLayout) {
            if (t.this.f81232s == textInputLayout.f0()) {
                return;
            }
            if (t.this.f81232s != null) {
                t.this.f81232s.removeTextChangedListener(t.this.f81235v);
                if (t.this.f81232s.getOnFocusChangeListener() == t.this.q().e()) {
                    t.this.f81232s.setOnFocusChangeListener(null);
                }
            }
            t.this.f81232s = textInputLayout.f0();
            if (t.this.f81232s != null) {
                t.this.f81232s.addTextChangedListener(t.this.f81235v);
            }
            t.this.q().n(t.this.f81232s);
            t tVar = t.this;
            tVar.o0(tVar.q());
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            t.this.j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            t.this.T();
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<u> f81240a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f81241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f81242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f81243d;

        d(t tVar, w1 w1Var) {
            this.f81241b = tVar;
            this.f81242c = w1Var.u(a.o.Ie, 0);
            this.f81243d = w1Var.u(a.o.hf, 0);
        }

        private u b(int i10) {
            if (i10 == -1) {
                return new g(this.f81241b);
            }
            if (i10 == 0) {
                return new x(this.f81241b);
            }
            if (i10 == 1) {
                return new z(this.f81241b, this.f81243d);
            }
            if (i10 == 2) {
                return new f(this.f81241b);
            }
            if (i10 == 3) {
                return new p(this.f81241b);
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid end icon mode: ", i10));
        }

        u c(int i10) {
            u uVar = this.f81240a.get(i10);
            if (uVar != null) {
                return uVar;
            }
            u uVarB = b(i10);
            this.f81240a.append(i10, uVarB);
            return uVarB;
        }
    }

    t(TextInputLayout textInputLayout, w1 w1Var) {
        super(textInputLayout.getContext());
        this.f81222i = 0;
        this.f81223j = new LinkedHashSet<>();
        this.f81235v = new a();
        b bVar = new b();
        this.f81236w = bVar;
        this.f81233t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f81214a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f81215b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM = m(this, layoutInflaterFrom, a.h.P2);
        this.f81216c = checkableImageButtonM;
        CheckableImageButton checkableImageButtonM2 = m(frameLayout, layoutInflaterFrom, a.h.O2);
        this.f81220g = checkableImageButtonM2;
        this.f81221h = new d(this, w1Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f81230q = appCompatTextView;
        G(w1Var);
        F(w1Var);
        H(w1Var);
        frameLayout.addView(checkableImageButtonM2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM);
        checkableImageButtonM.e(new CheckableImageButton.b() { // from class: com.google.android.material.textfield.r
            @Override // com.google.android.material.internal.CheckableImageButton.b
            public final void a(View view, boolean z10) {
                t.a(this.f81212a, view, z10);
            }
        });
        checkableImageButtonM2.e(new CheckableImageButton.b() { // from class: com.google.android.material.textfield.s
            @Override // com.google.android.material.internal.CheckableImageButton.b
            public final void a(View view, boolean z10) {
                t tVar = this.f81213a;
                v.k(tVar.f81220g, tVar.f81228o, tVar.p());
            }
        });
        textInputLayout.j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void A0(@o0 u uVar) {
        T();
        this.f81234u = null;
        uVar.u();
    }

    private void B0(boolean z10) {
        if (!z10 || r() == null) {
            v.a(this.f81214a, this.f81220g, this.f81224k, this.f81225l);
            return;
        }
        Drawable drawableMutate = r().mutate();
        drawableMutate.setTint(this.f81214a.q0());
        this.f81220g.setImageDrawable(drawableMutate);
    }

    private void D0() {
        this.f81215b.setVisibility((this.f81220g.getVisibility() != 0 || L()) ? 8 : 0);
        setVisibility((K() || L() || ((this.f81229p == null || this.f81231r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void E0() {
        this.f81216c.setVisibility(w() != null && this.f81214a.f1() && this.f81214a.F3() ? 0 : 8);
        D0();
        F0();
        if (E()) {
            return;
        }
        this.f81214a.R3();
    }

    private void F(w1 w1Var) {
        if (!w1Var.C(a.o.f5if)) {
            if (w1Var.C(a.o.Me)) {
                this.f81224k = com.google.android.material.resources.c.b(getContext(), w1Var, a.o.Me);
            }
            if (w1Var.C(a.o.Ne)) {
                this.f81225l = g0.t(w1Var.o(a.o.Ne, -1), null);
            }
        }
        if (w1Var.C(a.o.Ke)) {
            b0(w1Var.o(a.o.Ke, 0));
            if (w1Var.C(a.o.He)) {
                X(w1Var.x(a.o.He));
            }
            V(w1Var.a(a.o.Ge, true));
        } else if (w1Var.C(a.o.f5if)) {
            if (w1Var.C(a.o.jf)) {
                this.f81224k = com.google.android.material.resources.c.b(getContext(), w1Var, a.o.jf);
            }
            if (w1Var.C(a.o.kf)) {
                this.f81225l = g0.t(w1Var.o(a.o.kf, -1), null);
            }
            b0(w1Var.a(a.o.f5if, false) ? 1 : 0);
            X(w1Var.x(a.o.gf));
        }
        a0(w1Var.g(a.o.Je, getResources().getDimensionPixelSize(a.f.Kg)));
        if (w1Var.C(a.o.Le)) {
            e0(v.b(w1Var.o(a.o.Le, -1)));
        }
    }

    private void G(w1 w1Var) {
        if (w1Var.C(a.o.Se)) {
            this.f81217d = com.google.android.material.resources.c.b(getContext(), w1Var, a.o.Se);
        }
        if (w1Var.C(a.o.Te)) {
            this.f81218e = g0.t(w1Var.o(a.o.Te, -1), null);
        }
        if (w1Var.C(a.o.Re)) {
            j0(w1Var.h(a.o.Re));
        }
        this.f81216c.setContentDescription(getResources().getText(a.m.f105916r));
        this.f81216c.setImportantForAccessibility(2);
        this.f81216c.setClickable(false);
        this.f81216c.f(false);
        this.f81216c.d(false);
        this.f81216c.setFocusable(false);
    }

    private void G0() {
        int visibility = this.f81230q.getVisibility();
        int i10 = (this.f81229p == null || this.f81231r) ? 8 : 0;
        if (visibility != i10) {
            q().q(i10 == 0);
        }
        D0();
        this.f81230q.setVisibility(i10);
        this.f81214a.R3();
    }

    private void H(w1 w1Var) {
        this.f81230q.setVisibility(8);
        this.f81230q.setId(a.h.W2);
        this.f81230q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f81230q.setAccessibilityLiveRegion(1);
        x0(w1Var.u(a.o.Bf, 0));
        if (w1Var.C(a.o.Cf)) {
            y0(w1Var.d(a.o.Cf));
        }
        w0(w1Var.x(a.o.Af));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f81234u;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f81233t) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    public static /* synthetic */ void a(t tVar, View view, boolean z10) {
        CheckableImageButton checkableImageButton = tVar.f81216c;
        v.k(checkableImageButton, tVar.f81219f, checkableImageButton.getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f81234u == null || this.f81233t == null || !isAttachedToWindow()) {
            return;
        }
        this.f81233t.addTouchExplorationStateChangeListener(this.f81234u);
    }

    private CheckableImageButton m(ViewGroup viewGroup, LayoutInflater layoutInflater, @androidx.annotation.d0 int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(a.k.f105844n, viewGroup, false);
        checkableImageButton.setId(i10);
        if (com.google.android.material.resources.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    private void n(int i10) {
        Iterator<TextInputLayout.j> it = this.f81223j.iterator();
        while (it.hasNext()) {
            it.next().a(this.f81214a, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(u uVar) {
        if (this.f81232s == null) {
            return;
        }
        if (uVar.e() != null) {
            this.f81232s.setOnFocusChangeListener(uVar.e());
        }
        if (uVar.g() != null) {
            this.f81220g.setOnFocusChangeListener(uVar.g());
        }
    }

    private int x(u uVar) {
        int i10 = this.f81221h.f81242c;
        return i10 == 0 ? uVar.d() : i10;
    }

    private void z0(@o0 u uVar) {
        uVar.s();
        this.f81234u = uVar.h();
        j();
    }

    @q0
    CharSequence A() {
        return this.f81229p;
    }

    @q0
    ColorStateList B() {
        return this.f81230q.getTextColors();
    }

    int C() {
        return this.f81230q.getPaddingEnd() + getPaddingEnd() + ((K() || L()) ? this.f81220g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f81220g.getLayoutParams()).getMarginStart() : 0);
    }

    void C0(boolean z10) {
        if (this.f81222i == 1) {
            this.f81220g.performClick();
            if (z10) {
                this.f81220g.jumpDrawablesToCurrentState();
            }
        }
    }

    TextView D() {
        return this.f81230q;
    }

    boolean E() {
        return this.f81222i != 0;
    }

    void F0() {
        if (this.f81214a.f81115e == null) {
            return;
        }
        this.f81230q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(a.f.he), this.f81214a.f81115e.getPaddingTop(), (K() || L()) ? 0 : this.f81214a.f81115e.getPaddingEnd(), this.f81214a.f81115e.getPaddingBottom());
    }

    boolean I() {
        return this.f81220g.a();
    }

    boolean J() {
        return E() && this.f81220g.isChecked();
    }

    boolean K() {
        return this.f81215b.getVisibility() == 0 && this.f81220g.getVisibility() == 0;
    }

    boolean L() {
        return this.f81216c.getVisibility() == 0;
    }

    boolean M() {
        return this.f81222i == 1;
    }

    void N(boolean z10) {
        this.f81231r = z10;
        G0();
    }

    void O() {
        E0();
        Q();
        P();
        if (q().t()) {
            B0(this.f81214a.F3());
        }
    }

    void P() {
        v.d(this.f81214a, this.f81220g, this.f81224k);
    }

    void Q() {
        v.d(this.f81214a, this.f81216c, this.f81217d);
    }

    void R(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        u uVarQ = q();
        boolean z12 = true;
        if (!uVarQ.l() || (zIsChecked = this.f81220g.isChecked()) == uVarQ.m()) {
            z11 = false;
        } else {
            this.f81220g.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!uVarQ.j() || (zIsActivated = this.f81220g.isActivated()) == uVarQ.k()) {
            z12 = z11;
        } else {
            U(!zIsActivated);
        }
        if (z10 || z12) {
            P();
        }
    }

    void S(@o0 TextInputLayout.j jVar) {
        this.f81223j.remove(jVar);
    }

    void U(boolean z10) {
        this.f81220g.setActivated(z10);
    }

    void V(boolean z10) {
        this.f81220g.d(z10);
    }

    void W(@g1 int i10) {
        X(i10 != 0 ? getResources().getText(i10) : null);
    }

    void X(@q0 CharSequence charSequence) {
        if (p() != charSequence) {
            this.f81220g.setContentDescription(charSequence);
            v.k(this.f81220g, this.f81228o, charSequence);
        }
    }

    void Y(@androidx.annotation.v int i10) {
        Z(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    void Z(@q0 Drawable drawable) {
        this.f81220g.setImageDrawable(drawable);
        if (drawable != null) {
            v.a(this.f81214a, this.f81220g, this.f81224k, this.f81225l);
            P();
        }
    }

    void a0(@u0 int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f81226m) {
            this.f81226m = i10;
            v.g(this.f81220g, i10);
            v.g(this.f81216c, i10);
        }
    }

    void b0(int i10) {
        if (this.f81222i == i10) {
            return;
        }
        A0(q());
        int i11 = this.f81222i;
        this.f81222i = i10;
        n(i11);
        h0(i10 != 0);
        u uVarQ = q();
        Y(x(uVarQ));
        V(uVarQ.l());
        if (!uVarQ.i(this.f81214a.N())) {
            throw new IllegalStateException("The current box background mode " + this.f81214a.N() + " is not supported by the end icon mode " + i10);
        }
        z0(uVarQ);
        c0(uVarQ.f());
        W(uVarQ.c());
        EditText editText = this.f81232s;
        if (editText != null) {
            uVarQ.n(editText);
            o0(uVarQ);
        }
        v.a(this.f81214a, this.f81220g, this.f81224k, this.f81225l);
        R(true);
    }

    void c0(@q0 View.OnClickListener onClickListener) {
        v.h(this.f81220g, onClickListener, this.f81228o);
    }

    void d0(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81228o = onLongClickListener;
        v.i(this.f81220g, onLongClickListener);
    }

    void e0(@o0 ImageView.ScaleType scaleType) {
        this.f81227n = scaleType;
        this.f81220g.setScaleType(scaleType);
        this.f81216c.setScaleType(scaleType);
    }

    void f0(@q0 ColorStateList colorStateList) {
        if (this.f81224k != colorStateList) {
            this.f81224k = colorStateList;
            v.a(this.f81214a, this.f81220g, colorStateList, this.f81225l);
        }
    }

    void g0(@q0 PorterDuff.Mode mode) {
        if (this.f81225l != mode) {
            this.f81225l = mode;
            v.a(this.f81214a, this.f81220g, this.f81224k, mode);
        }
    }

    void h0(boolean z10) {
        EditText editText;
        if (K() != z10) {
            if (!z10 && this.f81220g.hasFocus() && (editText = this.f81232s) != null) {
                editText.requestFocus();
            }
            this.f81220g.setVisibility(z10 ? 0 : 8);
            D0();
            F0();
            this.f81214a.R3();
        }
    }

    void i(@o0 TextInputLayout.j jVar) {
        this.f81223j.add(jVar);
    }

    void i0(@androidx.annotation.v int i10) {
        j0(i10 != 0 ? e.a.b(getContext(), i10) : null);
        Q();
    }

    void j0(@q0 Drawable drawable) {
        this.f81216c.setImageDrawable(drawable);
        E0();
        v.a(this.f81214a, this.f81216c, this.f81217d, this.f81218e);
    }

    void k() {
        this.f81220g.performClick();
        this.f81220g.jumpDrawablesToCurrentState();
    }

    void k0(@q0 View.OnClickListener onClickListener) {
        v.h(this.f81216c, onClickListener, this.f81219f);
    }

    void l() {
        this.f81223j.clear();
    }

    void l0(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81219f = onLongClickListener;
        v.i(this.f81216c, onLongClickListener);
    }

    void m0(@q0 ColorStateList colorStateList) {
        if (this.f81217d != colorStateList) {
            this.f81217d = colorStateList;
            v.a(this.f81214a, this.f81216c, colorStateList, this.f81218e);
        }
    }

    void n0(@q0 PorterDuff.Mode mode) {
        if (this.f81218e != mode) {
            this.f81218e = mode;
            v.a(this.f81214a, this.f81216c, this.f81217d, mode);
        }
    }

    @q0
    CheckableImageButton o() {
        if (L()) {
            return this.f81216c;
        }
        if (E() && K()) {
            return this.f81220g;
        }
        return null;
    }

    @q0
    CharSequence p() {
        return this.f81220g.getContentDescription();
    }

    void p0(@g1 int i10) {
        q0(i10 != 0 ? getResources().getText(i10) : null);
    }

    u q() {
        return this.f81221h.c(this.f81222i);
    }

    void q0(@q0 CharSequence charSequence) {
        this.f81220g.setContentDescription(charSequence);
    }

    @q0
    Drawable r() {
        return this.f81220g.getDrawable();
    }

    void r0(@androidx.annotation.v int i10) {
        s0(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    int s() {
        return this.f81226m;
    }

    void s0(@q0 Drawable drawable) {
        this.f81220g.setImageDrawable(drawable);
    }

    int t() {
        return this.f81222i;
    }

    void t0(boolean z10) {
        if (z10 && this.f81222i != 1) {
            b0(1);
        } else {
            if (z10) {
                return;
            }
            b0(0);
        }
    }

    @o0
    ImageView.ScaleType u() {
        return this.f81227n;
    }

    void u0(@q0 ColorStateList colorStateList) {
        this.f81224k = colorStateList;
        v.a(this.f81214a, this.f81220g, colorStateList, this.f81225l);
    }

    CheckableImageButton v() {
        return this.f81220g;
    }

    void v0(@q0 PorterDuff.Mode mode) {
        this.f81225l = mode;
        v.a(this.f81214a, this.f81220g, this.f81224k, mode);
    }

    Drawable w() {
        return this.f81216c.getDrawable();
    }

    void w0(@q0 CharSequence charSequence) {
        this.f81229p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f81230q.setText(charSequence);
        G0();
    }

    void x0(@h1 int i10) {
        this.f81230q.setTextAppearance(i10);
    }

    @q0
    CharSequence y() {
        return this.f81220g.getContentDescription();
    }

    void y0(@o0 ColorStateList colorStateList) {
        this.f81230q.setTextColor(colorStateList);
    }

    @q0
    Drawable z() {
        return this.f81220g.getDrawable();
    }
}