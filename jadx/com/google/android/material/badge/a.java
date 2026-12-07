package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.f;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.o1;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.annotation.t0;
import androidx.annotation.u0;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;
import k5.a;

/* JADX INFO: compiled from: BadgeDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
@s0(markerClass = {d.class})
public class a extends Drawable implements z.b {
    static final int A = -1;
    public static final int B = -2;
    private static final float C = 0.3f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f77994o = 8388661;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f77995p = 8388659;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public static final int f77996q = 8388693;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public static final int f77997r = 8388691;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f78002w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f78003x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f78004y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f78005z = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final WeakReference<Context> f78006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final k f78007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final z f78008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Rect f78009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final BadgeState f78010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f78011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f78012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f78014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f78015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f78016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private WeakReference<View> f78017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private WeakReference<FrameLayout> f78018m;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f78000u = "+";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f78001v = "…";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f77993n = "Badge";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @h1
    private static final int f77998s = a.n.Wi;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @f
    private static final int f77999t = a.c.f104779z;

    /* JADX INFO: renamed from: com.google.android.material.badge.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeDrawable.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0828a {
    }

    private a(@o0 Context context, @o1 int i10, @f int i11, @h1 int i12, @q0 BadgeState.State state) {
        this.f78006a = new WeakReference<>(context);
        c0.c(context);
        this.f78009d = new Rect();
        z zVar = new z(this);
        this.f78008c = zVar;
        zVar.g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i10, i11, i12, state);
        this.f78010e = badgeState;
        this.f78007b = new k(r.h(context, S() ? badgeState.o() : badgeState.k(), S() ? badgeState.n() : badgeState.j()).m());
        g0();
    }

    private float A(float f10) {
        return (this.f78011f - this.f78015j) + f10;
    }

    @o0
    private String E() {
        if (this.f78013h == -2 || D() <= this.f78013h) {
            return NumberFormat.getInstance(this.f78010e.z()).format(D());
        }
        Context context = this.f78006a.get();
        return context == null ? "" : String.format(this.f78010e.z(), context.getString(a.m.K0), Integer.valueOf(this.f78013h), "+");
    }

    @q0
    private String F() {
        Context context;
        if (this.f78010e.s() == 0 || (context = this.f78006a.get()) == null) {
            return null;
        }
        return (this.f78013h == -2 || D() <= this.f78013h) ? context.getResources().getQuantityString(this.f78010e.s(), D(), Integer.valueOf(D())) : context.getString(this.f78010e.p(), Integer.valueOf(this.f78013h));
    }

    private float G(float f10, float f11) {
        return ((this.f78011f + this.f78015j) - f10) + f11;
    }

    @q0
    private String J() {
        String strI = I();
        int iB = B();
        if (iB == -2 || strI == null || strI.length() <= iB) {
            return strI;
        }
        Context context = this.f78006a.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(a.m.f105937y), strI.substring(0, iB - 1), "…");
    }

    @q0
    private CharSequence K() {
        CharSequence charSequenceQ = this.f78010e.q();
        return charSequenceQ != null ? charSequenceQ : I();
    }

    private float L(float f10) {
        return (this.f78012g - this.f78016k) + f10;
    }

    private int M() {
        int iT = S() ? this.f78010e.t() : this.f78010e.u();
        if (this.f78010e.f77965k == 1) {
            iT += S() ? this.f78010e.f77964j : this.f78010e.f77963i;
        }
        return iT + this.f78010e.d();
    }

    private static void M0(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private int N() {
        int iE = this.f78010e.E();
        if (S()) {
            iE = this.f78010e.D();
            Context context = this.f78006a.get();
            if (context != null) {
                iE = com.google.android.material.animation.c.c(iE, iE - this.f78010e.v(), com.google.android.material.animation.c.b(0.0f, 1.0f, C, 1.0f, context.getResources().getConfiguration().fontScale - 1.0f));
            }
        }
        if (this.f78010e.f77965k == 0) {
            iE -= Math.round(this.f78016k);
        }
        return iE + this.f78010e.e();
    }

    private void Q0() {
        Context context = this.f78006a.get();
        WeakReference<View> weakReference = this.f78017l;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f78009d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f78018m;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        d(rect2, view);
        c.q(this.f78009d, this.f78011f, this.f78012g, this.f78015j, this.f78016k);
        float f10 = this.f78014i;
        if (f10 != -1.0f) {
            this.f78007b.y0(f10);
        }
        if (rect.equals(this.f78009d)) {
            return;
        }
        this.f78007b.setBounds(this.f78009d);
    }

    private void R0() {
        if (B() != -2) {
            this.f78013h = ((int) Math.pow(10.0d, ((double) B()) - 1.0d)) - 1;
        } else {
            this.f78013h = C();
        }
    }

    private boolean S() {
        return U() || T();
    }

    private void V() {
        this.f78008c.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void W() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f78010e.g());
        if (this.f78007b.J() != colorStateListValueOf) {
            this.f78007b.D0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void X() {
        this.f78008c.m(true);
        Z();
        Q0();
        invalidateSelf();
    }

    private void Y() {
        WeakReference<View> weakReference = this.f78017l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f78017l.get();
        WeakReference<FrameLayout> weakReference2 = this.f78018m;
        P0(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void Z() {
        Context context = this.f78006a.get();
        if (context == null) {
            return;
        }
        this.f78007b.n(r.h(context, S() ? this.f78010e.o() : this.f78010e.k(), S() ? this.f78010e.n() : this.f78010e.j()).m());
        invalidateSelf();
    }

    private void a0() {
        com.google.android.material.resources.d dVar;
        Context context = this.f78006a.get();
        if (context == null || this.f78008c.e() == (dVar = new com.google.android.material.resources.d(context, this.f78010e.C()))) {
            return;
        }
        this.f78008c.l(dVar, context);
        b0();
        Q0();
        invalidateSelf();
    }

    private void b(@o0 View view) {
        ViewParent viewParentT = t();
        if (viewParentT == null) {
            viewParentT = view.getParent();
        }
        if ((viewParentT instanceof View) && (viewParentT.getParent() instanceof View)) {
            c(view, (View) viewParentT.getParent());
        }
    }

    private void b0() {
        this.f78008c.g().setColor(this.f78010e.l());
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(@o0 View view, @q0 View view2) {
        float y10;
        float x10;
        ViewParent parent;
        boolean z10;
        FrameLayout frameLayoutT = t();
        if (frameLayoutT == null) {
            float y11 = view.getY();
            x10 = view.getX();
            parent = view.getParent();
            y10 = y11;
        } else {
            y10 = 0.0f;
            x10 = 0.0f;
            parent = frameLayoutT;
        }
        while (true) {
            z10 = parent instanceof View;
            if (!z10 || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y10 += view3.getY();
            x10 += view3.getX();
            parent = parent.getParent();
        }
        if (z10) {
            float fL = L(y10);
            float fA = A(x10);
            View view4 = (View) parent;
            float fR = r(view4.getHeight(), y10);
            float fG = G(view4.getWidth(), x10);
            if (fL < 0.0f) {
                this.f78012g = Math.abs(fL) + this.f78012g;
            }
            if (fA < 0.0f) {
                this.f78011f = Math.abs(fA) + this.f78011f;
            }
            if (fR > 0.0f) {
                this.f78012g -= Math.abs(fR);
            }
            if (fG > 0.0f) {
                this.f78011f -= Math.abs(fG);
            }
        }
    }

    private void c0() {
        R0();
        this.f78008c.m(true);
        Q0();
        invalidateSelf();
    }

    private void d(@o0 Rect rect, @o0 View view) {
        float f10 = S() ? this.f78010e.f77958d : this.f78010e.f77957c;
        this.f78014i = f10;
        if (f10 != -1.0f) {
            this.f78015j = f10;
            this.f78016k = f10;
        } else {
            this.f78015j = Math.round((S() ? this.f78010e.f77961g : this.f78010e.f77959e) / 2.0f);
            this.f78016k = Math.round((S() ? this.f78010e.f77962h : this.f78010e.f77960f) / 2.0f);
        }
        if (S()) {
            String strN = n();
            this.f78015j = Math.max(this.f78015j, (this.f78008c.h(strN) / 2.0f) + this.f78010e.i());
            float fMax = Math.max(this.f78016k, (this.f78008c.f(strN) / 2.0f) + this.f78010e.m());
            this.f78016k = fMax;
            this.f78015j = Math.max(this.f78015j, fMax);
        }
        int iN = N();
        int iH = this.f78010e.h();
        if (iH == 8388691 || iH == 8388693) {
            this.f78012g = rect.bottom - iN;
        } else {
            this.f78012g = rect.top + iN;
        }
        int iM = M();
        int iH2 = this.f78010e.h();
        if (iH2 == 8388659 || iH2 == 8388691) {
            this.f78011f = this.f78010e.f77966l == 0 ? view.getLayoutDirection() == 0 ? (rect.left + this.f78015j) - ((this.f78016k * 2.0f) - iM) : (rect.right - this.f78015j) + ((this.f78016k * 2.0f) - iM) : view.getLayoutDirection() == 0 ? (rect.left - this.f78015j) + iM : (rect.right + this.f78015j) - iM;
        } else {
            this.f78011f = this.f78010e.f77966l == 0 ? view.getLayoutDirection() == 0 ? (rect.right + this.f78015j) - iM : (rect.left - this.f78015j) + iM : view.getLayoutDirection() == 0 ? (rect.right - this.f78015j) + ((this.f78016k * 2.0f) - iM) : (rect.left + this.f78015j) - ((this.f78016k * 2.0f) - iM);
        }
        if (this.f78010e.H()) {
            b(view);
        } else {
            c(view, null);
        }
    }

    private void d0() {
        if (U()) {
            return;
        }
        X();
    }

    private void e0() {
        X();
    }

    private void f0() {
        setVisible(this.f78010e.I(), false);
    }

    @o0
    public static a g(@o0 Context context) {
        return new a(context, 0, f77999t, f77998s, null);
    }

    private void g0() {
        Z();
        a0();
        c0();
        X();
        V();
        W();
        b0();
        Y();
        Q0();
        f0();
    }

    @o0
    public static a h(@o0 Context context, @o1 int i10) {
        return new a(context, i10, f77999t, f77998s, null);
    }

    @o0
    static a i(@o0 Context context, @o0 BadgeState.State state) {
        return new a(context, 0, f77999t, f77998s, state);
    }

    private void j(Canvas canvas) {
        String strN = n();
        if (strN != null) {
            Rect rect = new Rect();
            this.f78008c.g().getTextBounds(strN, 0, strN.length(), rect);
            float fExactCenterY = this.f78012g - rect.exactCenterY();
            canvas.drawText(strN, this.f78011f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f78008c.g());
        }
    }

    @q0
    private String n() {
        if (U()) {
            return J();
        }
        if (T()) {
            return E();
        }
        return null;
    }

    private float r(float f10, float f11) {
        return ((this.f78012g + this.f78016k) - f10) + f11;
    }

    private CharSequence u() {
        return this.f78010e.r();
    }

    public void A0(@u0 int i10) {
        if (i10 != this.f78010e.i()) {
            this.f78010e.Q(i10);
            Q0();
        }
    }

    public int B() {
        return this.f78010e.w();
    }

    public void B0(@u0 int i10) {
        this.f78010e.d0(i10);
        Q0();
    }

    public int C() {
        return this.f78010e.x();
    }

    public void C0(int i10) {
        if (this.f78010e.w() != i10) {
            this.f78010e.e0(i10);
            c0();
        }
    }

    public int D() {
        if (this.f78010e.F()) {
            return this.f78010e.y();
        }
        return 0;
    }

    public void D0(int i10) {
        if (this.f78010e.x() != i10) {
            this.f78010e.f0(i10);
            c0();
        }
    }

    public void E0(int i10) {
        int iMax = Math.max(0, i10);
        if (this.f78010e.y() != iMax) {
            this.f78010e.g0(iMax);
            d0();
        }
    }

    public void F0(@q0 String str) {
        if (TextUtils.equals(this.f78010e.B(), str)) {
            return;
        }
        this.f78010e.i0(str);
        X();
    }

    public void G0(@h1 int i10) {
        this.f78010e.j0(i10);
        a0();
    }

    @o0
    BadgeState.State H() {
        return this.f78010e.A();
    }

    public void H0(int i10) {
        J0(i10);
        I0(i10);
    }

    @q0
    public String I() {
        return this.f78010e.B();
    }

    public void I0(@u0 int i10) {
        this.f78010e.k0(i10);
        Q0();
    }

    public void J0(@u0 int i10) {
        this.f78010e.l0(i10);
        Q0();
    }

    public void K0(@u0 int i10) {
        if (i10 != this.f78010e.m()) {
            this.f78010e.U(i10);
            Q0();
        }
    }

    public void L0(boolean z10) {
        this.f78010e.m0(z10);
        f0();
    }

    public void N0(@o0 View view) {
        P0(view, null);
    }

    public int O() {
        return this.f78010e.E();
    }

    @Deprecated
    public void O0(@o0 View view, @q0 ViewGroup viewGroup) {
        if (!(viewGroup instanceof FrameLayout)) {
            throw new IllegalArgumentException("customBadgeParent must be a FrameLayout");
        }
        P0(view, (FrameLayout) viewGroup);
    }

    @u0
    public int P() {
        return this.f78010e.D();
    }

    public void P0(@o0 View view, @q0 FrameLayout frameLayout) {
        this.f78017l = new WeakReference<>(view);
        this.f78018m = new WeakReference<>(frameLayout);
        M0(view);
        Q0();
        invalidateSelf();
    }

    @u0
    public int Q() {
        return this.f78010e.E();
    }

    @u0
    public int R() {
        return this.f78010e.m();
    }

    public boolean T() {
        return !this.f78010e.G() && this.f78010e.F();
    }

    public boolean U() {
        return this.f78010e.G();
    }

    @Override // com.google.android.material.internal.z.b
    @c1({c1.a.LIBRARY_GROUP})
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f78007b.draw(canvas);
        if (S()) {
            j(canvas);
        }
    }

    public void e() {
        if (this.f78010e.F()) {
            this.f78010e.g0(-1);
            d0();
        }
    }

    public void f() {
        if (this.f78010e.G()) {
            this.f78010e.i0(null);
            X();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f78010e.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f78009d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f78009d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    void h0(int i10) {
        this.f78010e.K(i10);
        Q0();
    }

    void i0(@u0 int i10) {
        this.f78010e.L(i10);
        Q0();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Deprecated
    public void j0(boolean z10) {
        if (this.f78010e.H() == z10) {
            return;
        }
        this.f78010e.N(z10);
        WeakReference<View> weakReference = this.f78017l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        b(this.f78017l.get());
    }

    int k() {
        return this.f78010e.d();
    }

    public void k0(@l int i10) {
        this.f78010e.O(i10);
        W();
    }

    @u0
    int l() {
        return this.f78010e.e();
    }

    public void l0(int i10) {
        BadgeState badgeState = this.f78010e;
        if (badgeState.f77966l != i10) {
            badgeState.f77966l = i10;
            Q0();
        }
    }

    @l
    public int m() {
        return this.f78007b.J().getDefaultColor();
    }

    public void m0(int i10) {
        if (i10 != 8388691) {
        }
        if (this.f78010e.h() != i10) {
            this.f78010e.P(i10);
            Y();
        }
    }

    public void n0(@o0 Locale locale) {
        if (locale.equals(this.f78010e.z())) {
            return;
        }
        this.f78010e.h0(locale);
        invalidateSelf();
    }

    public int o() {
        return this.f78010e.h();
    }

    public void o0(@l int i10) {
        if (this.f78008c.g().getColor() != i10) {
            this.f78010e.T(i10);
            b0();
        }
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.z.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @o0
    public Locale p() {
        return this.f78010e.z();
    }

    public void p0(@h1 int i10) {
        this.f78010e.W(i10);
        Z();
    }

    @l
    public int q() {
        return this.f78008c.g().getColor();
    }

    public void q0(@h1 int i10) {
        this.f78010e.V(i10);
        Z();
    }

    public void r0(@h1 int i10) {
        this.f78010e.S(i10);
        Z();
    }

    @q0
    public CharSequence s() {
        if (isVisible()) {
            return U() ? K() : T() ? F() : this.f78010e.r();
        }
        return null;
    }

    public void s0(@h1 int i10) {
        this.f78010e.R(i10);
        Z();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f78010e.M(i10);
        V();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @q0
    public FrameLayout t() {
        WeakReference<FrameLayout> weakReference = this.f78018m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void t0(@g1 int i10) {
        this.f78010e.X(i10);
    }

    public void u0(@q0 CharSequence charSequence) {
        this.f78010e.Y(charSequence);
    }

    public int v() {
        return this.f78010e.u();
    }

    public void v0(CharSequence charSequence) {
        this.f78010e.Z(charSequence);
    }

    @u0
    public int w() {
        return this.f78010e.t();
    }

    public void w0(@t0 int i10) {
        this.f78010e.a0(i10);
    }

    @u0
    public int x() {
        return this.f78010e.u();
    }

    public void x0(int i10) {
        z0(i10);
        y0(i10);
    }

    @u0
    public int y() {
        return this.f78010e.i();
    }

    public void y0(@u0 int i10) {
        this.f78010e.b0(i10);
        Q0();
    }

    @u0
    public int z() {
        return this.f78010e.v();
    }

    public void z0(@u0 int i10) {
        this.f78010e.c0(i10);
        Q0();
    }
}