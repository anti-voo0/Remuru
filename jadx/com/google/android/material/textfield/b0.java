package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.w1;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.g0;
import k5.a;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
class b0 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f81158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f81159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private CharSequence f81160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckableImageButton f81161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f81162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f81163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private ImageView.ScaleType f81165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnLongClickListener f81166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f81167j;

    b0(TextInputLayout textInputLayout, w1 w1Var) {
        super(textInputLayout.getContext());
        this.f81158a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(a.k.f105846o, (ViewGroup) this, false);
        this.f81161d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f81159b = appCompatTextView;
        k(w1Var);
        j(w1Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
        checkableImageButton.e(new CheckableImageButton.b() { // from class: com.google.android.material.textfield.a0
            @Override // com.google.android.material.internal.CheckableImageButton.b
            public final void a(View view, boolean z10) {
                b0 b0Var = this.f81156a;
                v.k(b0Var.f81161d, b0Var.f81166i, b0Var.f());
            }
        });
    }

    private void E() {
        int i10 = (this.f81160c == null || this.f81167j) ? 8 : 0;
        setVisibility((this.f81161d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f81159b.setVisibility(i10);
        this.f81158a.R3();
    }

    private void j(w1 w1Var) {
        this.f81159b.setVisibility(8);
        this.f81159b.setId(a.h.V2);
        this.f81159b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f81159b.setAccessibilityLiveRegion(1);
        q(w1Var.u(a.o.pf, 0));
        if (w1Var.C(a.o.qf)) {
            r(w1Var.d(a.o.qf));
        }
        p(w1Var.x(a.o.of));
    }

    private void k(w1 w1Var) {
        if (com.google.android.material.resources.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f81161d.getLayoutParams()).setMarginEnd(0);
        }
        w(null);
        x(null);
        if (w1Var.C(a.o.yf)) {
            this.f81162e = com.google.android.material.resources.c.b(getContext(), w1Var, a.o.yf);
        }
        if (w1Var.C(a.o.zf)) {
            this.f81163f = g0.t(w1Var.o(a.o.zf, -1), null);
        }
        if (w1Var.C(a.o.vf)) {
            u(w1Var.h(a.o.vf));
            if (w1Var.C(a.o.uf)) {
                t(w1Var.x(a.o.uf));
            }
            s(w1Var.a(a.o.tf, true));
        }
        v(w1Var.g(a.o.wf, getResources().getDimensionPixelSize(a.f.Kg)));
        if (w1Var.C(a.o.xf)) {
            y(v.b(w1Var.o(a.o.xf, -1)));
        }
    }

    void A(@q0 PorterDuff.Mode mode) {
        if (this.f81163f != mode) {
            this.f81163f = mode;
            v.a(this.f81158a, this.f81161d, this.f81162e, mode);
        }
    }

    void B(boolean z10) {
        EditText editTextF0;
        if (m() != z10) {
            if (!z10 && this.f81161d.hasFocus() && (editTextF0 = this.f81158a.f0()) != null) {
                editTextF0.requestFocus();
            }
            this.f81161d.setVisibility(z10 ? 0 : 8);
            D();
            E();
        }
    }

    void C(@o0 androidx.core.view.accessibility.b0 b0Var) {
        if (this.f81159b.getVisibility() != 0) {
            b0Var.l2(this.f81161d);
        } else {
            b0Var.F1(this.f81159b);
            b0Var.l2(this.f81159b);
        }
    }

    void D() {
        EditText editText = this.f81158a.f81115e;
        if (editText == null) {
            return;
        }
        this.f81159b.setPaddingRelative(m() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(a.f.he), editText.getCompoundPaddingBottom());
    }

    @q0
    CharSequence b() {
        return this.f81160c;
    }

    @q0
    ColorStateList c() {
        return this.f81159b.getTextColors();
    }

    int d() {
        int marginEnd;
        if (m()) {
            marginEnd = ((ViewGroup.MarginLayoutParams) this.f81161d.getLayoutParams()).getMarginEnd() + this.f81161d.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        return this.f81159b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    @o0
    TextView e() {
        return this.f81159b;
    }

    @q0
    CharSequence f() {
        return this.f81161d.getContentDescription();
    }

    @q0
    Drawable g() {
        return this.f81161d.getDrawable();
    }

    int h() {
        return this.f81164g;
    }

    @o0
    ImageView.ScaleType i() {
        return this.f81165h;
    }

    boolean l() {
        return this.f81161d.a();
    }

    boolean m() {
        return this.f81161d.getVisibility() == 0;
    }

    void n(boolean z10) {
        this.f81167j = z10;
        E();
    }

    void o() {
        v.d(this.f81158a, this.f81161d, this.f81162e);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        D();
    }

    void p(@q0 CharSequence charSequence) {
        this.f81160c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f81159b.setText(charSequence);
        E();
    }

    void q(@h1 int i10) {
        this.f81159b.setTextAppearance(i10);
    }

    void r(@o0 ColorStateList colorStateList) {
        this.f81159b.setTextColor(colorStateList);
    }

    void s(boolean z10) {
        this.f81161d.d(z10);
    }

    void t(@q0 CharSequence charSequence) {
        if (f() != charSequence) {
            this.f81161d.setContentDescription(charSequence);
            v.k(this.f81161d, this.f81166i, charSequence);
        }
    }

    void u(@q0 Drawable drawable) {
        this.f81161d.setImageDrawable(drawable);
        if (drawable != null) {
            v.a(this.f81158a, this.f81161d, this.f81162e, this.f81163f);
            B(true);
            o();
        } else {
            B(false);
            w(null);
            x(null);
            t(null);
        }
    }

    void v(@u0 int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f81164g) {
            this.f81164g = i10;
            v.g(this.f81161d, i10);
        }
    }

    void w(@q0 View.OnClickListener onClickListener) {
        v.h(this.f81161d, onClickListener, this.f81166i);
    }

    void x(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81166i = onLongClickListener;
        v.i(this.f81161d, onLongClickListener);
    }

    void y(@o0 ImageView.ScaleType scaleType) {
        this.f81165h = scaleType;
        this.f81161d.setScaleType(scaleType);
    }

    void z(@q0 ColorStateList colorStateList) {
        if (this.f81162e != colorStateList) {
            this.f81162e = colorStateList;
            v.a(this.f81158a, this.f81161d, colorStateList, this.f81163f);
        }
    }
}