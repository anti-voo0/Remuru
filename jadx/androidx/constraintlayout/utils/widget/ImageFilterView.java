package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f40789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f40791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f40792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f40793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f40794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f40795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f40796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ViewOutlineProvider f40797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    RectF f40798m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Drawable[] f40799n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    LayerDrawable f40800o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f40801p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f40802q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f40803r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f40804s;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.f40794i) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f40795j);
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f40807a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ColorMatrix f40808b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorMatrix f40809c = new ColorMatrix();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f40810d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f40811e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f40812f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f40813g = 1.0f;

        c() {
        }

        private void a(float f10) {
            float[] fArr = this.f40807a;
            fArr[0] = f10;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f10;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void b(float f10) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            float[] fArr = this.f40807a;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void d(float f10) {
            float fLog;
            float fPow;
            if (f10 <= 0.0f) {
                f10 = 0.01f;
            }
            float f11 = (5000.0f / f10) / 100.0f;
            if (f11 > 66.0f) {
                double d10 = f11 - 60.0f;
                fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d10, 0.07551485300064087d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f11)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            float fLog2 = f11 < 66.0f ? f11 > 19.0f ? (((float) Math.log(f11 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f40807a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        void c(ImageView imageView) {
            boolean z10;
            this.f40808b.reset();
            float f10 = this.f40811e;
            boolean z11 = true;
            if (f10 != 1.0f) {
                b(f10);
                this.f40808b.set(this.f40807a);
                z10 = true;
            } else {
                z10 = false;
            }
            float f11 = this.f40812f;
            if (f11 != 1.0f) {
                this.f40809c.setScale(f11, f11, f11, 1.0f);
                this.f40808b.postConcat(this.f40809c);
                z10 = true;
            }
            float f12 = this.f40813g;
            if (f12 != 1.0f) {
                d(f12);
                this.f40809c.set(this.f40807a);
                this.f40808b.postConcat(this.f40809c);
                z10 = true;
            }
            float f13 = this.f40810d;
            if (f13 != 1.0f) {
                a(f13);
                this.f40809c.set(this.f40807a);
                this.f40808b.postConcat(this.f40809c);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f40808b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context, null);
        this.f40789d = new c();
        this.f40790e = true;
        this.f40791f = null;
        this.f40792g = null;
        this.f40793h = 0.0f;
        this.f40794i = 0.0f;
        this.f40795j = Float.NaN;
        this.f40799n = new Drawable[2];
        this.f40801p = Float.NaN;
        this.f40802q = Float.NaN;
        this.f40803r = Float.NaN;
        this.f40804s = Float.NaN;
    }

    private void J() {
        if (Float.isNaN(this.f40801p) && Float.isNaN(this.f40802q) && Float.isNaN(this.f40803r) && Float.isNaN(this.f40804s)) {
            return;
        }
        float f10 = Float.isNaN(this.f40801p) ? 0.0f : this.f40801p;
        float f11 = Float.isNaN(this.f40802q) ? 0.0f : this.f40802q;
        float f12 = Float.isNaN(this.f40803r) ? 1.0f : this.f40803r;
        float f13 = Float.isNaN(this.f40804s) ? 0.0f : this.f40804s;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f14 = f12 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f14, f14);
        float f15 = intrinsicWidth * f14;
        float f16 = f14 * intrinsicHeight;
        matrix.postTranslate(((((width - f15) * f10) + width) - f15) * 0.5f, ((((height - f16) * f11) + height) - f16) * 0.5f);
        matrix.postRotate(f13, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void K(boolean z10) {
        this.f40790e = z10;
    }

    private void P() {
        if (Float.isNaN(this.f40801p) && Float.isNaN(this.f40802q) && Float.isNaN(this.f40803r) && Float.isNaN(this.f40804s)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            J();
        }
    }

    private void z(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Y8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f40791f = typedArrayObtainStyledAttributes.getDrawable(h.c.Z8);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41640d9) {
                    this.f40793h = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == h.c.f41776m9) {
                    O(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41761l9) {
                    N(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41625c9) {
                    D(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41610b9) {
                    C(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41731j9) {
                    L(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == h.c.f41746k9) {
                    M(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41716i9) {
                    this.f40790e = typedArrayObtainStyledAttributes.getBoolean(index, this.f40790e);
                } else if (index == h.c.f41656e9) {
                    F(typedArrayObtainStyledAttributes.getFloat(index, this.f40801p));
                } else if (index == h.c.f41671f9) {
                    G(typedArrayObtainStyledAttributes.getFloat(index, this.f40802q));
                } else if (index == h.c.f41686g9) {
                    H(typedArrayObtainStyledAttributes.getFloat(index, this.f40804s));
                } else if (index == h.c.f41701h9) {
                    I(typedArrayObtainStyledAttributes.getFloat(index, this.f40803r));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f40792g = drawable;
            if (this.f40791f == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f40792g = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f40799n;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f40792g = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f40799n;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f40792g = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f40799n[1] = this.f40791f.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f40799n);
            this.f40800o = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f40793h * 255.0f));
            if (!this.f40790e) {
                this.f40800o.getDrawable(0).setAlpha((int) ((1.0f - this.f40793h) * 255.0f));
            }
            super.setImageDrawable(this.f40800o);
        }
    }

    public void A(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        this.f40791f = drawableMutate;
        Drawable[] drawableArr = this.f40799n;
        drawableArr[0] = this.f40792g;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40799n);
        this.f40800o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        E(this.f40793h);
    }

    public void B(int i10) {
        Drawable drawableB = e.a.b(getContext(), i10);
        this.f40791f = drawableB;
        A(drawableB);
    }

    public void C(float f10) {
        c cVar = this.f40789d;
        cVar.f40810d = f10;
        cVar.c(this);
    }

    public void D(float f10) {
        c cVar = this.f40789d;
        cVar.f40812f = f10;
        cVar.c(this);
    }

    public void E(float f10) {
        this.f40793h = f10;
        if (this.f40799n != null) {
            if (!this.f40790e) {
                this.f40800o.getDrawable(0).setAlpha((int) ((1.0f - this.f40793h) * 255.0f));
            }
            this.f40800o.getDrawable(1).setAlpha((int) (this.f40793h * 255.0f));
            super.setImageDrawable(this.f40800o);
        }
    }

    public void F(float f10) {
        this.f40801p = f10;
        P();
    }

    public void G(float f10) {
        this.f40802q = f10;
        P();
    }

    public void H(float f10) {
        this.f40804s = f10;
        P();
    }

    public void I(float f10) {
        this.f40803r = f10;
        P();
    }

    @x0(21)
    public void L(float f10) {
        if (Float.isNaN(f10)) {
            this.f40795j = f10;
            float f11 = this.f40794i;
            this.f40794i = -1.0f;
            M(f11);
            return;
        }
        boolean z10 = this.f40795j != f10;
        this.f40795j = f10;
        if (f10 != 0.0f) {
            if (this.f40796k == null) {
                this.f40796k = new Path();
            }
            if (this.f40798m == null) {
                this.f40798m = new RectF();
            }
            if (this.f40797l == null) {
                b bVar = new b();
                this.f40797l = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f40798m.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f40796k.reset();
            Path path = this.f40796k;
            RectF rectF = this.f40798m;
            float f12 = this.f40795j;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @x0(21)
    public void M(float f10) {
        boolean z10 = this.f40794i != f10;
        this.f40794i = f10;
        if (f10 != 0.0f) {
            if (this.f40796k == null) {
                this.f40796k = new Path();
            }
            if (this.f40798m == null) {
                this.f40798m = new RectF();
            }
            if (this.f40797l == null) {
                a aVar = new a();
                this.f40797l = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f40794i) / 2.0f;
            this.f40798m.set(0.0f, 0.0f, width, height);
            this.f40796k.reset();
            this.f40796k.addRoundRect(this.f40798m, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void N(float f10) {
        c cVar = this.f40789d;
        cVar.f40811e = f10;
        cVar.c(this);
    }

    public void O(float f10) {
        c cVar = this.f40789d;
        cVar.f40813g = f10;
        cVar.c(this);
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
    }

    public float i() {
        return this.f40789d.f40810d;
    }

    public float l() {
        return this.f40789d.f40812f;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        J();
    }

    public float o() {
        return this.f40793h;
    }

    public float q() {
        return this.f40801p;
    }

    public float r() {
        return this.f40802q;
    }

    public float s() {
        return this.f40804s;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f40791f == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f40792g = drawableMutate;
        Drawable[] drawableArr = this.f40799n;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f40791f;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40799n);
        this.f40800o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        E(this.f40793h);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f40791f == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = e.a.b(getContext(), i10).mutate();
        this.f40792g = drawableMutate;
        Drawable[] drawableArr = this.f40799n;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f40791f;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40799n);
        this.f40800o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        E(this.f40793h);
    }

    public float u() {
        return this.f40803r;
    }

    public float v() {
        return this.f40795j;
    }

    public float w() {
        return this.f40794i;
    }

    public float x() {
        return this.f40789d.f40811e;
    }

    public float y() {
        return this.f40789d.f40813g;
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40789d = new c();
        this.f40790e = true;
        this.f40791f = null;
        this.f40792g = null;
        this.f40793h = 0.0f;
        this.f40794i = 0.0f;
        this.f40795j = Float.NaN;
        this.f40799n = new Drawable[2];
        this.f40801p = Float.NaN;
        this.f40802q = Float.NaN;
        this.f40803r = Float.NaN;
        this.f40804s = Float.NaN;
        z(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40789d = new c();
        this.f40790e = true;
        this.f40791f = null;
        this.f40792g = null;
        this.f40793h = 0.0f;
        this.f40794i = 0.0f;
        this.f40795j = Float.NaN;
        this.f40799n = new Drawable[2];
        this.f40801p = Float.NaN;
        this.f40802q = Float.NaN;
        this.f40803r = Float.NaN;
        this.f40804s = Float.NaN;
        z(context, attributeSet);
    }
}