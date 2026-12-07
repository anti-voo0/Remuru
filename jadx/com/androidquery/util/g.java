package com.androidquery.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: RatioDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends BitmapDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f72935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<ImageView> f72936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f72938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72940f;

    public g(Resources resources, Bitmap bitmap, ImageView imageView, float f10, float f11) {
        super(resources, bitmap);
        this.f72936b = new WeakReference<>(imageView);
        this.f72935a = f10;
        this.f72940f = f11;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        imageView.setImageMatrix(new Matrix());
        a(imageView, bitmap, false);
    }

    private void a(ImageView imageView, Bitmap bitmap, boolean z10) {
        int iD = d(imageView);
        if (iD <= 0) {
            return;
        }
        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop() + f(bitmap.getWidth(), bitmap.getHeight(), iD);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (paddingBottom != layoutParams.height) {
            layoutParams.height = paddingBottom;
            imageView.setLayoutParams(layoutParams);
        }
        if (z10) {
            this.f72937c = true;
        }
    }

    private void b(Canvas canvas, ImageView imageView, Bitmap bitmap) {
        Matrix matrixC = c(imageView, bitmap);
        if (matrixC != null) {
            int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
            int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
            if (paddingBottom > 0 || paddingRight > 0) {
                canvas.clipRect(0, 0, imageView.getWidth() - paddingRight, imageView.getHeight() - paddingBottom);
            }
            canvas.drawBitmap(bitmap, matrixC, getPaint());
        }
        if (this.f72937c) {
            return;
        }
        a(imageView, bitmap, true);
    }

    private Matrix c(ImageView imageView, Bitmap bitmap) {
        float fA;
        float f10;
        int width = bitmap.getWidth();
        Matrix matrix = this.f72938d;
        if (matrix != null && width == this.f72939e) {
            return matrix;
        }
        int height = bitmap.getHeight();
        int iD = d(imageView);
        int iF = f(width, height, iD);
        if (width <= 0 || height <= 0 || iD <= 0 || iF <= 0) {
            return null;
        }
        if (this.f72938d == null || width != this.f72939e) {
            this.f72938d = new Matrix();
            float fA2 = 0.0f;
            if (width * iF >= iD * height) {
                f10 = iF / height;
                fA = 0.0f;
                fA2 = b0.c.a(width, f10, iD, 0.5f);
            } else {
                float f11 = iD / width;
                fA = b0.c.a(height, f11, iF, e(width, height));
                f10 = f11;
            }
            this.f72938d.setScale(f10, f10);
            this.f72938d.postTranslate(fA2, fA);
            this.f72939e = width;
        }
        return this.f72938d;
    }

    private int d(ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int width = layoutParams != null ? layoutParams.width : 0;
        if (width <= 0) {
            width = imageView.getWidth();
        }
        return width > 0 ? (width - imageView.getPaddingLeft()) - imageView.getPaddingRight() : width;
    }

    private float e(int i10, int i11) {
        float f10 = this.f72940f;
        return f10 != Float.MAX_VALUE ? (1.0f - f10) / 2.0f : ((1.5f - Math.max(1.0f, Math.min(1.5f, i11 / i10))) / 2.0f) + 0.25f;
    }

    private int f(int i10, int i11, int i12) {
        float f10 = this.f72935a;
        if (f10 == Float.MAX_VALUE) {
            f10 = i11 / i10;
        }
        return (int) (i12 * f10);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        WeakReference<ImageView> weakReference = this.f72936b;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (this.f72935a == 0.0f || imageView == null) {
            super.draw(canvas);
        } else {
            b(canvas, imageView, getBitmap());
        }
    }
}