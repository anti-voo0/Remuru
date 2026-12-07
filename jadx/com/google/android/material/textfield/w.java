package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: compiled from: IndicatorViewController.java */
/* JADX INFO: loaded from: classes4.dex */
final class w {
    private static final int C = 217;
    private static final int D = 167;
    static final int E = 0;
    static final int F = 1;
    static final int G = 2;
    private static final int H = 0;
    private static final int I = 1;
    private static final int J = 2;

    @q0
    private ColorStateList A;
    private Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final TimeInterpolator f81253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f81254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final TextInputLayout f81255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f81256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f81257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f81258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private Animator f81259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f81260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f81261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f81262o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private CharSequence f81263p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f81264q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private TextView f81265r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private CharSequence f81266s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f81267t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f81268u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private ColorStateList f81269v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f81270w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f81271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private TextView f81272y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f81273z;

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f81275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f81276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f81277d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f81274a = i10;
            this.f81275b = textView;
            this.f81276c = i11;
            this.f81277d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.f81261n = this.f81274a;
            w.this.f81259l = null;
            TextView textView = this.f81275b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f81276c == 1 && w.this.f81265r != null) {
                    w.this.f81265r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f81277d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f81277d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f81277d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f81277d.setAlpha(0.0f);
            }
        }
    }

    public w(@o0 TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f81254g = context;
        this.f81255h = textInputLayout;
        this.f81260m = context.getResources().getDimensionPixelSize(a.f.Z);
        this.f81248a = com.google.android.material.resources.b.h(context, a.c.U9, C);
        this.f81249b = com.google.android.material.resources.b.h(context, a.c.Q9, 167);
        this.f81250c = com.google.android.material.resources.b.h(context, a.c.U9, 167);
        this.f81251d = com.google.android.material.motion.k.g(context, a.c.Z9, com.google.android.material.animation.c.f77800d);
        int i10 = a.c.Z9;
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77797a;
        this.f81252e = com.google.android.material.motion.k.g(context, i10, timeInterpolator);
        this.f81253f = com.google.android.material.motion.k.g(context, a.c.f104446ca, timeInterpolator);
    }

    private boolean B(int i10) {
        return (i10 != 1 || this.f81265r == null || TextUtils.isEmpty(this.f81263p)) ? false : true;
    }

    private boolean C(int i10) {
        return (i10 != 2 || this.f81272y == null || TextUtils.isEmpty(this.f81270w)) ? false : true;
    }

    private void H(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f81261n = i11;
    }

    private void Q(@q0 TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void S(@o0 ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean T(@q0 TextView textView, @o0 CharSequence charSequence) {
        if (this.f81255h.isLaidOut() && this.f81255h.isEnabled()) {
            return (this.f81262o == this.f81261n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void W(int i10, int i11, boolean z10) {
        w wVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f81259l = animatorSet;
            ArrayList arrayList = new ArrayList();
            wVar = this;
            wVar.h(arrayList, this.f81271x, this.f81272y, 2, i10, i11);
            wVar.h(arrayList, wVar.f81264q, wVar.f81265r, 1, i10, i11);
            com.google.android.material.animation.d.a(animatorSet, arrayList);
            animatorSet.addListener(wVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            wVar = this;
            H(i10, i11);
        }
        wVar.f81255h.S3();
        wVar.f81255h.Y3(z10);
        wVar.f81255h.e4();
    }

    private boolean f() {
        return (this.f81256i == null || this.f81255h.f0() == null) ? false : true;
    }

    private void h(@o0 List<Animator> list, boolean z10, @q0 TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorI = i(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorI.setStartDelay(this.f81250c);
            }
            list.add(objectAnimatorI);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorJ = j(textView);
            objectAnimatorJ.setStartDelay(this.f81250c);
            list.add(objectAnimatorJ);
        }
    }

    private ObjectAnimator i(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f81249b : this.f81250c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f81252e : this.f81253f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator j(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f81260m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f81248a);
        objectAnimatorOfFloat.setInterpolator(this.f81251d);
        return objectAnimatorOfFloat;
    }

    @q0
    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f81265r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f81272y;
    }

    private int w(boolean z10, @androidx.annotation.q int i10, int i11) {
        return z10 ? this.f81254g.getResources().getDimensionPixelSize(i10) : i11;
    }

    void A() {
        g();
        int i10 = this.f81261n;
        if (i10 == 2) {
            this.f81262o = 0;
        }
        W(i10, this.f81262o, T(this.f81272y, ""));
    }

    boolean D(int i10) {
        return i10 == 0 || i10 == 1;
    }

    boolean E() {
        return this.f81264q;
    }

    boolean F() {
        return this.f81271x;
    }

    void G(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f81256i == null) {
            return;
        }
        if (!D(i10) || (frameLayout = this.f81258k) == null) {
            this.f81256i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f81257j - 1;
        this.f81257j = i11;
        S(this.f81256i, i11);
    }

    void I(int i10) {
        this.f81267t = i10;
        TextView textView = this.f81265r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i10);
        }
    }

    void J(@q0 CharSequence charSequence) {
        this.f81266s = charSequence;
        TextView textView = this.f81265r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void K(boolean z10) {
        if (this.f81264q == z10) {
            return;
        }
        g();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f81254g, null);
            this.f81265r = appCompatTextView;
            appCompatTextView.setId(a.h.S2);
            this.f81265r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f81265r.setTypeface(typeface);
            }
            L(this.f81268u);
            M(this.f81269v);
            J(this.f81266s);
            I(this.f81267t);
            this.f81265r.setVisibility(4);
            d(this.f81265r, 0);
        } else {
            z();
            G(this.f81265r, 0);
            this.f81265r = null;
            this.f81255h.S3();
            this.f81255h.e4();
        }
        this.f81264q = z10;
    }

    void L(@h1 int i10) {
        this.f81268u = i10;
        TextView textView = this.f81265r;
        if (textView != null) {
            this.f81255h.C3(textView, i10);
        }
    }

    void M(@q0 ColorStateList colorStateList) {
        this.f81269v = colorStateList;
        TextView textView = this.f81265r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(@h1 int i10) {
        this.f81273z = i10;
        TextView textView = this.f81272y;
        if (textView != null) {
            textView.setTextAppearance(i10);
        }
    }

    void O(boolean z10) {
        if (this.f81271x == z10) {
            return;
        }
        g();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f81254g, null);
            this.f81272y = appCompatTextView;
            appCompatTextView.setId(a.h.T2);
            this.f81272y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f81272y.setTypeface(typeface);
            }
            this.f81272y.setVisibility(4);
            this.f81272y.setImportantForAccessibility(2);
            N(this.f81273z);
            P(this.A);
            d(this.f81272y, 1);
        } else {
            A();
            G(this.f81272y, 1);
            this.f81272y = null;
            this.f81255h.S3();
            this.f81255h.e4();
        }
        this.f81271x = z10;
    }

    void P(@q0 ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f81272y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void R(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            Q(this.f81265r, typeface);
            Q(this.f81272y, typeface);
        }
    }

    void U(CharSequence charSequence) {
        g();
        this.f81263p = charSequence;
        this.f81265r.setText(charSequence);
        int i10 = this.f81261n;
        if (i10 != 1) {
            this.f81262o = 1;
        }
        W(i10, this.f81262o, T(this.f81265r, charSequence));
    }

    void V(CharSequence charSequence) {
        g();
        this.f81270w = charSequence;
        this.f81272y.setText(charSequence);
        int i10 = this.f81261n;
        if (i10 != 2) {
            this.f81262o = 2;
        }
        W(i10, this.f81262o, T(this.f81272y, charSequence));
    }

    void d(TextView textView, int i10) {
        if (this.f81256i == null && this.f81258k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f81254g);
            this.f81256i = linearLayout;
            linearLayout.setOrientation(0);
            this.f81255h.addView(this.f81256i, -1, -2);
            this.f81258k = new FrameLayout(this.f81254g);
            this.f81256i.addView(this.f81258k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f81255h.f0() != null) {
                e();
            }
        }
        if (D(i10)) {
            this.f81258k.setVisibility(0);
            this.f81258k.addView(textView);
        } else {
            this.f81256i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f81256i.setVisibility(0);
        this.f81257j++;
    }

    void e() {
        if (f()) {
            EditText editTextF0 = this.f81255h.f0();
            boolean zK = com.google.android.material.resources.c.k(this.f81254g);
            this.f81256i.setPaddingRelative(w(zK, a.f.fe, editTextF0.getPaddingStart()), w(zK, a.f.ge, this.f81254g.getResources().getDimensionPixelSize(a.f.ee)), w(zK, a.f.fe, editTextF0.getPaddingEnd()), 0);
        }
    }

    void g() {
        Animator animator = this.f81259l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean k() {
        return B(this.f81261n);
    }

    boolean l() {
        return B(this.f81262o);
    }

    int n() {
        return this.f81267t;
    }

    @q0
    CharSequence o() {
        return this.f81266s;
    }

    @q0
    CharSequence p() {
        return this.f81263p;
    }

    @androidx.annotation.l
    int q() {
        TextView textView = this.f81265r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @q0
    ColorStateList r() {
        TextView textView = this.f81265r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f81270w;
    }

    @q0
    View t() {
        return this.f81272y;
    }

    @q0
    ColorStateList u() {
        TextView textView = this.f81272y;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    @androidx.annotation.l
    int v() {
        TextView textView = this.f81272y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    boolean x() {
        return C(this.f81261n);
    }

    boolean y() {
        return C(this.f81262o);
    }

    void z() {
        this.f81263p = null;
        g();
        if (this.f81261n == 1) {
            if (!this.f81271x || TextUtils.isEmpty(this.f81270w)) {
                this.f81262o = 0;
            } else {
                this.f81262o = 2;
            }
        }
        W(this.f81261n, this.f81262o, T(this.f81265r, ""));
    }
}