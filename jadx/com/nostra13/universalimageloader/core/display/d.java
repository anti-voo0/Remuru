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

/* JADX INFO: compiled from: RoundedBitmapDisplayer.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements com.nostra13.universalimageloader.core.display.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f93236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f93237b;

    /* JADX INFO: compiled from: RoundedBitmapDisplayer.java */
    public static class a extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final float f93238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f93239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final RectF f93240c = new RectF();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final RectF f93241d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final BitmapShader f93242e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final Paint f93243f;

        public a(Bitmap bitmap, int i10, int i11) {
            this.f93238a = i10;
            this.f93239b = i11;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f93242e = bitmapShader;
            float f10 = i11;
            this.f93241d = new RectF(f10, f10, bitmap.getWidth() - i11, bitmap.getHeight() - i11);
            Paint paint = new Paint();
            this.f93243f = paint;
            paint.setAntiAlias(true);
            paint.setShader(bitmapShader);
            paint.setFilterBitmap(true);
            paint.setDither(true);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = this.f93240c;
            float f10 = this.f93238a;
            canvas.drawRoundRect(rectF, f10, f10, this.f93243f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            RectF rectF = this.f93240c;
            int i10 = this.f93239b;
            rectF.set(i10, i10, rect.width() - this.f93239b, rect.height() - this.f93239b);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(this.f93241d, this.f93240c, Matrix.ScaleToFit.FILL);
            this.f93242e.setLocalMatrix(matrix);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
            this.f93243f.setAlpha(i10);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.f93243f.setColorFilter(colorFilter);
        }
    }

    public d(int i10) {
        this(i10, 0);
    }

    @Override // com.nostra13.universalimageloader.core.display.a
    public void a(Bitmap bitmap, com.nostra13.universalimageloader.core.imageaware.a aVar, com.nostra13.universalimageloader.core.assist.f fVar) {
        if (!(aVar instanceof com.nostra13.universalimageloader.core.imageaware.b)) {
            throw new IllegalArgumentException("ImageAware should wrap ImageView. ImageViewAware is expected.");
        }
        aVar.d(new a(bitmap, this.f93236a, this.f93237b));
    }

    public d(int i10, int i11) {
        this.f93236a = i10;
        this.f93237b = i11;
    }
}