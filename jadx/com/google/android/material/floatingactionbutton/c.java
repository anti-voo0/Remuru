package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.core.graphics.h;
import com.google.android.material.shape.s;

/* JADX INFO: compiled from: BorderDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
class c extends Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f79340q = 1.3333f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Paint f79342b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @r
    float f79348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private int f79349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private int f79350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private int f79351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @l
    private int f79352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    private int f79353m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.material.shape.r f79355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private ColorStateList f79356p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f79341a = s.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f79343c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f79344d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f79345e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f79346f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f79347g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f79354n = true;

    /* JADX INFO: compiled from: BorderDrawable.java */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return c.this;
        }
    }

    c(com.google.android.material.shape.r rVar) {
        this.f79355o = rVar;
        Paint paint = new Paint(1);
        this.f79342b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @o0
    private Shader a() {
        copyBounds(this.f79344d);
        float fHeight = this.f79348h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{h.v(this.f79349i, this.f79353m), h.v(this.f79350j, this.f79353m), h.v(h.D(this.f79350j, 0), this.f79353m), h.v(h.D(this.f79352l, 0), this.f79353m), h.v(this.f79352l, this.f79353m), h.v(this.f79351k, this.f79353m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @o0
    protected RectF b() {
        this.f79346f.set(getBounds());
        return this.f79346f;
    }

    public com.google.android.material.shape.r c() {
        return this.f79355o;
    }

    void d(@q0 ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f79353m = colorStateList.getColorForState(getState(), this.f79353m);
        }
        this.f79356p = colorStateList;
        this.f79354n = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        if (this.f79354n) {
            this.f79342b.setShader(a());
            this.f79354n = false;
        }
        float strokeWidth = this.f79342b.getStrokeWidth() / 2.0f;
        copyBounds(this.f79344d);
        this.f79345e.set(this.f79344d);
        float fMin = Math.min(this.f79355o.A().a(b()), this.f79345e.width() / 2.0f);
        if (this.f79355o.E(b())) {
            this.f79345e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f79345e, fMin, fMin, this.f79342b);
        }
    }

    public void e(@r float f10) {
        if (this.f79348h != f10) {
            this.f79348h = f10;
            this.f79342b.setStrokeWidth(f10 * f79340q);
            this.f79354n = true;
            invalidateSelf();
        }
    }

    void f(@l int i10, @l int i11, @l int i12, @l int i13) {
        this.f79349i = i10;
        this.f79350j = i11;
        this.f79351k = i12;
        this.f79352l = i13;
    }

    public void g(com.google.android.material.shape.r rVar) {
        this.f79355o = rVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        return this.f79347g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f79348h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@o0 Outline outline) {
        if (this.f79355o.E(b())) {
            outline.setRoundRect(getBounds(), this.f79355o.A().a(b()));
        } else {
            copyBounds(this.f79344d);
            this.f79345e.set(this.f79344d);
            this.f79341a.d(this.f79355o, 1.0f, this.f79345e, this.f79343c);
            com.google.android.material.drawable.d.l(outline, this.f79343c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@o0 Rect rect) {
        if (!this.f79355o.E(b())) {
            return true;
        }
        int iRound = Math.round(this.f79348h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f79356p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f79354n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f79356p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f79353m)) != this.f79353m) {
            this.f79354n = true;
            this.f79353m = colorForState;
        }
        if (this.f79354n) {
            invalidateSelf();
        }
        return this.f79354n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@g0(from = 0, to = 255) int i10) {
        this.f79342b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f79342b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}