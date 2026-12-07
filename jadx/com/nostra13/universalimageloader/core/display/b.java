package com.nostra13.universalimageloader.core.display;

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

/* JADX INFO: compiled from: CircleBitmapDisplayer.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements com.nostra13.universalimageloader.core.display.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Integer f93222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final float f93223b;

    /* JADX INFO: compiled from: CircleBitmapDisplayer.java */
    public static class a extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected float f93224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final RectF f93225b = new RectF();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final RectF f93226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final BitmapShader f93227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final Paint f93228e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final Paint f93229f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected final float f93230g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected float f93231h;

        public a(Bitmap bitmap, Integer num, float f10) {
            this.f93224a = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f93227d = bitmapShader;
            this.f93226c = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            Paint paint = new Paint();
            this.f93228e = paint;
            paint.setAntiAlias(true);
            paint.setShader(bitmapShader);
            paint.setFilterBitmap(true);
            paint.setDither(true);
            if (num == null) {
                this.f93229f = null;
            } else {
                Paint paint2 = new Paint();
                this.f93229f = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setColor(num.intValue());
                paint2.setStrokeWidth(f10);
                paint2.setAntiAlias(true);
            }
            this.f93230g = f10;
            this.f93231h = this.f93224a - (f10 / 2.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float f10 = this.f93224a;
            canvas.drawCircle(f10, f10, f10, this.f93228e);
            Paint paint = this.f93229f;
            if (paint != null) {
                float f11 = this.f93224a;
                canvas.drawCircle(f11, f11, this.f93231h, paint);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            this.f93225b.set(0.0f, 0.0f, rect.width(), rect.height());
            float fMin = Math.min(rect.width(), rect.height()) / 2;
            this.f93224a = fMin;
            this.f93231h = fMin - (this.f93230g / 2.0f);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(this.f93226c, this.f93225b, Matrix.ScaleToFit.FILL);
            this.f93227d.setLocalMatrix(matrix);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
            this.f93228e.setAlpha(i10);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.f93228e.setColorFilter(colorFilter);
        }
    }

    public b() {
        this(null);
    }

    @Override // com.nostra13.universalimageloader.core.display.a
    public void a(Bitmap bitmap, com.nostra13.universalimageloader.core.imageaware.a aVar, com.nostra13.universalimageloader.core.assist.f fVar) {
        if (!(aVar instanceof com.nostra13.universalimageloader.core.imageaware.b)) {
            throw new IllegalArgumentException("ImageAware should wrap ImageView. ImageViewAware is expected.");
        }
        aVar.d(new a(bitmap, this.f93222a, this.f93223b));
    }

    public b(Integer num) {
        this(num, 0.0f);
    }

    public b(Integer num, float f10) {
        this.f93222a = num;
        this.f93223b = f10;
    }
}