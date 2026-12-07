package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.dynamicanimation.animation.o;
import com.google.android.material.color.u;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.q;
import com.google.android.material.shape.v;
import k5.a;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f78362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private q f78363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private o f78364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private k.e f78365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f78372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private ColorStateList f78373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private ColorStateList f78374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private ColorStateList f78375n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private Drawable f78376o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f78380s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private RippleDrawable f78382u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f78383v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f78377p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f78378q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f78379r = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78381t = true;

    k(MaterialButton materialButton, @o0 q qVar) {
        this.f78362a = materialButton;
        this.f78363b = qVar;
    }

    private void G(@r int i10, @r int i11, @r int i12, @r int i13) {
        int paddingStart = this.f78362a.getPaddingStart();
        int paddingTop = this.f78362a.getPaddingTop();
        int paddingEnd = this.f78362a.getPaddingEnd();
        int paddingBottom = this.f78362a.getPaddingBottom();
        int i14 = this.f78366e;
        int i15 = this.f78368g;
        int i16 = this.f78367f;
        int i17 = this.f78369h;
        this.f78366e = i10;
        this.f78368g = i11;
        this.f78367f = i12;
        this.f78369h = i13;
        if (!this.f78378q) {
            P();
        }
        this.f78362a.setPaddingRelative((paddingStart + i10) - i14, (paddingTop + i11) - i15, (paddingEnd + i12) - i16, (paddingBottom + i13) - i17);
    }

    private void P() {
        this.f78362a.V0(a());
        com.google.android.material.shape.k kVarI = i();
        if (kVarI != null) {
            kVarI.C0(this.f78383v);
            kVarI.setState(this.f78362a.getDrawableState());
        }
        FocusRingDrawable focusRingDrawableM = FocusRingDrawable.m(this.f78362a.getBackground());
        if (focusRingDrawableM != null) {
            focusRingDrawableM.T(kVarI);
        }
    }

    private void Q() {
        com.google.android.material.shape.k kVarI = i();
        if (kVarI != null) {
            kVarI.S0(this.f78363b);
            o oVar = this.f78364c;
            if (oVar != null) {
                kVarI.A0(oVar);
            }
        }
        com.google.android.material.shape.k kVarJ = j(true);
        if (kVarJ != null) {
            kVarJ.S0(this.f78363b);
            o oVar2 = this.f78364c;
            if (oVar2 != null) {
                kVarJ.A0(oVar2);
            }
        }
        v vVarH = h();
        if (vVarH != null) {
            if (!(vVarH instanceof com.google.android.material.shape.k)) {
                vVarH.n(this.f78363b.d());
                return;
            }
            com.google.android.material.shape.k kVar = (com.google.android.material.shape.k) vVarH;
            kVar.S0(this.f78363b);
            o oVar3 = this.f78364c;
            if (oVar3 != null) {
                kVar.A0(oVar3);
            }
        }
    }

    private void S() {
        com.google.android.material.shape.k kVarI = i();
        com.google.android.material.shape.k kVarJ = j(true);
        if (kVarI != null) {
            kVarI.W0(this.f78371j, this.f78374m);
            if (kVarJ != null) {
                kVarJ.V0(this.f78371j, this.f78377p ? u.d(this.f78362a, a.c.f104679s2) : 0);
            }
        }
    }

    @o0
    private InsetDrawable T(Drawable drawable) {
        return new InsetDrawable(drawable, this.f78366e, this.f78368g, this.f78367f, this.f78369h);
    }

    private Drawable a() {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(this.f78363b);
        o oVar = this.f78364c;
        if (oVar != null) {
            kVar.A0(oVar);
        }
        k.e eVar = this.f78365d;
        if (eVar != null) {
            kVar.F0(eVar);
        }
        Context context = this.f78362a.getContext();
        kVar.m0(context);
        kVar.setTintList(this.f78373l);
        PorterDuff.Mode mode = this.f78372k;
        if (mode != null) {
            kVar.setTintMode(mode);
        }
        kVar.W0(this.f78371j, this.f78374m);
        com.google.android.material.shape.k kVar2 = new com.google.android.material.shape.k(this.f78363b);
        o oVar2 = this.f78364c;
        if (oVar2 != null) {
            kVar2.A0(oVar2);
        }
        kVar2.setTint(0);
        kVar2.V0(this.f78371j, this.f78377p ? u.d(this.f78362a, a.c.f104679s2) : 0);
        com.google.android.material.shape.k kVar3 = new com.google.android.material.shape.k(this.f78363b);
        this.f78376o = kVar3;
        o oVar3 = this.f78364c;
        if (oVar3 != null) {
            kVar3.A0(oVar3);
        }
        this.f78376o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(this.f78375n), T(new LayerDrawable(new Drawable[]{kVar2, kVar})), this.f78376o);
        this.f78382u = rippleDrawable;
        FocusRingDrawable.H(context, rippleDrawable);
        return this.f78382u;
    }

    @q0
    private com.google.android.material.shape.k j(boolean z10) {
        RippleDrawable rippleDrawable = this.f78382u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (com.google.android.material.shape.k) ((LayerDrawable) ((InsetDrawable) this.f78382u.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    @q0
    private com.google.android.material.shape.k r() {
        return j(true);
    }

    void A(@q0 k.e eVar) {
        this.f78365d = eVar;
        com.google.android.material.shape.k kVarI = i();
        if (kVarI != null) {
            kVarI.F0(eVar);
        }
    }

    void B(@o0 o oVar) {
        this.f78364c = oVar;
        if (this.f78363b instanceof b0) {
            Q();
        }
    }

    public void C(@r int i10) {
        G(this.f78366e, this.f78368g, this.f78367f, i10);
    }

    public void D(@r int i10) {
        G(i10, this.f78368g, this.f78367f, this.f78369h);
    }

    public void E(@r int i10) {
        G(this.f78366e, this.f78368g, i10, this.f78369h);
    }

    public void F(@r int i10) {
        G(this.f78366e, i10, this.f78367f, this.f78369h);
    }

    void H(@q0 ColorStateList colorStateList) {
        if (this.f78375n != colorStateList) {
            this.f78375n = colorStateList;
            if (this.f78362a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f78362a.getBackground()).setColor(com.google.android.material.ripple.b.e(colorStateList));
            }
        }
    }

    void I(@o0 q qVar) {
        this.f78363b = qVar;
        Q();
    }

    void J(boolean z10) {
        this.f78377p = z10;
        S();
    }

    void K(@q0 ColorStateList colorStateList) {
        if (this.f78374m != colorStateList) {
            this.f78374m = colorStateList;
            S();
        }
    }

    void L(int i10) {
        if (this.f78371j != i10) {
            this.f78371j = i10;
            S();
        }
    }

    void M(@q0 ColorStateList colorStateList) {
        if (this.f78373l != colorStateList) {
            this.f78373l = colorStateList;
            if (i() != null) {
                i().setTintList(this.f78373l);
            }
        }
    }

    void N(@q0 PorterDuff.Mode mode) {
        if (this.f78372k != mode) {
            this.f78372k = mode;
            if (i() == null || this.f78372k == null) {
                return;
            }
            i().setTintMode(this.f78372k);
        }
    }

    void O(boolean z10) {
        this.f78381t = z10;
    }

    void R(int i10, int i11) {
        Drawable drawable = this.f78376o;
        if (drawable != null) {
            drawable.setBounds(this.f78366e, this.f78368g, i11 - this.f78367f, i10 - this.f78369h);
        }
    }

    int b() {
        return this.f78370i;
    }

    @q0
    o c() {
        return this.f78364c;
    }

    public int d() {
        return this.f78369h;
    }

    public int e() {
        return this.f78366e;
    }

    public int f() {
        return this.f78367f;
    }

    public int g() {
        return this.f78368g;
    }

    @q0
    public v h() {
        RippleDrawable rippleDrawable = this.f78382u;
        if (rippleDrawable == null) {
            return null;
        }
        Object objFindDrawableByLayerId = rippleDrawable.findDrawableByLayerId(R.id.mask);
        if (objFindDrawableByLayerId instanceof v) {
            return (v) objFindDrawableByLayerId;
        }
        return null;
    }

    @q0
    com.google.android.material.shape.k i() {
        return j(false);
    }

    @q0
    ColorStateList k() {
        return this.f78375n;
    }

    @o0
    q l() {
        return this.f78363b;
    }

    @o0
    com.google.android.material.shape.r m() {
        return this.f78363b.d();
    }

    @q0
    ColorStateList n() {
        return this.f78374m;
    }

    int o() {
        return this.f78371j;
    }

    ColorStateList p() {
        return this.f78373l;
    }

    PorterDuff.Mode q() {
        return this.f78372k;
    }

    boolean s() {
        return this.f78378q;
    }

    boolean t() {
        return this.f78380s;
    }

    boolean u() {
        return this.f78381t;
    }

    void v(@o0 TypedArray typedArray) {
        this.f78366e = typedArray.getDimensionPixelOffset(a.o.J5, 0);
        this.f78367f = typedArray.getDimensionPixelOffset(a.o.K5, 0);
        this.f78368g = typedArray.getDimensionPixelOffset(a.o.L5, 0);
        this.f78369h = typedArray.getDimensionPixelOffset(a.o.M5, 0);
        if (typedArray.hasValue(a.o.Q5)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(a.o.Q5, -1);
            this.f78370i = dimensionPixelSize;
            I(this.f78363b.a(dimensionPixelSize));
            this.f78379r = true;
        }
        this.f78371j = typedArray.getDimensionPixelSize(a.o.f106444h6, 0);
        this.f78372k = g0.t(typedArray.getInt(a.o.P5, -1), PorterDuff.Mode.SRC_IN);
        this.f78373l = com.google.android.material.resources.c.a(this.f78362a.getContext(), typedArray, a.o.O5);
        this.f78374m = com.google.android.material.resources.c.a(this.f78362a.getContext(), typedArray, a.o.f106429g6);
        this.f78375n = com.google.android.material.resources.c.a(this.f78362a.getContext(), typedArray, a.o.Z5);
        this.f78380s = typedArray.getBoolean(a.o.N5, false);
        this.f78383v = typedArray.getDimensionPixelSize(a.o.R5, 0);
        this.f78381t = typedArray.getBoolean(a.o.f106459i6, true);
        int paddingStart = this.f78362a.getPaddingStart();
        int paddingTop = this.f78362a.getPaddingTop();
        int paddingEnd = this.f78362a.getPaddingEnd();
        int paddingBottom = this.f78362a.getPaddingBottom();
        if (typedArray.hasValue(a.o.H5)) {
            x();
        } else {
            P();
        }
        this.f78362a.setPaddingRelative(paddingStart + this.f78366e, paddingTop + this.f78368g, paddingEnd + this.f78367f, paddingBottom + this.f78369h);
    }

    void w(int i10) {
        if (i() != null) {
            i().setTint(i10);
        }
    }

    void x() {
        this.f78378q = true;
        this.f78362a.p(this.f78373l);
        this.f78362a.j(this.f78372k);
    }

    void y(boolean z10) {
        this.f78380s = z10;
    }

    void z(int i10) {
        if (this.f78379r && this.f78370i == i10) {
            return;
        }
        this.f78370i = i10;
        this.f78379r = true;
        I(this.f78363b.a(i10));
    }
}