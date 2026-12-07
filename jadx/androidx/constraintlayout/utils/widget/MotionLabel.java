package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.motion.widget.e;
import androidx.constraintlayout.widget.h;
import androidx.core.view.f0;
import d.a;
import java.util.Objects;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes2.dex */
public class MotionLabel extends View implements e {
    static final String B2 = "MotionLabel";
    private static final int C2 = 1;
    private static final int D2 = 2;
    private static final int E2 = 3;
    private float A;
    float A2;
    private float B;
    private float C;
    private Drawable D;
    Matrix E;
    private Bitmap F;
    private BitmapShader G;
    private Matrix H;
    private float I;
    private float L;
    private float M;
    private float Q;
    Rect Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextPaint f40832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Path f40833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f40837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f40838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ViewOutlineProvider f40839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    RectF f40840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f40841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f40842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f40844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f40845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f40846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f40847p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    Paint f40848p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f40849p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    Paint f40850p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f40851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40853s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f40854t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40855u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f40856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Layout f40857w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    float f40858w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40859x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    float f40860x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40861y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    float f40862y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f40863z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    float f40864z2;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), (Math.min(r3, r4) * MotionLabel.this.f40837f) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f40838g);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.f40832a = new TextPaint();
        this.f40833b = new Path();
        this.f40834c = 65535;
        this.f40835d = 65535;
        this.f40836e = false;
        this.f40837f = 0.0f;
        this.f40838g = Float.NaN;
        this.f40841j = 48.0f;
        this.f40842k = Float.NaN;
        this.f40845n = 0.0f;
        this.f40846o = "Hello World";
        this.f40847p = true;
        this.f40851q = new Rect();
        this.f40852r = 1;
        this.f40853s = 1;
        this.f40854t = 1;
        this.f40855u = 1;
        this.f40859x = 8388659;
        this.f40861y = 0;
        this.f40863z = false;
        this.I = Float.NaN;
        this.L = Float.NaN;
        this.M = 0.0f;
        this.Q = 0.0f;
        this.f40848p0 = new Paint();
        this.f40849p1 = 0;
        this.f40860x2 = Float.NaN;
        this.f40862y2 = Float.NaN;
        this.f40864z2 = Float.NaN;
        this.A2 = Float.NaN;
        v(context, null);
    }

    private void O(String str, int i10, int i11) {
        Typeface typefaceCreate;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i11);
            if (typefaceCreate != null) {
                N(typefaceCreate);
                return;
            }
        } else {
            typefaceCreate = null;
        }
        if (i10 == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i10 == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i10 == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i11 <= 0) {
            this.f40832a.setFakeBoldText(false);
            this.f40832a.setTextSkewX(0.0f);
            N(typefaceCreate);
        } else {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typefaceCreate, i11);
            N(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            this.f40832a.setFakeBoldText((i12 & 1) != 0);
            this.f40832a.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    private void P(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.J0, typedValue, true);
        TextPaint textPaint = this.f40832a;
        int i10 = typedValue.data;
        this.f40834c = i10;
        textPaint.setColor(i10);
    }

    private void R() {
        if (this.D != null) {
            this.H = new Matrix();
            int intrinsicWidth = this.D.getIntrinsicWidth();
            int intrinsicHeight = this.D.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.L) ? 128 : (int) this.L;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.I) ? 128 : (int) this.I;
            }
            if (this.f40849p1 != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.F = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.F);
            this.D.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.D.setFilterBitmap(true);
            this.D.draw(canvas);
            if (this.f40849p1 != 0) {
                this.F = e(this.F, 4);
            }
            Bitmap bitmap = this.F;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.G = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    private void S() {
        float f10 = Float.isNaN(this.f40860x2) ? 0.0f : this.f40860x2;
        float f11 = Float.isNaN(this.f40862y2) ? 0.0f : this.f40862y2;
        float f12 = Float.isNaN(this.f40864z2) ? 1.0f : this.f40864z2;
        float f13 = Float.isNaN(this.A2) ? 0.0f : this.A2;
        this.H.reset();
        float width = this.F.getWidth();
        float height = this.F.getHeight();
        float f14 = Float.isNaN(this.L) ? this.B : this.L;
        float f15 = Float.isNaN(this.I) ? this.C : this.I;
        float f16 = f12 * (width * f15 < height * f14 ? f14 / width : f15 / height);
        this.H.postScale(f16, f16);
        float f17 = width * f16;
        float f18 = f14 - f17;
        float f19 = f16 * height;
        float f20 = f15 - f19;
        if (!Float.isNaN(this.I)) {
            f20 = this.I / 2.0f;
        }
        if (!Float.isNaN(this.L)) {
            f18 = this.L / 2.0f;
        }
        this.H.postTranslate((((f10 * f18) + f14) - f17) * 0.5f, (((f11 * f20) + f15) - f19) * 0.5f);
        this.H.postRotate(f13, f14 / 2.0f, f15 / 2.0f);
        this.G.setLocalMatrix(this.H);
    }

    private void d(float f10, float f11, float f12, float f13) {
        if (this.H == null) {
            return;
        }
        this.B = f12 - f10;
        this.C = f13 - f11;
        S();
    }

    private float g() {
        float f10 = Float.isNaN(this.f40842k) ? 1.0f : this.f40841j / this.f40842k;
        TextPaint textPaint = this.f40832a;
        String str = this.f40846o;
        return ((this.M + 1.0f) * ((((Float.isNaN(this.B) ? getMeasuredWidth() : this.B) - getPaddingLeft()) - getPaddingRight()) - (textPaint.measureText(str, 0, str.length()) * f10))) / 2.0f;
    }

    private float u() {
        float f10 = Float.isNaN(this.f40842k) ? 1.0f : this.f40841j / this.f40842k;
        Paint.FontMetrics fontMetrics = this.f40832a.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.C) ? getMeasuredHeight() : this.C) - getPaddingTop()) - getPaddingBottom();
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        return (((1.0f - this.Q) * (measuredHeight - ((f11 - f12) * f10))) / 2.0f) - (f10 * f12);
    }

    private void v(Context context, AttributeSet attributeSet) {
        P(context);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.f41690gd);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41780md) {
                    A(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == h.c.f41810od) {
                    this.f40856v = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.f41870sd) {
                    this.f40842k = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f40842k);
                } else if (index == h.c.f41705hd) {
                    this.f40841j = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f40841j);
                } else if (index == h.c.f41735jd) {
                    this.f40843l = typedArrayObtainStyledAttributes.getInt(index, this.f40843l);
                } else if (index == h.c.f41720id) {
                    this.f40844m = typedArrayObtainStyledAttributes.getInt(index, this.f40844m);
                } else if (index == h.c.f41750kd) {
                    this.f40834c = typedArrayObtainStyledAttributes.getColor(index, this.f40834c);
                } else if (index == h.c.f41840qd) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.f40838g);
                    this.f40838g = dimension;
                    x(dimension);
                } else if (index == h.c.f41855rd) {
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f40837f);
                    this.f40837f = f10;
                    y(f10);
                } else if (index == h.c.f41765ld) {
                    w(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == h.c.f41825pd) {
                    this.f40861y = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == h.c.yd) {
                    this.f40835d = typedArrayObtainStyledAttributes.getInt(index, this.f40835d);
                    this.f40836e = true;
                } else if (index == h.c.zd) {
                    this.f40845n = typedArrayObtainStyledAttributes.getDimension(index, this.f40845n);
                    this.f40836e = true;
                } else if (index == h.c.f41885td) {
                    this.D = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.f40836e = true;
                } else if (index == h.c.f41900ud) {
                    this.f40860x2 = typedArrayObtainStyledAttributes.getFloat(index, this.f40860x2);
                } else if (index == h.c.f41915vd) {
                    this.f40862y2 = typedArrayObtainStyledAttributes.getFloat(index, this.f40862y2);
                } else if (index == h.c.Ad) {
                    this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                } else if (index == h.c.Bd) {
                    this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                } else if (index == h.c.f41930wd) {
                    this.A2 = typedArrayObtainStyledAttributes.getFloat(index, this.A2);
                } else if (index == h.c.xd) {
                    this.f40864z2 = typedArrayObtainStyledAttributes.getFloat(index, this.f40864z2);
                } else if (index == h.c.Ed) {
                    this.I = typedArrayObtainStyledAttributes.getDimension(index, this.I);
                } else if (index == h.c.Fd) {
                    this.L = typedArrayObtainStyledAttributes.getDimension(index, this.L);
                } else if (index == h.c.Dd) {
                    this.f40849p1 = typedArrayObtainStyledAttributes.getInt(index, this.f40849p1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        R();
        Q();
    }

    public void A(CharSequence charSequence) {
        this.f40846o = charSequence.toString();
        invalidate();
    }

    public void B(float f10) {
        this.f40860x2 = f10;
        S();
        invalidate();
    }

    public void C(float f10) {
        this.f40862y2 = f10;
        S();
        invalidate();
    }

    public void D(float f10) {
        this.A2 = f10;
        S();
        invalidate();
    }

    public void E(float f10) {
        this.f40864z2 = f10;
        S();
        invalidate();
    }

    public void F(int i10) {
        this.f40834c = i10;
        invalidate();
    }

    public void G(int i10) {
        this.f40835d = i10;
        this.f40836e = true;
        invalidate();
    }

    public void H(float f10) {
        this.f40845n = f10;
        this.f40836e = true;
        if (Float.isNaN(f10)) {
            this.f40845n = 1.0f;
            this.f40836e = false;
        }
        invalidate();
    }

    public void I(float f10) {
        this.M = f10;
        invalidate();
    }

    public void J(float f10) {
        this.Q = f10;
        invalidate();
    }

    public void K(float f10) {
        this.f40841j = f10;
        TextPaint textPaint = this.f40832a;
        if (!Float.isNaN(this.f40842k)) {
            f10 = this.f40842k;
        }
        textPaint.setTextSize(f10);
        f(Float.isNaN(this.f40842k) ? 1.0f : this.f40841j / this.f40842k);
        requestLayout();
        invalidate();
    }

    public void L(float f10) {
        this.I = f10;
        S();
        invalidate();
    }

    public void M(float f10) {
        this.L = f10;
        S();
        invalidate();
    }

    public void N(Typeface typeface) {
        if (Objects.equals(this.f40832a.getTypeface(), typeface)) {
            return;
        }
        this.f40832a.setTypeface(typeface);
        if (this.f40857w != null) {
            this.f40857w = null;
            requestLayout();
            invalidate();
        }
    }

    void Q() {
        this.f40852r = getPaddingLeft();
        this.f40853s = getPaddingRight();
        this.f40854t = getPaddingTop();
        this.f40855u = getPaddingBottom();
        O(this.f40856v, this.f40844m, this.f40843l);
        this.f40832a.setColor(this.f40834c);
        this.f40832a.setStrokeWidth(this.f40845n);
        this.f40832a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f40832a.setFlags(128);
        K(this.f40841j);
        this.f40832a.setAntiAlias(true);
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(float f10, float f11, float f12, float f13) {
        int i10 = (int) (f10 + 0.5f);
        this.A = f10 - i10;
        int i11 = (int) (f12 + 0.5f);
        int i12 = i11 - i10;
        int i13 = (int) (f13 + 0.5f);
        int i14 = (int) (0.5f + f11);
        int i15 = i13 - i14;
        float f14 = f12 - f10;
        this.B = f14;
        float f15 = f13 - f11;
        this.C = f15;
        d(f10, f11, f12, f13);
        if (getMeasuredHeight() == i15 && getMeasuredWidth() == i12) {
            super.layout(i10, i14, i11, i13);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
            super.layout(i10, i14, i11, i13);
        }
        if (this.f40863z) {
            if (this.Q1 == null) {
                this.f40850p2 = new Paint();
                this.Q1 = new Rect();
                this.f40850p2.set(this.f40832a);
                this.f40858w2 = this.f40850p2.getTextSize();
            }
            this.B = f14;
            this.C = f15;
            Paint paint = this.f40850p2;
            String str = this.f40846o;
            paint.getTextBounds(str, 0, str.length(), this.Q1);
            float fHeight = this.Q1.height() * 1.3f;
            float f16 = (f14 - this.f40853s) - this.f40852r;
            float f17 = (f15 - this.f40855u) - this.f40854t;
            float fWidth = this.Q1.width();
            if (fWidth * f17 > fHeight * f16) {
                this.f40832a.setTextSize((this.f40858w2 * f16) / fWidth);
            } else {
                this.f40832a.setTextSize((this.f40858w2 * f17) / fHeight);
            }
            if (this.f40836e || !Float.isNaN(this.f40842k)) {
                f(Float.isNaN(this.f40842k) ? 1.0f : this.f40841j / this.f40842k);
            }
        }
    }

    Bitmap e(Bitmap bitmap, int i10) {
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i11 = 0; i11 < i10 && width >= 32 && height >= 32; i11++) {
            width /= 2;
            height /= 2;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
        }
        return bitmapCreateScaledBitmap;
    }

    void f(float f10) {
        if (this.f40836e || f10 != 1.0f) {
            this.f40833b.reset();
            String str = this.f40846o;
            int length = str.length();
            this.f40832a.getTextBounds(str, 0, length, this.f40851q);
            this.f40832a.getTextPath(str, 0, length, 0.0f, 0.0f, this.f40833b);
            if (f10 != 1.0f) {
                c.f();
                Matrix matrix = new Matrix();
                matrix.postScale(f10, f10);
                this.f40833b.transform(matrix);
            }
            Rect rect = this.f40851q;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f40847p = false;
        }
    }

    public float h() {
        return this.f40838g;
    }

    public float i() {
        return this.f40837f;
    }

    public float j() {
        return this.f40842k;
    }

    public float k() {
        return this.f40860x2;
    }

    public float l() {
        return this.f40862y2;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        boolean zIsNaN = Float.isNaN(this.f40842k);
        float f10 = zIsNaN ? 1.0f : this.f40841j / this.f40842k;
        this.B = i12 - i10;
        this.C = i13 - i11;
        if (this.f40863z) {
            if (this.Q1 == null) {
                this.f40850p2 = new Paint();
                this.Q1 = new Rect();
                this.f40850p2.set(this.f40832a);
                this.f40858w2 = this.f40850p2.getTextSize();
            }
            Paint paint = this.f40850p2;
            String str = this.f40846o;
            paint.getTextBounds(str, 0, str.length(), this.Q1);
            int iWidth = this.Q1.width();
            int iHeight = (int) (this.Q1.height() * 1.3f);
            float f11 = (this.B - this.f40853s) - this.f40852r;
            float f12 = (this.C - this.f40855u) - this.f40854t;
            if (zIsNaN) {
                float f13 = iWidth;
                float f14 = iHeight;
                if (f13 * f12 > f14 * f11) {
                    this.f40832a.setTextSize((this.f40858w2 * f11) / f13);
                } else {
                    this.f40832a.setTextSize((this.f40858w2 * f12) / f14);
                }
            } else {
                float f15 = iWidth;
                float f16 = iHeight;
                f10 = f15 * f12 > f16 * f11 ? f11 / f15 : f12 / f16;
            }
        }
        if (this.f40836e || !zIsNaN) {
            d(i10, i11, i12, i13);
            f(f10);
        }
    }

    public float m() {
        return this.A2;
    }

    public float n() {
        return this.f40864z2;
    }

    public int o() {
        return this.f40835d;
    }

    @Override // android.view.View
    protected void onDraw(@o0 Canvas canvas) {
        float f10 = Float.isNaN(this.f40842k) ? 1.0f : this.f40841j / this.f40842k;
        super.onDraw(canvas);
        if (!this.f40836e && f10 == 1.0f) {
            canvas.drawText(this.f40846o, this.A + this.f40852r + g(), this.f40854t + u(), this.f40832a);
            return;
        }
        if (this.f40847p) {
            f(f10);
        }
        if (this.E == null) {
            this.E = new Matrix();
        }
        if (!this.f40836e) {
            float fG = this.f40852r + g();
            float fU = this.f40854t + u();
            this.E.reset();
            this.E.preTranslate(fG, fU);
            this.f40833b.transform(this.E);
            this.f40832a.setColor(this.f40834c);
            this.f40832a.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f40832a.setStrokeWidth(this.f40845n);
            canvas.drawPath(this.f40833b, this.f40832a);
            this.E.reset();
            this.E.preTranslate(-fG, -fU);
            this.f40833b.transform(this.E);
            return;
        }
        this.f40848p0.set(this.f40832a);
        this.E.reset();
        float fG2 = this.f40852r + g();
        float fU2 = this.f40854t + u();
        this.E.postTranslate(fG2, fU2);
        this.E.preScale(f10, f10);
        this.f40833b.transform(this.E);
        if (this.G != null) {
            this.f40832a.setFilterBitmap(true);
            this.f40832a.setShader(this.G);
        } else {
            this.f40832a.setColor(this.f40834c);
        }
        this.f40832a.setStyle(Paint.Style.FILL);
        this.f40832a.setStrokeWidth(this.f40845n);
        canvas.drawPath(this.f40833b, this.f40832a);
        if (this.G != null) {
            this.f40832a.setShader(null);
        }
        this.f40832a.setColor(this.f40835d);
        this.f40832a.setStyle(Paint.Style.STROKE);
        this.f40832a.setStrokeWidth(this.f40845n);
        canvas.drawPath(this.f40833b, this.f40832a);
        this.E.reset();
        this.E.postTranslate(-fG2, -fU2);
        this.f40833b.transform(this.E);
        this.f40832a.set(this.f40848p0);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.f40863z = false;
        this.f40852r = getPaddingLeft();
        this.f40853s = getPaddingRight();
        this.f40854t = getPaddingTop();
        this.f40855u = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f40832a;
            String str = this.f40846o;
            textPaint.getTextBounds(str, 0, str.length(), this.f40851q);
            if (mode != 1073741824) {
                size = (int) (this.f40851q.width() + 0.99999f);
            }
            size += this.f40852r + this.f40853s;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.f40832a.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f40854t + this.f40855u + fontMetricsInt;
            }
        } else if (this.f40861y != 0) {
            this.f40863z = true;
        }
        setMeasuredDimension(size, size2);
    }

    public float p() {
        return this.M;
    }

    public float q() {
        return this.Q;
    }

    public float r() {
        return this.I;
    }

    public float s() {
        return this.L;
    }

    public Typeface t() {
        return this.f40832a.getTypeface();
    }

    @SuppressLint({"RtlHardcoded"})
    public void w(int i10) {
        if ((i10 & f0.f43906d) == 0) {
            i10 |= f0.f43904b;
        }
        if ((i10 & w.Y1) == 0) {
            i10 |= 48;
        }
        if (i10 != this.f40859x) {
            invalidate();
        }
        this.f40859x = i10;
        int i11 = i10 & w.Y1;
        if (i11 == 48) {
            this.Q = -1.0f;
        } else if (i11 != 80) {
            this.Q = 0.0f;
        } else {
            this.Q = 1.0f;
        }
        int i12 = i10 & f0.f43906d;
        if (i12 != 3) {
            if (i12 != 5) {
                if (i12 != 8388611) {
                    if (i12 != 8388613) {
                        this.M = 0.0f;
                        return;
                    }
                }
            }
            this.M = 1.0f;
            return;
        }
        this.M = -1.0f;
    }

    @x0(21)
    public void x(float f10) {
        if (Float.isNaN(f10)) {
            this.f40838g = f10;
            float f11 = this.f40837f;
            this.f40837f = -1.0f;
            y(f11);
            return;
        }
        boolean z10 = this.f40838g != f10;
        this.f40838g = f10;
        if (f10 != 0.0f) {
            if (this.f40833b == null) {
                this.f40833b = new Path();
            }
            if (this.f40840i == null) {
                this.f40840i = new RectF();
            }
            if (this.f40839h == null) {
                b bVar = new b();
                this.f40839h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f40840i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f40833b.reset();
            Path path = this.f40833b;
            RectF rectF = this.f40840i;
            float f12 = this.f40838g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @x0(21)
    public void y(float f10) {
        boolean z10 = this.f40837f != f10;
        this.f40837f = f10;
        if (f10 != 0.0f) {
            if (this.f40833b == null) {
                this.f40833b = new Path();
            }
            if (this.f40840i == null) {
                this.f40840i = new RectF();
            }
            if (this.f40839h == null) {
                a aVar = new a();
                this.f40839h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f40837f) / 2.0f;
            this.f40840i.set(0.0f, 0.0f, width, height);
            this.f40833b.reset();
            this.f40833b.addRoundRect(this.f40840i, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void z(float f10) {
        this.f40842k = f10;
    }

    public MotionLabel(Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40832a = new TextPaint();
        this.f40833b = new Path();
        this.f40834c = 65535;
        this.f40835d = 65535;
        this.f40836e = false;
        this.f40837f = 0.0f;
        this.f40838g = Float.NaN;
        this.f40841j = 48.0f;
        this.f40842k = Float.NaN;
        this.f40845n = 0.0f;
        this.f40846o = "Hello World";
        this.f40847p = true;
        this.f40851q = new Rect();
        this.f40852r = 1;
        this.f40853s = 1;
        this.f40854t = 1;
        this.f40855u = 1;
        this.f40859x = 8388659;
        this.f40861y = 0;
        this.f40863z = false;
        this.I = Float.NaN;
        this.L = Float.NaN;
        this.M = 0.0f;
        this.Q = 0.0f;
        this.f40848p0 = new Paint();
        this.f40849p1 = 0;
        this.f40860x2 = Float.NaN;
        this.f40862y2 = Float.NaN;
        this.f40864z2 = Float.NaN;
        this.A2 = Float.NaN;
        v(context, attributeSet);
    }

    public MotionLabel(Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40832a = new TextPaint();
        this.f40833b = new Path();
        this.f40834c = 65535;
        this.f40835d = 65535;
        this.f40836e = false;
        this.f40837f = 0.0f;
        this.f40838g = Float.NaN;
        this.f40841j = 48.0f;
        this.f40842k = Float.NaN;
        this.f40845n = 0.0f;
        this.f40846o = "Hello World";
        this.f40847p = true;
        this.f40851q = new Rect();
        this.f40852r = 1;
        this.f40853s = 1;
        this.f40854t = 1;
        this.f40855u = 1;
        this.f40859x = 8388659;
        this.f40861y = 0;
        this.f40863z = false;
        this.I = Float.NaN;
        this.L = Float.NaN;
        this.M = 0.0f;
        this.Q = 0.0f;
        this.f40848p0 = new Paint();
        this.f40849p1 = 0;
        this.f40860x2 = Float.NaN;
        this.f40862y2 = Float.NaN;
        this.f40864z2 = Float.NaN;
        this.A2 = Float.NaN;
        v(context, attributeSet);
    }
}