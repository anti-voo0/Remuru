package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: RoundedBitmapDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends Drawable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f42948n = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Bitmap f42949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42950b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitmapShader f42953e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f42955g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f42959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f42960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f42961m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42951c = w.f117665f2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f42952d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f42954f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f42956h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f42957i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f42958j = true;

    g(Resources resources, Bitmap bitmap) {
        this.f42950b = 160;
        if (resources != null) {
            this.f42950b = resources.getDisplayMetrics().densityDpi;
        }
        this.f42949a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f42953e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f42961m = -1;
            this.f42960l = -1;
            this.f42953e = null;
        }
    }

    private void a() {
        this.f42960l = this.f42949a.getScaledWidth(this.f42950b);
        this.f42961m = this.f42949a.getScaledHeight(this.f42950b);
    }

    private static boolean j(float f10) {
        return f10 > 0.05f;
    }

    private void s() {
        this.f42955g = Math.min(this.f42961m, this.f42960l) / 2;
    }

    public final Bitmap b() {
        return this.f42949a;
    }

    public float c() {
        return this.f42955g;
    }

    public int d() {
        return this.f42951c;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f42949a;
        if (bitmap == null) {
            return;
        }
        t();
        if (this.f42952d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f42956h, this.f42952d);
            return;
        }
        RectF rectF = this.f42957i;
        float f10 = this.f42955g;
        canvas.drawRoundRect(rectF, f10, f10, this.f42952d);
    }

    public final Paint e() {
        return this.f42952d;
    }

    void f(int i10, int i11, int i12, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public boolean g() {
        return this.f42952d.isAntiAlias();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f42952d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f42952d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f42961m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f42960l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f42951c != 119 || this.f42959k || (bitmap = this.f42949a) == null || bitmap.hasAlpha() || this.f42952d.getAlpha() < 255 || j(this.f42955g)) ? -3 : -1;
    }

    public boolean h() {
        throw new UnsupportedOperationException();
    }

    public boolean i() {
        return this.f42959k;
    }

    public void k(boolean z10) {
        this.f42952d.setAntiAlias(z10);
        invalidateSelf();
    }

    public void l(boolean z10) {
        this.f42959k = z10;
        this.f42958j = true;
        if (!z10) {
            m(0.0f);
            return;
        }
        s();
        this.f42952d.setShader(this.f42953e);
        invalidateSelf();
    }

    public void m(float f10) {
        if (this.f42955g == f10) {
            return;
        }
        this.f42959k = false;
        if (j(f10)) {
            this.f42952d.setShader(this.f42953e);
        } else {
            this.f42952d.setShader(null);
        }
        this.f42955g = f10;
        invalidateSelf();
    }

    public void n(int i10) {
        if (this.f42951c != i10) {
            this.f42951c = i10;
            this.f42958j = true;
            invalidateSelf();
        }
    }

    public void o(boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f42959k) {
            s();
        }
        this.f42958j = true;
    }

    public void p(int i10) {
        if (this.f42950b != i10) {
            if (i10 == 0) {
                i10 = 160;
            }
            this.f42950b = i10;
            if (this.f42949a != null) {
                a();
            }
            invalidateSelf();
        }
    }

    public void q(Canvas canvas) {
        p(canvas.getDensity());
    }

    public void r(DisplayMetrics displayMetrics) {
        p(displayMetrics.densityDpi);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f42952d.getAlpha()) {
            this.f42952d.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f42952d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f42952d.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f42952d.setFilterBitmap(z10);
        invalidateSelf();
    }

    void t() {
        g gVar;
        if (this.f42958j) {
            if (this.f42959k) {
                int iMin = Math.min(this.f42960l, this.f42961m);
                gVar = this;
                gVar.f(this.f42951c, iMin, iMin, getBounds(), this.f42956h);
                int iMin2 = Math.min(gVar.f42956h.width(), gVar.f42956h.height());
                gVar.f42956h.inset(Math.max(0, (gVar.f42956h.width() - iMin2) / 2), Math.max(0, (gVar.f42956h.height() - iMin2) / 2));
                gVar.f42955g = iMin2 * 0.5f;
            } else {
                gVar = this;
                gVar.f(gVar.f42951c, gVar.f42960l, gVar.f42961m, getBounds(), gVar.f42956h);
            }
            gVar.f42957i.set(gVar.f42956h);
            if (gVar.f42953e != null) {
                Matrix matrix = gVar.f42954f;
                RectF rectF = gVar.f42957i;
                matrix.setTranslate(rectF.left, rectF.top);
                gVar.f42954f.preScale(gVar.f42957i.width() / gVar.f42949a.getWidth(), gVar.f42957i.height() / gVar.f42949a.getHeight());
                gVar.f42953e.setLocalMatrix(gVar.f42954f);
                gVar.f42952d.setShader(gVar.f42953e);
            }
            gVar.f42958j = false;
        }
    }
}