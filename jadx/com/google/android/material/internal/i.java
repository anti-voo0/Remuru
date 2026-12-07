package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: FadeThroughDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class i extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f79632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f79633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f79634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f79635d;

    /* JADX INFO: compiled from: FadeThroughDrawable.java */
    private static class b extends Drawable {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@o0 Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@q0 ColorFilter colorFilter) {
        }

        b(a aVar) {
        }
    }

    public i(@q0 Drawable drawable, @q0 Drawable drawable2) {
        Drawable drawableMutate = drawable != null ? drawable.getConstantState().newDrawable().mutate() : new b();
        this.f79632a = drawableMutate;
        Drawable drawableMutate2 = drawable2 != null ? drawable2.getConstantState().newDrawable().mutate() : new b();
        this.f79633b = drawableMutate2;
        int layoutDirection = drawable != null ? drawable.getLayoutDirection() : 3;
        int layoutDirection2 = drawable2 != null ? drawable2.getLayoutDirection() : 3;
        drawableMutate.setLayoutDirection(layoutDirection);
        drawableMutate2.setLayoutDirection(layoutDirection2);
        drawableMutate2.setAlpha(0);
        this.f79634c = new float[2];
    }

    public void a(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        if (this.f79635d != f10) {
            this.f79635d = f10;
            k.a(f10, this.f79634c);
            this.f79632a.setAlpha((int) (this.f79634c[0] * 255.0f));
            this.f79633b.setAlpha((int) (this.f79634c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        this.f79632a.draw(canvas);
        this.f79633b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f79632a.getIntrinsicHeight(), this.f79633b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f79632a.getIntrinsicWidth(), this.f79633b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f79632a.getMinimumHeight(), this.f79633b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f79632a.getMinimumWidth(), this.f79633b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f79632a.isStateful() || this.f79633b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f79635d <= 0.5f) {
            this.f79632a.setAlpha(i10);
            this.f79633b.setAlpha(0);
        } else {
            this.f79632a.setAlpha(0);
            this.f79633b.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f79632a.setBounds(i10, i11, i12, i13);
        this.f79633b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f79632a.setColorFilter(colorFilter);
        this.f79633b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f79632a.setState(iArr) || this.f79633b.setState(iArr);
    }
}