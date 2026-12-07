package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import androidx.dynamicanimation.animation.h;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.progressindicator.c;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseProgressIndicator<S extends com.google.android.material.progressindicator.c> extends ProgressBar {
    static final int A = 1000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f80029q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f80030r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f80031s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f80032t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f80033u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f80034v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f80035w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f80036x = a.n.wk;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final float f80037y = 0.2f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f80038z = 255;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    S f80039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f80042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f80044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f80045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.android.material.progressindicator.a f80046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f80047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f80048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f80049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final h.q f80050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f80051m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f80052n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b.a f80053o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b.a f80054p;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.B();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.A();
            BaseProgressIndicator.this.f80045g = -1L;
        }
    }

    class c extends b.a {
        c() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void b(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.M(baseProgressIndicator.f80040b, BaseProgressIndicator.this.f80041c);
        }
    }

    class d extends b.a {
        d() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void b(Drawable drawable) {
            if (BaseProgressIndicator.this.f80047i) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f80048j);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    protected BaseProgressIndicator(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        super(q5.a.d(context, attributeSet, i10, f80036x), attributeSet, i10);
        this.f80045g = -1L;
        this.f80047i = false;
        this.f80048j = 4;
        this.f80050l = new h.q() { // from class: com.google.android.material.progressindicator.b
            @Override // androidx.dynamicanimation.animation.h.q
            public final void a(androidx.dynamicanimation.animation.h hVar, boolean z10, float f10, float f11) {
                BaseProgressIndicator.a(this.f80073a, hVar, z10, f10, f11);
            }
        };
        this.f80051m = new a();
        this.f80052n = new b();
        this.f80053o = new c();
        this.f80054p = new d();
        Context context2 = getContext();
        this.f80039a = (S) j(context2, attributeSet);
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.W, i10, i11, new int[0]);
        this.f80043e = typedArrayK.getInt(a.o.f106393e0, -1);
        this.f80044f = Math.min(typedArrayK.getInt(a.o.f106362c0, -1), 1000);
        typedArrayK.recycle();
        this.f80046h = new com.google.android.material.progressindicator.a();
        this.f80042d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        ((j) getCurrentDrawable()).z(false, false, true);
        if (D()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.f80044f > 0) {
            this.f80045g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean D() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    private void E() {
        F();
        if (getProgressDrawable() != null) {
            getProgressDrawable().c(this.f80054p);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c(this.f80054p);
        }
    }

    public static /* synthetic */ void a(BaseProgressIndicator baseProgressIndicator, androidx.dynamicanimation.animation.h hVar, boolean z10, float f10, float f11) {
        if (baseProgressIndicator.getProgressDrawable() == null || baseProgressIndicator.getProgressDrawable().getLevel() != 10000) {
            return;
        }
        baseProgressIndicator.z();
    }

    private void b0() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().b(this.f80054p);
            getIndeterminateDrawable().F().j();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().b(this.f80054p);
        }
    }

    @q0
    private k<S> k() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().G();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().M();
    }

    boolean C() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    void F() {
        if (getProgressDrawable() == null || getIndeterminateDrawable() == null) {
            return;
        }
        getIndeterminateDrawable().F().d(this.f80053o);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void G(@o0 com.google.android.material.progressindicator.a aVar) {
        this.f80046h = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f80169c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f80169c = aVar;
        }
    }

    public void H(boolean z10) {
        if (getProgressDrawable() == null) {
            return;
        }
        if (z10) {
            getProgressDrawable().G(this.f80050l);
        } else {
            getProgressDrawable().R(this.f80050l);
        }
    }

    public void I(int i10) {
        this.f80039a.f80081h = i10;
        invalidate();
    }

    public void J(@x(from = 0.10000000149011612d, to = 10.0d) float f10) {
        S s10 = this.f80039a;
        if (s10.f80087n != f10) {
            s10.f80087n = f10;
            getIndeterminateDrawable().F().c();
        }
    }

    public void K(@androidx.annotation.l int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{u.b(getContext(), a.b.J0, -1)};
        }
        if (Arrays.equals(n(), iArr)) {
            return;
        }
        this.f80039a.f80078e = iArr;
        getIndeterminateDrawable().F().c();
        invalidate();
    }

    public void L(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80082i != i10) {
            s10.f80082i = i10;
            s10.h();
            invalidate();
        }
    }

    public void M(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f80040b = i10;
            this.f80041c = z10;
            this.f80047i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f80046h.a(getContext().getContentResolver()) == 0.0f) {
                this.f80053o.b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().F().f();
            }
        }
    }

    public void N(int i10) {
        this.f80039a.f80080g = i10;
        invalidate();
    }

    public void O(@androidx.annotation.l int i10) {
        S s10 = this.f80039a;
        if (s10.f80079f != i10) {
            s10.f80079f = i10;
            invalidate();
        }
    }

    public void P(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80075b != i10) {
            s10.f80075b = Math.min(i10, s10.f80074a / 2);
            this.f80039a.f80077d = false;
            invalidate();
        }
    }

    public void Q(@x(from = 0.0d, to = 0.5d) float f10) {
        S s10 = this.f80039a;
        if (s10.f80076c != f10) {
            s10.f80076c = Math.min(f10, 0.5f);
            this.f80039a.f80077d = true;
            invalidate();
        }
    }

    public void R(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80074a != i10) {
            s10.f80074a = i10;
            requestLayout();
        }
    }

    public void S(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f80048j = i10;
    }

    public void T(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80085l != i10) {
            s10.f80085l = Math.abs(i10);
            requestLayout();
        }
    }

    public void U(float f10) {
        getProgressDrawable().Y(f10);
        invalidate();
    }

    public void V(float f10) {
        getProgressDrawable().Z(f10);
        invalidate();
    }

    public void W(@u0 int i10) {
        this.f80039a.f80086m = i10;
        getProgressDrawable().U(this.f80039a.f80086m != 0);
    }

    public void X(@u0 int i10) {
        Y(i10);
        Z(i10);
    }

    public void Y(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80083j != i10) {
            s10.f80083j = Math.abs(i10);
            if (isIndeterminate()) {
                return;
            }
            requestLayout();
        }
    }

    public void Z(@u0 int i10) {
        S s10 = this.f80039a;
        if (s10.f80084k != i10) {
            s10.f80084k = Math.abs(i10);
            if (isIndeterminate()) {
                requestLayout();
            }
        }
    }

    public void a0() {
        if (this.f80043e <= 0) {
            this.f80051m.run();
        } else {
            removeCallbacks(this.f80051m);
            postDelayed(this.f80051m, this.f80043e);
        }
    }

    boolean c0() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && C();
    }

    @Override // android.widget.ProgressBar
    @q0
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    protected void i(boolean z10) {
        if (this.f80042d) {
            ((j) getCurrentDrawable()).z(c0(), false, z10);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    abstract S j(@o0 Context context, @o0 AttributeSet attributeSet);

    public int l() {
        return this.f80039a.f80081h;
    }

    @Override // android.widget.ProgressBar
    @q0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public m<S> getIndeterminateDrawable() {
        return (m) super.getIndeterminateDrawable();
    }

    @o0
    public int[] n() {
        return this.f80039a.f80078e;
    }

    @u0
    public int o() {
        return this.f80039a.f80082i;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        E();
        if (c0()) {
            B();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f80052n);
        removeCallbacks(this.f80051m);
        ((j) getCurrentDrawable()).n();
        b0();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(@o0 Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        k().g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i10, int i11) {
        try {
            k<S> kVarK = k();
            if (kVarK == null) {
                return;
            }
            setMeasuredDimension(kVarK.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i10) : kVarK.f() + getPaddingLeft() + getPaddingRight(), kVarK.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : kVarK.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@o0 View view, int i10) {
        super.onVisibilityChanged(view, i10);
        i(i10 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        i(false);
    }

    @Override // android.widget.ProgressBar
    @q0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public i<S> getProgressDrawable() {
        return (i) super.getProgressDrawable();
    }

    public int q() {
        return this.f80039a.f80080g;
    }

    @androidx.annotation.l
    public int r() {
        return this.f80039a.f80079f;
    }

    @u0
    public int s() {
        return this.f80039a.f80075b;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            j jVar = (j) getCurrentDrawable();
            if (jVar != null) {
                jVar.n();
            }
            super.setIndeterminate(z10);
            j jVar2 = (j) getCurrentDrawable();
            if (jVar2 != null) {
                jVar2.z(c0(), false, false);
            }
            if ((jVar2 instanceof m) && c0()) {
                ((m) jVar2).F().i();
            }
            this.f80047i = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@q0 Drawable drawable) {
        if (drawable instanceof m) {
            ((j) drawable).n();
            super.setIndeterminateDrawable(drawable);
        } else {
            if (this.f80049k) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            super.setIndeterminateDrawable(drawable);
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        M(i10, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@q0 Drawable drawable) {
        if (!(drawable instanceof i)) {
            if (this.f80049k) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            super.setProgressDrawable(drawable);
        } else {
            i iVar = (i) drawable;
            iVar.z(false, false, false);
            super.setProgressDrawable(iVar);
            iVar.W(getProgress() / getMax());
        }
    }

    public float t() {
        return this.f80039a.f80076c;
    }

    @u0
    public int u() {
        return this.f80039a.f80074a;
    }

    @u0
    public int v() {
        return this.f80039a.f80085l;
    }

    @u0
    public int w() {
        return this.f80039a.f80086m;
    }

    @u0
    public int x() {
        return this.f80039a.f80083j;
    }

    @u0
    public int y() {
        return this.f80039a.f80084k;
    }

    public void z() {
        if (getVisibility() != 0) {
            removeCallbacks(this.f80051m);
            return;
        }
        removeCallbacks(this.f80052n);
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f80045g;
        int i10 = this.f80044f;
        if (jUptimeMillis >= i10) {
            this.f80052n.run();
        } else {
            postDelayed(this.f80052n, ((long) i10) - jUptimeMillis);
        }
    }
}