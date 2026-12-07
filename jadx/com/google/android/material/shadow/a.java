package com.google.android.material.shadow;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.compose.animation.r2;
import androidx.core.content.e;
import k5.a;

/* JADX INFO: compiled from: ShadowDrawableWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class a extends androidx.appcompat.graphics.drawable.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final double f80444r = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final float f80445s = 1.5f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final float f80446t = 0.25f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final float f80447u = 0.5f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final float f80448v = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final Paint f80449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final Paint f80450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    final RectF f80451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f80452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Path f80453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f80454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f80455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f80456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f80457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f80458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f80459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f80460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f80461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f80463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f80464q;

    public a(Context context, Drawable drawable, float f10, float f11, float f12) {
        super(drawable);
        this.f80458k = true;
        this.f80462o = true;
        this.f80464q = false;
        this.f80459l = e.getColor(context, a.e.F);
        this.f80460m = e.getColor(context, a.e.E);
        this.f80461n = e.getColor(context, a.e.D);
        Paint paint = new Paint(5);
        this.f80449b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f80452e = Math.round(f10);
        this.f80451d = new RectF();
        Paint paint2 = new Paint(paint);
        this.f80450c = paint2;
        paint2.setAntiAlias(false);
        r(f11, f12);
    }

    private void c(@o0 Rect rect) {
        float f10 = this.f80455h;
        float f11 = f80445s * f10;
        this.f80451d.set(rect.left + f10, rect.top + f11, rect.right - f10, rect.bottom - f11);
        Drawable drawableA = a();
        RectF rectF = this.f80451d;
        drawableA.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        d();
    }

    private void d() {
        float f10 = this.f80452e;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        RectF rectF2 = new RectF(rectF);
        float f11 = this.f80456i;
        rectF2.inset(-f11, -f11);
        Path path = this.f80453f;
        if (path == null) {
            this.f80453f = new Path();
        } else {
            path.reset();
        }
        this.f80453f.setFillType(Path.FillType.EVEN_ODD);
        this.f80453f.moveTo(-this.f80452e, 0.0f);
        this.f80453f.rLineTo(-this.f80456i, 0.0f);
        this.f80453f.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f80453f.arcTo(rectF, 270.0f, -90.0f, false);
        this.f80453f.close();
        float f12 = -rectF2.top;
        if (f12 > 0.0f) {
            float f13 = this.f80452e / f12;
            this.f80449b.setShader(new RadialGradient(0.0f, 0.0f, f12, new int[]{0, this.f80459l, this.f80460m, this.f80461n}, new float[]{0.0f, f13, r2.a(1.0f, f13, 2.0f, f13), 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f80450c.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f80459l, this.f80460m, this.f80461n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f80450c.setAntiAlias(false);
    }

    public static float e(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10;
        }
        return (float) (((1.0d - f80444r) * ((double) f11)) + ((double) f10));
    }

    public static float f(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10 * f80445s;
        }
        return (float) (((1.0d - f80444r) * ((double) f11)) + ((double) (f10 * f80445s)));
    }

    private void g(@o0 Canvas canvas) {
        float f10;
        int i10;
        int iSave = canvas.save();
        canvas.rotate(this.f80463p, this.f80451d.centerX(), this.f80451d.centerY());
        float f11 = this.f80452e;
        float f12 = (-f11) - this.f80456i;
        float f13 = f11 * 2.0f;
        boolean z10 = this.f80451d.width() - f13 > 0.0f;
        boolean z11 = this.f80451d.height() - f13 > 0.0f;
        float f14 = this.f80457j;
        float f15 = f11 / ((f14 - (0.5f * f14)) + f11);
        float f16 = f11 / ((f14 - (f80446t * f14)) + f11);
        float f17 = f11 / ((f14 - (f14 * 1.0f)) + f11);
        int iSave2 = canvas.save();
        RectF rectF = this.f80451d;
        canvas.translate(rectF.left + f11, rectF.top + f11);
        canvas.scale(f15, f16);
        canvas.drawPath(this.f80453f, this.f80449b);
        if (z10) {
            canvas.scale(1.0f / f15, 1.0f);
            f10 = 1.0f;
            i10 = iSave2;
            canvas.drawRect(0.0f, f12, this.f80451d.width() - f13, -this.f80452e, this.f80450c);
        } else {
            f10 = 1.0f;
            i10 = iSave2;
        }
        canvas.restoreToCount(i10);
        int iSave3 = canvas.save();
        RectF rectF2 = this.f80451d;
        canvas.translate(rectF2.right - f11, rectF2.bottom - f11);
        canvas.scale(f15, f17);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f80453f, this.f80449b);
        if (z10) {
            canvas.scale(f10 / f15, f10);
            canvas.drawRect(0.0f, f12, this.f80451d.width() - f13, this.f80456i + (-this.f80452e), this.f80450c);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF3 = this.f80451d;
        canvas.translate(rectF3.left + f11, rectF3.bottom - f11);
        canvas.scale(f15, f17);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f80453f, this.f80449b);
        if (z11) {
            canvas.scale(1.0f / f17, 1.0f);
            canvas.drawRect(0.0f, f12, this.f80451d.height() - f13, -this.f80452e, this.f80450c);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        RectF rectF4 = this.f80451d;
        canvas.translate(rectF4.right - f11, rectF4.top + f11);
        canvas.scale(f15, f16);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f80453f, this.f80449b);
        if (z11) {
            canvas.scale(1.0f / f16, 1.0f);
            canvas.drawRect(0.0f, f12, this.f80451d.height() - f13, -this.f80452e, this.f80450c);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
    }

    private static int s(float f10) {
        int iRound = Math.round(f10);
        return iRound % 2 == 1 ? iRound - 1 : iRound;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        if (this.f80458k) {
            c(getBounds());
            this.f80458k = false;
        }
        g(canvas);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public boolean getPadding(@o0 Rect rect) {
        int iCeil = (int) Math.ceil(f(this.f80455h, this.f80452e, this.f80462o));
        int iCeil2 = (int) Math.ceil(e(this.f80455h, this.f80452e, this.f80462o));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    public float h() {
        return this.f80452e;
    }

    public float i() {
        return this.f80455h;
    }

    public float j() {
        float f10 = this.f80455h;
        return (this.f80455h * f80445s * 2.0f) + (Math.max(f10, ((f10 * f80445s) / 2.0f) + this.f80452e) * 2.0f);
    }

    public float k() {
        float f10 = this.f80455h;
        return (this.f80455h * 2.0f) + (Math.max(f10, (f10 / 2.0f) + this.f80452e) * 2.0f);
    }

    public float l() {
        return this.f80457j;
    }

    public void m(boolean z10) {
        this.f80462o = z10;
        invalidateSelf();
    }

    public void n(float f10) {
        float fRound = Math.round(f10);
        if (this.f80452e == fRound) {
            return;
        }
        this.f80452e = fRound;
        this.f80458k = true;
        invalidateSelf();
    }

    public void o(float f10) {
        r(this.f80457j, f10);
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f80458k = true;
    }

    public final void p(float f10) {
        if (this.f80463p != f10) {
            this.f80463p = f10;
            invalidateSelf();
        }
    }

    public void q(float f10) {
        r(f10, this.f80455h);
    }

    public void r(float f10, float f11) {
        if (f10 < 0.0f || f11 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float fS = s(f10);
        float fS2 = s(f11);
        if (fS > fS2) {
            if (!this.f80464q) {
                this.f80464q = true;
            }
            fS = fS2;
        }
        if (this.f80457j == fS && this.f80455h == fS2) {
            return;
        }
        this.f80457j = fS;
        this.f80455h = fS2;
        this.f80456i = Math.round(fS * f80445s);
        this.f80454g = fS2;
        this.f80458k = true;
        invalidateSelf();
    }

    @Override // androidx.appcompat.graphics.drawable.c, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        super.setAlpha(i10);
        this.f80449b.setAlpha(i10);
        this.f80450c.setAlpha(i10);
    }
}