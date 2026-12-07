package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.annotation.l;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.x;
import androidx.cardview.widget.CardView;
import androidx.core.content.e;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, v {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f78393v = 8388659;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f78394w = 8388691;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f78395x = 8388661;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f78396y = 8388693;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    private final com.google.android.material.card.b f78397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f78398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f78399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f78400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f78401n;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f78391t = "MaterialCardView";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f78392u = "androidx.cardview.widget.CardView";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f78386o = {R.attr.state_checkable};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f78387p = {R.attr.state_checked};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f78388q = {a.c.f104524hc};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f78389r = {R.attr.state_hovered};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f78390s = a.n.sj;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
        void a(MaterialCardView materialCardView, boolean z10);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private void O() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f78397j.j();
        }
    }

    @o0
    private RectF P() {
        RectF rectF = new RectF();
        rectF.set(this.f78397j.k().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public int A() {
        return this.f78397j.C().top;
    }

    @Override // androidx.cardview.widget.CardView
    public float D() {
        return this.f78397j.t();
    }

    @Override // androidx.cardview.widget.CardView
    public void F(@l int i10) {
        this.f78397j.L(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void G(@q0 ColorStateList colorStateList) {
        this.f78397j.L(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void H(float f10) {
        super.H(f10);
        this.f78397j.h0();
    }

    @Override // androidx.cardview.widget.CardView
    public void I(int i10, int i11, int i12, int i13) {
        this.f78397j.b0(i10, i11, i12, i13);
    }

    @Override // androidx.cardview.widget.CardView
    public void J(float f10) {
        super.J(f10);
        this.f78397j.j0();
    }

    @Override // androidx.cardview.widget.CardView
    public void K(boolean z10) {
        super.K(z10);
        this.f78397j.j0();
        this.f78397j.g0();
    }

    @Override // androidx.cardview.widget.CardView
    public void L(float f10) {
        super.L(f10);
        this.f78397j.V(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void M(boolean z10) {
        super.M(z10);
        this.f78397j.j0();
        this.f78397j.g0();
    }

    @o0
    public ColorStateList Q() {
        return this.f78397j.m();
    }

    float R() {
        return super.D();
    }

    @q0
    public Drawable S() {
        return this.f78397j.n();
    }

    public int T() {
        return this.f78397j.o();
    }

    @r
    public int U() {
        return this.f78397j.p();
    }

    @r
    public int V() {
        return this.f78397j.q();
    }

    @q0
    public ColorStateList W() {
        return this.f78397j.r();
    }

    @x(from = 0.0d, to = 1.0d)
    public float X() {
        return this.f78397j.w();
    }

    public ColorStateList Y() {
        return this.f78397j.x();
    }

    @l
    @Deprecated
    public int Z() {
        return this.f78397j.z();
    }

    @q0
    public ColorStateList a0() {
        return this.f78397j.A();
    }

    @r
    public int b0() {
        return this.f78397j.B();
    }

    public boolean c0() {
        com.google.android.material.card.b bVar = this.f78397j;
        return bVar != null && bVar.F();
    }

    public boolean d0() {
        return this.f78400m;
    }

    void e0(int i10, int i11, int i12, int i13) {
        super.I(i10, i11, i12, i13);
    }

    @Override // com.google.android.material.shape.v
    @o0
    public com.google.android.material.shape.r f() {
        return this.f78397j.y().d();
    }

    void f0(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void g0(@q0 ColorStateList colorStateList) {
        this.f78397j.M(colorStateList);
    }

    public void h0(boolean z10) {
        this.f78397j.N(z10);
    }

    public void i0(@q0 Drawable drawable) {
        this.f78397j.Q(drawable);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f78399l;
    }

    public void j0(int i10) {
        if (this.f78397j.o() != i10) {
            this.f78397j.R(i10);
        }
    }

    public void k0(@r int i10) {
        this.f78397j.S(i10);
    }

    public void l0(@q int i10) {
        if (i10 != -1) {
            this.f78397j.S(getResources().getDimensionPixelSize(i10));
        }
    }

    public void m0(@androidx.annotation.v int i10) {
        this.f78397j.Q(e.a.b(getContext(), i10));
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 com.google.android.material.shape.r rVar) {
        setClipToOutline(rVar.E(P()));
        this.f78397j.Y(rVar);
    }

    public void n0(@r int i10) {
        this.f78397j.T(i10);
    }

    public void o0(@q int i10) {
        if (i10 != 0) {
            this.f78397j.T(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f78397j.f0();
        com.google.android.material.shape.l.f(this, this.f78397j.k());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 8);
        if (c0()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f78386o);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f78387p);
        }
        if (d0()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f78388q);
        }
        if (isDuplicateParentStateEnabled()) {
            if (isPressed()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.PRESSED_STATE_SET);
            }
            if (isHovered()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, f78389r);
            }
            if (isEnabled()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.ENABLED_STATE_SET);
            }
            if (isFocused()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.FOCUSED_STATE_SET);
            }
            if (isSelected()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.SELECTED_STATE_SET);
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@o0 AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(c0());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f78397j.J(getMeasuredWidth(), getMeasuredHeight());
    }

    public void p0(@q0 ColorStateList colorStateList) {
        this.f78397j.U(colorStateList);
    }

    public void q0(boolean z10) {
        if (this.f78400m != z10) {
            this.f78400m = z10;
            refreshDrawableState();
            O();
            invalidate();
        }
    }

    public void r0(@q0 b bVar) {
        this.f78401n = bVar;
    }

    public void s0(@x(from = 0.0d, to = 1.0d) float f10) {
        this.f78397j.W(f10);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f78398k) {
            if (!this.f78397j.E()) {
                this.f78397j.K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f78399l != z10) {
            toggle();
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        com.google.android.material.card.b bVar = this.f78397j;
        if (bVar != null) {
            bVar.f0();
        }
    }

    public void t0(@q0 ColorStateList colorStateList) {
        this.f78397j.X(colorStateList);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (c0() && isEnabled()) {
            this.f78399l = !this.f78399l;
            refreshDrawableState();
            O();
            this.f78397j.P(this.f78399l, true);
            b bVar = this.f78401n;
            if (bVar != null) {
                bVar.a(this, this.f78399l);
            }
        }
    }

    public void u0(@n int i10) {
        this.f78397j.X(e.getColorStateList(getContext(), i10));
    }

    @Override // androidx.cardview.widget.CardView
    @o0
    public ColorStateList v() {
        return this.f78397j.l();
    }

    public void v0(@l int i10) {
        w0(ColorStateList.valueOf(i10));
    }

    public void w0(ColorStateList colorStateList) {
        this.f78397j.Z(colorStateList);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public int x() {
        return this.f78397j.C().bottom;
    }

    public void x0(@r int i10) {
        this.f78397j.a0(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public int y() {
        return this.f78397j.C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int z() {
        return this.f78397j.C().right;
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.P8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f78390s;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f78399l = false;
        this.f78400m = false;
        this.f78398k = true;
        TypedArray typedArrayK = c0.k(getContext(), attributeSet, a.o.f106354b7, i10, i11, new int[0]);
        com.google.android.material.card.b bVar = new com.google.android.material.card.b(this, attributeSet, i10, i11);
        this.f78397j = bVar;
        bVar.L(super.v());
        bVar.b0(super.y(), super.A(), super.z(), super.x());
        bVar.I(typedArrayK);
        typedArrayK.recycle();
    }
}