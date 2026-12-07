package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.w1;
import androidx.core.graphics.h;
import com.google.android.material.drawable.d;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialSwitch extends SwitchCompat {
    private static final int V2 = a.n.Mf;
    private static final int[] W2 = {a.c.f104614nc};

    @q0
    private Drawable I2;

    @q0
    private Drawable J2;

    @u0
    private int K2;

    @q0
    private Drawable L2;

    @q0
    private Drawable M2;

    @q0
    private ColorStateList N2;

    @q0
    private ColorStateList O2;

    @o0
    private PorterDuff.Mode P2;

    @q0
    private ColorStateList Q2;

    @q0
    private ColorStateList R2;

    @o0
    private PorterDuff.Mode S2;
    private int[] T2;
    private int[] U2;

    public MaterialSwitch(@o0 Context context) {
        this(context, null);
    }

    private void n0() {
        this.I2 = d.c(this.I2, this.N2, y());
        this.J2 = d.c(this.J2, this.O2, this.P2);
        z0();
        Drawable drawable = this.I2;
        Drawable drawable2 = this.J2;
        int i10 = this.K2;
        super.U(d.b(drawable, drawable2, i10, i10));
        refreshDrawableState();
    }

    private void o0() {
        this.L2 = d.c(this.L2, this.Q2, B());
        this.M2 = d.c(this.M2, this.R2, this.S2);
        z0();
        Drawable layerDrawable = this.L2;
        if (layerDrawable != null && this.M2 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.L2, this.M2});
        } else if (layerDrawable == null) {
            layerDrawable = this.M2;
        }
        if (layerDrawable != null) {
            K(layerDrawable.getIntrinsicWidth());
        }
        super.a0(layerDrawable);
    }

    private static void p0(@q0 Drawable drawable, @q0 ColorStateList colorStateList, @o0 int[] iArr, @o0 int[] iArr2, float f10) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        drawable.setTint(h.j(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f10));
    }

    private void z0() {
        if (this.N2 == null && this.O2 == null && this.Q2 == null && this.R2 == null) {
            return;
        }
        float fU = u();
        ColorStateList colorStateList = this.N2;
        if (colorStateList != null) {
            p0(this.I2, colorStateList, this.T2, this.U2, fU);
        }
        ColorStateList colorStateList2 = this.O2;
        if (colorStateList2 != null) {
            p0(this.J2, colorStateList2, this.T2, this.U2, fU);
        }
        ColorStateList colorStateList3 = this.Q2;
        if (colorStateList3 != null) {
            p0(this.L2, colorStateList3, this.T2, this.U2, fU);
        }
        ColorStateList colorStateList4 = this.R2;
        if (colorStateList4 != null) {
            p0(this.M2, colorStateList4, this.T2, this.U2, fU);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @q0
    public ColorStateList A() {
        return this.Q2;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void U(@q0 Drawable drawable) {
        this.I2 = drawable;
        n0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void Y(@q0 ColorStateList colorStateList) {
        this.N2 = colorStateList;
        n0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void Z(@q0 PorterDuff.Mode mode) {
        super.Z(mode);
        n0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void a0(@q0 Drawable drawable) {
        this.L2 = drawable;
        o0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void c0(@q0 ColorStateList colorStateList) {
        this.Q2 = colorStateList;
        o0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void d0(@q0 PorterDuff.Mode mode) {
        super.d0(mode);
        o0();
    }

    @q0
    public Drawable g0() {
        return this.J2;
    }

    @u0
    public int h0() {
        return this.K2;
    }

    @q0
    public ColorStateList i0() {
        return this.O2;
    }

    @Override // android.view.View
    public void invalidate() {
        z0();
        super.invalidate();
    }

    @o0
    public PorterDuff.Mode j0() {
        return this.P2;
    }

    @q0
    public Drawable k0() {
        return this.M2;
    }

    @q0
    public ColorStateList l0() {
        return this.R2;
    }

    @o0
    public PorterDuff.Mode m0() {
        return this.S2;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.J2 != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, W2);
        }
        this.T2 = d.j(iArrOnCreateDrawableState);
        this.U2 = d.f(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        FocusRingDrawable focusRingDrawableM;
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.L2 == null || (focusRingDrawableM = FocusRingDrawable.m(getBackground())) == null) {
            return;
        }
        focusRingDrawableM.mutate();
        focusRingDrawableM.N(this.L2.getBounds());
    }

    public void q0(@q0 Drawable drawable) {
        this.J2 = drawable;
        n0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @q0
    public Drawable r() {
        return this.I2;
    }

    public void r0(@v int i10) {
        q0(e.a.b(getContext(), i10));
    }

    public void s0(@u0 int i10) {
        if (this.K2 != i10) {
            this.K2 = i10;
            n0();
        }
    }

    public void t0(@q0 ColorStateList colorStateList) {
        this.O2 = colorStateList;
        n0();
    }

    public void u0(@o0 PorterDuff.Mode mode) {
        this.P2 = mode;
        n0();
    }

    public void v0(@q0 Drawable drawable) {
        this.M2 = drawable;
        o0();
    }

    public void w0(@v int i10) {
        v0(e.a.b(getContext(), i10));
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @q0
    public ColorStateList x() {
        return this.N2;
    }

    public void x0(@q0 ColorStateList colorStateList) {
        this.R2 = colorStateList;
        o0();
    }

    public void y0(@o0 PorterDuff.Mode mode) {
        this.S2 = mode;
        o0();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @q0
    public Drawable z() {
        return this.L2;
    }

    public MaterialSwitch(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104566k9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialSwitch(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = V2;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.K2 = -1;
        Context context2 = getContext();
        this.I2 = super.r();
        this.N2 = super.x();
        super.Y(null);
        this.L2 = super.z();
        this.Q2 = super.A();
        super.c0(null);
        w1 w1VarL = c0.l(context2, attributeSet, a.o.V7, i10, i11, new int[0]);
        this.J2 = w1VarL.h(a.o.W7);
        this.K2 = w1VarL.g(a.o.X7, -1);
        this.O2 = w1VarL.d(a.o.Y7);
        int iO = w1VarL.o(a.o.Z7, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.P2 = g0.t(iO, mode);
        this.M2 = w1VarL.h(a.o.f106340a8);
        this.R2 = w1VarL.d(a.o.f106355b8);
        this.S2 = g0.t(w1VarL.o(a.o.f106370c8, -1), mode);
        w1VarL.I();
        F(false);
        n0();
        o0();
    }
}