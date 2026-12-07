package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.q0;
import q.a;

/* JADX INFO: compiled from: RoundRectDrawableWithShadow.java */
/* JADX INFO: loaded from: classes.dex */
class g extends Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double f5866q = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f5867r = 1.5f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static a f5868s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5869a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f5871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f5872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f5873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Path f5875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5878j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f5879k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f5882n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5880l = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5883o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5884p = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f5870b = new Paint(5);

    /* JADX INFO: compiled from: RoundRectDrawableWithShadow.java */
    interface a {
        void a(Canvas canvas, RectF rectF, float f10, Paint paint);
    }

    g(Resources resources, ColorStateList colorStateList, float f10, float f11, float f12) {
        this.f5881m = resources.getColor(a.b.f118176d);
        this.f5882n = resources.getColor(a.b.f118175c);
        this.f5869a = resources.getDimensionPixelSize(a.c.f118177a);
        n(colorStateList);
        Paint paint = new Paint(5);
        this.f5871c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5874f = (int) (f10 + 0.5f);
        this.f5873e = new RectF();
        Paint paint2 = new Paint(this.f5871c);
        this.f5872d = paint2;
        paint2.setAntiAlias(false);
        s(f11, f12);
    }

    private void a(Rect rect) {
        float f10 = this.f5876h;
        float f11 = f5867r * f10;
        this.f5873e.set(rect.left + f10, rect.top + f11, rect.right - f10, rect.bottom - f11);
        b();
    }

    private void b() {
        float f10 = this.f5874f;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        RectF rectF2 = new RectF(rectF);
        float f11 = this.f5877i;
        rectF2.inset(-f11, -f11);
        Path path = this.f5875g;
        if (path == null) {
            this.f5875g = new Path();
        } else {
            path.reset();
        }
        this.f5875g.setFillType(Path.FillType.EVEN_ODD);
        this.f5875g.moveTo(-this.f5874f, 0.0f);
        this.f5875g.rLineTo(-this.f5877i, 0.0f);
        this.f5875g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f5875g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f5875g.close();
        float f12 = this.f5874f;
        float f13 = f12 / (this.f5877i + f12);
        Paint paint = this.f5871c;
        float f14 = this.f5874f + this.f5877i;
        int i10 = this.f5881m;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f14, new int[]{i10, i10, this.f5882n}, new float[]{0.0f, f13, 1.0f}, tileMode));
        Paint paint2 = this.f5872d;
        float f15 = this.f5874f;
        float f16 = this.f5877i;
        float f17 = (-f15) + f16;
        float f18 = (-f15) - f16;
        int i11 = this.f5881m;
        paint2.setShader(new LinearGradient(0.0f, f17, 0.0f, f18, new int[]{i11, i11, this.f5882n}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.f5872d.setAntiAlias(false);
    }

    static float c(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10;
        }
        return (float) (((1.0d - f5866q) * ((double) f11)) + ((double) f10));
    }

    static float d(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10 * f5867r;
        }
        return (float) (((1.0d - f5866q) * ((double) f11)) + ((double) (f10 * f5867r)));
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        float f10 = this.f5874f;
        float f11 = (-f10) - this.f5877i;
        float f12 = (this.f5878j / 2.0f) + f10 + this.f5869a;
        float f13 = 2.0f * f12;
        boolean z10 = this.f5873e.width() - f13 > 0.0f;
        boolean z11 = this.f5873e.height() - f13 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.f5873e;
        canvas.translate(rectF.left + f12, rectF.top + f12);
        canvas.drawPath(this.f5875g, this.f5871c);
        if (z10) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, f11, this.f5873e.width() - f13, -this.f5874f, this.f5872d);
        } else {
            canvas2 = canvas;
        }
        canvas2.restoreToCount(iSave);
        int iSave2 = canvas2.save();
        RectF rectF2 = this.f5873e;
        canvas2.translate(rectF2.right - f12, rectF2.bottom - f12);
        canvas2.rotate(180.0f);
        canvas2.drawPath(this.f5875g, this.f5871c);
        if (z10) {
            canvas2.drawRect(0.0f, f11, this.f5873e.width() - f13, (-this.f5874f) + this.f5877i, this.f5872d);
        }
        canvas2.restoreToCount(iSave2);
        int iSave3 = canvas2.save();
        RectF rectF3 = this.f5873e;
        canvas2.translate(rectF3.left + f12, rectF3.bottom - f12);
        canvas2.rotate(270.0f);
        canvas2.drawPath(this.f5875g, this.f5871c);
        if (z11) {
            canvas2.drawRect(0.0f, f11, this.f5873e.height() - f13, -this.f5874f, this.f5872d);
        }
        canvas2.restoreToCount(iSave3);
        int iSave4 = canvas2.save();
        RectF rectF4 = this.f5873e;
        canvas2.translate(rectF4.right - f12, rectF4.top + f12);
        canvas2.rotate(90.0f);
        canvas2.drawPath(this.f5875g, this.f5871c);
        if (z11) {
            canvas2.drawRect(0.0f, f11, this.f5873e.height() - f13, -this.f5874f, this.f5872d);
        }
        canvas2.restoreToCount(iSave4);
    }

    private void n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f5879k = colorStateList;
        this.f5870b.setColor(colorStateList.getColorForState(getState(), this.f5879k.getDefaultColor()));
    }

    private void s(float f10, float f11) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f10 + ". Must be >= 0");
        }
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f11 + ". Must be >= 0");
        }
        float fT = t(f10);
        float fT2 = t(f11);
        if (fT > fT2) {
            if (!this.f5884p) {
                this.f5884p = true;
            }
            fT = fT2;
        }
        if (this.f5878j == fT && this.f5876h == fT2) {
            return;
        }
        this.f5878j = fT;
        this.f5876h = fT2;
        this.f5877i = (int) ((fT * f5867r) + this.f5869a + 0.5f);
        this.f5880l = true;
        invalidateSelf();
    }

    private int t(float f10) {
        int i10 = (int) (f10 + 0.5f);
        return i10 % 2 == 1 ? i10 - 1 : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f5880l) {
            a(getBounds());
            this.f5880l = false;
        }
        canvas.translate(0.0f, this.f5878j / 2.0f);
        e(canvas);
        canvas.translate(0.0f, (-this.f5878j) / 2.0f);
        f5868s.a(canvas, this.f5873e, this.f5874f, this.f5870b);
    }

    ColorStateList f() {
        return this.f5879k;
    }

    float g() {
        return this.f5874f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(d(this.f5876h, this.f5874f, this.f5883o));
        int iCeil2 = (int) Math.ceil(c(this.f5876h, this.f5874f, this.f5883o));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    void h(Rect rect) {
        getPadding(rect);
    }

    float i() {
        return this.f5876h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f5879k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    float j() {
        float f10 = this.f5876h;
        return (((this.f5876h * f5867r) + this.f5869a) * 2.0f) + (Math.max(f10, ((f10 * f5867r) / 2.0f) + this.f5874f + this.f5869a) * 2.0f);
    }

    float k() {
        float f10 = this.f5876h;
        return ((this.f5876h + this.f5869a) * 2.0f) + (Math.max(f10, (f10 / 2.0f) + this.f5874f + this.f5869a) * 2.0f);
    }

    float l() {
        return this.f5878j;
    }

    void m(boolean z10) {
        this.f5883o = z10;
        invalidateSelf();
    }

    void o(@q0 ColorStateList colorStateList) {
        n(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f5880l = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f5879k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f5870b.getColor() == colorForState) {
            return false;
        }
        this.f5870b.setColor(colorForState);
        this.f5880l = true;
        invalidateSelf();
        return true;
    }

    void p(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f10 + ". Must be >= 0");
        }
        float f11 = (int) (f10 + 0.5f);
        if (this.f5874f == f11) {
            return;
        }
        this.f5874f = f11;
        this.f5880l = true;
        invalidateSelf();
    }

    void q(float f10) {
        s(this.f5878j, f10);
    }

    void r(float f10) {
        s(f10, this.f5876h);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f5870b.setAlpha(i10);
        this.f5871c.setAlpha(i10);
        this.f5872d.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5870b.setColorFilter(colorFilter);
    }
}