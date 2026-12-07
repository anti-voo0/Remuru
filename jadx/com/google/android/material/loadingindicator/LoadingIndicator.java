package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.c1;
import androidx.annotation.f;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import d.a;
import java.util.Arrays;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public final class LoadingIndicator extends View implements Drawable.Callback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f79766h = a.n.Ng;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f79767i = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final com.google.android.material.loadingindicator.b f79768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final LoadingIndicatorSpec f79769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f79771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f79772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f79773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f79774g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingIndicator.this.l();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingIndicator.this.k();
            LoadingIndicator.this.f79772e = -1L;
        }
    }

    public LoadingIndicator(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.f79768a.i(false, false, true);
        if (this.f79768a.isVisible()) {
            return;
        }
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.f79771d > 0) {
            this.f79772e = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    @l
    public int d() {
        return this.f79769b.f79782f;
    }

    @u0
    public int e() {
        return this.f79769b.f79780d;
    }

    @u0
    public int f() {
        return this.f79769b.f79779c;
    }

    @o0
    public com.google.android.material.loadingindicator.b g() {
        return this.f79768a;
    }

    @Override // android.view.View
    @o0
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    @o0
    public int[] h() {
        return this.f79769b.f79781e;
    }

    @u0
    public int i() {
        return this.f79769b.f79778b;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@o0 Drawable drawable) {
        invalidate();
    }

    public void j() {
        if (getVisibility() != 0) {
            removeCallbacks(this.f79773f);
            return;
        }
        removeCallbacks(this.f79774g);
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f79772e;
        int i10 = this.f79771d;
        if (jUptimeMillis >= i10) {
            this.f79774g.run();
        } else {
            postDelayed(this.f79774g, ((long) i10) - jUptimeMillis);
        }
    }

    boolean m() {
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

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void n(@o0 com.google.android.material.progressindicator.a aVar) {
        this.f79768a.f79799a = aVar;
    }

    public void o(@l int i10) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79769b;
        if (loadingIndicatorSpec.f79782f != i10) {
            loadingIndicatorSpec.f79782f = i10;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (u()) {
            l();
        }
    }

    @Override // android.view.View
    protected void onDraw(@o0 Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingRight() + getPaddingLeft()), getHeight() - (getPaddingBottom() + getPaddingTop()));
        }
        this.f79768a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        c cVarC = this.f79768a.c();
        int paddingRight = getPaddingRight() + getPaddingLeft() + cVarC.e();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + cVarC.d();
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(size, paddingRight), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(size2, paddingBottom), 1073741824);
        } else if (mode2 == 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f79768a.setBounds(0, 0, i10, i11);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@o0 View view, int i10) {
        super.onVisibilityChanged(view, i10);
        this.f79768a.i(u(), false, i10 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f79768a.i(u(), false, i10 == 0);
    }

    public void p(@u0 int i10) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79769b;
        if (loadingIndicatorSpec.f79780d != i10) {
            loadingIndicatorSpec.f79780d = i10;
            requestLayout();
            invalidate();
        }
    }

    public void q(@u0 int i10) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79769b;
        if (loadingIndicatorSpec.f79779c != i10) {
            loadingIndicatorSpec.f79779c = i10;
            requestLayout();
            invalidate();
        }
    }

    public void r(@l int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{u.b(getContext(), a.b.J0, -1)};
        }
        if (Arrays.equals(this.f79769b.f79781e, iArr)) {
            return;
        }
        this.f79769b.f79781e = iArr;
        this.f79768a.b().h();
        invalidate();
    }

    public void s(@u0 int i10) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79769b;
        if (loadingIndicatorSpec.f79778b != i10) {
            loadingIndicatorSpec.f79778b = i10;
            requestLayout();
            invalidate();
        }
    }

    public void t() {
        if (this.f79770c <= 0) {
            this.f79773f.run();
        } else {
            removeCallbacks(this.f79773f);
            postDelayed(this.f79773f, this.f79770c);
        }
    }

    boolean u() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && m();
    }

    public LoadingIndicator(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104429b8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingIndicator(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10) {
        int i11 = f79766h;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79772e = -1L;
        this.f79773f = new a();
        this.f79774g = new b();
        Context context2 = getContext();
        com.google.android.material.loadingindicator.b bVarA = com.google.android.material.loadingindicator.b.a(context2, new LoadingIndicatorSpec(context2, attributeSet, i10));
        this.f79768a = bVarA;
        bVarA.setCallback(this);
        this.f79769b = bVarA.c().f79809a;
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.f106382d5, i10, i11, new int[0]);
        this.f79770c = typedArrayK.getInt(a.o.f106488k5, -1);
        this.f79771d = Math.min(typedArrayK.getInt(a.o.f106473j5, -1), 1000);
        typedArrayK.recycle();
        bVarA.f79799a = new com.google.android.material.progressindicator.a();
    }
}