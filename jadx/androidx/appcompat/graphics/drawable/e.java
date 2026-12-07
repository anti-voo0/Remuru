package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.x;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: DrawerArrowDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1903m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1904n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1905o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1906p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f1907q = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f1908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f1909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f1914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1919l;

    /* JADX INFO: compiled from: DrawerArrowDrawable.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public e(Context context) {
        Paint paint = new Paint();
        this.f1908a = paint;
        this.f1914g = new Path();
        this.f1916i = false;
        this.f1919l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, a.m.C3, a.b.f95590o1, a.l.f96070v1);
        p(typedArrayObtainStyledAttributes.getColor(a.m.G3, 0));
        o(typedArrayObtainStyledAttributes.getDimension(a.m.K3, 0.0f));
        t(typedArrayObtainStyledAttributes.getBoolean(a.m.J3, true));
        r(Math.round(typedArrayObtainStyledAttributes.getDimension(a.m.I3, 0.0f)));
        this.f1915h = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.H3, 0);
        this.f1910c = Math.round(typedArrayObtainStyledAttributes.getDimension(a.m.F3, 0.0f));
        this.f1909b = Math.round(typedArrayObtainStyledAttributes.getDimension(a.m.D3, 0.0f));
        this.f1911d = typedArrayObtainStyledAttributes.getDimension(a.m.E3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static float k(float f10, float f11, float f12) {
        return d.a(f11, f10, f12, f10);
    }

    public float a() {
        return this.f1909b;
    }

    public float b() {
        return this.f1911d;
    }

    public float c() {
        return this.f1910c;
    }

    public float d() {
        return this.f1908a.getStrokeWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f1919l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? getLayoutDirection() == 0 : getLayoutDirection() == 1))) {
            z10 = true;
        }
        float f10 = this.f1909b;
        float fK = k(this.f1910c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f1917j);
        float fK2 = k(this.f1910c, this.f1911d, this.f1917j);
        float fRound = Math.round(k(0.0f, this.f1918k, this.f1917j));
        float fK3 = k(0.0f, f1907q, this.f1917j);
        float fK4 = k(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f1917j);
        double d10 = fK;
        double d11 = fK3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(Math.sin(d11) * d10);
        this.f1914g.rewind();
        float fK5 = k(this.f1908a.getStrokeWidth() + this.f1912e, -this.f1918k, this.f1917j);
        float f11 = (-fK2) / 2.0f;
        this.f1914g.moveTo(f11 + fRound, 0.0f);
        this.f1914g.rLineTo(fK2 - (fRound * 2.0f), 0.0f);
        this.f1914g.moveTo(f11, fK5);
        this.f1914g.rLineTo(fRound2, fRound3);
        this.f1914g.moveTo(f11, -fK5);
        this.f1914g.rLineTo(fRound2, -fRound3);
        this.f1914g.close();
        canvas.save();
        float strokeWidth = this.f1908a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + this.f1912e + ((((int) (fHeight - (r5 * 2.0f))) / 4) * 2));
        if (this.f1913f) {
            canvas.rotate(fK4 * (this.f1916i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f1914g, this.f1908a);
        canvas.restore();
    }

    @l
    public int e() {
        return this.f1908a.getColor();
    }

    public int f() {
        return this.f1919l;
    }

    public float g() {
        return this.f1912e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1915h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1915h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint h() {
        return this.f1908a;
    }

    @x(from = 0.0d, to = 1.0d)
    public float i() {
        return this.f1917j;
    }

    public boolean j() {
        return this.f1913f;
    }

    public void l(float f10) {
        if (this.f1909b != f10) {
            this.f1909b = f10;
            invalidateSelf();
        }
    }

    public void m(float f10) {
        if (this.f1911d != f10) {
            this.f1911d = f10;
            invalidateSelf();
        }
    }

    public void n(float f10) {
        if (this.f1910c != f10) {
            this.f1910c = f10;
            invalidateSelf();
        }
    }

    public void o(float f10) {
        if (this.f1908a.getStrokeWidth() != f10) {
            this.f1908a.setStrokeWidth(f10);
            this.f1918k = (float) (Math.cos(f1907q) * ((double) (f10 / 2.0f)));
            invalidateSelf();
        }
    }

    public void p(@l int i10) {
        if (i10 != this.f1908a.getColor()) {
            this.f1908a.setColor(i10);
            invalidateSelf();
        }
    }

    public void q(int i10) {
        if (i10 != this.f1919l) {
            this.f1919l = i10;
            invalidateSelf();
        }
    }

    public void r(float f10) {
        if (f10 != this.f1912e) {
            this.f1912e = f10;
            invalidateSelf();
        }
    }

    public void s(@x(from = 0.0d, to = 1.0d) float f10) {
        if (this.f1917j != f10) {
            this.f1917j = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f1908a.getAlpha()) {
            this.f1908a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1908a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void t(boolean z10) {
        if (this.f1913f != z10) {
            this.f1913f = z10;
            invalidateSelf();
        }
    }

    public void u(boolean z10) {
        if (this.f1916i != z10) {
            this.f1916i = z10;
            invalidateSelf();
        }
    }
}