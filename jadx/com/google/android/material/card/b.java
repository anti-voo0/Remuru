package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.x;
import androidx.annotation.x0;
import androidx.dynamicanimation.animation.o;
import com.google.android.material.animation.c;
import com.google.android.material.color.u;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.f;
import com.google.android.material.shape.g;
import com.google.android.material.shape.k;
import com.google.android.material.shape.p;
import com.google.android.material.shape.q;
import com.google.android.material.shape.r;
import d.a;
import k5.a;
import q.a;

/* JADX INFO: compiled from: MaterialCardViewHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
class b {
    private static final double A = Math.cos(Math.toRadians(45.0d));
    private static final float B = 1.5f;
    private static final int C = 2;
    private static final int D = -1;
    private static final Drawable E;
    public static final int F = 300;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f78403z = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final MaterialCardView f78404a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final k f78406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final k f78407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f78408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @r
    private int f78409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @r
    private int f78410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @r
    private int f78412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private Drawable f78413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private Drawable f78414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private ColorStateList f78415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private ColorStateList f78416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    private q f78417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private ColorStateList f78418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private Drawable f78419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private LayerDrawable f78420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private k f78421r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private ValueAnimator f78424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TimeInterpolator f78425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f78426w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f78427x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Rect f78405b = new Rect();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f78422s = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f78428y = 0.0f;

    /* JADX INFO: compiled from: MaterialCardViewHelper.java */
    class a extends InsetDrawable {
        a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        E = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(@o0 MaterialCardView materialCardView, AttributeSet attributeSet, int i10, @h1 int i11) {
        this.f78408e = -1.0f;
        this.f78404a = materialCardView;
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, a.e.f118184a, i10, a.d.f118181b);
        k kVar = new k(materialCardView.getContext(), attributeSet, i10, i11);
        this.f78406c = kVar;
        kVar.m0(materialCardView.getContext());
        kVar.L0(-12303292);
        r.b bVarF = kVar.f().F();
        if (typedArrayObtainStyledAttributes.hasValue(a.e.f118188e)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(a.e.f118188e, 0.0f);
            this.f78408e = dimension;
            bVarF.o(dimension);
        }
        this.f78407d = new k();
        Y(bVarF.m());
        this.f78425v = com.google.android.material.motion.k.g(materialCardView.getContext(), a.c.f104446ca, c.f77797a);
        this.f78426w = com.google.android.material.resources.b.h(materialCardView.getContext(), a.c.S9, 300);
        this.f78427x = com.google.android.material.resources.b.h(materialCardView.getContext(), a.c.R9, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    @o0
    private Drawable D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f78404a.E()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean G() {
        return (this.f78411h & 80) == 80;
    }

    private boolean H() {
        return (this.f78411h & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.f78414k.setAlpha((int) (255.0f * fFloatValue));
        bVar.f78428y = fFloatValue;
    }

    private float c() {
        float fMax = 0.0f;
        for (com.google.android.material.shape.r rVar : this.f78417n.e()) {
            if (rVar != null) {
                fMax = Math.max(fMax, u(rVar));
            }
        }
        return fMax;
    }

    private boolean c0() {
        return this.f78404a.C() && !this.f78406c.s0();
    }

    private float d(f fVar, float f10) {
        if (fVar instanceof p) {
            return (float) ((1.0d - A) * ((double) f10));
        }
        if (fVar instanceof g) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private boolean d0() {
        return this.f78404a.C() && this.f78406c.s0() && this.f78404a.E();
    }

    private float e() {
        return this.f78404a.B() + (d0() ? c() : 0.0f);
    }

    private boolean e0() {
        if (this.f78404a.isClickable()) {
            return true;
        }
        View view = this.f78404a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float f() {
        return (this.f78404a.B() * B) + (d0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.f78406c.s0();
    }

    @o0
    private Drawable h() {
        this.f78421r = new k(this.f78417n);
        return new RippleDrawable(this.f78415l, null, this.f78421r);
    }

    @o0
    private o i(@o0 Context context) {
        return com.google.android.material.motion.k.h(context, a.c.f104582la, a.n.f106172p2);
    }

    private void i0(Drawable drawable) {
        if (this.f78404a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f78404a.getForeground()).setDrawable(drawable);
        } else {
            this.f78404a.setForeground(D(drawable));
        }
    }

    private void k0() {
        Drawable drawable = this.f78419p;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.f78415l);
        }
    }

    @o0
    private Drawable s() {
        if (this.f78419p == null) {
            this.f78419p = h();
        }
        if (this.f78420q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f78419p, this.f78407d, this.f78414k});
            FocusRingDrawable.I(this.f78404a.getContext(), layerDrawable, this.f78421r);
            layerDrawable.setId(2, a.h.f105697j1);
            this.f78420q = layerDrawable;
        }
        return this.f78420q;
    }

    private float u(@o0 com.google.android.material.shape.r rVar) {
        return Math.max(Math.max(d(rVar.z(), this.f78406c.f0()), d(rVar.B(), this.f78406c.g0())), Math.max(d(rVar.t(), this.f78406c.D()), d(rVar.r(), this.f78406c.C())));
    }

    private float v() {
        if (this.f78404a.C() && this.f78404a.E()) {
            return (float) ((1.0d - A) * ((double) this.f78404a.R()));
        }
        return 0.0f;
    }

    @q0
    ColorStateList A() {
        return this.f78418o;
    }

    @androidx.annotation.r
    int B() {
        return this.f78412i;
    }

    @o0
    Rect C() {
        return this.f78405b;
    }

    boolean E() {
        return this.f78422s;
    }

    boolean F() {
        return this.f78423t;
    }

    void I(@o0 TypedArray typedArray) {
        b0 b0VarH;
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(this.f78404a.getContext(), typedArray, a.o.f106535n7);
        this.f78418o = colorStateListA;
        if (colorStateListA == null) {
            this.f78418o = ColorStateList.valueOf(-1);
        }
        this.f78412i = typedArray.getDimensionPixelSize(a.o.f106550o7, 0);
        boolean z10 = typedArray.getBoolean(a.o.f106369c7, false);
        this.f78423t = z10;
        this.f78404a.setLongClickable(z10);
        this.f78416m = com.google.android.material.resources.c.a(this.f78404a.getContext(), typedArray, a.o.f106460i7);
        Q(com.google.android.material.resources.c.e(this.f78404a.getContext(), typedArray, a.o.f106400e7));
        T(typedArray.getDimensionPixelSize(a.o.f106445h7, 0));
        S(typedArray.getDimensionPixelSize(a.o.f106430g7, 0));
        this.f78411h = typedArray.getInteger(a.o.f106415f7, 8388661);
        ColorStateList colorStateListA2 = com.google.android.material.resources.c.a(this.f78404a.getContext(), typedArray, a.o.f106475j7);
        this.f78415l = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f78415l = ColorStateList.valueOf(u.d(this.f78404a, a.b.G0));
        }
        M(com.google.android.material.resources.c.a(this.f78404a.getContext(), typedArray, a.o.f106384d7));
        k0();
        h0();
        l0();
        this.f78404a.f0(D(this.f78406c));
        Drawable drawableS = e0() ? s() : this.f78407d;
        this.f78413j = drawableS;
        this.f78404a.setForeground(D(drawableS));
        if (this.f78408e != -1.0f || (b0VarH = b0.h(this.f78404a.getContext(), typedArray, a.o.f106490k7)) == null) {
            return;
        }
        o oVarI = i(this.f78404a.getContext());
        this.f78406c.A0(oVarI);
        this.f78407d.A0(oVarI);
        k kVar = this.f78421r;
        if (kVar != null) {
            kVar.A0(oVarI);
        }
        Y(b0VarH);
    }

    void J(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f78420q != null) {
            if (this.f78404a.E()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = H() ? ((i10 - this.f78409f) - this.f78410g) - iCeil2 : this.f78409f;
            int i15 = G() ? this.f78409f : ((i11 - this.f78409f) - this.f78410g) - iCeil;
            int i16 = H() ? this.f78409f : ((i10 - this.f78409f) - this.f78410g) - iCeil2;
            int i17 = G() ? ((i11 - this.f78409f) - this.f78410g) - iCeil : this.f78409f;
            if (this.f78404a.getLayoutDirection() == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f78420q.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    void K(boolean z10) {
        this.f78422s = z10;
    }

    void L(ColorStateList colorStateList) {
        this.f78406c.D0(colorStateList);
    }

    void M(@q0 ColorStateList colorStateList) {
        k kVar = this.f78407d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        kVar.D0(colorStateList);
    }

    void N(boolean z10) {
        this.f78423t = z10;
    }

    public void O(boolean z10) {
        P(z10, false);
    }

    public void P(boolean z10, boolean z11) {
        Drawable drawable = this.f78414k;
        if (drawable != null) {
            if (z11) {
                b(z10);
            } else {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f78428y = z10 ? 1.0f : 0.0f;
            }
        }
    }

    void Q(@q0 Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f78414k = drawableMutate;
            drawableMutate.setTintList(this.f78416m);
            O(this.f78404a.isChecked());
        } else {
            this.f78414k = E;
        }
        LayerDrawable layerDrawable = this.f78420q;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(a.h.f105697j1, this.f78414k);
        }
    }

    void R(int i10) {
        this.f78411h = i10;
        J(this.f78404a.getMeasuredWidth(), this.f78404a.getMeasuredHeight());
    }

    void S(@androidx.annotation.r int i10) {
        this.f78409f = i10;
    }

    void T(@androidx.annotation.r int i10) {
        this.f78410g = i10;
    }

    void U(@q0 ColorStateList colorStateList) {
        this.f78416m = colorStateList;
        Drawable drawable = this.f78414k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void V(float f10) {
        this.f78408e = f10;
        Y(this.f78417n.d().a(f10));
        this.f78413j.invalidateSelf();
        if (d0() || c0()) {
            g0();
        }
        if (d0()) {
            j0();
        }
    }

    void W(@x(from = 0.0d, to = 1.0d) float f10) {
        this.f78406c.E0(f10);
        k kVar = this.f78407d;
        if (kVar != null) {
            kVar.E0(f10);
        }
        k kVar2 = this.f78421r;
        if (kVar2 != null) {
            kVar2.E0(f10);
        }
    }

    void X(@q0 ColorStateList colorStateList) {
        this.f78415l = colorStateList;
        k0();
    }

    void Y(@o0 q qVar) {
        this.f78417n = qVar;
        this.f78406c.S0(qVar);
        this.f78407d.S0(qVar);
        k kVar = this.f78421r;
        if (kVar != null) {
            kVar.S0(qVar);
        }
        this.f78406c.K0(!r2.s0());
    }

    void Z(ColorStateList colorStateList) {
        if (this.f78418o == colorStateList) {
            return;
        }
        this.f78418o = colorStateList;
        l0();
    }

    void a0(@androidx.annotation.r int i10) {
        if (i10 == this.f78412i) {
            return;
        }
        this.f78412i = i10;
        l0();
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f78428y : this.f78428y;
        ValueAnimator valueAnimator = this.f78424u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f78424u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f78428y, f10);
        this.f78424u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(this.f78402a, valueAnimator2);
            }
        });
        this.f78424u.setInterpolator(this.f78425v);
        this.f78424u.setDuration((long) ((z10 ? this.f78426w : this.f78427x) * f11));
        this.f78424u.start();
    }

    void b0(int i10, int i11, int i12, int i13) {
        this.f78405b.set(i10, i11, i12, i13);
        g0();
    }

    void f0() {
        Drawable drawable = this.f78413j;
        Drawable drawableS = e0() ? s() : this.f78407d;
        this.f78413j = drawableS;
        if (drawable != drawableS) {
            i0(drawableS);
        }
    }

    void g0() {
        int iC = (int) (((c0() || d0()) ? c() : 0.0f) - v());
        MaterialCardView materialCardView = this.f78404a;
        Rect rect = this.f78405b;
        materialCardView.e0(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    void h0() {
        this.f78406c.C0(this.f78404a.w());
    }

    @x0(api = 23)
    void j() {
        Drawable drawable = this.f78419p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f78419p.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f78419p.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    void j0() {
        if (!E()) {
            this.f78404a.f0(D(this.f78406c));
        }
        this.f78404a.setForeground(D(this.f78413j));
    }

    @o0
    k k() {
        return this.f78406c;
    }

    ColorStateList l() {
        return this.f78406c.J();
    }

    void l0() {
        this.f78407d.W0(this.f78412i, this.f78418o);
    }

    ColorStateList m() {
        return this.f78407d.J();
    }

    @q0
    Drawable n() {
        return this.f78414k;
    }

    int o() {
        return this.f78411h;
    }

    @androidx.annotation.r
    int p() {
        return this.f78409f;
    }

    @androidx.annotation.r
    int q() {
        return this.f78410g;
    }

    @q0
    ColorStateList r() {
        return this.f78416m;
    }

    float t() {
        return this.f78406c.f0();
    }

    @x(from = 0.0d, to = 1.0d)
    float w() {
        return this.f78406c.K();
    }

    @q0
    ColorStateList x() {
        return this.f78415l;
    }

    @o0
    q y() {
        return this.f78417n;
    }

    @l
    int z() {
        ColorStateList colorStateList = this.f78418o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}