package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: RoundRectDrawable.java */
/* JADX INFO: loaded from: classes.dex */
@x0(21)
class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5855a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f5857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f5858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5859e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f5862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f5863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f5864j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5860f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5861g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f5865k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f5856b = new Paint(5);

    f(ColorStateList colorStateList, float f10) {
        this.f5855a = f10;
        e(colorStateList);
        this.f5857c = new RectF();
        this.f5858d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f5862h = colorStateList;
        this.f5856b.setColor(colorStateList.getColorForState(getState(), this.f5862h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f5857c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f5858d.set(rect);
        if (this.f5860f) {
            this.f5858d.inset((int) Math.ceil(g.c(this.f5859e, this.f5855a, this.f5861g)), (int) Math.ceil(g.d(this.f5859e, this.f5855a, this.f5861g)));
            this.f5857c.set(this.f5858d);
        }
    }

    public ColorStateList b() {
        return this.f5862h;
    }

    float c() {
        return this.f5859e;
    }

    public float d() {
        return this.f5855a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f5856b;
        if (this.f5863i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f5863i);
            z10 = true;
        }
        RectF rectF = this.f5857c;
        float f10 = this.f5855a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(@q0 ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f5859e && this.f5860f == z10 && this.f5861g == z11) {
            return;
        }
        this.f5859e = f10;
        this.f5860f = z10;
        this.f5861g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f5858d, this.f5855a);
    }

    void h(float f10) {
        if (f10 == this.f5855a) {
            return;
        }
        this.f5855a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f5864j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f5862h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f5862h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f5856b.getColor();
        if (z10) {
            this.f5856b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f5864j;
        if (colorStateList2 == null || (mode = this.f5865k) == null) {
            return z10;
        }
        this.f5863i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f5856b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5856b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f5864j = colorStateList;
        this.f5863i = a(colorStateList, this.f5865k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f5865k = mode;
        this.f5863i = a(this.f5864j, mode);
        invalidateSelf();
    }
}