package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h;
import androidx.annotation.h1;
import androidx.annotation.i;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.u0;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.animation.j;
import com.google.android.material.chip.b;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.m;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.resources.d;
import com.google.android.material.resources.f;
import com.google.android.material.shape.l;
import com.google.android.material.shape.v;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class Chip extends AppCompatCheckBox implements b.a, v, m<Chip> {
    private static final int A = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f78550z = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private com.google.android.material.chip.b f78551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private InsetDrawable f78552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private RippleDrawable f78553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private View.OnClickListener f78554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private CompoundButton.OnCheckedChangeListener f78555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private m.a<Chip> f78556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f78557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f78558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f78559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f78560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f78561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f78562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @r(unit = 1)
    private int f78563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private CharSequence f78564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @o0
    private final c f78565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Rect f78567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f78568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final f f78569w;
    private static final String E = "http://schemas.android.com/apk/res/android";
    private static final String F = "android.widget.Button";
    private static final String G = "android.widget.RadioButton";
    private static final String H = "android.view.View";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f78548x = "Chip";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f78549y = a.n.vj;
    private static final Rect B = new Rect();
    private static final int[] C = {R.attr.state_selected};
    private static final int[] D = {R.attr.state_checkable};

    class a extends f {
        a() {
        }

        @Override // com.google.android.material.resources.f
        public void a(int i10) {
        }

        @Override // com.google.android.material.resources.f
        public void b(@o0 Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.f78551e.j4() ? Chip.this.f78551e.m2() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, @o0 Outline outline) {
            if (Chip.this.f78551e != null) {
                Chip.this.f78551e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends androidx.customview.widget.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.a
        protected boolean A(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.v0();
            }
            return false;
        }

        @Override // androidx.customview.widget.a
        protected void D(@o0 b0 b0Var) {
            b0Var.i1(Chip.this.o0());
            b0Var.l1(Chip.this.isClickable());
            b0Var.k1(Chip.this.getAccessibilityClassName());
            b0Var.f2(Chip.this.getText());
        }

        @Override // androidx.customview.widget.a
        protected void E(int i10, @o0 b0 b0Var) {
            if (i10 != 1) {
                b0Var.p1("");
                b0Var.e1(Chip.B);
                return;
            }
            CharSequence charSequenceV = Chip.this.V();
            if (charSequenceV != null) {
                b0Var.p1(charSequenceV);
            } else {
                CharSequence text = Chip.this.getText();
                b0Var.p1(Chip.this.getContext().getString(a.m.I0, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            b0Var.e1(Chip.this.b0());
            b0Var.b(b0.a.f43788j);
            b0Var.v1(Chip.this.isEnabled());
            b0Var.k1(Button.class.getName());
        }

        @Override // androidx.customview.widget.a
        protected void F(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.f78560n = z10;
            }
            if (Chip.this.f78551e.I2(Chip.this.f78560n)) {
                Chip.this.refreshDrawableState();
            }
        }

        @Override // androidx.customview.widget.a
        protected int p(float f10, float f11) {
            return (Chip.this.k0() && Chip.this.a0().contains(f10, f11)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.a
        protected void q(@o0 List<Integer> list) {
            list.add(0);
            if (Chip.this.k0() && Chip.this.u0() && Chip.this.f78554h != null) {
                list.add(1);
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private void C(@o0 com.google.android.material.chip.b bVar) {
        bVar.I3(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @o0
    private int[] D() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.f78560n) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.f78559m) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.f78558l) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.f78560n) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.f78559m) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.f78558l) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    private void T1(@q0 com.google.android.material.chip.b bVar) {
        if (bVar != null) {
            bVar.I3(null);
        }
    }

    private void U1() {
        if (k0() && u0() && this.f78554h != null) {
            y1.I1(this, this.f78565s);
            this.f78566t = true;
        } else {
            y1.I1(this, null);
            this.f78566t = false;
        }
    }

    private void V1() {
        W1();
    }

    private void W1() {
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(this.f78551e.k2()), F(), null);
        FocusRingDrawable.I(getContext(), rippleDrawable, this.f78551e);
        this.f78553g = rippleDrawable;
        this.f78551e.i4(false);
        setBackground(this.f78553g);
        X1();
    }

    private void X1() {
        com.google.android.material.chip.b bVar;
        if (TextUtils.isEmpty(getText()) || (bVar = this.f78551e) == null) {
            return;
        }
        int iO2 = (int) (this.f78551e.o2() + bVar.L1() + this.f78551e.r1());
        int iP2 = (int) (this.f78551e.p2() + this.f78551e.Q1() + this.f78551e.n1());
        if (this.f78552f != null) {
            Rect rect = new Rect();
            this.f78552f.getPadding(rect);
            iP2 += rect.left;
            iO2 += rect.right;
        }
        setPaddingRelative(iP2, getPaddingTop(), iO2, getPaddingBottom());
    }

    private void Y1() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        d dVarH0 = h0();
        if (dVarH0 != null) {
            dVarH0.r(getContext(), paint, this.f78569w);
        }
    }

    private void Z1(@q0 AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", NavigationBarView.f79952q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public RectF a0() {
        this.f78568v.setEmpty();
        if (k0() && this.f78554h != null) {
            this.f78551e.b2(this.f78568v);
        }
        return this.f78568v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public Rect b0() {
        RectF rectFA0 = a0();
        this.f78567u.set((int) rectFA0.left, (int) rectFA0.top, (int) rectFA0.right, (int) rectFA0.bottom);
        return this.f78567u;
    }

    @q0
    private d h0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.n2();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return (bVar == null || bVar.U1() == null) ? false : true;
    }

    private void l0(Context context, @q0 AttributeSet attributeSet, int i10) {
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.B1, i10, f78549y, new int[0]);
        this.f78561o = typedArrayK.getBoolean(a.o.f106470j2, false);
        this.f78563q = (int) Math.ceil(typedArrayK.getDimension(a.o.X1, com.google.android.material.resources.b.g(context, a.c.E9, a.f.Kg)));
        typedArrayK.recycle();
    }

    private void m0() {
        setOutlineProvider(new b());
    }

    private void n0(int i10, int i11, int i12, int i13) {
        this.f78552f = new InsetDrawable((Drawable) this.f78551e, i10, i11, i12, i13);
    }

    private void p1(boolean z10) {
        if (this.f78559m != z10) {
            this.f78559m = z10;
            refreshDrawableState();
        }
    }

    private void q1(boolean z10) {
        if (this.f78558l != z10) {
            this.f78558l = z10;
            refreshDrawableState();
        }
    }

    public static /* synthetic */ void r(Chip chip, CompoundButton compoundButton, boolean z10) {
        m.a<Chip> aVar = chip.f78556j;
        if (aVar != null) {
            aVar.a(chip, z10);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f78555i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    private void w0() {
        if (this.f78552f != null) {
            this.f78552f = null;
            setMinWidth(0);
            setMinHeight((int) P());
            W1();
        }
    }

    public void A0(@q0 Drawable drawable) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.L2(drawable);
        }
    }

    public void A1(boolean z10) {
        this.f78561o = z10;
        E(this.f78563q);
    }

    @Deprecated
    public void B0(boolean z10) {
        H0(z10);
    }

    public void B1(@q0 j jVar) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.L3(jVar);
        }
    }

    @Deprecated
    public void C0(@h int i10) {
        G0(i10);
    }

    public void C1(@androidx.annotation.b int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.M3(i10);
        }
    }

    public void D0(@androidx.annotation.v int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.O2(i10);
        }
    }

    public void D1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.N3(f10);
        }
    }

    public boolean E(@r int i10) {
        this.f78563q = i10;
        if (!S1()) {
            if (this.f78552f != null) {
                w0();
                return false;
            }
            W1();
            return false;
        }
        int iMax = Math.max(0, i10 - this.f78551e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.f78551e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f78552f != null) {
                w0();
                return false;
            }
            W1();
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f78552f != null) {
            Rect rect = new Rect();
            this.f78552f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                W1();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        n0(i11, i12, i11, i12);
        W1();
        return true;
    }

    public void E0(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.P2(colorStateList);
        }
    }

    public void E1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.O3(i10);
        }
    }

    @q0
    public Drawable F() {
        InsetDrawable insetDrawable = this.f78552f;
        return insetDrawable == null ? this.f78551e : insetDrawable;
    }

    public void F0(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Q2(i10);
        }
    }

    public void F1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.P3(f10);
        }
    }

    @q0
    public Drawable G() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.H1();
        }
        return null;
    }

    public void G0(@h int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.R2(i10);
        }
    }

    public void G1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Q3(i10);
        }
    }

    @q0
    public ColorStateList H() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.I1();
        }
        return null;
    }

    public void H0(boolean z10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.S2(z10);
        }
    }

    public void H1(View.OnClickListener onClickListener) {
        this.f78554h = onClickListener;
        U1();
    }

    @q0
    public ColorStateList I() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.J1();
        }
        return null;
    }

    public void I0(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.T2(colorStateList);
        }
    }

    public void I1(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.S3(colorStateList);
        }
        if (this.f78551e.r2()) {
            return;
        }
        W1();
    }

    public float J() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return Math.max(0.0f, bVar.K1());
        }
        return 0.0f;
    }

    public void J0(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.U2(i10);
        }
    }

    public void J1(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.T3(i10);
            if (this.f78551e.r2()) {
                return;
            }
            W1();
        }
    }

    public Drawable K() {
        return this.f78551e;
    }

    @Deprecated
    public void K0(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.V2(f10);
        }
    }

    public void K1(@q0 j jVar) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.V3(jVar);
        }
    }

    public float L() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.L1();
        }
        return 0.0f;
    }

    @Deprecated
    public void L0(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.W2(i10);
        }
    }

    public void L1(@androidx.annotation.b int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.W3(i10);
        }
    }

    @q0
    public Drawable M() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.M1();
        }
        return null;
    }

    public void M0(@o0 com.google.android.material.chip.b bVar) {
        com.google.android.material.chip.b bVar2 = this.f78551e;
        if (bVar2 != bVar) {
            T1(bVar2);
            this.f78551e = bVar;
            bVar.U3(false);
            this.f78551e.I3(this);
            E(this.f78563q);
        }
    }

    public void M1(@q0 d dVar) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Y3(dVar);
        }
        Y1();
    }

    public float N() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.N1();
        }
        return 0.0f;
    }

    public void N0(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.X2(f10);
        }
    }

    public void N1(@h1 int i10) {
        setTextAppearance(getContext(), i10);
    }

    @q0
    public ColorStateList O() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.O1();
        }
        return null;
    }

    public void O0(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Y2(i10);
        }
    }

    public void O1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.c4(f10);
        }
    }

    public float P() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.P1();
        }
        return 0.0f;
    }

    public void P0(@q0 Drawable drawable) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Z2(drawable);
        }
    }

    public void P1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.d4(i10);
        }
    }

    public float Q() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.Q1();
        }
        return 0.0f;
    }

    @Deprecated
    public void Q0(boolean z10) {
        Y0(z10);
    }

    public void Q1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.g4(f10);
        }
    }

    @q0
    public ColorStateList R() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.R1();
        }
        return null;
    }

    @Deprecated
    public void R0(@h int i10) {
        X0(i10);
    }

    public void R1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.h4(i10);
        }
    }

    public float S() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.S1();
        }
        return 0.0f;
    }

    public void S0(@androidx.annotation.v int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.c3(i10);
        }
    }

    public boolean S1() {
        return this.f78561o;
    }

    @Deprecated
    public CharSequence T() {
        return getText();
    }

    public void T0(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.d3(f10);
        }
    }

    @q0
    public Drawable U() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.U1();
        }
        return null;
    }

    public void U0(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.e3(i10);
        }
    }

    @q0
    public CharSequence V() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.V1();
        }
        return null;
    }

    public void V0(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.f3(colorStateList);
        }
    }

    public float W() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.W1();
        }
        return 0.0f;
    }

    public void W0(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.g3(i10);
        }
    }

    public float X() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.X1();
        }
        return 0.0f;
    }

    public void X0(@h int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.h3(i10);
        }
    }

    public float Y() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.Y1();
        }
        return 0.0f;
    }

    public void Y0(boolean z10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.i3(z10);
        }
    }

    @q0
    public ColorStateList Z() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.a2();
        }
        return null;
    }

    public void Z0(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.j3(f10);
        }
    }

    public void a1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.k3(i10);
        }
    }

    public void b1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.l3(f10);
        }
    }

    @q0
    public j c0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.g2();
        }
        return null;
    }

    public void c1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.m3(i10);
        }
    }

    @Override // com.google.android.material.chip.b.a
    public void d() {
        E(this.f78563q);
        requestLayout();
        invalidateOutline();
    }

    public float d0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.h2();
        }
        return 0.0f;
    }

    public void d1(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.n3(colorStateList);
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(@o0 MotionEvent motionEvent) {
        return !this.f78566t ? super.dispatchHoverEvent(motionEvent) : this.f78565s.i(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f78566t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f78565s.j(keyEvent) || this.f78565s.o() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.b bVar = this.f78551e;
        if ((bVar == null || !bVar.z2()) ? false : this.f78551e.D3(D())) {
            invalidate();
        }
    }

    public float e0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.i2();
        }
        return 0.0f;
    }

    public void e1(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.o3(i10);
        }
    }

    @Override // com.google.android.material.shape.v
    @o0
    public com.google.android.material.shape.r f() {
        return this.f78551e.f();
    }

    @q0
    public ColorStateList f0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.k2();
        }
        return null;
    }

    public void f1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.p3(f10);
        }
    }

    @q0
    public j g0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.l2();
        }
        return null;
    }

    public void g1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.q3(i10);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @o0
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f78564r)) {
            return this.f78564r;
        }
        if (!o0()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).w()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    @Override // android.widget.TextView
    @q0
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.e2();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@o0 Rect rect) {
        if (this.f78566t && (this.f78565s.o() == 1 || this.f78565s.k() == 1)) {
            rect.set(b0());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Override // android.widget.TextView
    @q0
    public String getFontVariationSettings() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return bVar != null ? bVar.f2() : super.getFontVariationSettings();
    }

    @Deprecated
    public void h1(@q0 CharSequence charSequence) {
        setText(charSequence);
    }

    public float i0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.o2();
        }
        return 0.0f;
    }

    @Deprecated
    public void i1(@g1 int i10) {
        setText(getResources().getString(i10));
    }

    public float j0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            return bVar.p2();
        }
        return 0.0f;
    }

    public void j1(@q0 Drawable drawable) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.s3(drawable);
        }
        U1();
    }

    public void k1(@q0 CharSequence charSequence) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.t3(charSequence);
        }
    }

    @Override // com.google.android.material.internal.m
    @c1({c1.a.LIBRARY_GROUP})
    public void l(@q0 m.a<Chip> aVar) {
        this.f78556j = aVar;
    }

    @Deprecated
    public void l1(boolean z10) {
        z1(z10);
    }

    @Deprecated
    public void m1(@h int i10) {
        y1(i10);
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 com.google.android.material.shape.r rVar) {
        this.f78551e.n(rVar);
    }

    public void n1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.w3(f10);
        }
    }

    public boolean o0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return bVar != null && bVar.t2();
    }

    public void o1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.x3(i10);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.f(this, this.f78551e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        if (o0()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f78566t) {
            this.f78565s.z(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@o0 MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            p1(a0().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            p1(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(o0());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            b0.t2(accessibilityNodeInfo).n1(b0.g.j(chipGroup.e(this), 1, chipGroup.f() ? chipGroup.s(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @q0
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@o0 MotionEvent motionEvent, int i10) {
        return (a0().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f78562p != i10) {
            this.f78562p = i10;
            X1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = a0().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f78558l) {
                        if (!zContains) {
                            q1(false);
                        }
                        z10 = true;
                    }
                }
                z10 = false;
            } else {
                if (this.f78558l) {
                    v0();
                    z10 = true;
                }
                q1(false);
            }
            z10 = false;
            q1(false);
        } else {
            if (zContains) {
                q1(true);
                z10 = true;
            }
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    @Deprecated
    public boolean p0() {
        return q0();
    }

    public boolean q0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return bVar != null && bVar.v2();
    }

    @Deprecated
    public boolean r0() {
        return s0();
    }

    public void r1(@androidx.annotation.v int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.y3(i10);
        }
        U1();
    }

    public boolean s0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return bVar != null && bVar.x2();
    }

    public void s1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.z3(f10);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == F() || drawable == this.f78553g) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == F() || drawable == this.f78553g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@q0 ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@q0 PorterDuff.Mode mode) {
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar == null) {
            this.f78557k = z10;
        } else if (bVar.t2()) {
            super.setChecked(z10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(@q0 Drawable drawable, @q0 Drawable drawable2, @q0 Drawable drawable3, @q0 Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(@q0 Drawable drawable, @q0 Drawable drawable2, @q0 Drawable drawable3, @q0 Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.C0(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f78551e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.J3(truncateAt);
        }
    }

    @Override // android.widget.TextView
    @y5.a
    public boolean setFontVariationSettings(@q0 String str) {
        super.setFontVariationSettings(str);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar == null) {
            return false;
        }
        bVar.K3(str);
        Y1();
        return true;
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            return;
        }
        super.setGravity(i10);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f78551e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@u0 int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.R3(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@q0 CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f78555i = onCheckedChangeListener;
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(bVar.j4() ? null : charSequence, bufferType);
        com.google.android.material.chip.b bVar2 = this.f78551e;
        if (bVar2 != null) {
            bVar2.X3(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Z3(i10);
        }
        Y1();
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.f4(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        Y1();
    }

    @Deprecated
    public boolean t0() {
        return u0();
    }

    public void t1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.A3(i10);
        }
    }

    public boolean u0() {
        com.google.android.material.chip.b bVar = this.f78551e;
        return bVar != null && bVar.A2();
    }

    public void u1(float f10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.B3(f10);
        }
    }

    @i
    public boolean v0() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f78554h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f78566t) {
            this.f78565s.L(1, 1);
        }
        return z10;
    }

    public void v1(@q int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.C3(i10);
        }
    }

    public void w1(@q0 ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.E3(colorStateList);
        }
    }

    public void x0(@q0 CharSequence charSequence) {
        this.f78564r = charSequence;
    }

    public void x1(@n int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.F3(i10);
        }
    }

    public void y0(boolean z10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.J2(z10);
        }
    }

    public void y1(@h int i10) {
        z1(getResources().getBoolean(i10));
    }

    public void z0(@h int i10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.K2(i10);
        }
    }

    public void z1(boolean z10) {
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.H3(z10);
        }
        U1();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104468e1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f78549y;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f78567u = new Rect();
        this.f78568v = new RectF();
        this.f78569w = new a();
        Context context2 = getContext();
        Z1(attributeSet);
        com.google.android.material.chip.b bVarW1 = com.google.android.material.chip.b.w1(context2, attributeSet, i10, i11);
        l0(context2, attributeSet, i10);
        M0(bVarW1);
        bVarW1.C0(getElevation());
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.B1, i10, i11, new int[0]);
        boolean zHasValue = typedArrayK.hasValue(a.o.f106560p2);
        typedArrayK.recycle();
        this.f78565s = new c(this);
        U1();
        if (!zHasValue) {
            m0();
        }
        setChecked(this.f78557k);
        setText(bVarW1.m2());
        setEllipsize(bVarW1.e2());
        Y1();
        if (!this.f78551e.j4()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(NavigationBarView.f79952q);
        X1();
        if (S1()) {
            setMinHeight(this.f78563q);
        }
        this.f78562p = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.google.android.material.chip.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.r(this.f78585a, compoundButton, z10);
            }
        });
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@q0 Drawable drawable, @q0 Drawable drawable2, @q0 Drawable drawable3, @q0 Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@q0 Drawable drawable, @q0 Drawable drawable2, @q0 Drawable drawable3, @q0 Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.b bVar = this.f78551e;
        if (bVar != null) {
            bVar.Z3(i10);
        }
        Y1();
    }
}