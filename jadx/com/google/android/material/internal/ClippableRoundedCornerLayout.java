package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private Path f79493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private float[] f79494b;

    public ClippableRoundedCornerLayout(@o0 Context context) {
        super(context);
        this.f79494b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @o0
    public float[] a() {
        return this.f79494b;
    }

    public void b() {
        this.f79493a = null;
        this.f79494b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        invalidate();
    }

    public void c(float f10, float f11, float f12, float f13, @o0 float[] fArr) {
        e(new RectF(f10, f11, f12, f13), fArr);
    }

    public void d(@o0 Rect rect, @o0 float[] fArr) {
        c(rect.left, rect.top, rect.right, rect.bottom, fArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f79493a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f79493a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void e(@o0 RectF rectF, @o0 float[] fArr) {
        if (this.f79493a == null) {
            this.f79493a = new Path();
        }
        this.f79494b = fArr;
        this.f79493a.reset();
        this.f79493a.addRoundRect(rectF, fArr, Path.Direction.CW);
        this.f79493a.close();
        invalidate();
    }

    public void f(@o0 float[] fArr) {
        c(getLeft(), getTop(), getRight(), getBottom(), fArr);
    }

    public ClippableRoundedCornerLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79494b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public ClippableRoundedCornerLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79494b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }
}