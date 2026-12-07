package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageFilterView.c f40771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f40772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f40773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f40774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Path f40775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ViewOutlineProvider f40776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    RectF f40777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Drawable[] f40778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LayerDrawable f40779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40780m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f40781n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f40782o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f40783p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f40784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f40785r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f40786s;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.f40773f) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f40774g);
        }
    }

    public ImageFilterButton(Context context) {
        super(context, null);
        this.f40771d = new ImageFilterView.c();
        this.f40772e = 0.0f;
        this.f40773f = 0.0f;
        this.f40774g = Float.NaN;
        this.f40778k = new Drawable[2];
        this.f40780m = true;
        this.f40781n = null;
        this.f40782o = null;
        this.f40783p = Float.NaN;
        this.f40784q = Float.NaN;
        this.f40785r = Float.NaN;
        this.f40786s = Float.NaN;
        setPadding(0, 0, 0, 0);
    }

    private void E() {
        if (Float.isNaN(this.f40783p) && Float.isNaN(this.f40784q) && Float.isNaN(this.f40785r) && Float.isNaN(this.f40786s)) {
            return;
        }
        float f10 = Float.isNaN(this.f40783p) ? 0.0f : this.f40783p;
        float f11 = Float.isNaN(this.f40784q) ? 0.0f : this.f40784q;
        float f12 = Float.isNaN(this.f40785r) ? 1.0f : this.f40785r;
        float f13 = Float.isNaN(this.f40786s) ? 0.0f : this.f40786s;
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

    private void F(boolean z10) {
        this.f40780m = z10;
    }

    private void K() {
        if (Float.isNaN(this.f40783p) && Float.isNaN(this.f40784q) && Float.isNaN(this.f40785r) && Float.isNaN(this.f40786s)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            E();
        }
    }

    private void v(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Y8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f40781n = typedArrayObtainStyledAttributes.getDrawable(h.c.Z8);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41640d9) {
                    this.f40772e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == h.c.f41776m9) {
                    J(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41761l9) {
                    I(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41625c9) {
                    y(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41731j9) {
                    G(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == h.c.f41746k9) {
                    H(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == h.c.f41716i9) {
                    this.f40780m = typedArrayObtainStyledAttributes.getBoolean(index, this.f40780m);
                } else if (index == h.c.f41656e9) {
                    A(typedArrayObtainStyledAttributes.getFloat(index, this.f40783p));
                } else if (index == h.c.f41671f9) {
                    B(typedArrayObtainStyledAttributes.getFloat(index, this.f40784q));
                } else if (index == h.c.f41686g9) {
                    C(typedArrayObtainStyledAttributes.getFloat(index, this.f40786s));
                } else if (index == h.c.f41701h9) {
                    D(typedArrayObtainStyledAttributes.getFloat(index, this.f40785r));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f40782o = drawable;
            if (this.f40781n == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f40782o = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f40778k;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f40782o = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f40778k;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f40782o = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f40778k[1] = this.f40781n.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f40778k);
            this.f40779l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f40772e * 255.0f));
            if (!this.f40780m) {
                this.f40779l.getDrawable(0).setAlpha((int) ((1.0f - this.f40772e) * 255.0f));
            }
            super.setImageDrawable(this.f40779l);
        }
    }

    public void A(float f10) {
        this.f40783p = f10;
        K();
    }

    public void B(float f10) {
        this.f40784q = f10;
        K();
    }

    public void C(float f10) {
        this.f40786s = f10;
        K();
    }

    public void D(float f10) {
        this.f40785r = f10;
        K();
    }

    @x0(21)
    public void G(float f10) {
        if (Float.isNaN(f10)) {
            this.f40774g = f10;
            float f11 = this.f40773f;
            this.f40773f = -1.0f;
            H(f11);
            return;
        }
        boolean z10 = this.f40774g != f10;
        this.f40774g = f10;
        if (f10 != 0.0f) {
            if (this.f40775h == null) {
                this.f40775h = new Path();
            }
            if (this.f40777j == null) {
                this.f40777j = new RectF();
            }
            if (this.f40776i == null) {
                b bVar = new b();
                this.f40776i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f40777j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f40775h.reset();
            Path path = this.f40775h;
            RectF rectF = this.f40777j;
            float f12 = this.f40774g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @x0(21)
    public void H(float f10) {
        boolean z10 = this.f40773f != f10;
        this.f40773f = f10;
        if (f10 != 0.0f) {
            if (this.f40775h == null) {
                this.f40775h = new Path();
            }
            if (this.f40777j == null) {
                this.f40777j = new RectF();
            }
            if (this.f40776i == null) {
                a aVar = new a();
                this.f40776i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f40773f) / 2.0f;
            this.f40777j.set(0.0f, 0.0f, width, height);
            this.f40775h.reset();
            this.f40775h.addRoundRect(this.f40777j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void I(float f10) {
        ImageFilterView.c cVar = this.f40771d;
        cVar.f40811e = f10;
        cVar.c(this);
    }

    public void J(float f10) {
        ImageFilterView.c cVar = this.f40771d;
        cVar.f40813g = f10;
        cVar.c(this);
    }

    public float d() {
        return this.f40771d.f40812f;
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
    }

    public float e() {
        return this.f40772e;
    }

    public float f() {
        return this.f40783p;
    }

    public float i() {
        return this.f40784q;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        E();
    }

    public float n() {
        return this.f40786s;
    }

    public float o() {
        return this.f40785r;
    }

    public float q() {
        return this.f40774g;
    }

    public float r() {
        return this.f40773f;
    }

    public float s() {
        return this.f40771d.f40811e;
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f40781n == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f40782o = drawableMutate;
        Drawable[] drawableArr = this.f40778k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f40781n;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40778k);
        this.f40779l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        z(this.f40772e);
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f40781n == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = e.a.b(getContext(), i10).mutate();
        this.f40782o = drawableMutate;
        Drawable[] drawableArr = this.f40778k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f40781n;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40778k);
        this.f40779l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        z(this.f40772e);
    }

    public float u() {
        return this.f40771d.f40813g;
    }

    public void w(int i10) {
        Drawable drawableMutate = e.a.b(getContext(), i10).mutate();
        this.f40781n = drawableMutate;
        Drawable[] drawableArr = this.f40778k;
        drawableArr[0] = this.f40782o;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f40778k);
        this.f40779l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        z(this.f40772e);
    }

    public void x(float f10) {
        ImageFilterView.c cVar = this.f40771d;
        cVar.f40810d = f10;
        cVar.c(this);
    }

    public void y(float f10) {
        ImageFilterView.c cVar = this.f40771d;
        cVar.f40812f = f10;
        cVar.c(this);
    }

    public void z(float f10) {
        this.f40772e = f10;
        if (this.f40778k != null) {
            if (!this.f40780m) {
                this.f40779l.getDrawable(0).setAlpha((int) ((1.0f - this.f40772e) * 255.0f));
            }
            this.f40779l.getDrawable(1).setAlpha((int) (this.f40772e * 255.0f));
            super.setImageDrawable(this.f40779l);
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40771d = new ImageFilterView.c();
        this.f40772e = 0.0f;
        this.f40773f = 0.0f;
        this.f40774g = Float.NaN;
        this.f40778k = new Drawable[2];
        this.f40780m = true;
        this.f40781n = null;
        this.f40782o = null;
        this.f40783p = Float.NaN;
        this.f40784q = Float.NaN;
        this.f40785r = Float.NaN;
        this.f40786s = Float.NaN;
        v(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40771d = new ImageFilterView.c();
        this.f40772e = 0.0f;
        this.f40773f = 0.0f;
        this.f40774g = Float.NaN;
        this.f40778k = new Drawable[2];
        this.f40780m = true;
        this.f40781n = null;
        this.f40782o = null;
        this.f40783p = Float.NaN;
        this.f40784q = Float.NaN;
        this.f40785r = Float.NaN;
        this.f40786s = Float.NaN;
        v(context, attributeSet);
    }
}